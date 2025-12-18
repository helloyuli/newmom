package com.cnatii.mom.crop.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 *
 * 裁剪任务单  (0.3优化 裁剪指令单功能改成裁剪任务单)
 *
 ********废弃: 裁剪指令单 ****************
 *
 * </p>
 *
 * @author fyname
 * @since 2023-10-12
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
@TableName("crop_instruct_form")
public class CropInstructForm extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 裁剪任务单主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 裁剪任务单号
     */
    private String cropTaskCode;

    /**
     * 尺码/顺序号(5xl:1-50)
     */
    private String sizeOrderNum;

    /**
     * 色组
     */
    private String colourDetails;

    /**
     * bom物料颜色
     */
    private String itemColour;

    /**
     * 裁剪指令单主键
     */
    private String cropInstructFormAllId;

    /**
     * 应用码数
     */
    private BigDecimal usedNumber;

    /**
     * 裁剪计划主键
     */
    private String productCropPlanId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 裁剪单号
     */
    private String cropCode;

    /**
     * 裁剪计划裁次表主键
     */
    private String cropPlanTimesId;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 布种
     */
    private String partCode;

    /**
     * 布种代码备注
     * */
    private String partCodeMemo;

//    /**
//     * 裁次
//     * **********废弃：裁次 ： 0.3优化废弃字段裁剪任务没有裁次*******
//     */
//    private Integer cropTimes;

    /**
     * 任务编码
     */
    private String taskNum;

    /**
     * 裁剪状态 0 待裁剪，1 已裁剪  2-部分裁剪
     */
    private Integer cropStatus;

    /**
     * 领料状态 0 待领料，1 已领料
     */
    private Integer pickingStatus;

    /**
     * 拉布状态 0 待分配， 1 待拉布, 2 已拉布  3-部分拉布
     */
    private Integer spreaderStatus;

    /**
     * 拉布机编码
     */
    private String spreaderId;

    /**
     * 车间编码
     */
    private String workshopId;

    /**
     * 车间
     */
    private String workshopName;

    /**
     * 拉布机名称
     */
    private String spreaderName;

    /**
     * 流水id ---> 按照款式递增
     */
    private Integer flowingId;

    /**
     * 唛架配比拼接(唛架数)
     */
    private String sizeMarkerJoint;

    /**
     * 菲票打印状态(1-未打印 2-部分打印 3-全部打印)
     */
    private Integer ticketPrintStatus;

    /**
     * 拉布计划开始时间
     */
    private LocalDateTime spreaderStartTime;

    /**
     * 拉布计划结束时间
     */
    private LocalDateTime spreaderEndTime;

    /**
     * 裁剪计划开始时间
     */
    private LocalDateTime cropStartTime;

    /**
     * 裁剪计划结束时间
     */
    private LocalDateTime cropEndTime;

    /**
     * 拉布实际开始时间
     */
    private LocalDateTime spreaderRealityStartTime;

    /**
     * 拉布实际结束时间
     */
    private LocalDateTime spreaderRealityEndTime;

    /**
     * 裁剪实际开始时间
     */
    private LocalDateTime cropRealityStartTime;

    /**
     * 裁剪实际结束时间
     */
    private LocalDateTime cropRealityEndTime;

    /**
     * 0 未分包， 1分包
     */
    private Integer subpackage;

    /**
     * 分包时间
     */
    private LocalDateTime subpackageTime;

    /**
     * 总件数
     */
    private Integer sumQuality;

    /**
     * 割纸信息
     */
    private String separationPaper;


    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;

    /**
     * 尺码以及尺码配比
     * */
    private String sizeMarker;

    /**
     * 是否分配班组(1是0否)
     * */
    private Boolean isClassMete;


    /**
     * 品名
     */
    @TableField(exist = false)
    private String styleClassifyName;


    /**
     * 季度
     */
    @TableField(exist = false)
    private String quarterDictionaryDetailName;

    /**
     * 颜色
     */
    @TableField(exist = false)
    private String colourDetailName;

    /**
     * 布种规格
     */
    @TableField(exist = false)
    private String fabricSpecs;

    /**
     * 布种规格
     */
    @TableField(exist = false)
    private String measures;


    /**
     * 历史应用码数
     */
    private BigDecimal historyUsedNumber;

    /**
     * 停止使用状态使用状态  0-否   1-是
     */
    private Boolean  stopUseStatus;

    /**
     * 裁剪类型(0常规裁|1补裁)
     */
    private Boolean cropType;

}
