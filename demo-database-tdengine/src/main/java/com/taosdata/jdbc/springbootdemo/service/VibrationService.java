package com.taosdata.jdbc.springbootdemo.service;

import com.taosdata.jdbc.springbootdemo.dao.VibrationMapper;
import com.taosdata.jdbc.springbootdemo.domain.Vibration;
import com.taosdata.jdbc.springbootdemo.domain.VibrationExt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class VibrationService {

    @Autowired
    private VibrationMapper vibrationMapper;

    public int insert(VibrationExt vibrationExt) {
        return vibrationMapper.insert(vibrationExt);
    }
}
