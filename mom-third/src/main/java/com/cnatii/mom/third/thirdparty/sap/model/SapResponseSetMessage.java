package com.cnatii.mom.third.thirdparty.sap.model;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

import java.util.List;

/**
 * @className: SapResponseMessageSet
 * @description: Sap 响应数据
 * @author: zhuangwj
 * @date: 2021/7/13
 **/
@Data
public class SapResponseSetMessage<T> {
    @JSONField(name = "RSP_ITEM")
    private List<SapResponseMessageDetail<T>> rspItem ;
}
