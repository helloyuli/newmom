package com.cnatii.mom.pdm.vo.output;

import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.fasterxml.jackson.databind.node.ObjectNode;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 款式打样任务表VO
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "款式打样任务表VO")
public class ModelSamplingTaskGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 特殊需求转换id(我得代办，已完成用到)
     */
    private String processId;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "主键")
    private String sampleingTaskId;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式代码")
    private String modelCode;

    @Schema(description = "打样任务单号")
    private String samplingTaskNo;

    @Schema(description = "打样任务状态(0-欠纸样,1-待裁剪,2-生产中,3-已完成,4-待上衣)")
    private Byte samplingStatus;
    private String samplingStatusName;

    @Schema(description = "齐套状态(0-待齐套,1-已齐套)")
    private Boolean kittingStatus;
    @Schema(description = "齐套状态名称")
    private String kittingStatusName;

    @Schema(description = "齐套完成时间")
    private LocalDateTime kittingTime;

    @Schema(description = "当前流程节点id")
    private String currentProcessNode;

    @Schema(description = "当前流程节点Name")
    private String currentProcessNodeName;
    private String currentProcessNodeNameColor;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "品牌")
    private String brandName;

    @Schema(description = "季度")
    private String quarterDictionaryDetailName;

    @Schema(description = "阶段")
    private String stageDictionaryDetailName;

    @Schema(description = "基础数据业务name")
    private String businessPieceName;

    @Schema(description = "基础数据系列Name")
    private String seriesName;

    @Schema(description = "性别")
    private String sexDictionaryDetailName;

    @Schema(description = "上下装")
    private String udClothingDictionaryDetailName;

    @Schema(description = "针梭织")
    private String knitWovenDictionaryDetailName;

    @Schema(description = "主键")
    private String topicName;

    @Schema(description = "是否急单(1-是,0-否)")
    private Boolean urgentFlag;
    private String urgentFlagName;

    @Schema(description = "是否复版(0-否,1-是)")
    private String reproduceFlagName;

    @Schema(description = "跟单员工名称")
    private String merchandiserName;

    @Schema(description = "版师名称")
    private String patternMakerName;

    @Schema(description = "订单交期")
    private LocalDate deliveryTime;

    @Schema(description = "款式图片集合")
    private List<String> imgUrlList;

    @Schema(description = "sku数")
    private Integer skuNum;

    @Schema(description = "总数")
    private Integer totalNum;

    @Schema(description = "完成数")
    private Integer completeNum;

    @Schema(description = "裁剪计划开始时间")
    private LocalDate cropStartTime;

    @Schema(description = "是否追单(0:否 1:是)")
    private Boolean chaseOrder;

    @Schema(description = "是否追单Name")
    private String chaseOrderName;

    @Schema(description = "款式信息")
    private List<ModelViewDto> modelModelViewDtoList;

    @Schema(description = "打样任务细码表数据")
    private transient ObjectNode param;

    @Schema(description = "色组")
    private String colorName;

    @Schema(description = "色组数量")
    private Integer colorNameQuantity;

    @Schema(description = "版师计划完成时间")
    private String patternMakerPlanFinishTime;

    @Schema(description = "版师实际完成时间")
    private String patternMakerTime;

    @Schema(description = "面料齐套预计完成时间")
    private String fabricPlanFinishTime;

    @Schema(description = "面料齐套完成时间")
    private String fabricTime;

    @Schema(description = "辅料齐套预计完成时间")
    private String accessoriesPlanFinishTime;

    @Schema(description = "辅料齐套完成时间")
    private String accessoriesTime;

    @Schema(description = "唛架实际完成时间")
    private String markerTime;

    @Schema(description = "印绣花实际完成时间")
    private String printingEmbroideryTime;

    @Schema(description = "烫/膜/激光实际完成时间")
    private String hotFilmLaserTime;

    @Schema(description = "裁剪实际完成时间")
    private String cropTime;

    @Schema(description = "缝制计划完成时间")
    private String sewPlanFinishTime;

    @Schema(description = "缝制实际完成时间")
    private String sewTime;

    @Schema(description = "领料分配人员")
    private String allocationPersonName;

    @Schema(description = "缝制计划完成时间颜色配置")
    private JSONObject sewPlanFinishTime_cellConfig;

    @Schema(description = "前端唯一标识id")
    private String uniqueId;

    @Schema(description = "面料状态(0:待齐套 1:已齐套)")
    private Integer fabricStatus;
    private String fabricStatusName;
    private String fabricStatusName_color;

    @Schema(description = "辅料状态(0:待齐套 1:已齐套)")
    private Integer accessoriesStatus;
    private String accessoriesStatusName;
    private String accessoriesStatusName_color;

    @Schema(description = "色组数据")
    private List<JSONObject> colorList;

    @Schema(description = "预计印花回期")
    private String expectedPrintingTime;

    @Schema(description = "款式色组id")
    private String colorGroupId;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "款式+阶段组合字段")
    private String modelCodeStage;

    @Schema(description = "面料备注")
    private String fabricRemarks;

    @Schema(description = "辅料备注")
    private String auxiliaryMaterialRemarks;

    @Schema(description = "上线时间")
    private LocalDate releaseTime;

    @Schema(description = "确认状态(0-待确定   1-已确定)")
    private Boolean confirmStatus;

    /**
     * 复版(0-否 1-是)
     */
    private Boolean repeatType;

    /**
     * 任务确认状态(1-待确定   2-已确定)
     */
    private Integer taskStatus;

    /**
     * 任务确认状态(1-待确定   2-已确定)
     */
    private String taskStatusName;

    /**
     * 开发订单状态(1-正常 2-暂停  3-中止 4-急单)
     */
    private Integer developOrderStatus;
    private String developOrderStatusName;


    /**
     * 阶段次数
     */
    private Integer frequency;

    /**
     * 前端按钮
     * 1-流程配置
     * 2-流程配置 暂定|中止
     * 3-流程配置 取消暂定
     * 4-流程配置 取消中止
     * 5-空
     */
    /**
     * 开发订单按钮状态(1-正常 2-暂停  3-中止 4-急单)
     */
    private String btnsStatus;

    /**
     * 缝制任务分配人员(用‘,’拼接的集合)
     */
    private String personNameList;


    @Schema(description = "是否急单(1-是,0-否)")
    private Boolean urgentSign;

    @Schema(description = "是否急单名称")
    private String urgentSignName;

    @Schema(description = "缝制预警")
    private String sewingWarning;

    /**
     * 产品线
     */
    @Schema(description = "产品线")
    private String productLine;

    @Schema(description = "跟单员完成日期")
    private String merchandiserFinishTime;

    /**
     * 是否套装(1-是,0-否)
     */
    @Schema(description = "是否套装(1-是,0-否)")
    private Boolean suitFlag;

    @Schema(description = "货号")
    private String articleNo;

    /**
     * 复版次数
     */
    @Schema(description = "复版次数")
    private Integer reproduceTimes;


}
