package com.cnatii.mom.third.thirdparty.sap.model;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

/**
 * @className: SapResponseItemArrResult
 * @description: Sap 响应数据：其余参数与SapResponseMessageDetail相同,ITEM为数组结构体
 *
 * @author: sun_ys
 * @date: 2022/02/25
 **/
@Data
public class SapResponseItemArrResult<T> {
    @JSONField(name = "RSP_BASEINFO")
    private SapResponseBase rspBaseInfo ;
    @JSONField(name = "MESSAGE")
    private SapResponseMessageItem<T> message ;
}
