package com.cnatii.mom.common.wms.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * <p>
 * 面料领料单主表DTO
 * </p>
 *
 * @author lfh
 * @since 2024-08-09
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class FabricPickingHeaderModifyDto implements Serializable {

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
     * 面料领料单主表主键
     */
    private String id;

    /**
     * 租户id
     */
    private String tenantId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 物料编号
     */
    private String materialCode;

    /**
     * 物料名称
     */
    private String materialName;

    /**
     * 颜色
     */
    private String color;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 状态 1正在发货，0未发货，2已发货
     */
    private Integer status;

    /**
     * 单位
     */
    private String inventoryUnit;

    /**
     * 应用码
     */
    private BigDecimal appNumber;

    /**
     * 领料日期
     */
    private LocalDate pickingTime;

    /**
     * 出库类型: 1面料领料单
     */
    private Boolean outType;

    /**
     * 领料车间
     */
    private String workshop;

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
