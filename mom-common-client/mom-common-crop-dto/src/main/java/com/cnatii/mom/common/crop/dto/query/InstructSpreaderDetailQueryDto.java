package com.cnatii.mom.common.crop.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 拉布记录详情DTO
 * </p>
 *
 * @author fyname
 * @since 2023-10-21
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class InstructSpreaderDetailQueryDto extends CommonQueryDto implements Serializable {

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
     * 包次部位主键
     */
    private String id;

    /**
     * 包次部位主键列表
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
     * 裁剪指令单主键
     */
    private String instructFormId;
    /**
     * 精准匹配
     */
    private String eqInstructFormId;

    /**
     * 裁剪指令单主键
     */
    private List<String> instructFormIdList;

    /**
     * 裁剪任务单分配id
     */
    private String cropInstructFormAllocationId;
    /**
     * 任务分配列表
     */
    private List<String> cropInstructFormAllocationIdList;


    /**
     * 裁剪计划裁次表主键
     */
    private String cropPlanTimesId;


    /**
     * 裁剪计划裁次表主键
     */
    private List<String> cropPlanTimesIdList;

    /**
     * 指令单号(床次)
     */
    private Integer instructFormBedNum;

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
     * 面料编码
     */
    private String materialCode;
    /**
     * 精准匹配
     */
    private String eqMaterialCode;

    /**
     * 面料名称
     */
    private String materialName;
    /**
     * 精准匹配
     */
    private String eqMaterialName;

    /**
     * 颜色
     */
    private String color;

    /**
     * 尺码配比
     */
    private String colorMeasures;

    /**
     * 精准匹配
     */
    private String eqColor;

    /**
     * 马克配比
     */
    private Integer markerProp;

    /**
     * 尺码
     */
    private String measures;
    /**
     * 精准匹配
     */
    private String eqMeasures;

    /**
     * 计划件数
     */
    private Integer plannedQuantity;

    /**
     * 接图张数
     */
    private Integer imageNum;

    /**
     * 马克长(损耗)
     */
    private BigDecimal markerPropLength;

    /**
     * 计划层数
     */
    private Integer plannedStorey;

    /**
     * 计划用码量
     */
    private BigDecimal plannedUsedMarker;

    /**
     * 实际用码量
     */
    private BigDecimal usedMarker;

    /**
     * 实际拉布层数
     */
    private Integer spreaderStorey;

    /**
     * 布头数量
     */
    private BigDecimal clothHeadNum;

    /**
     * 欠布数量
     */
    private BigDecimal underdistributionNum;


    /**
     * 床次
     */
    private Integer bedNum;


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
     * 创建时间(排序用)
     */
    private LocalDateTime createTime;
    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 裁剪状态(0-否,1-是)
     */
    private Boolean cropFlag;

    private Boolean reportStatus;



    /**
     * 裁剪任务单主表id
     */
    private String cropInstructFormMarkerPropId;
    /**
     * 裁剪任务单主表id
     */
    private List<String> cropInstructFormMarkerPropIdList;


    /**
     * 裁剪任务单床次主表id
     */
    private String cropInstructFormBedId;
    /**
     * 裁剪任务单床次主表id
     */
    private List<String> cropInstructFormBedIdList;

    /**
     * 款id
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 套装款号
     */
    private String suitModelCode;

    /**
     * 套装标识单个
     */
    private String suit;
}
