package com.cnatii.mom.common.crop.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;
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
public class BedDetailViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 裁剪指令床次表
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
     * 流水id ---> 按照款式递增
     */
    private Integer flowingId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式号
     */
    private String modelCode;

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
     * 裁剪计划裁次主键
     */
    private String cropPlanTimesId;


    /**
     * 款式图
     */
    private String image;

    /**
     * 品名
     */
    private String styleClassifyName;


    /**
     * 季节
     */
    private String quarter;

    /**
     * 颜色
     */
    private String color;

    /**
     * bom物料颜色
     */
    private String itemColour;


    /**
     * 布种规格
     */
    private String fabricSpec;

    /**
     * 布种规格带部位
     */
    private String fabricSpecStr;

    /**
     * 所有尺码
     */
    private String allMeasure;

    /**
     * 马克合计
     */
    private BigDecimal markerSum;

    /**
     * 总码量
     */
    private BigDecimal yardSum;

    /**
     * 拉布记录信息
     */
    private List<InstructSpreaderDetailViewDto> spreaderDetailList;
    /**
     * 物料编号
     */
    private String materialNo;

    /**
     * 物料名称
     */
    private String materialName;

    /**
     * 幅宽
     */
    private String materialWidth;

    /**
     * 部门编号
     */
    private String workshopId;

    /**
     * 克重
     */
    private String weight;

    /**
     * 布头数量
     */
    private BigDecimal sumClothHeadNum;

    /**
     * 颜色尺码
     */
    private String colorAndMeasure;

    /**
     * 层数
     */
    private Integer currentStorey;
    /**
     * 拉布机名称
     */
    private String spreaderName;
    private String spreaderCode;

    /**
     * 尺码以及尺码配比
     * */
    private String sizeMarker;

    /**
     * 操作员工
     */
    private String operatePersonIdJoin;
}
