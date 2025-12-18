package com.cnatii.mom.common.data.dto.modify;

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
 * 品牌订单标准比例表DTO
 * </p>
 *
 * @author lfh
 * @since 2025-04-03
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class BrandStandardRatioModifyDto implements Serializable {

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
     * 标准比例表主键
     */
    private String id;

    /**
     * 租户id
     */
    private String tenantId;

    /**
     * 品牌id
     */
    private String brandId;

    /**
     * 品牌名称
     */
    private String brandName;

    /**
     * 品牌代码
     */
    private String brandCode;

    /**
     * 工段名称
     */
    private String workshopId;

    /**
     *  工段名称
     */
    private String workshopName;

    /**
     *工段代码
     */
    private String workshopCode;

    /**
     * 品牌大类
     */
    private String brandCategories;

    /**
     * 订单数大于等于
     */
    private BigDecimal minOrderNum;

    /**
     * 订单数小于
     */
    private BigDecimal maxOrderNum;

    /**
     * 标准比例值
     */
    private BigDecimal standardRatio;

    /**
     * 订单类别
     */
    private String orderCategory;

    /**
     * 备注
     */
    private String remark;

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

}
