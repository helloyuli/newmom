package com.cnatii.mom.common.wms.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 领料单明细DTO
 * </p>
 *
 * @author fyname
 * @since 2023-10-13
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class FabricPickingDetailViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 领料单详情主键
     */
    private String id;

    /**
     * 租户id
     */
    private String tenantId;

    /**
     * 领料单主键
     */
    private String fabricPickingId;

    /**
     * 物料编码
     */
    private String materialCode;

    /**
     * 物料名称
     */
    private String materialName;

    /**
     * 物料颜色
     */
    private String materialColor;

    /**
     * 单位
     */
    private String inventoryUnit;

    /**
     * 库存数量
     */
    private BigDecimal inventoryNumber;

    /**
     * 裁剪应用码数
     */
    private BigDecimal appCode;

    /**
     * 应用数
     */
    private BigDecimal appNumber;

    /**
     * 已发数量
     */
    private BigDecimal issuedNumber;

    /**
     * 布种
     */
    private String partCode;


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
