package com.taosdata.jdbc.springbootdemo.controller;

import com.taosdata.jdbc.springbootdemo.domain.PointValue;
import com.taosdata.jdbc.springbootdemo.domain.PointValueReq;
import com.taosdata.jdbc.springbootdemo.domain.QueryVariableReq;
import com.taosdata.jdbc.springbootdemo.service.PointVariableService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequestMapping("pointVariable")
@RestController
public class PointVariableController {

    @Autowired
    private PointVariableService pointVariableService;

    @PostMapping("insert")
    public int insert(PointValueReq pointValueReq){
        return pointVariableService.insert(pointValueReq);
    }

    @PostMapping("queryFromSonTable")
    public List<PointValue> queryFromSonTable(QueryVariableReq req){
        return pointVariableService.queryFromSonTable(req);
    }

}
