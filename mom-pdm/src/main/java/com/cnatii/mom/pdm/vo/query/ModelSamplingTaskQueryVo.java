package com.cnatii.mom.pdm.vo.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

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
public class ModelSamplingTaskQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "主键列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式主键列表")
    private List<String> modelIdList;

    @Schema(description = "款式代码")
    private String modelCode;

    @Schema(description = "款式代码-模糊")
    private String likeModelCode;

    @Schema(description = "品类主键名称")
    private String styleClassifyName;
    
    @Schema(description = "品类主键")
    private String styleClassifyId;

    @Schema(description = "基础数据品牌-主键")
    private String brandId;

    @Schema(description = "基础数据品牌-主键集合")
    private List<String> brandIdList;

    @Schema(description = "季度-字典表详情-code")
    private String quarterDictionaryDetailCode;

    @Schema(description = "季度集合")
    private List<String> quarterDictionaryDetailCodeList;

    @Schema(description = "阶段-字典表详情-code")
    private String stageDictionaryDetailCode;

    @Schema(description = "阶段-字典表详情-code集合")
    private List<String> stageDictionaryDetailCodeList;

    @Schema(description = "上下装-字典表详情-code")
    private String udClothingDictionaryDetailCode;

    @Schema(description = "针梭织-字典表详情-code")
    private String knitWovenDictionaryDetailCode;

    @Schema(description = "打样任务单号")
    private String samplingTaskNo;

    @Schema(description = "打样任务状态(0-欠纸样,1-待裁剪,2-生产中,3-已完成,4-待上衣)")
    private Byte samplingStatus;

    private Byte neSamplingStatus;

    @Schema(description = "齐套状态(0-待齐套,1-已齐套)")
    private Boolean kittingStatus;

    @Schema(description = "当前流程节点")
    private String currentProcessNode;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

    @Schema(description = "款条码id")
    private String modelBarcodeId;

    @Schema(description = "是否追单(0:否 1:是)")
    private Boolean chaseOrder;

    @Schema(description = "完成状态(0:未完成 1:已完成)")
    private Boolean completeStatus;


    @Schema(description = "基础数据业务板块-主键")
    private String businessPieceId;

    @Schema(description = "基础数据系列-主键")
    private String seriesId;

    @Schema(description = "基础数据主题-主键")
    private String topicId;

    @Schema(description = "订单交期区间")
    private List<String> deliveryDateList;

    @Schema(description = "版师名称")
    private String patternMaker;

    @Schema(description = "版师id集合")
    private List<String> patternMakerList;

    @Schema(description = "跟单员")
    private String merchandiser;

    @Schema(description = "跟单员id集合")
    private List<String> merchandiserList;

    @Schema(description = "面料状态(0:待齐套 1:已齐套)")
    private Integer fabricStatus;

    @Schema(description = "辅料状态(0:待齐套 1:已齐套)")
    private Integer accessoriesStatus;

    @Schema(description = "是否复版(0-否,1-是)")
    private Integer reproduceFlag;

    @Schema(description = "是否急单(1-是,0-否)")
    private Boolean urgentFlag;

    @Schema(description = "缝制工")
    private String sewingUserId;

    @Schema(description = "缝制工id集合")
    private List<String> sewingUserIdList;

    @Schema(description = "排产状态")
    private Boolean schedulingStatus;

    @Schema(description = "确认状态(0-待确定   1-已确定)")
    private Boolean confirmStatus;

    @Schema(description = "流程配置完成标识(0-待开始,1-进行中,2-完成)")
    private Byte modelTaskFlag;

    @Schema(description = "流程配置完成标识")
    private List<Byte> modelTaskFlagList;

    @Schema(description = "开发订单状态(1-正常 2-暂停  3-中止 4-急单)")
    private Integer developOrderStatus;

    @Schema(description = "打板状态(0-待分配 1-已分配  2-已完成)")
    private Integer processStatus;

    @Schema(description = "缝制阶段标识(0-待排产，1-待生产，2-生产中，3-已完成)")
    private String sewingStageFlag;

    @Schema(description = "复版(0-否 1-是)")
    private Boolean repeatType;

    @Schema(description = "部门ID")
    private String deptId;

    @Schema(description = "系列名称")
    private String seriesName;

    /**
     * 产品线
     */
    @Schema(description = "产品线")
    private String productLine;

    @Schema(description = "模糊匹配货号")
    private String likeArticleNo;

    @Schema(description = "裁剪完成日期列表")
    private List<String> cropTimeList;

    @Schema(description = "缝制上线日期列表")
    private List<String> releaseTimeList;


    @Schema(description = "任务确认完成状态时间")
    private List<String> taskFlagConfirmDateList;


    @Schema(description = "打样任务状态列表")
    private List<Byte> samplingStatusList;

    /**
     * 报工查询时间
     */
    @Schema(description = "报工查询时间")
    private List<String> seamingReportDateList;
}
