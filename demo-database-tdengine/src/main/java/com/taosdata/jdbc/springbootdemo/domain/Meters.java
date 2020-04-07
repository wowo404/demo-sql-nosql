package com.taosdata.jdbc.springbootdemo.domain;

import lombok.Data;

import java.sql.Timestamp;

@Data
public class Meters {

    private Timestamp ts;
    private Integer f1;
    private Integer f2;
    private Integer f3;
    private Integer areaid;
    private String loc;
}
