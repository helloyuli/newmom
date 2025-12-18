package com.cnatii.mom.common.third.dto.mdm;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

/**
 * 多语言
 */
@Data
public class MdmMultiLang {
    /**
     * 名称
     */
    @JSONField(name = "STEXT")
    private String text;
    /**
     * 多语言标识 "LANG": "en-US" 英文 "LANG": "zh-CN" 中文
     */
    @JSONField(name = "LANG")
    private String lang;
}
