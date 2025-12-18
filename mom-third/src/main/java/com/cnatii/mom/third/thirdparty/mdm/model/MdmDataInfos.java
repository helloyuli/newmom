package com.cnatii.mom.third.thirdparty.mdm.model;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * @className: MdmDataInfos
 * @description:
 * @author: qiuguochao
 * @date: 2023/3/2
 **/
@Data
public class MdmDataInfos<T> {

    /**
     * 当前批数据UUID
     */
    @JsonProperty("PUUID")
    @JSONField(name = "PUUID")
    private String PUuid;

    /**
     * 数据对象
     */
    @JsonProperty("DATAINFO")
    @JSONField(name = "DATAINFO")
    private T dataInfo;

}
