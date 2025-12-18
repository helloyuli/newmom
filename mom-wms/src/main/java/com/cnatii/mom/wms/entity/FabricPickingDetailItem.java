package com.cnatii.mom.wms.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * 发货单明细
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
public class FabricPickingDetailItem extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 领料单详情明细主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 领料单详情主键
     */
    private String fabricPickingDetailId;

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
    private String unit;

    /**
     * 缸号
     */
    private String cylinderNumber;

    /**
     * 卷数
     */
    private Integer rollsNumber;

    /**
     * 库存数量
     */
    private BigDecimal inventoryNumber;

    /**
     * 发货数量
     */
    private BigDecimal issuedNumber;

    /**
     * 剩余数量
     */
    private BigDecimal surplusNumber;

    /**
     * 打印地址
     */
    private String printUrl;

    /**
     * 布种
     */
    private String partCode;

    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;

}
