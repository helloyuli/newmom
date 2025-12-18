package com.cnatii.mom.report.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * 裁剪单价维护表
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class CuttingPriceMaintain extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 月份
     */
    private String month;


    /**
     * 款号
     */
    private String modelCode;


    /**
     * 款式
     */
    private String styleClassifyName;

    /**
     * 季度-字典表详情-name
     */
    private String quarterDictionaryDetailName;

    /**
     * 季度-字典表详情-code
     */
    private String quarterDictionaryDetailCode;

    /**
     * 阶段-字典表详情-name
     */
    private String stageDictionaryDetailName;

    /**
     * 阶段-字典表详情-name
     */
    private String stageDictionaryDetailCode;


    /**
     * 订单数量
     */
    private String orderSumNum;


    /**
     * 裁剪单价
     */
    private BigDecimal cuttingPrice;


    /**
     * 备注
     */
    private String memo;


}
