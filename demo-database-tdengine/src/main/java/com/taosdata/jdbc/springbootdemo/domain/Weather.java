package com.taosdata.jdbc.springbootdemo.domain;

import lombok.Data;

import java.sql.Timestamp;

@Data
public class Weather {

    private Timestamp ts;

    private int temperature;

    private float humidity;
}
