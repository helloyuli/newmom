package com.cnatii.mom.third.thirdparty.sap.model;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

/**
 * @className: SapResponseMessageDetail
 * @description: Sap 响应数据
 * @author: zhuangwj
 * @date: 2021/7/13
 **/
@Data
public class SapResponseMessageDetail<T> {
    @JSONField(name = "MSG_TYPE")
    private String msgType;
    @JSONField(name = "MSG_TEXT")
    private String msgText;
    @JSONField(name = "DATA")
    private T data;
    @JSONField(name = "TYPE")
    private T type;
    @JSONField(name = "MESSAGE")
    private T message;
    @JSONField(name = "MATNR")
    private T matnr;

}
