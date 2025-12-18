package com.cnatii.mom.common.crop.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.io.Serializable;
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
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class CropInstructFormQueryDto extends CommonQueryDto implements Serializable {

    @Serial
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
     * 裁剪任务单主键
     */
    private String id;

    /**
     * 裁剪任务单主键列表
     */
    private List<String> idList;

    /**
     * 裁剪任务单号
     */
    private String cropTaskCode;

    /**
     * 尺码/顺序号(5xl:1-50)
     */
    @QueryWrapperConfig(field = "size_order_num", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String sizeOrderNum;

    /**
     * 色组
     */
    private String colourDetails;

    /**
     * 裁剪指令单主键
     */
    private String cropInstructFormAllId;

    private List<String> cropInstructFormAllIdList;

    /**
     * 应用码数
     */
    private BigDecimal usedNumber;

    /**
     * 裁剪计划主键
     */
    private String productCropPlanId;
    /**
     * 裁剪计划主键列表
     */
    private List<String> productCropPlanIdList;

    /**
     * 款式主键
     */
    private String modelId;
    /**
     * 精准匹配
     */
    private String eqModelId;


    /**
     * 款号
     */
    private String modelCode;


    /**
     * 精准匹配
     */
    private String eqModelCode;

    /**
     * 季度
     */
    @QueryWrapperConfig(ignore = true)
    private String quarterDictionaryDetailCode;

    /**
     * 阶段
     */
    @QueryWrapperConfig(ignore = true)
    private String stageDictionaryDetailCode;

    /**
     * 品名
     */
    @QueryWrapperConfig(ignore = true)
    private String styleClassifyId;

    /**
     * 裁剪单号
     */
    private String cropCode;
    /**
     * 精准匹配
     */
    private String eqCropCode;


    /**
     * 裁剪计划裁次表主键
     */
    private String cropPlanTimesId;
    private List<String> cropPlanTimesIdList;

    /**
     * 精准匹配
     */
    private String eqCropPlanTimesId;

    /**
     * 货号
     */
    @QueryWrapperConfig(field = "article_no", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String articleNo;
    /**
     * 精准匹配
     */
    private String eqArticleNo;

    /**
     * 货号列表
     */
    @QueryWrapperConfig(field = "article_no", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> articleNoList;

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
     * <p>
     * 平板裁剪拉布-需要用到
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
     * 裁剪状态列表
     */
    private List<Integer> cropStatusList;

    /**
     * 领料状态 0 待领料，1 已领料
     */
    private Integer pickingStatus;

    /**
     * 拉布状态 0 待分配， 1 待拉布, 2 已拉布  3-部分拉布
     */
    private Integer spreaderStatus;
    /**
     * 拉布状态列表
     */
    private List<Integer> spreaderStatusList;

    /**
     * 不等于的拉布状态
     */
    private Integer neSpreaderStatus;

    /**
     * 菲票打印状态(1-未打印 2-部分打印 3-全部打印)
     */
    private Integer ticketPrintStatus;

    /**
     * 菲票打印状态(1-未打印 2-部分打印 3-全部打印) 集合
     */
    private List<Integer> ticketPrintStatusList;

    private String neSpreaderId;

    /**
     * 拉布机编码
     */
    private String spreaderId;

    /**
     * 拉布机编码
     */
    private List<String> spreaderIdList;
    /**
     * 精准匹配
     */
    private String eqSpreaderId;

    /**
     * 车间编码
     */
    private String workshopId;
    /**
     * 精准匹配
     */
    private String eqWorkshopId;

    /**
     * 车间
     */
    private String workshopName;
    /**
     * 精准匹配
     */
    private String eqWorkshopName;

    /**
     * 拉布机名称
     */
    private String spreaderName;
    /**
     * 精准匹配
     */
    private String eqSpreaderName;

    /**
     * 拉布计划开始时间
     */
    @QueryWrapperConfig(field = "spreader_start_time", queryWrapperEnum = QueryWrapperEnum.GE)
    private LocalDateTime spreaderStartTime;

    /**
     * 拉布计划结束时间
     */
    @QueryWrapperConfig(field = "spreader_end_time", queryWrapperEnum = QueryWrapperEnum.LE)
    private LocalDateTime spreaderEndTime;

    /**
     * 裁剪计划开始时间
     */
    @QueryWrapperConfig(field = "crop_start_time", queryWrapperEnum = QueryWrapperEnum.GE)
    private LocalDateTime cropStartTime;

    /**
     * 裁剪计划结束时间
     */
    @QueryWrapperConfig(field = "crop_end_time", queryWrapperEnum = QueryWrapperEnum.LE)
    private LocalDateTime cropEndTime;

    /**
     * 拉布实际开始时间
     */
    @QueryWrapperConfig(field = "spreader_reality_start_time", queryWrapperEnum = QueryWrapperEnum.GE)
    private LocalDateTime spreaderRealityStartTime;

    /**
     * 拉布实际结束时间
     */
    @QueryWrapperConfig(field = "spreader_reality_start_time", queryWrapperEnum = QueryWrapperEnum.LE)
    private LocalDateTime spreaderRealityEndTime;

    /**
     * 裁剪实际开始时间
     */
    @QueryWrapperConfig(field = "crop_reality_start_time", queryWrapperEnum = QueryWrapperEnum.GE)
    private LocalDateTime cropRealityStartTime;


    /**
     * 裁剪实际结束时间
     */
    @QueryWrapperConfig(field = "crop_reality_start_time", queryWrapperEnum = QueryWrapperEnum.LE)
    private LocalDateTime cropRealityEndTime;

    /**
     * 0 未分包， 1分包
     */
    private Integer subpackage;


    /**
     * 款式id
     */
    private List<String> modelIdList;


    /**
     * 是否分配班组(1是0否)
     */
    private Boolean isClassMete;


    /**
     * 停止使用状态使用状态  0-否   1-是
     */
    private Boolean stopUseStatus;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;


    /**
     * 分配类型  1-已分配  0-未分配
     */
    @QueryWrapperConfig(ignore = true)
    private Integer allocationType;

    /**
     * 流水id ---> 按照款式递增
     */
    @QueryWrapperConfig(field = "flowing_id", queryWrapperEnum = QueryWrapperEnum.EQ)
    private Integer flowingId;
    /**
     * 工作指令单国家
     */
    @QueryWrapperConfig(ignore = true)
    private String country;

    /**
     * 顺序号
     */
    @QueryWrapperConfig(ignore = true)
    private Integer nextId;
    @QueryWrapperConfig(ignore = true)
    private List<Integer> nextIdList;
    /**
     * 工作指令单id(拉布裁剪报表使用)
     */
    @QueryWrapperConfig(ignore = true)
    private String productInstructFormId;

    /**
     * 工作指令单id(拉布裁剪报表使用)
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> productInstructFormIdList;

    /**
     * 部门主键
     */
    @QueryWrapperConfig(ignore = true)
    private String deptId;

    /**
     * 唛架批次编码-->对应的是订单批次
     */
    @QueryWrapperConfig(ignore = true)
    private String batchNo;

    /**
     * 开单日期
     */
    @QueryWrapperConfig(ignore = true)
    private LocalDate plantTime;

    /**
     * 状态(0:未完成 1:已完成 2:主A完成)
     */
    @QueryWrapperConfig(ignore = true)
    private String status;

    /**
     * 尺码
     */
    @QueryWrapperConfig(ignore = true)
    private String measure;

    /**
     * 裁剪类型(0常规裁|1补裁)
     */
    private Boolean cropType;

    /**
     * 套装标识
     */
    private String suit;
}
