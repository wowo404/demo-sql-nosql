package com.taosdata.jdbc.springbootdemo.controller;

import com.taosdata.jdbc.springbootdemo.domain.Meters;
import com.taosdata.jdbc.springbootdemo.domain.MetersExt;
import com.taosdata.jdbc.springbootdemo.service.MetersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RequestMapping("meters")
@RestController
public class MetersController {

    @Autowired
    private MetersService metersService;

    @GetMapping("createSuperTable")
    public boolean createSuperTable() {
        return metersService.createSuperTable();
    }

    @GetMapping("createTable")
    public boolean createTable(Integer tableSuffix, Integer areaid, String loc) {
        return metersService.createTable(tableSuffix, areaid, loc);
    }

    @GetMapping("countFromSuperTable")
    public int countFromSuperTable(Integer areaid, String loc, @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") Date ts) {
        return metersService.countFromSuperTable(ts, areaid, loc);
    }

    @GetMapping("avgFromSuperTable")
    public List<Double> avgFromSuperTable(@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") Date ts, Integer areaid, String loc) {
        return metersService.avgFromSuperTable(ts, areaid, loc);
    }

    @GetMapping("selectFromSuperTable/{limit}/{offset}")
    public List<Meters> selectFromSuperTable(@PathVariable("limit") Long limit,
                               @PathVariable("offset") Long offset,
                                             Integer areaid, String loc, @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") Date ts) {
        return metersService.selectFromSuperTable(ts, areaid, loc, limit, offset);
    }

    @GetMapping("select/{tableName}/{limit}/{offset}")
    public List<Meters> select(@PathVariable("tableName") String tableName,
                               @PathVariable("limit") Long limit,
                               @PathVariable("offset") Long offset) {
        return metersService.select(tableName, limit, offset);
    }

    @PostMapping("insert")
    public int insert(@RequestBody MetersExt meters) {
        return metersService.insert(meters);
    }

    @PostMapping("batchInsert")
    public int batchInsert(@RequestBody List<MetersExt> meters) {
        return metersService.batchInsert(meters);
    }

    @GetMapping("createStream")
    public int createStream(@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") Date startTime, Integer interval){
        return metersService.createStream(startTime, interval);
    }

}
