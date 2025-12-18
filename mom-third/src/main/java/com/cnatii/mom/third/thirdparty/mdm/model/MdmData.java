package com.cnatii.mom.third.thirdparty.mdm.model;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * @className: MdmData
 * @description:
 * @author: qiuguochao
 * @date: 2023/3/2
 **/
@Data
public class MdmData<T> {

    public static final String SUCCESS_CODE = "S";

    public static final String FAIL_SUCCESS_CODE = "E";

    public static final String RESULT_MSG = "成功";

    public MdmData() {
        this.setResult(SUCCESS_CODE);
        this.setDesc(RESULT_MSG);
    }

    @JsonProperty("DATAINFOS")
    @JSONField(name = "DATAINFOS")
    private MdmDataInfos<T> dataInfos;

    /**
     * S（成功）或者E（失败）
     */
    @JsonProperty("RESULT")
    @JSONField(name = "RESULT")
    private String result;

    /**
     * 数据处理情况的描述
     */
    @JsonProperty("DESC")
    @JSONField(name = "DESC")
    private String desc;

}
