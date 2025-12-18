package com.cnatii.mom.third.thirdparty.sap.model;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

/**
 * @className: SapResponseMessageItem
 * @description: Sap 响应数据
 * @author: sun_ys
 * @date: 2022/02/25
 **/
@Data
public class SapResponseMessageItem<T> {
    @JSONField(name = "RSP_ITEM")
    private SapResponseMessageItemDetail<T> rspItem ;
}
