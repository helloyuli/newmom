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
public class SapRequestSimple{

    /**
     * *特征
     */
    @JSONField(name = "REQ_BASEINFO")
    public SapRequestBase reqBaseInfo ;
    /**
     * *特征
     */
    @JSONField(name = "MESSAGE")
    public Object message;

    public SapRequestSimple(SapRequestBase base, Object message) {
        this.reqBaseInfo = base;
        this.message = message;
    }
}
