package com.antiscaq.scamdetection.domain;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class MobilePrefix {
    String name;
    List<String> prefixes;

}
