package com.cnatii.mom.common.third.dto.mdm;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

import java.util.List;

/**
 * 组织查询返回
 */
@Data
public class GetOrgResult {
    /**
     * 组织编码
     */
    @JSONField(name = "MDM_CODE")
    private String MDM_CODE;

    /**
     * 上级组织单位
     */
    @JSONField(name = "PARENT")
    private String PARENT;

    /**
     * 名称多语言
     */
    @JSONField(name = "MULTI_LANG")
    private List<MdmMultiLang> MULTI_LANG;
}
