package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.*;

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
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 工艺路线表
 * </p>
 *
 * @author dsj
 * @since 2025-06-11
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ProcessRoute extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键id
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 款式id
     */
    private String modelId;


    /**
     * 货号
     */
    private String articleNo;


    /**
     * 工厂code
     */
    private String factoryCode;


    /**
     * 工序
     */
    private String processes;


    /**
     * 控制码
     */
    private String controlCode;


    /**
     * 工作中心
     */
    private String workCenter;


    /**
     * 标准文本码
     */
    private String standardText;

    /**
     * 工序描述
     */
    private String processDes;


    /**
     * 外发净价
     */
    @TableField(updateStrategy = FieldStrategy.IGNORED)
    private BigDecimal priceOut;


    /**
     * 基本数量
     */
    private BigDecimal basicNumber;


    /**
     * 标准工时
     */
    @TableField(updateStrategy = FieldStrategy.IGNORED)
    private BigDecimal standTime;


    /**
     * 单位/分钟
     */
    private String unitMin;


    /**
     * 评估工时
     */
    @TableField(updateStrategy = FieldStrategy.IGNORED)
    private BigDecimal evaluateTime;

    /**
     * 评估工时单位/分钟
     */
    private String evaluateTimeUnit;


    /**
     * 计件工价
     */
    @TableField(updateStrategy = FieldStrategy.IGNORED)
    private BigDecimal pieceRate;


    /**
     * 单位/块
     */
    private String unitPiece;


    /**
     * 制造费用
     */
    @TableField(updateStrategy = FieldStrategy.IGNORED)
    private BigDecimal manufactureCost;

    /**
     * 制造费用单位/块
     */
    private String costUnit;


    /**
     * 外发物料组
     */
    private String materialsOut;


    /**
     * 外发成本要素
     */
    private String costElementsOut;

    /**
     * 供应商简称
     */
    private String simpleName;

    /**
     * 外发供应商
     */
    private String suppliersOut;

    /**
     * sap同步状态(0=未同步,1=已同步)
     */
    private Boolean sapSyncStatus;

    /**
     * sap同步返回消息
     */
    private String sapSyncReturnMessage;


}
