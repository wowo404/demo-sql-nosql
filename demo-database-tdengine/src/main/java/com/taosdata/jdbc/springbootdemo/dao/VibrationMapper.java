package com.taosdata.jdbc.springbootdemo.dao;

import com.taosdata.jdbc.springbootdemo.domain.Vibration;
import com.taosdata.jdbc.springbootdemo.domain.VibrationExt;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

public interface VibrationMapper {

    void createSuperTable();

    void createTable(@Param("tableName") String tableName, @Param("monitorId") Long monitorId, @Param("direction") String direction);

    int countFromSuperTable(@Param("ts") Date ts, @Param("monitorId") Long monitorId, @Param("direction") String direction);

    List<Double> avgFromSuperTable(@Param("ts") Date ts, @Param("monitorId") Long monitorId, @Param("direction") String direction);

    List<Vibration> selectFromSuperTable(@Param("ts") Date ts, @Param("monitorId") Long monitorId, @Param("direction") String direction, @Param("limit") Long limit, @Param("offset") Long offset);

    List<Vibration> select(@Param("tableName") String tableName, @Param("limit") Long limit, @Param("offset") Long offset);

    int insert(VibrationExt vibrationExt);

    int batchInsert(List<VibrationExt> metersList);
}
