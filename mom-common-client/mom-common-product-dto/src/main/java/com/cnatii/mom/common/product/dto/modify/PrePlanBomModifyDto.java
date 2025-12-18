package com.cnatii.mom.common.product.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * <p>
 * 产前计划-bomDTO
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class PrePlanBomModifyDto implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 是否跳过自动填充数据（更新人，更新时间等）
     */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 产前计划主键
     */
    private String planId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * bom主键
     */
    private String bomId;

    /**
     * 使用部位
     */
    private String usedPart;

    /**
     * 材料名称(基础数据-物料name)
     */
    private String materialName;

    /**
     * 单耗
     */
    private BigDecimal singleConsump;

    /**
     * 单位
     */
    private String unit;

    /**
     * 数量
     */
    private Integer quantity;

    /**
     * 实际领料
     */
    private BigDecimal actureMaterialConsump;

    /**
     * 备注
     */
    private String memo;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改人名称
     */
    private String updateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 成衣色
     */
    private String readyToWearColor;

    /**
     * 类别
     */
    private String category;

    /**
     * 部位代码
     */
    private String partCode;

    /**
     * 幅宽
     */
    private String width;

    /**
     * 克重
     */
    private String weight;

    /**
     * 布料颜色
     */
    private String colourDetails;

    /**
     * 规格
     */
    private String specs;

}
