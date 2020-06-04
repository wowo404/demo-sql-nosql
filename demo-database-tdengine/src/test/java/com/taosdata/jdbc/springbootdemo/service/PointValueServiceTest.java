package com.taosdata.jdbc.springbootdemo.service;

import com.taosdata.jdbc.springbootdemo.domain.PointValue;
import com.taosdata.jdbc.springbootdemo.domain.PointValueListReq;
import com.taosdata.jdbc.springbootdemo.domain.PointValueReq;
import com.taosdata.jdbc.springbootdemo.domain.VariableSuperTable;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@RunWith(SpringRunner.class)
@SpringBootTest
public class PointValueServiceTest {

    @Autowired
    private PointValueService pointValueService;

    @Test
    public void queryFromSuperTable() {
        Date date = new Date();
        long time = date.getTime();

        PointValueListReq req = new PointValueListReq();
        req.setMonitorId(29L);
        req.setPointVariableId(29L);
        req.setStartTime(new Date(time - 1000 * 60 * 60 * 24 * 5));
        req.setEndTime(date);
        VariableSuperTable superTable = VariableSuperTable.getById(29L);
        req.setSuperTableName(superTable.name());
        List<PointValue> pointValues = pointValueService.queryFromSuperTable(req);
        for (PointValue pointValue : pointValues) {
            System.out.println(pointValue.getTime() + " -- " + pointValue.getNumberValue());
        }
    }

    @Test
    public void queryFromSonTable() {
    }

    @Test
    public void countFromSonTable() {
        Date date = new Date();
        long time = date.getTime();

        PointValueListReq req = new PointValueListReq();
        req.setMonitorId(29L);
        req.setPointVariableId(29L);
        req.setStartTime(new Date(time - 1000 * 60 * 60 * 24 * 5));
        req.setEndTime(date);
        Integer integer = pointValueService.countFromSonTable(req);
        System.out.println(integer);
    }

    @Test
    public void sumFromSonTable() {
        Date date = new Date();
        long time = date.getTime();

        PointValueListReq req = new PointValueListReq();
        req.setMonitorId(29L);
        req.setPointVariableId(29L);
        req.setStartTime(new Date(time - 1000 * 60 * 60 * 24));
        req.setEndTime(date);
        Double sum = pointValueService.sumFromSonTable(req);
        System.out.println(sum);
    }

    @Test
    public void queryLastRecordFromSonTable(){
        PointValueListReq req = new PointValueListReq();
        req.setMonitorId(29L);
        req.setPointVariableId(29L);
        PointValue pointValue = pointValueService.queryLastNumberRecordFromSonTable(req);
        System.out.println(pointValue.getTime() + " -- " + pointValue.getNumberValue());
    }

    @Test
    public void countSonTables(){
        PointValueListReq req = new PointValueListReq();
        req.setMonitorId(2999L);
        req.setPointVariableId(29L);
        VariableSuperTable superTable = VariableSuperTable.getById(29L);
        req.setSuperTableName(superTable.name());
        Integer integer = pointValueService.countSonTable(req);
        System.out.println(integer);
    }

    @Test
    public void insert(){
        PointValueReq pointValueReq = new PointValueReq();
        pointValueReq.setMonitorId(29L);
        pointValueReq.setPointVariableId(29L);
        pointValueReq.setOriginalValue(new BigDecimal("0.5654"));
//        pointValueReq.setNumberValue(new BigDecimal("987.548"));
        int insert = pointValueService.insert(pointValueReq);
        System.out.println(insert);
    }

}
