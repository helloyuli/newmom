package com.cnatii.mom.crop.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 裁剪拉布菲票B布种绑定,尺码对应顺序号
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
public class InstructBindDetailSerial extends TenantEntity implements Serializable {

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
     * 绑定详情主键
     */
    private String instructBindDetailId;

    /**
     * 裁剪任务单id
     */
    private String cropInstructFormAllocationId;

    /**
     * 顺序号
     */
    private Integer serialNumber;

    /**
     * 计划件数
     */
    private Integer qualityPlan;

    /**
     * 可绑定件数
     */
    private Integer qualityWait;

    /**
     * 绑定件数
     */
    private Integer qualityBind;

    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;
}
