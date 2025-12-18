package com.cnatii.mom.third.thirdparty.sap.model;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

/**
 * @className: SapResponseArrMessage
 * @description: Sap 响应数据：RSP_ITEM为数组结构体
 * @author: zhuangwj
 * @date: 2021/7/13
 **/
@Data
public class SapResponseArrMessage<T> {
    @JSONField(name = "RSP_ITEM")
    private T rspItem ;
}
