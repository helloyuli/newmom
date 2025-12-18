package com.cnatii.mom.common.crop.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 顺序号以及对应的件数	DTO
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
public class InstructBindDetailViewDto implements Serializable {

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
     * 顺序号集合
     */
    private String next;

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

    /**
     * 尺码对应的顺序号件数
     */
    private List<InstructBindDetailSerialViewDto> instructBindDetailSerialViewDtoList;

}
