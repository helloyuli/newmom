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
 * 款式尺寸库详情表
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class SizeGroupDetail extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 款式尺寸库主键
     */
    private String sizeGroupId;


    /**
     * 详情编号
     */
    private String detailNo;


    /**
     * 部位名称
     */
    private String partName;


    /**
     * 度量方法
     */
    private String measurementMethhod;


    /**
     * 规格单位
     */
    private String specificationUnit;


    /**
     * 公差
     */
    private String tolerance;
    /**
     * 删除标识
     */
    @TableLogic
    @TableField("del_flag")
    private Boolean delFlag;

}
