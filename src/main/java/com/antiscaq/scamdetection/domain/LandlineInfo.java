package com.antiscaq.scamdetection.domain;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class LandlineInfo {
    String carrier;
    String city;
}
