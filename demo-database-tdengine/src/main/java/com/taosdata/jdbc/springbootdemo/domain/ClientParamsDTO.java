package com.taosdata.jdbc.springbootdemo.domain;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class ClientParamsDTO implements Serializable{
    private Integer status;//状态：1-在线，2-离线
    private Integer lastMsgType;//最后一条数据的类型
    private String lastMsg;//最后一条数据的内容
    private String lastHeartBeat;//最后一次心跳时间
    private String lastLoginTime;//最后登录时间 yyyy-MM-dd HH:mm:ss
    private String lastDataTime;//最后数据时间
    private List<ClientMessageDTO> dataList;//最近六百条数据

}
