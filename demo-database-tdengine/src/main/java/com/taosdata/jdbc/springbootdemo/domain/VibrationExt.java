package com.taosdata.jdbc.springbootdemo.domain;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VibrationExt extends Vibration {
    private String tableName;
}
