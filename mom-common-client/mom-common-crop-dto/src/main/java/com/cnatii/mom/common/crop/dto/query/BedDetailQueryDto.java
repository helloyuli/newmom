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
 * 裁剪指令床次表DTO
 * </p>
 *
 * @author WangY
 * @since 2023-11-04
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class BedDetailQueryDto extends CommonQueryDto implements Serializable {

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
     * 裁剪指令床次表
     */
    private String id;

    /**
     * 裁剪指令床次表列表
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
     * 裁剪指令单主键
     */
    private String instructFormId;
    /**
     * 裁剪指令单主键
     */
    private List<String> instructFormIdList;
    /**
     * 精准匹配
     */
    private String eqInstructFormId;

    /**
     * 款式主键
     */
    private String modelId;
    /**
     * 精准匹配
     */
    private String eqModelId;

    /**
     * 款式号
     */
    private String modelCode;
    /**
     * 精准匹配
     */
    private String eqModelCode;

    /**
     * 裁剪单号
     */
    private String cropCode;
    /**
     * 精准匹配
     */
    private String eqCropCode;

    /**
     * 货号
     */
    private String articleNo;
    /**
     * 精准匹配
     */
    private String eqArticleNo;

    /**
     * 布种
     */
    private String partCode;
    /**
     * 精准匹配
     */
    private String eqPartCode;

    /**
     * 裁次
     */
    private Integer cropTimes;

    /**
     * 床次
     */
    private Integer bedNum;

    /**
     * 裁剪开始时间
     */
    private LocalDateTime cropBeginTime;

    /**
     * 裁剪结束时间
     */
    private LocalDateTime cropEndTime;

    /**
     * 裁剪状态(0-待裁剪,1-已裁剪)
     */
    private Boolean cropFlag;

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
     * 裁剪计划裁次主键
     */
    private String cropPlanTimesId;
    private List<String> cropPlanTimesIdList;

    /**
     * 部门编号
     */
    private String workshopId;

    /**
     * 拉布机编号
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> spreaderCodeList;

    /**
     * @describe 裁剪开始时间
     * @author sxm
     * @date 2024/3/6 11:27
     **/
    @QueryWrapperConfig(ignore = true)
    private LocalDateTime startCropTime;
    /**
     * @describe 裁剪结束时间
     * @author sxm
     * @date 2024/3/6 11:27
     **/
    @QueryWrapperConfig(ignore = true)
    private LocalDateTime endCropTime;

    /**
     * 任务id
     */
    @QueryWrapperConfig(ignore = true)
    private Integer flowingId;

    /**
     * 拉布机编号
     */
    @QueryWrapperConfig(ignore = true)
    private String spreaderCode;
}
