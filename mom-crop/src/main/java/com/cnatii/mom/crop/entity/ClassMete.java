package com.cnatii.mom.crop.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

/**
 * <p>
 * 裁剪班组分配
 * </p>
 *
 * @author leon
 * @since 2023-10-12
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ClassMete extends TenantEntity {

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
     * 货号
     */
    private String articleNo;

    /**
     * 颜色
     */
    private String itemColour;

    /**
     * 数量
     */
    private Integer number;

    /**
     * 裁剪计划id
     */
    private String cropPlanId;

    /**
     * 裁剪计划单号
     */
    private String cropPlanNo;

    /**
     * 裁次数量
     */
    private Integer cropNumber;

    /**
     * 上市时间
     */
    private LocalDateTime launchTime;

    /**
     * 裁片需求时间
     */
    private LocalDateTime cropNeedTime;

    /**
     * 状态:0待分配,1已分配
     */
    private Byte status;

    /**
     * 部门主键
     */
    private String deptId;

    /**
     * 部门名字
     */
    private String deptName;

    /**
     * 删除标识
     */
    private Boolean delFlag;

}
