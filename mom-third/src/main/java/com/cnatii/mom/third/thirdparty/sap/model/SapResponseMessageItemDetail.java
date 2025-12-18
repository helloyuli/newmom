package com.cnatii.mom.third.thirdparty.sap.model;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

/**
 * @className: SapResponseMessageItemDetail
 * @description: Sap 响应数据
 * @author: sun_ys
 * @date: 2022/02/25
 **/
@Data
public class SapResponseMessageItemDetail<T> {
    @JSONField(name = "MSG_TYPE")
    private String msgType;
    @JSONField(name = "MSG_TEXT")
    private String msgText;
    @JSONField(name = "ITEM")
    private T item;
}
