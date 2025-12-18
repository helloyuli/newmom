package com.cnatii.mom.common.third.dto.escm;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

@Data
public class ThirdEScmBomPackDto {
    /**
     * 包装方案
     */
    @JSONField(name = "PackListNo")
    private String packListNo;
    /**
     * 物料分类
     */
    @JSONField(name = "PackageType")
    private String packageType;
    /**
     * 辅料编号
     */
    @JSONField(name = "PackageNo")
    private String packageNo;
    /**
     * 辅料名称
     */
    @JSONField(name = "PackageName")
    private String packageName;
    /**
     * 使用说明
     */
    @JSONField(name = "MemoNumDl")
    private String memoNumDl;
    /**
     * 单耗
     */
    @JSONField(name = "Consumption")
    private String consumption;
    /**
     * 供应商
     */
    @JSONField(name = "Supplier")
    private String supplier;
    /**
     * 初步报价
     */
    @JSONField(name = "Preliminary_quote")
    private String preliminary_quote;
    /**
     * 编辑人
     */
    @JSONField(name = "EUser")
    private String eUser;
    /**
     * 编辑时间
     */
    @JSONField(name = "ETime")
    private String eTime;
    /**
     * id
     */
    @JSONField(name = "Guid")
    private String guid;
}
