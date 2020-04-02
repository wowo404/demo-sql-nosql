package org.liu.tdengine;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@SpringBootApplication
public class TDengineApplication {

    @GetMapping("demo")
    @ResponseBody
    public String demo(){
        return "success";
    }

    public static void main(String[] args) {
        SpringApplication.run(TDengineApplication.class, args);
    }

}
