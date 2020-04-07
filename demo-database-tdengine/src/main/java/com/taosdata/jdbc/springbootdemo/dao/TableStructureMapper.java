package com.taosdata.jdbc.springbootdemo.dao;

import com.taosdata.jdbc.springbootdemo.domain.TableStructure;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface TableStructureMapper {
    List<TableStructure> describeTable(@Param("tableName") String tableName);
}
