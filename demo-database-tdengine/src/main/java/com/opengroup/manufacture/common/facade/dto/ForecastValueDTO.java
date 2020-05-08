package com.opengroup.manufacture.common.facade.dto;

import lombok.Getter;
import lombok.Setter;
import org.apache.commons.math3.stat.regression.SimpleRegression;

import java.io.Serializable;

@Getter
@Setter
public class ForecastValueDTO implements Serializable {
    private Long eqpId;
    private String eqpName;

    private Long monitorId;
    private String monitorName;

    private Long pointVariableId;
    private Integer pointVariableDataType;
    private String pointVariableName;

    private SimpleRegression simpleRegression;

    private Long lastTime;
}
