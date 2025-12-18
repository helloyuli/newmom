package com.cnatii.mom.third.thirdparty.sap.model;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;


/**
 * @className: SapResponseData
 * @description: SapResponseData
 * @author: zhuangwj
 * @date: 2021/7/14
 **/
@Data
public class SAPResponseData<T>{
    @JSONField(name = "NEXT_PAGE")
    private String nextPage;
    @JSONField(name = "ITEM")
    private T item;

}
