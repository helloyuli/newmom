package com.cnatii.mom.third.thirdparty.sap.model;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

/**
 * @className: SapResponseArrResult
 * @description: Sap 响应数据：RSP_ITEM为数组结构体
 *
 * @author: 赵建祥
 * @date: 2021/11/17
 **/
@Data
public class SapResponseArrResult<T> {

    @JSONField(name = "RSP_BASEINFO")
    private SapResponseBase rspBaseInfo ;
    @JSONField(name = "MESSAGE")
    private SapResponseArrMessage<T> message ;
}
