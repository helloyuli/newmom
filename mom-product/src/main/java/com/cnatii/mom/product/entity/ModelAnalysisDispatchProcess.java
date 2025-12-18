package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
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
 * 工序派工工序表
 * </p>
 *
 * @author hcy
 * @since 2025-07-16
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ModelAnalysisDispatchProcess extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 派工主键
     */
    private String dispatchId;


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
     * 工段id
     */
    private String workshopId;

    /**
     * 工段编码
     */
    private String workshopCode;


    /**
     * 工段名称
     */
    private String workshopName;


    /**
     * 工序主键
     */
    private String processId;


    /**
     * 工序编码
     */
    private String processCode;


    /**
     * 工序名称
     */
    private String processName;


    /**
     * 顺序号
     */
    private Byte sortNum;


    /**
     * 产线类型(1-线内,2-线外)
     */
    private Byte lineType;


    /**
     * 停用标志(0-启用,1-停用)
     */
    private Boolean disableFlag;


    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;

    /**
     * 部件
     */
    private String component;

    /**
     * 部件名称
     * */
    private String componentName;
}
