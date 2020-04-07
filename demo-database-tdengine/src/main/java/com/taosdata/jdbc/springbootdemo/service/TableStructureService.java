package com.taosdata.jdbc.springbootdemo.service;

import com.taosdata.jdbc.springbootdemo.dao.TableStructureMapper;
import com.taosdata.jdbc.springbootdemo.domain.TableStructure;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TableStructureService {

    @Autowired
    private TableStructureMapper tableStructureMapper;

    public List<TableStructure> describeTable(String tableName) {
        return tableStructureMapper.describeTable(tableName);
    }
}
