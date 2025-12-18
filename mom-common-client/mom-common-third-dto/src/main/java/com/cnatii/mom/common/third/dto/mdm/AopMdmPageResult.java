package com.cnatii.mom.common.third.dto.mdm;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

@Data
public class AopMdmPageResult<T>  {

    /**
     *
     */
    @JSONField(name = "MDM_CODE")
    private String mdmCode;

    /**
     *
     */
    @JSONField(name = "RESULT")
    private String result;

    /**
     * 唯一ID
     */
    @JSONField(name = "UUID")
    private String uuid;

    /**
     * 消息
     */
    @JSONField(name = "MESSAGE")
    private String message;

    /**
     * 错误编码
     */
    @JSONField(name = "ERROR_CODE")
    private String errorCode;

    /**
     * 最后一页
     */
    @JSONField(name = "LAST_PAGE")
    private Boolean lastPage;

    /**
     * 数据
     */
    @JSONField(name = "DATA")
    private T data;


    /**
     * 自身应用编码
     */
    @JSONField(name = "APPCODE")
    private String appcode;

}
