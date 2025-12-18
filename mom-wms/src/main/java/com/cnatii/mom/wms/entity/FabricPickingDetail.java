package com.cnatii.mom.wms.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 领料单明细
 * </p>
 *
 * @author fyname
 * @since 2023-10-13
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class FabricPickingDetail extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 领料单详情主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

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
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;

    /**
     * 发货明细
     */
    @TableField(exist = false)
    private List<FabricPickingDetailItem> fabricPickingDetailItemViewDtos;

}
