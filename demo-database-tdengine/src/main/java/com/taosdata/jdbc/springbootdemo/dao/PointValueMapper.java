package com.taosdata.jdbc.springbootdemo.dao;

import com.taosdata.jdbc.springbootdemo.domain.PointValue;
import com.taosdata.jdbc.springbootdemo.domain.PointValueReq;
import com.taosdata.jdbc.springbootdemo.domain.PointValueListReq;

import java.math.BigDecimal;
import java.util.List;

public interface PointValueMapper {

    List<PointValue> queryFromSuperTable(PointValueListReq req);

    List<PointValue> queryFromSonTable(PointValueListReq req);

    Integer countFromSonTable(PointValueListReq req);

    Double sumFromSonTable(PointValueListReq req);

    PointValue queryLastNumberRecordFromSonTable(PointValueListReq req);

    Integer countSonTable(PointValueListReq req);

    int insertNumberTable(PointValueReq pointValueReq);

    int insertBooleanTable(PointValueReq pointValueReq);

    int insertStringTable(PointValueReq pointValueReq);
}
