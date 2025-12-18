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
 * 工序派工货号表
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
public class ModelAnalysisDispatch extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 工序分析主键
     */
    private String analysisId;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 款号
     */
    private String modelCode;


    /**
     * 品牌主键
     */
    private String brandId;


    /**
     * 品牌名称
     */
    private String brandName;


    /**
     * 季度编码
     */
    private String quarterCode;


    /**
     * 季度名称
     */
    private String quarterName;


    /**
     * 阶段编码
     */
    private String stageCode;


    /**
     * 阶段名称
     */
    private String stageName;


    /**
     * 款式分类主键
     */
    private String styleClassifyId;


    /**
     * 款式分类名称
     */
    private String styleClassifyName;


    /**
     * 货号
     */
    private String articleNo;


    /**
     * 颜色
     */
    private String color;


    /**
     * 状态(0-未派工,1-已派工,2-已完成)
     */
    private Integer status;


    /**
     * 派工类型(0:配套|1:车缝)
     */
    private Boolean dispatchType;


    /**
     * 部门主键
     */
    private String deptId;


    /**
     * 部门名称
     */
    private String deptName;


    /**
     * 开始生产日期
     */
    private LocalDateTime productStartDate;


    /**
     * 结束生产日期
     */
    private LocalDateTime productEndDate;


    /**
     * 版本号
     */
    private Integer versionNumber;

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
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;
}
