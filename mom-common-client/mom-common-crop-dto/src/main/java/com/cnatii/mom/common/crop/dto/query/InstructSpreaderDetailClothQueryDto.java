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
 * 拉布记录卷包明细表DTO
 * </p>
 *
 * @author hcy
 * @since 2024-01-25
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class InstructSpreaderDetailClothQueryDto extends CommonQueryDto implements Serializable {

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
     * 拉布记录卷包明细主键
     */
    private String id;

    /**
     * 拉布记录卷包明细主键列表
     */
    private List<String> idList;
    private String tenantId;
    /**
     * 精准匹配
     */
    private String eqTenantId;

    /**
     * 关联拉布详情主键
     */
    private String instructSpreaderDetailId;
    private List<String> instructSpreaderDetailIdList;
    /**
     * 精准匹配
     */
    private String eqInstructSpreaderDetailId;

    /**
     * 裁剪任务单主键
     */
    private String instructFormId;
    private List<String> instructFormIdList;
    /**
     * 精准匹配
     */
    private String eqInstructFormId;


    /**
     * 裁剪任务单分配id
     */
    private String cropInstructFormAllocationId;
    private List<String> cropInstructFormAllocationIdList;

    /**
     * 裁剪计划裁次主键
     */
    private String cropPlanTimesId;
    /**
     * 精准匹配
     */
    private String eqCropPlanTimesId;

    /**
     * 卷号 (每个详情自动递增)
     */
    private Integer rollsNumber;

    /**
     * 缸号
     */
    private String cylinderNumber;
    /**
     * 精准匹配
     */
    private String eqCylinderNumber;

    /**
     * 唛架长 以换算成Y（码）进行计算 ，需要/0.9144
     */
    private BigDecimal yardLength;

    /**
     * 卷布实际用码量
     */
    private BigDecimal clothUsedMarker;

    /**
     * 卷包领料码数
     */
    private BigDecimal clothPickingMarker;

    /**
     * 卷布实际拉布层数
     */
    private Integer clothSpreaderStorey;

    /**
     * 布头数量
     */
    private BigDecimal clothHeadNum;

    /**
     * 欠布数量
     */
    private BigDecimal clothUnderdistributionNum;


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
     * 尺码
     */
    @QueryWrapperConfig(ignore = true)
    private String measures;

    /**
     * 床次
     */
    @QueryWrapperConfig(ignore = true)
    private Integer bedNumber;
    /**
     * 排序用
     */
    @QueryWrapperConfig(ignore = true)
    private String instructSpreaderDetailParentId;
    /**
     * 床次
     */
    private Integer bedNum;

    /**
     * 裁剪任务单主表id
     */
    private String cropInstructFormMarkerPropId;


    /**
     * 裁剪任务单床次主表id
     */
    private String cropInstructFormBedId;

    /**
     * 卷包编号
     */
    private String clothCode;

    /**
     * 具体货号
     */
    private String articleNoItem;

    /**
     * 具体颜色
     */
    private String colourItem;
}
