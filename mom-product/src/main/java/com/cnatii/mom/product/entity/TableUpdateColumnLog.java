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
 * 表字段更新记录
 * </p>
 *
 * @author hcy
 * @since 2025-11-24
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class TableUpdateColumnLog extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 关联业务主键
     */
    private String businessId;


    /**
     * 关联表
     */
    private String businessTable;


    /**
     * 修改字段
     */
    private String updateColumn;


    /**
     * 修改字段name
     */
    private String updateColumnName;


    /**
     * 更改前内容
     */
    private String updateBefore;


    /**
     * 更改后内容
     */
    private String updateAfter;


    /**
     * 排序
     */
    private Integer sort;


}
