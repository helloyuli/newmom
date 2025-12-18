package com.cnatii.mom.third.entity;

import com.alibaba.fastjson.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.mybatis.core.domain.BaseEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 任务时间
 * </p>
 *
 * @author fyname
 * @since 2023-09-21
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ThirdTransferSummary extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 品牌
     */
    @TableField("brand")
    @JSONField(name = "brand")
    private String brand;

    /**
     * 季节
     */
    @TableField("season")
    @JSONField(name = "season")
    private String season;
    /**
     * 工厂
     */
    @TableField("fac")
    @JSONField(name = "fac")
    private String fac;

    /**
     * 中单款数
     */
    @TableField("zDSty")
    @JSONField(name = "zDSty")
    private Integer zDSty;
    /**
     * 中单SKU数
     */
    @TableField("zDSKU")
    @JSONField(name = "zDSKU")
    private Integer zDSKU;
    /**
     * 中单总数
     */
    @TableField("zDQty")
    @JSONField(name = "zDQty")
    private Integer zDQty;
    /**
     * 转入单款数
     */
    @TableField("intSty")
    @JSONField(name = "intSty")
    private Integer intSty;
    /**
     * 转入单SKU数
     */
    @TableField("intSKU")
    @JSONField(name = "intSKU")
    private Integer intSKU;
    /**
     * 转入单总数
     */
    @TableField("intQty")
    @JSONField(name = "intQty")
    private Integer intQty;
    /**
     * 转出单宽数
     */
    @TableField("outSty")
    @JSONField(name = "outSty")
    private Integer outSty;
    /**
     * 转出单SKU数
     */
    @TableField("outSKU")
    @JSONField(name = "outSKU")
    private Integer outSKU;
    /**
     * 转出单总数
     */
    @TableField("outQty")
    @JSONField(name = "outQty")
    private Integer outQty;
    /**
     * 大货接单宽数
     */
    @TableField("dHSty")
    @JSONField(name = "dHSty")
    private Integer dHSty;
    /**
     * 大货接单SKU数
     */
    @TableField("dhSKU")
    @JSONField(name = "dhSKU")
    private Integer dhSKU;
    /**
     * 大货接单总数
     */
    @TableField("dhQty")
    @JSONField(name = "dhQty")
    private Integer dhQty;
}
