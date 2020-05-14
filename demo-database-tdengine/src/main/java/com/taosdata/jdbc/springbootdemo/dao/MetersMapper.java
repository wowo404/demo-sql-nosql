package com.taosdata.jdbc.springbootdemo.dao;

import com.taosdata.jdbc.springbootdemo.domain.Meters;
import com.taosdata.jdbc.springbootdemo.domain.MetersExt;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

public interface MetersMapper {

    void createSuperTable();

    void createTable(@Param("tableSuffix") Integer tableSuffix, @Param("areaid") Integer areaid, @Param("loc") String loc);

    int countFromSuperTable(@Param("ts") Date ts, @Param("areaid") Integer areaid, @Param("loc") String loc);

    List<Double> avgFromSuperTable(@Param("ts") Date ts, @Param("areaid") Integer areaid, @Param("loc") String loc);

    List<Meters> selectFromSuperTable(@Param("ts") Date ts, @Param("areaid") Integer areaid, @Param("loc") String loc, @Param("limit") Long limit, @Param("offset") Long offset);

    List<Meters> select(@Param("tableName") String tableName, @Param("limit") Long limit, @Param("offset") Long offset);

    int insert(MetersExt meters);

    int batchInsert(List<MetersExt> metersList);

    int createStream(@Param("startTime")Date startTime, @Param("interval") Integer interval);
}
