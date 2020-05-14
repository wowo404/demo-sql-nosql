package com.taosdata.jdbc.springbootdemo.service;

import com.taosdata.jdbc.springbootdemo.dao.PointValueMapper;
import com.taosdata.jdbc.springbootdemo.domain.PointValue;
import com.taosdata.jdbc.springbootdemo.domain.PointValueReq;
import com.taosdata.jdbc.springbootdemo.domain.QueryVariableReq;
import com.taosdata.jdbc.springbootdemo.domain.VariableSuperTable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.List;

@Service
public class PointVariableService {

    @Autowired
    private PointValueMapper pointValueMapper;

    public List<PointValue> queryFromSonTable(QueryVariableReq req) {
        return pointValueMapper.queryFromSonTable(req);
    }

    public int insert(PointValueReq pointValueReq) {
        pointValueReq.setTime(Timestamp.from(Instant.now()));
        pointValueReq.setTableName("point_value_" + pointValueReq.getMonitorId() + "_" + pointValueReq.getPointVariableId());
        VariableSuperTable superTable = VariableSuperTable.getById(pointValueReq.getPointVariableId());
        pointValueReq.setSuperTableName(superTable.name());
        pointValueReq.setPointVariableUnit(superTable.unit);
        pointValueReq.setDataType(superTable.dataType);
        if (superTable.dataType == 1 || superTable.dataType == 2) {
            return pointValueMapper.insertNumberTable(pointValueReq);
        } else if (superTable.dataType == 3){
            return pointValueMapper.insertStringTable(pointValueReq);
        } else if(superTable.dataType == 4){
            return pointValueMapper.insertBooleanTable(pointValueReq);
        }
        throw new UnsupportedOperationException();
    }
}
