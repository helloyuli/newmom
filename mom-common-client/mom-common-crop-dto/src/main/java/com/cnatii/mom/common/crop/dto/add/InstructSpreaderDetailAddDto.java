package com.cnatii.mom.common.crop.dto.add;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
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
@Accessors(chain = true)
@Builder
public class InstructSpreaderDetailAddDto implements Serializable {

    private static final long serialVersionUID=1L;

    private String id;
    /**
     * 租户id
     */
    private String tenantId;


    /**
     * 裁剪任务单分配id
     */
    private String cropInstructFormAllocationId;

    /**
     * 裁剪指令单主键
     */
    private String instructFormId;

    /**
     * 裁剪计划裁次表主键
     */
    private String cropPlanTimesId;

    /**
     * 指令单号(床次)
     */
    private Integer instructFormBedNum;

    /**
     * 裁剪单号
     */
    private String cropCode;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 布种
     */
    private String partCode;

    /**
     * 裁次
     */
    private Integer cropTimes;

    /**
     * 面料编码
     */
    private String materialCode;

    /**
     * 面料名称
     */
    private String materialName;

    /**
     * 颜色
     */
    private String color;

    /**
     * 马克配比
     */
    private Integer markerProp;

    /**
     * 尺码
     */
    private String measures;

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
     * 分配层数
     */
    private Integer allocationStorey;

    /**
     * 分配件数
     */
    private Integer allocationQuantity;

    /**
     * 分配用码量
     */
    private BigDecimal allocationUsedMarker;

    /**
     * 实际用码量
     */
    private BigDecimal usedMarker;

    /**
     * 实际拉布层数
     */
    private Integer spreaderStorey;

    /**
     * 卷包领料码数
     */
    private BigDecimal pickingMarker;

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
     * 割纸信息
     */
    private String separationPaper;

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

    /**
     * 裁剪状态(0-否,1-是)
     * */
    private Boolean cropFlag;


    /**
     * 任务流水id
     */
    private Integer flowingId;

    /**
     * 缸号拼接  / 拼接
     */
    private String cylinderNumberJoint;

    /**
     * 卷号统计
     */
    private Integer rollsNumberSize;
    /**
     * 分包裁剪报工状态 0-未报工 1-已报工
     */
    private Boolean reportStatus;
    /**
     * 仓库备注
     */
    private String warehouseMemo;

    /**
     * 菲票备注
     */
    private String printMemo;

    /**
     * 菲票文员
     */
    private String ticketPerson;


    /**
     * 其他通知人员
     */
    private List<String> otherPersonList;

    /**
     * 设备名称
     */
    private String spreaderName;
    private String spreaderId;

    /**
     * 操作员工
     */
    private String operatePersonIdJoin;

    /**
     * 保存拉布详情布卷信息
     */
    private List<InstructSpreaderDetailClothAddDto> spreaderDetailClothList;

    /**
     * 款号
     */
    private String modelCode;


    /**
     * 裁剪任务单主表id
     */
    private String cropInstructFormMarkerPropId;


    /**
     * 裁剪任务单床次主表id
     */
    private String cropInstructFormBedId;

    /**
     * 款id
     */
    private String modelId;


    /**
     * 套装款号
     */
    private String suitModelCode;

    /**
     * 套装标识单个
     */
    private String suit;

    /**
     * 拉布关联详情父级id
     */
    private String instructSpreaderDetailParentId;

}
