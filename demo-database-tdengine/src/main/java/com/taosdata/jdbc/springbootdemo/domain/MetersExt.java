package com.taosdata.jdbc.springbootdemo.domain;

import lombok.Data;

@Data
public class MetersExt extends Meters {
    private String tableName;
}
