package com.cnatii.mom.third.thirdparty.sap.model;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

/**
 * @className: SapResponseSetResult
 * @description: Sap 响应数据
 * @author: zhuangwj
 * @date: 2021/7/13
 **/
@Data
public class SapResponseSetResult<T> {

    @JSONField(name = "RSP_BASEINFO")
    private SapResponseBase rspBaseInfo ;
    @JSONField(name = "MESSAGE")
    private SapResponseSetMessage<T> message ;
}
