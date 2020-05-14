package com.taosdata.jdbc.springbootdemo.domain;

import lombok.Data;

import java.math.BigDecimal;
import java.sql.Timestamp;

@Data
public class Vibration {
    private Timestamp ts;
    private BigDecimal value;
    private Long monitorId;
    private String direction;
}
