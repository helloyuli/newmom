package com.cnatii.mom.crop.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 裁剪拉布菲票B布种绑定记录
 * </p>
 *
 * @author fyname
 * @since 2023-12-12
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class InstructBind extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 拉布记录主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 裁剪任务单主键
     */
    private String instructFormId;

    /**
     * 裁剪任务单分配id
     */
    private String cropInstructFormAllocationId;

    /**
     * 裁剪计划主键
     */
    private String cropPlanId;

    /**
     * 裁剪计划裁次表主键
     */
    private String cropPlanTimesId;

    /**
     * 拉布主键
     */
    private String spreaderDetailId;

    /**
     * 拉布床次
     */
    private Integer bedNum;


    /**
     * 布种
     */
    private String partCode;

    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;


}
