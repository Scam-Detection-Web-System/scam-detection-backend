package com.antiscaq.scamdetection.validation;

import com.antiscaq.scamdetection.common.enums.PhoneType;
import com.antiscaq.scamdetection.common.exception.AppException;
import com.antiscaq.scamdetection.common.exception.ErrorCode;
import lombok.*;
import org.springframework.stereotype.Service;

import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
public class PhoneValidation {
    private static final Pattern MOBILE_PATTERN =
            Pattern.compile("^(\\+84|84|0)([35789])\\d{8}$");

    private static final Pattern LANDLINE_PATTERN =
            Pattern.compile("^(02)\\d{9}$");

    private static final Pattern HOTLINE_PATTERN =
            Pattern.compile("^(1800|1900)\\d{4,6}$");

    public String normalizePhoneNumber(String phoneNumber) {
        if (phoneNumber == null)
            return null;

        String phone = phoneNumber.replaceAll("[^0-9+]", "");
        if (phone.startsWith("+84")) {
            phone = "0" + phone.substring(3);
        } else if (phone.startsWith("84")) {
            phone = "0" + phone.substring(2);
        }
        return phone;
    }

    public boolean isValid(String phone) {
        return MOBILE_PATTERN.matcher(phone).matches() || LANDLINE_PATTERN.matcher(phone).matches()
                || HOTLINE_PATTERN.matcher(phone).matches();
    }

    public void validatePhoneNumber(String phone) {
        if (!isValid(phone)) {
            throw new AppException(ErrorCode.PHONE_NUMBER_INVALID);
        }
    }

    public PhoneType detectType(String phone) {
        if (MOBILE_PATTERN.matcher(phone).matches()) {
            return PhoneType.MOBILE;
        }

        if (LANDLINE_PATTERN.matcher(phone).matches()) {
            return PhoneType.LANDLINE;
        }

        if (HOTLINE_PATTERN.matcher(phone).matches()) {
            return PhoneType.HOTLINE;
        }

        throw new AppException(ErrorCode.PHONE_NUMBER_INVALID);
    }
}
