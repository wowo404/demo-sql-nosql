package com.taosdata.jdbc.springbootdemo.controller;

import com.taosdata.jdbc.springbootdemo.domain.TableStructure;
import com.taosdata.jdbc.springbootdemo.service.TableStructureService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequestMapping("tableStructure")
@RestController
public class TableStructureController {

    @Autowired
    private TableStructureService tableStructureService;

    @GetMapping("describeTable/{tableName}")
    public List<TableStructure> describeTable(@PathVariable("tableName") String tableName) {
        return tableStructureService.describeTable(tableName);
    }

}
