package com.cnatii.mom.wms.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serializable;
import java.time.LocalDate;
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
 * 成品仓调拨记录表
 * </p>
 *
 * @author zyj
 * @since 2025-09-12
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class FinishedTransferRecord extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 装箱区主键
     */
    private String packingAreaId;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 款号
     */
    private String modelCode;


    /**
     * 货号
     */
    private String articleNo;


    /**
     * 采购订单号
     */
    private String poNum;


    /**
     * 行号
     */
    private String rowNo;

    /**
     * 尺码
     */
    private String measures;


    /**
     * 箱号
     */
    private Integer caseNo;


    /**
     * 原库区主键
     */
    private String originalAreaId;


    /**
     * 原库区名称
     */
    private String originalAreaName;


    /**
     * 调拨库区主键
     */
    private String transferAreaId;


    /**
     * 调拨库区名称
     */
    private String transferAreaName;


    /**
     * 调拨日期
     */
    private LocalDate transferDate;

    /**
     * 件数
     */
    private Integer quantity;


}
