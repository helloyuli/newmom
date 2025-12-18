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
 * 巡检管理明细表DTO
 * </p>
 *
 * @author lfh
 * @since 2024-09-12
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class InspectionDetailsModifyDto implements Serializable {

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
     * 巡检管理明细表主键
     */
    private String id;

    /**
     * 租户id
     */
    private String tenantId;

    /**
     * 巡检管理主表id
     */
    private String productInspectionId;

    /**
     * 部位名称
     */
    private String partName;

    /**
     * 客供尺寸
     */
    private String customerSuppliedSize;

    /**
     * 首件尺寸
     */
    private String firstPieceSize;

    /**
     * 首件公差
     */
    private String firstPieceTolerance;

    /**
     * 品质描述
     */
    private String qualityDescription;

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
