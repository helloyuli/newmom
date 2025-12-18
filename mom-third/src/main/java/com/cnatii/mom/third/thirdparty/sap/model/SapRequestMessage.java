package com.cnatii.mom.third.thirdparty.sap.model;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Getter;

/**
 * @className: SapRequestMessage
 * @description: Sap 请求参数
 * @author: zhuangwj
 * @date: 2021/7/13
 **/
@Getter
public class SapRequestMessage<T> {
    @JSONField(name = "REQ_ITEM")
    public T reqItem;

    public SapRequestMessage(T reqItem) {
        this.reqItem = reqItem;
    }
}
