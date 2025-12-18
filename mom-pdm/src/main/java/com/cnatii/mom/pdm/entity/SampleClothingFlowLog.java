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
 * 样衣流向日志
 * </p>
 *
 * @author hcy
 * @since 2024-06-26
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class SampleClothingFlowLog extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 样衣流转编码
     */
    private String logCode;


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
     * 样衣流转状态 1-入库 2-出库 3-借出 4-归还
     */
    private Integer status;

    @TableLogic
    @TableField("del_flag")
    private Boolean delFlag;
}
