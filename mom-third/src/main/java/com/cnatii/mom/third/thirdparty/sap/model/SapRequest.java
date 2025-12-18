package com.cnatii.mom.third.thirdparty.sap.model;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

/**
 * @className: SapRequest
 * @description: Sap 请求参数
 * @author: zhuangwj
 * @date: 2021/7/13
 **/
@Data
public class SapRequest <T>{

    /**
     * *特征
     */
    @JSONField(name = "REQ_BASEINFO")
    public SapRequestBase reqBaseInfo ;
    /**
     * *特征
     */
    @JSONField(name = "MESSAGE")
    public SapRequestMessage<T> message;

    public SapRequest(SapRequestBase base, SapRequestMessage<T> message) {
        this.reqBaseInfo = base;
        this.message = message;
    }
}
