package com.taosdata.jdbc.springbootdemo.controller;

import com.taosdata.jdbc.springbootdemo.domain.ClientMessageDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;

@RequestMapping("cache")
@RestController
public class CacheController {

    @Autowired
    private RedisTemplate<Object, Object> redisTemplate;

    @GetMapping("saveToHash")
    public String saveToHash(String message){
        ClientMessageDTO dto = new ClientMessageDTO();
        dto.setMsg("a" + message);
        dto.setMsgType(1);
        dto.setTime("20200408101010");

        List<ClientMessageDTO> dataList = new ArrayList<>();
        dataList.add(dto);

        Map<String, Object> map = new HashMap<>();
        Date now = new Date();
        map.put("status", 1);
        map.put("lastMsgType", 1);
        map.put("lastMsg", "7E300303029887767E");
        map.put("lastHeartBeat", now);
        map.put("lastLoginTime", now);
        map.put("lastDataTime", now);
        map.put("dataList", dataList);

        redisTemplate.opsForHash().putAll("client_message_1987", map);
        return "success";
    }

    @GetMapping("queryHash")
    public List<ClientMessageDTO> queryHash(String message){
        ClientMessageDTO dto = new ClientMessageDTO();
        dto.setMsg("a" + message);
        dto.setMsgType(1);
        dto.setTime("20200408101010");
        List<ClientMessageDTO> dataList = (List<ClientMessageDTO>) redisTemplate.opsForHash().get("client_message_1987", "dataList");
        if (dataList.size() >= 10) {
            dataList.remove(0);
        }
        dataList.add(dto);
        redisTemplate.opsForHash().put("client_message_1987", "dataList", dataList);
        return (List<ClientMessageDTO>) redisTemplate.opsForHash().get("client_message_1987", "dataList");
    }

    @GetMapping("operateList")
    public List<Object> operateList(String message){
        ClientMessageDTO dto = new ClientMessageDTO();
        dto.setMsg("a" + message);
        dto.setMsgType(1);
        dto.setTime("20200408101010");

        Long size = redisTemplate.opsForList().size("data_1987");
        if (size >= 10) {
            redisTemplate.opsForList().leftPop("data_1987");
        }
        redisTemplate.opsForList().rightPush("data_1987", dto);
        return redisTemplate.opsForList().range("data_1987", 0, Integer.MAX_VALUE);
    }

}
