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
 * 顺序号以及对应的件数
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
public class InstructBindDetail extends TenantEntity implements Serializable {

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
     * 拉布绑定主键
     */
    private String instructBindId;

    /**
     * 拉布床次
     */
    private Integer bedNum;


    /**
     * 货号
     */
    private String articleNo;

    /**
     * 尺码
     */
    private String measures;


    /**
     * 裁次详情主键
     */
    private String cropPlanTimesId;

    /**
     * 计划层数
     */
    private Integer currentStorey;

    /**
     * 布种
     */
    private String partCode;

    /**
     * 唛架配比
     */
    private Integer sizeMarker;

    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;
}
