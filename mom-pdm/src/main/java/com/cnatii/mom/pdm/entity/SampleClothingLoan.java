package com.cnatii.mom.pdm.entity;

import com.baomidou.mybatisplus.annotation.*;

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
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 样衣借出表
 * </p>
 *
 * @author hcy
 * @since 2024-06-28
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class SampleClothingLoan extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 库位主键
     */
    private String localId;


    /**
     * 库位代码
     */
    private String localCode;


    /**
     * 样衣编号
     */
    private String sampleNo;


    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式code
     */
    private String modelCode;

    /**
     * 归还时间
     */
    private LocalDate returnTime;


    /**
     * 借出人id
     */
    private String loanPersonId;


    /**
     * 借出人姓名
     */
    private String loanPersonName;


    /**
     * 借出状态 0-借入 1-归还 2-借出
     */
    private Integer loanStatus;

    @TableLogic
    @TableField("del_flag")
    private Boolean delFlag;

}
