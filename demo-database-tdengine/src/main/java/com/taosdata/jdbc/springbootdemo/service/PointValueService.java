package com.taosdata.jdbc.springbootdemo.service;

import com.taosdata.jdbc.springbootdemo.dao.PointValueMapper;
import com.taosdata.jdbc.springbootdemo.domain.PointValue;
import com.taosdata.jdbc.springbootdemo.domain.PointValueListReq;
import com.taosdata.jdbc.springbootdemo.domain.PointValueReq;
import com.taosdata.jdbc.springbootdemo.domain.VariableSuperTable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.Instant;
import java.util.List;

@Service
public class PointValueService {

    @Autowired
    private PointValueMapper pointValueMapper;

    public List<PointValue> queryFromSuperTable(PointValueListReq req) {
        return pointValueMapper.queryFromSuperTable(req);
    }

    public List<PointValue> queryFromSonTable(PointValueListReq req) {
        return pointValueMapper.queryFromSonTable(req);
    }

    public Integer countFromSonTable(PointValueListReq req){
        return pointValueMapper.countFromSonTable(req);
    }

    public Double sumFromSonTable(PointValueListReq req){
        return pointValueMapper.sumFromSonTable(req);
    }

    public PointValue queryLastNumberRecordFromSonTable(PointValueListReq req){
        return pointValueMapper.queryLastNumberRecordFromSonTable(req);
    }

    public Integer countSonTable(PointValueListReq req) {
        return pointValueMapper.countSonTable(req);
    }

    public int insert(PointValueReq pointValueReq) {
        pointValueReq.setTime(Timestamp.from(Instant.now()));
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
