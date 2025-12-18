package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableLogic;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import com.cnatii.mom.common.tenant.core.TenantEntity;

/**
 * <p>
 * 款式-加工方案-裁片流向状态表
 * </p>
 *
 * @author hcy
 * @since 2023-11-15
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ModelWorkshopCourse extends TenantEntity implements Serializable {

    private static final long serialVersionUID=1L;

    /**
     * 款式加工方案裁片流向主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 款式基础信息主键
     */
    private String modelId;

    /**
     * 款式加工方案主键
     */
    private String workSchemeId;

    /**
     * 款式裁片主键
     */
    private String modelPartId;

    /**
     * 布种名称(布种)
     */
    private String partCode;

    /**
     * 裁剪名称(裁片明细)
     */
    private String partName;

    /**
     * 包装备注
     */
    private String packageMemo;

    /**
     * 状态(1-是, 0-否)
     */
    private Boolean status;

    /**
     * 基础数据工段code
     */
    private String dataWorkshopCode;

    /**
     * 基础数据工段主键
     */
    private String dataWorkshopId;

    /**
     * 基础数据工段名称
     */
    private String dataWorkshopName;

    /**
     * 基础数据工段-简称(缩写)
     */
    private String dataWorkshopAbbreviation;

    /**
     * 展示打菲状态
     */
    private Boolean showStatus;


    /**
     * 不逻辑删--勿加注解
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 分配责任负责人
     */
    private String accountUserId;
}
