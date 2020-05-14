package com.taosdata.jdbc.springbootdemo.domain;

import lombok.Data;

import java.math.BigDecimal;
import java.sql.Timestamp;

@Data
public class PointValue {
    //数据字段
    private Timestamp time;
    private BigDecimal originalValue;//原始值
    private BigDecimal numberValue;//目标值：整型值或浮点型值
    private Boolean switcher;//布尔型
    private String stringValue;//字符串值
    //标签字段
    private Long monitorId;//监测点id
    private Long pointVariableId;//监测项ID
    private String pointVariableUnit;//单位
    private Integer dataType;//数据类型 1=整数 2=浮点数 3=字符 4=开关量
    private Integer trendDataType;//趋势数据类型:1-5分钟，2-15分钟，3-30分钟，4-1小时，5-2小时，6-3小时，7-6小时，8-12小时，9-1天，10-3天，11-7天，12-14天，13-1个月
}
