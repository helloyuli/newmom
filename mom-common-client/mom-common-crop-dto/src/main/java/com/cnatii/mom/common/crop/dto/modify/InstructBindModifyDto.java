package com.cnatii.mom.common.crop.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * <p>
 * 裁剪拉布菲票B布种绑定记录DTO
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
public class InstructBindModifyDto implements Serializable {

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
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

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
