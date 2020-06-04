package com.taosdata.jdbc.springbootdemo.domain;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Data
public class PointValueListReq {
    private Long monitorId;
    private Long pointVariableId;
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date startTime;
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date endTime;
    private String ascDesc;

    private String superTableName;
}
