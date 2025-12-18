package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;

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
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 巡检管理主表
 * </p>
 *
 * @author lfh
 * @since 2024-09-12
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class Inspection extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 巡检管理主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 巡检单号
     */
    private String inspectionNumber;


    /**
     * 班组id
     */
    private String lineId;


    /**
     * 检验类型(数据来源:数据字典)
     */
    private String inspectionTypeCode;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 款号
     */
    private String modelCode;


    /**
     * 检验尺码
     */
    private String sizeName;


    /**
     * 结果裁定
     */
    private String resultRuling;


    /**
     * 检验结果
     */
    private String inspectionResults;


    /**
     * 改善建议
     */
    private String recommendation;


    /**
     * 备注
     */
    private String remark;


    /**
     * 排序
     */
    private Integer sort;


}
