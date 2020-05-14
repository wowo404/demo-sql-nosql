package com.taosdata.jdbc.springbootdemo.service;

import com.taosdata.jdbc.springbootdemo.dao.MetersMapper;
import com.taosdata.jdbc.springbootdemo.domain.Meters;
import com.taosdata.jdbc.springbootdemo.domain.MetersExt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class MetersService {

    @Autowired
    private MetersMapper metersMapper;

    public boolean createSuperTable() {
        metersMapper.createSuperTable();
        return true;
    }

    public boolean createTable(Integer tableSuffix, Integer areaid, String loc) {
        metersMapper.createTable(tableSuffix, areaid, loc);
        return true;
    }

    public int countFromSuperTable(Date ts, Integer areaid, String loc) {
        return metersMapper.countFromSuperTable(ts, areaid, loc);
    }

    public List<Double> avgFromSuperTable(Date ts, Integer areaid, String loc) {
        return metersMapper.avgFromSuperTable(ts, areaid, loc);
    }

    public List<Meters> selectFromSuperTable(Date ts, Integer areaid, String loc, Long limit, Long offset) {
        return metersMapper.selectFromSuperTable(ts, areaid, loc, limit, offset);
    }

    public List<Meters> select(String tableName, Long limit, Long offset) {
        return metersMapper.select(tableName, limit, offset);
    }

    public int insert(MetersExt meters) {
        return metersMapper.insert(meters);
    }

    public int batchInsert(List<MetersExt> metersList) {
        return metersMapper.batchInsert(metersList);
    }

    public int createStream(Date startTime, Integer interval) {
        return metersMapper.createStream(startTime, interval);
    }
}
