package com.taosdata.jdbc.springbootdemo.domain;

import lombok.Data;

import java.io.Serializable;

@Data
public class ClientMessageDTO implements Serializable{
    private String msg;//信息
    private String time;//时间
    private int msgType;
}
