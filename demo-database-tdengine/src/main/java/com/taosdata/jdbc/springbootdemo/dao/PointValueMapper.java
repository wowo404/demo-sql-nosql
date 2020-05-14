package com.taosdata.jdbc.springbootdemo.dao;

import com.taosdata.jdbc.springbootdemo.domain.PointValue;
import com.taosdata.jdbc.springbootdemo.domain.PointValueReq;
import com.taosdata.jdbc.springbootdemo.domain.QueryVariableReq;

import java.util.List;

public interface PointValueMapper {

    List<PointValue> queryFromSonTable(QueryVariableReq req);

    int insertNumberTable(PointValueReq pointValueReq);

    int insertBooleanTable(PointValueReq pointValueReq);

    int insertStringTable(PointValueReq pointValueReq);
}
