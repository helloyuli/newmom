package com.cnatii.mom.third.thirdparty.mdm.model;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * @className: MdmEsb
 * @description:
 * @author: qiuguochao
 * @date: 2023/3/2
 **/
@Data
public class MdmEsb<T> {

    /**
     * 请求或返回的数据
     */
    @JsonProperty("DATA")
    @JSONField(name = "DATA")
    private MdmData<T> data;

}
