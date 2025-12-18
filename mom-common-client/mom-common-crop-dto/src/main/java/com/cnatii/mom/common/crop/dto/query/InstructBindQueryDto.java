package com.cnatii.mom.common.crop.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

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
public class InstructBindQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 拉布记录主键
     */
    private String id;

    /**
     * 拉布记录主键列表
     */
    private List<String> idList;

    /**
     * 租户id
     */
    private String tenantId;
    /**
     * 精准匹配
     */
    private String eqTenantId;

    /**
     * 裁剪任务单分配id
     */
    private String cropInstructFormAllocationId;
    /**
     * 裁剪任务单分配id列表
     */
    private List<String> cropInstructFormAllocationIdList;

    /**
     * 裁剪任务单主键
     */
    private String instructFormId;
    /**
     * 裁剪任务单主键列表
     */
    private List<String> instructFormIdList;
    /**
     * 精准匹配
     */
    private String eqInstructFormId;

    /**
     * 裁剪计划主键
     */
    private String cropPlanId;
    /**
     * 精准匹配
     */
    private String eqCropPlanId;

    /**
     * 裁剪计划裁次表主键
     */
    private String cropPlanTimesId;


    /**
     * 精准匹配
     */
    private String eqCropPlanTimesId;

    /**
     * 拉布主键
     */
    private String spreaderDetailId;
    /**
     * 精准匹配
     */
    private String eqSpreaderDetailId;

    /**
     * 拉布床次
     */
    private Integer bedNum;

    /**
     * 布种
     */
    private String partCode;

    /**
     * 尺码
     */
    private String measures;

    /**
     * 创建人
     */
    private String creator;
    /**
     * 精准匹配
     */
    private String eqCreator;

    /**
     * 创建人名称
     */
    private String createName;
    /**
     * 精准匹配
     */
    private String eqCreateName;

    /**
     * 修改人
     */
    private String updater;
    /**
     * 精准匹配
     */
    private String eqUpdater;

    /**
     * 修改人名称
     */
    private String updateName;
    /**
     * 精准匹配
     */
    private String eqUpdateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 任务分配id
     */
    @QueryWrapperConfig(ignore = true)
    private String cloneId;
}
