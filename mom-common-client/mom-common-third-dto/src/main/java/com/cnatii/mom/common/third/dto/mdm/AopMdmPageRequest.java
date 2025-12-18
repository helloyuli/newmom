package com.cnatii.mom.common.third.dto.mdm;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

@Data
public class AopMdmPageRequest<T>  {

    /**
     * LAST_ID,首页不用传，从第2页开始，都必须传
     */
    @JSONField(name = "LAST_ID")
    private String lastId;

    /**
     * 默认ALL
     */
    @JSONField(name = "FORM_CODE")
    private String formCode;

    /**
     * 唯一ID
     */
    @JSONField(name = "UUID")
    private String uuid;

    /**
     * 页码
     */
    @JSONField(name = "PAGE")
    private String page;

    /**
     * 页码大小
     */
    @JSONField(name = "PAGE_SIZE")
    private String pageSize;

    /**
     * 数据
     */
    @JSONField(name = "DATA")
    private T data;
}
