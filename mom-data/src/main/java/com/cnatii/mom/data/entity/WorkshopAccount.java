package com.cnatii.mom.data.entity;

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
 * 工段用户关联表
 * </p>
 *
 * @author hcy
 * @since 2024-02-29
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class WorkshopAccount extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 工段用户关联主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 工段code
     */
    private String dataWorkshopCode;

    /**
     * 工段主键
     */
    private String dataWorkshopId;

    /**
     * 工段名称
     */
    private String dataWorkshopName;

    /**
     * 用户主键
     */
    private String accountUserId;

    /**
     * 用户名称
     */
    private String accountUserName;

}
