package com.cnatii.mom.common.product.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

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
public class PrePlanBomViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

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
     * 创建时间
     */
    private LocalDateTime createTime;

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
     * 部位代码
     */
    private String partCode;

    /**
     * 布料颜色
     */
    private String colourDetails;

    /**
     * 克重
     */
    private String weight;

    /**
     * 门幅
     */
    private String width;

    /**
     * 成衣色
     */
    private String readyToWearColor;

    /**
     * 类别
     */
    private String category;

    /**
     * 规格
     */
    private String specs;

}
