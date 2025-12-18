package com.cnatii.mom.common.pdm.dto.view;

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
 * 物料领料明细DTO
 * </p>
 *
 * @author hcy
 * @since 2024-07-01
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class MaterialPickingDetailViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 领料单详情明细主键
     */
    private String id;

    /**
     * 租户id
     */
    private String tenantId;

    /**
     * 物料单明细主键
     */
    private String pdmMaterialId;

    /**
     * 物料编码
     */
    private String materialCode;

    /**
     * 物料名称
     */
    private String materialName;

    /**
     * 领料人
     */
    private String picker;

    /**
     * 领料人名称
     */
    private String pickerName;

    /**
     * 库存数量
     */
    private Integer inventoryNumber;

    /**
     * 出库数量
     */
    private Integer outboundNumber;

    /**
     * 剩余数量
     */
    private Integer surplusNumber;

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

}
