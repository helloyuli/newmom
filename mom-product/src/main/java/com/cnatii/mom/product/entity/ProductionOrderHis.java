package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 生产订单变更记录
 * </p>
 *
 * @author WangY
 * @since 2025-07-18
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ProductionOrderHis extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 生产订单主键
     */
    private String productionOrdderId;


    /**
     * 变更类型
     */
    private Integer changeType;


    /**
     * 变更时间
     */
    private String changeDate;


    /**
     * 最后订单批次
     */
    private String lastOrderBatch;


    /**
     * 最后订单批次名称
     */
    private String lastOrderBatchName;


    /**
     * 款式编码
     */
    private String modelCode;


    /**
     * 货号(款号+色组)
     */
    private String articleNo;


    /**
     * 国家名称
     */
    private String countryName;


    /**
     * 交货日期
     */
    private String deliveryDate;


    /**
     * 尺码明细
     */
    private String sizeDetail;


    /**
     * 总数量
     */
    private Integer sumQuantity;

    /**
     * 删除标识
     */
    @TableLogic
    @TableField("del_flag")
    private Boolean delFlag;
}
