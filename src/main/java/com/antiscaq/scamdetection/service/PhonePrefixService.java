package com.antiscaq.scamdetection.service;

import com.antiscaq.scamdetection.common.dto.PhoneMeta;
import com.antiscaq.scamdetection.common.enums.PhoneType;
import com.antiscaq.scamdetection.domain.LandlineInfo;

import java.io.IOException;

public interface PhonePrefixService {
    String detectMobileCarrier(String phone);
    LandlineInfo detectLandline(String phone);
    PhoneMeta detectPhoneMeta(String phone, PhoneType type);

}
