package com.cnatii.mom.pdm.entity;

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
 * 开发订单货号表
 * </p>
 *
 * @author hcy
 * @since 2025-06-05
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ModelDevelopOrderGroup extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;



    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 款式代码
     */
    private String modelCode;


    /**
     * 颜色组主键
     */
    private String colorGroupId;


    /**
     * 货号
     */
    private String articleNo;


    /**
     * 颜色名称
     */
    private String colorName;


    /**
     * 确认状态(0-待确定   1-已确定)
     */
    private Boolean confirmStatus;

    /**
     * 齐套状态(0-待齐套,1-已齐套)
     */
    private Boolean kittingStatus;

    /**
     * 打样任务id
     */
    private String sampleingTaskId;

    /**
     * 备注
     */
    private String  memo;

    /**
     * 针梭织
     */
    private String knitWovenCode;

    /**
     * 业务板块ID
     */
    private String businessPieceId;

    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;

    /**
     * 系列名称
     */
    private String seriesName;

    /**
     * 产品线
     */
    private String productLine;

}
