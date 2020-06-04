package com.taosdata.jdbc.springbootdemo.controller;

import com.taosdata.jdbc.springbootdemo.domain.PointValue;
import com.taosdata.jdbc.springbootdemo.domain.PointValueListReq;
import com.taosdata.jdbc.springbootdemo.domain.PointValueReq;
import com.taosdata.jdbc.springbootdemo.service.PointValueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.util.List;

@RequestMapping("pointValue")
@RestController
public class PointValueController {

    @Autowired
    private PointValueService pointValueService;

    @PostMapping("insert")
    public int insert(@Valid PointValueReq pointValueReq){
        return pointValueService.insert(pointValueReq);
    }

    @PostMapping("queryFromSonTable")
    public List<PointValue> queryFromSonTable(PointValueListReq req){
        return pointValueService.queryFromSonTable(req);
    }

}
