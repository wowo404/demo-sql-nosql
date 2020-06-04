package com.taosdata.jdbc.springbootdemo.controller;

import com.alibaba.fastjson.JSONObject;
import com.opengroup.manufacture.common.facade.dto.ForecastValueDTO;
import com.opengroup.manufacture.common.facade.model.CheckAllElementsIsSameMap;
import com.taosdata.jdbc.springbootdemo.domain.ClientMessageDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;
import java.util.concurrent.TimeUnit;

@RequestMapping("cache")
@RestController
public class CacheController {

    @Autowired
    private RedisTemplate<Object, Object> redisTemplate;
    @Autowired
    private StringRedisTemplate stringRedisTemplate;
    @Autowired
    private RedisTemplate<String, Object> stringKeyRedisTemplate;
    @Autowired
    private RedisTemplate<String, Object> jacksonRedisTemplate;
    @Autowired
    private RedisTemplate<String, Object> fastJsonRedisTemplate;

    @GetMapping("testRedisTemplate")
    public void testRedisTemplate(){
        ClientMessageDTO dto = new ClientMessageDTO();
        dto.setMsg("a");
        dto.setMsgType(1);
        dto.setTime("20200408101010");

        redisTemplate.opsForValue().set("obj-1", dto);

        Object o = redisTemplate.opsForValue().get("obj-1");
        System.out.println(o);
    }

    @GetMapping("testStringRedisTemplate")
    public void testStringRedisTemplate(){
        String s = stringRedisTemplate.opsForValue().get("string-key-value-");
        System.out.println(s);
    }

    @GetMapping("testStringKeyRedisTemplate")
    public void testStringKeyRedisTemplate(){
        ClientMessageDTO dto = new ClientMessageDTO();
        dto.setMsg("a");
        dto.setMsgType(1);
        dto.setTime("20200408101010");
        stringKeyRedisTemplate.boundValueOps("string-1").set(dto);

        Object o = stringKeyRedisTemplate.boundValueOps("string-1").get();
        System.out.println(o);
    }

    @GetMapping("testJacksonRedisTemplate")
    public void testJacksonRedisTemplate(){
        Date now = new Date();
        jacksonRedisTemplate.boundValueOps("jackson-single-value-1").set(now);
        Date o = (Date) jacksonRedisTemplate.boundValueOps("jackson-single-value-1").get();
        System.out.println(o);

        jacksonRedisTemplate.delete("jackson-single-value-1");

        jacksonRedisTemplate.boundValueOps("jackson-single-value-int").set(100);
        Object intObj = jacksonRedisTemplate.boundValueOps("jackson-single-value-int").get();
        int intValue = (int) intObj;
        System.out.println(intValue);

        jacksonRedisTemplate.boundValueOps("jackson-single-value-string").set("ok it's me!");
        Object stringObj = jacksonRedisTemplate.boundValueOps("jackson-single-value-string").get();
        String stringValue = (String) stringObj;
        System.out.println(stringValue);

        jacksonRedisTemplate.boundValueOps("jackson-single-value-boolean").set(true);
        Object booleanObj = jacksonRedisTemplate.boundValueOps("jackson-single-value-boolean").get();
        Boolean booleanValue = (Boolean) booleanObj;
        System.out.println(booleanValue);

        ClientMessageDTO dto = new ClientMessageDTO();
        dto.setMsg("a");
        dto.setMsgType(1);
        dto.setTime("20200408101010");
        jacksonRedisTemplate.boundValueOps("jackson-1").set(dto);

        ClientMessageDTO o2 = (ClientMessageDTO) jacksonRedisTemplate.boundValueOps("jackson-1").get();
        System.out.println(o2);

        ClientMessageDTO dto1 = new ClientMessageDTO();
        dto1.setMsg("b");
        dto1.setMsgType(2);
        dto1.setTime("20200408101011");
        jacksonRedisTemplate.boundListOps("jackson-list-1").leftPushAll(dto, dto1);

        List<ClientMessageDTO> list = (List)jacksonRedisTemplate.boundListOps("jackson-list-1").range(0, Integer.MAX_VALUE);
        System.out.println(list);
    }

    @GetMapping("testFastJsonRedisTemplate")
    public void testFastJsonRedisTemplate(){
        ClientMessageDTO dto = new ClientMessageDTO();
        dto.setMsg("a");
        dto.setMsgType(1);
        dto.setTime("20200408101010");
        fastJsonRedisTemplate.boundValueOps("fastjson-1").set(dto);

        JSONObject o2 = (JSONObject) fastJsonRedisTemplate.boundValueOps("fastjson-1").get();
        ClientMessageDTO clientMessageDTO = o2.toJavaObject(ClientMessageDTO.class);
        System.out.println(clientMessageDTO);
    }

    @GetMapping("saveToHash")
    public String saveToHash(String key, String message){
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

        redisTemplate.opsForHash().putAll("client_message_" + key, map);
        //key和value必须是string，不然会报ClassCastException
//        stringRedisTemplate.opsForHash().putAll("hash_string_key_" + key, map);
        stringKeyRedisTemplate.boundHashOps("string_key_hash_" + key).putAll(map);
        jacksonRedisTemplate.boundHashOps("json_value_hash_" + key).putAll(map);
        return "success";
    }

    @GetMapping("queryHash")
    public String queryHash(String key){
        Map<Object, Object> entries = redisTemplate.opsForHash().entries(key);
        for (Map.Entry<Object, Object> entry : entries.entrySet()) {
            System.out.println(entry.getKey() + " --- " + entry.getValue());
        }
        Map<Object, Object> entries1 = jacksonRedisTemplate.opsForHash().entries(key);
        for (Map.Entry<Object, Object> entry : entries1.entrySet()) {
            System.out.println(entry.getKey() + " --- " + entry.getValue());
        }
        Map<Object, Object> entries2 = stringKeyRedisTemplate.opsForHash().entries(key);
        for (Map.Entry<Object, Object> entry : entries2.entrySet()) {
            System.out.println(entry.getKey() + " --- " + entry.getValue());
        }
        return "success";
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

    @GetMapping("operateJacksonList")
    public void operateJacksonList(String message){
        ClientMessageDTO dto = new ClientMessageDTO();
        dto.setMsg("a" + message);
        dto.setMsgType(1);
        dto.setTime("20200408101010");

        BoundListOperations<String, Object> operations = jacksonRedisTemplate.boundListOps("jackson-list-pop-push-2");
        //如果返回值是个Collection，并且无数据的话，不会返回null，会返回一个空集合
        List<ClientMessageDTO> list1 = (List)operations.range(0, Integer.MAX_VALUE);
        System.out.println(list1);
        Long size = operations.size();
        if (null != size && size >= 10) {
            operations.leftPop();
        }
        operations.rightPush(dto);
        List<ClientMessageDTO> list = (List)operations.range(0, Integer.MAX_VALUE);
        System.out.println(list);
    }

    @GetMapping("operateJacksonHash")
    public void operateJacksonHash(){
        ClientMessageDTO dto = new ClientMessageDTO();
        dto.setMsg("a");
        dto.setMsgType(1);
        dto.setTime("20200408101010");
        //查询一个不存在的key，获取size，size不会为null，为0
        BoundHashOperations<String, Object, Object> operations = jacksonRedisTemplate.boundHashOps("jackson-hash-4");
        Long size = operations.size();
        if (size == 0) {
            operations.put(1, "a");
            operations.put(2, 1);
            operations.put(3, new Date());
            operations.put(4, dto);
            operations.put(1, 100);//这里会将key=1的值替换掉
            operations.put("1", "abc");//这里是插入了一个新的key和value
        }

        Map<Object, Object> entries = operations.entries();
        for (Map.Entry<Object, Object> entry : entries.entrySet()) {
            System.out.print(entry.getKey());
            System.out.print(" -- ");
            System.out.println(entry.getValue());
        }

        BoundHashOperations<String, Object, Object> ops = jacksonRedisTemplate.boundHashOps("jackson-hash-5");
        List<ClientMessageDTO> values = (List)ops.values();
        System.out.println(values);
    }

    @GetMapping("testExpire")
    public void testExpire(){
        BoundValueOperations<String, Object> operations = jacksonRedisTemplate.boundValueOps("jackson-expire-1");
        Boolean flag = operations.setIfAbsent(System.currentTimeMillis());

        operations.expire(20, TimeUnit.SECONDS);
        System.out.println(flag);
    }

    @GetMapping("testJacksonHasUnknownProperties")
    public void testJacksonHasUnknownProperties(){
        BoundValueOperations<String, Object> operations = jacksonRedisTemplate.boundValueOps("forecast_value_7022_1");
        ForecastValueDTO dto = (ForecastValueDTO) operations.get();

        System.out.println(dto);
    }

    @GetMapping("testSaveMapAsValue")
    public void testSaveMapAsValue(){
        BoundValueOperations<String, Object> operations = jacksonRedisTemplate.boundValueOps("jackson-map-as-value-1");

        //这个数据结构转json放入redis再取出来后有问题
        CheckAllElementsIsSameMap<Long, Boolean> first = (CheckAllElementsIsSameMap<Long, Boolean>) operations.get();
        System.out.println(first);

        CheckAllElementsIsSameMap<Long, Boolean> map = new CheckAllElementsIsSameMap<>(false);
        map.put(1L, true);
        map.put(2L, false);
        operations.set(map);

        CheckAllElementsIsSameMap<Long, Boolean> map1 = (CheckAllElementsIsSameMap<Long, Boolean>) operations.get();
        map1.put(1L, false);
        map1.put(2L, true);

        operations.set(map1);
    }

    @GetMapping("testSet")
    public void testSet(){
        BoundSetOperations<String, Object> ops = jacksonRedisTemplate.boundSetOps("my-set-1");
        ops.add(14565476587686L);
        ops.add(2L);
        ops.add(3L);

        Set<Object> members = ops.members();
        System.out.println(members);
    }

}
