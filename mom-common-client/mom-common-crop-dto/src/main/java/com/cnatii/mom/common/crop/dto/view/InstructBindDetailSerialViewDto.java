package com.cnatii.mom.common.crop.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 裁剪拉布菲票B布种绑定,尺码对应顺序号DTO
 * </p>
 *
 * @author fyname
 * @since 2023-12-12
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class InstructBindDetailSerialViewDto implements Serializable {

    private static final long serialVersionUID=1L;

    /**
     * 拉布记录主键
     */
    private String id;

    /**
     * 租户id
     */
    private String tenantId;

    /**
     * 裁剪任务单主键
     */
    private String instructFormId;


    /**
     * 裁剪任务单分配id
     */
    private String cropInstructFormAllocationId;

    /**
     * 绑定详情主键
     */
    private String instructBindDetailId;

    /**
     * 尺码
     */
    private String measures;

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
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改人名称
     */
    private String updateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

}
