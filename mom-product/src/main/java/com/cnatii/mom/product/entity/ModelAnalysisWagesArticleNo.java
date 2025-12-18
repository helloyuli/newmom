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
 * 工序工价提交货号记录表
 * </p>
 *
 * @author hcy
 * @since 2025-06-19
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ModelAnalysisWagesArticleNo extends TenantEntity implements Serializable {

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
     * 款号
     */
    private String modelCode;


    /**
     * 工序分析主键
     */
    private String analysisId;


    /**
     * 套装标识单个
     */
    private String suit;


    /**
     * 工段
     */
    private String workshop;


    /**
     * 工段代码
     */
    private String workshopNo;


    /**
     * 工段名称
     */
    private String workshopName;


    /**
     * 工段类型 1-线内报工  2-线外报工
     */
    private Boolean workshopType;


    /**
     * 是否拆分(默认0:否 1:是)
     */
    private Boolean splitArticleNoStatus;


    /**
     * 推送类型(1-正常 2-正常拆分货号 3-套装正常 4-套装拆分)
     */
    private Integer pushType;


    /**
     * 货号
     */
    private String articleNo;


    /**
     * 生产货号
     */
    private String produceArticleNo;
    /**
     * 部门代码
     */
    private String wageDeptNo;

    /**
     * 工序类别代码
     */
    private String wageRouteType;

    /**
     * 工序类别名称
     */
    private String wageRouteTypeNm;
    /**
     * 部门名称
     */
    private String wageDeptNm;

    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;


}
