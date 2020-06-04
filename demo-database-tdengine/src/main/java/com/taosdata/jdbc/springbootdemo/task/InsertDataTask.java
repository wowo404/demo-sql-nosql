package com.taosdata.jdbc.springbootdemo.task;

import com.taosdata.jdbc.springbootdemo.domain.VibrationExt;
import com.taosdata.jdbc.springbootdemo.service.VibrationService;
import org.apache.commons.lang3.RandomUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;

//@Component
public class InsertDataTask {

    @Autowired
    private VibrationService vibrationService;

    @Scheduled(fixedDelay = 5000)
    public void insert(){
        int minute = LocalDateTime.now().getMinute();
        VibrationExt vibrationExt = new VibrationExt();
        vibrationExt.setTableName("vibration_" + minute);
        vibrationExt.setValue(BigDecimal.valueOf(RandomUtils.nextDouble(0.1, 100.0)));
        vibrationExt.setMonitorId((long) minute);
        if (minute < 10) {
            vibrationExt.setDirection("东");
        } else if (minute < 20) {
            vibrationExt.setDirection("南");
        } else if (minute < 30){
            vibrationExt.setDirection("西");
        } else if (minute < 40){
            vibrationExt.setDirection("北");
        } else if (minute < 50){
            vibrationExt.setDirection("东南");
        } else{
            vibrationExt.setDirection("东北");
        }
        vibrationService.insert(vibrationExt);
    }

}
