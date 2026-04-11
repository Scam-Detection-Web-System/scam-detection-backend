package com.antiscaq.scamdetection.service.impl;

import com.antiscaq.scamdetection.common.dto.PhoneMeta;
import com.antiscaq.scamdetection.common.enums.PhoneType;
import com.antiscaq.scamdetection.domain.LandlineInfo;
import com.antiscaq.scamdetection.domain.MobilePrefix;
import com.antiscaq.scamdetection.service.PhonePrefixService;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PhonePrefixServiceImpl implements PhonePrefixService {
    List<MobilePrefix> mobilePrefixes;
    Map<String, LandlineInfo> landlinePrefixes;

    @Override
    @PostConstruct
    public void init() throws IOException {
        ObjectMapper mapper = new ObjectMapper();

        InputStream mobileStream = getClass()
                .getClassLoader()
                .getResourceAsStream("phone/mobile_prefix.json");

        mobilePrefixes = Arrays.asList(mapper.readValue(mobileStream, MobilePrefix[].class));

        InputStream landlineStream = getClass()
                .getClassLoader()
                .getResourceAsStream("phone/landline_prefix_area.json");

        landlinePrefixes = mapper.readValue(landlineStream, new TypeReference<Map<String, LandlineInfo>>() {});
    }

    @Override
    public String detectMobileCarrier(String phone) {
        for (MobilePrefix mp : mobilePrefixes) {
            for (String prefix : mp.getPrefixes()) {
                if (phone.startsWith(prefix)) {
                    return mp.getName();
                }
            }
        }
        return "UNKNOWN";
    }

    @Override
    public LandlineInfo detectLandline(String phone) {
        return landlinePrefixes.entrySet().stream()
                .sorted((a, b) -> b.getKey().length() - a.getKey().length())
                .filter(e -> phone.startsWith(e.getKey()))
                .map(Map.Entry::getValue)
                .findFirst()
                .orElse(null);
    }

    @Override
    public PhoneMeta detectPhoneMeta(String phone, PhoneType type) {
        if (type == PhoneType.MOBILE) {
            String carrier = detectMobileCarrier(phone);
            return new PhoneMeta(carrier, null);
        } else {
            LandlineInfo info = detectLandline(phone);
            if (info != null) {
                return new PhoneMeta(info.getCarrier(), info.getCity());
            }
        }
        return new PhoneMeta("UNKNOWN", null);
    }
}
