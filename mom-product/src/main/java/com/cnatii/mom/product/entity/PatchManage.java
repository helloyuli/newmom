package com.cnatii.mom.product.entity;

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
 * 补片管理表
 * </p>
 *
 * @author lfh
 * @since 2024-09-13
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class PatchManage extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 补片管理id
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 款式id
     */
    private String modelId;


    /**
     * 班组id
     */
    private String lineId;


    /**
     * 申请人
     */
    private String applicant;


    /**
     * 补片日期
     */
    private LocalDate patchDate;


    /**
     * 工序id
     */
    private String modelAnalysisProcessId;


    /**
     * 补片类型有序拼接数值字段(1,2,3)
     */
    private String patchTypeValues;


    /**
     * 补片类型有序拼接code字段(1,2,3)
     */
    private String patchTypeCodes;


    /**
     * 备注
     */
    private String remark;


    /**
     * 排序
     */
    private Integer sort;


}
