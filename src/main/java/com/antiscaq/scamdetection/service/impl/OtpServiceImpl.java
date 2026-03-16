package com.antiscaq.scamdetection.service.impl;

import com.antiscaq.scamdetection.common.exception.AppException;
import com.antiscaq.scamdetection.common.exception.ErrorCode;
import com.antiscaq.scamdetection.service.OtpService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.experimental.NonFinal;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.Duration;
import java.util.Map;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class OtpServiceImpl implements OtpService {
    PasswordEncoder passwordEncoder;
    StringRedisTemplate stringRedisTemplate;
    SecureRandom secureRandom = new SecureRandom();

    @NonFinal
    @Value("${otp.length}")
    int OTP_LENGTH;

    @NonFinal
    @Value("${otp.expiry.duration}")
    int OTP_EXPIRATION;

    @NonFinal
    @Value("${otp.max.attempts}")
    int MAX_ATTEMPTS;

    @NonFinal
    @Value("${otp.block.duration}")
    int BLOCK_DURATION;

    @NonFinal
    @Value("${resend-cooldown-seconds}")
    int RESEND_COOLDOWN;

    @NonFinal
    @Value("${otp.rate.limit}")
    int RATE_LIMIT;

    private void checkRateLimit(String email) {
        String key = "otp:rate:" + email;
        Long count = stringRedisTemplate.opsForValue().increment(key);

        if (count != null && count == 1) {
            stringRedisTemplate.expire(key, Duration.ofHours(1));
        }

        if (count != null && count > RATE_LIMIT) {
            throw new AppException(ErrorCode.OTP_RATE_LIMIT);
        }
    }

    private String generateOtpCode(int length) {
        int bound = (int) Math.pow(10, length);
        int otp = secureRandom.nextInt(bound);
        return String.format("%0" + length + "d", otp);
    }

    @Override
    public String generateOtp(String email) {
        checkRateLimit(email);

        String otp = generateOtpCode(OTP_LENGTH);
        String hashOtp = passwordEncoder.encode(otp);
        String key = "otp:data:" + email;

        stringRedisTemplate.opsForHash().put(key, "hash", hashOtp);
        stringRedisTemplate.opsForHash().put(key, "attempts", "0");
        stringRedisTemplate.expire(key, Duration.ofSeconds(OTP_EXPIRATION));
        stringRedisTemplate.opsForValue().set("otp:cooldown:" + email, "1", Duration.ofSeconds(RESEND_COOLDOWN));
        return otp;
    }

    @Override
    public void verifyOtp(String email, String otp) {
        String blockKey = "otp:block:" + email;

        if (Boolean.TRUE.equals(stringRedisTemplate.hasKey(blockKey))) {
            throw new AppException(ErrorCode.OTP_MAX_ATTEMPT);
        }

        String key = "otp:data:" + email;
        Map<Object, Object> data = stringRedisTemplate.opsForHash().entries(key);

        if (data.isEmpty()) {
            throw new AppException(ErrorCode.OTP_EXPIRED);
        }

        Object hashObj = data.get("hash");

        if (hashObj == null) {
            throw new AppException(ErrorCode.OTP_EXPIRED);
        }

        String hash = hashObj.toString();
        if (!passwordEncoder.matches(otp, hash)) {

            Long attempts = stringRedisTemplate.opsForHash().increment(key, "attempts", 1);
            if (attempts != null && attempts >= MAX_ATTEMPTS) {
                stringRedisTemplate.opsForValue().set(blockKey, "1", Duration.ofSeconds(BLOCK_DURATION));
                stringRedisTemplate.delete(key);
                throw new AppException(ErrorCode.OTP_MAX_ATTEMPT);
            }
            throw new AppException(ErrorCode.OTP_INVALID);
        }
        stringRedisTemplate.delete(key);
    }

    @Override
    public String resendOtp(String email) {
        String cooldownKey = "otp:cooldown:" + email;
        if (Boolean.TRUE.equals(stringRedisTemplate.hasKey(cooldownKey))) {
            throw new AppException(ErrorCode.OTP_RESEND_COOLDOWN);
        }

        String blockKey = "otp:block:" + email;
        if (Boolean.TRUE.equals(stringRedisTemplate.hasKey(blockKey))) {
            throw new AppException(ErrorCode.OTP_MAX_ATTEMPT);
        }

        return generateOtp(email);
    }

}
