package com.taosdata.jdbc.springbootdemo.domain;

import lombok.Data;

@Data
public class TableStructure {
    private String field;
    private String type;
    private Double length;
    private String note;
}
