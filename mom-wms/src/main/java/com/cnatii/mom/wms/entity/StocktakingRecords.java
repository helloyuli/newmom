package com.cnatii.mom.wms.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 盘点记录
 * </p>
 *
 * @author lfh
 * @since 2024-10-14
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class StocktakingRecords extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 盘点记录id
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 关联库存id
     */
    private String stockReceiptId;


    /**
     * 库存数量
     */
    private BigDecimal stockQuantity;


    /**
     * 盘点数量
     */
    private BigDecimal stocktakingQuantity;


    /**
     * 盘点类型(0:盘盈 1:盘亏)
     */
    private Integer stocktakingType;

    /**
     * 盘点人
     */
    private String stocktakingName;

}
