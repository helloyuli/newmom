package com.cnatii.mom.common.crop.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 裁剪任务单 DTO (0.3优化 裁剪指令单功能改成裁剪任务单)
 * <p>
 * *******废弃: 裁剪指令单 DTO ****************
 *
 * @author fyname
 * @since 2023-10-12
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class CropInstructFormViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 裁剪任务单主键
     */
    private String id;

    /**
     * 租户id
     */
    private String tenantId;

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
     * 色组，颜色
     */
    private String color;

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
     */
    private String partCodeMemo;

    /**
     * 布种(显示)
     */
    private String showPartCode;

    /**
     * 面料编码
     */
    private String materialCode;

    /**
     * 面料名称
     */
    private String materialName;
    /**
     * 物料颜色
     */
    private String itemColour;

    /**
     * 裁次 展示来源于裁剪指令单的裁次
     */
    private Integer cropTimes;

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
     * 菲票打印状态(1-未打印 2-部分打印 3-全部打印)
     */
    private Integer ticketPrintStatus;

    /**
     * 是否显示
     */
    private Integer btnsStatus;

    /**
     * 拉布机编码
     */
    private String spreaderId;

    /**
     * 拉布机编码
     */
    private String spreaderName;

    /**
     * 拉布机操作工
     */
    private String spreaderPerson;

    /**
     * 车间编码
     */
    private String workshopId;

    /**
     * 车间
     */
    private String workshopName;

    /**
     * 流水id ---> 按照款式递增
     */
    private Integer flowingId;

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
     * 总层数
     */
    private Integer sumStorey;
    /**
     * 每层件数
     */
    private Integer storeyQuality;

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
     * 品名
     */
    private String styleClassifyName;

    /**
     * 季度-字典表详情-name
     */
    private String quarterDictionaryDetailName;

    /**
     * 阶段-字典表详情-code
     */
    private String stageDictionaryDetailName;

    /**
     * 款式图片
     */
    private String image;


    /**
     * 注:前端需要用这个展示编辑分配
     * 拉布计划开始,结束时间"
     */
    private List<String> spreaderTimeList;

    /**
     * 注:前端需要用这个展示编辑分配
     * 裁剪计划开始,结束时间"
     */
    private List<String> cropTimeList;

    /**
     * 尺码以及尺码配比
     */
    private String sizeMarker;

    /**
     * 唛架配比拼接(唛架数)
     */
    private String sizeMarkerJoint;

    /**
     * 是否分配班组(1是0否)
     */
    private Boolean isClassMete;
    /**
     * 分配班组
     */
    private String classMete;

    /**
     * 本次计划层数
     */
    private Integer currentStorey;


    /**
     * 每个拉布任务所关联的卷包数据
     */
    private List<InstructSpreaderDetailClothViewDto> toolTipTableList;

    /**
     * 工作指令单国家
     */
    private String  country;

    /**
     * 停止使用状态使用状态  0-否   1-是
     */
    private Boolean  stopUseStatus;

    /**
     * 唛架批次名称-对应的是订单批次名称
     */
    private String batchName;


    /**
     * 已分配层数
     */
    private Integer alreadyAllocatedStorey;


    /**
     * 剩余层数
     */
    private Integer residueStorey;

    /**
     * 历史应用码数
     */
    private BigDecimal historyUsedNumber;

    /**
     * 裁剪类型(0常规裁|1补裁)
     */
    private Boolean cropType;
}
