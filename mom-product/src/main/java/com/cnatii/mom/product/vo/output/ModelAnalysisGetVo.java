package com.cnatii.mom.product.vo.output;

import com.cnatii.mom.common.product.dto.view.ModelAnalysisOperateAuditViewDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisVersionViewDto;
import com.cnatii.mom.common.product.dto.view.ModelColourGroupViewDto;
import io.swagger.v3.oas.annotations.media.Schema;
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
 * 款式工序法分析表VO
 * </p>
 *
 * @author WangY
 * @since 2023-12-05
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "款式工序法分析表VO")
public class ModelAnalysisGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "款式工序分析主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "阶段")
    private Integer stage;

    @Schema(description = "状态")
    private Integer status;

    @Schema(description = "冻结状态(0未冻结|1已冻结)")
    private Boolean freezeStatus;

    @Schema(description = "冻结状态名称")
    private String freezeStatusName;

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

    @Schema(description = "阶段名称")
    private String stageName;

    @Schema(description = "状态名称")
    private String statusName;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "品类名称")
    private String styleClassifyName;

    @Schema(description = "品类")
    private String styleClassify;

    @Schema(description = "上下装")
    private String udClothingDictionaryDetailName;

    @Schema(description = "品牌")
    private String brandName;

    @Schema(description = "季度")
    private String quarterDictionaryDetailName;

    @Schema(description = "面料类型")
    private String fabricTypeDictionaryDetailName;

    @Schema(description = "图片")
    private List<String> image;

    @Schema(description = "款式阶段")
    private String stageDictionaryDetailName;

    @Schema(description = "款式性别")
    private String sexDictionaryDetailName;

    @Schema(description = "针梭织主键")
    private String knitWovenDictionaryDetailCode;

    @Schema(description = "款式针梭织")
    private String knitWovenDictionaryDetailName;

    @Schema(description = "款式业务板块")
    private String businessPieceName;

    @Schema(description = "款式系列")
    private String seriesName;

    @Schema(description = "款式主题名称")
    private String topicName;

    @Schema(description = "故事包")
    private String storyPack;

    @Schema(description = "上市时间")
    private LocalDateTime listTime;

    @Schema(description = "颜色列表")
    private List<ModelColourGroupViewDto> colorList;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "颜色")
    private String colourDetails;

    @Schema(description = "货号和款式工序分析主键组合的参数")
    private String param;

    @Schema(description = "前端所需按钮判断的状态")
    private Integer btnsStatus;

    @Schema(description = "宽放")
    private BigDecimal timeAllowance;

    @Schema(description = "订单系数")
    private BigDecimal orderCoefficient;

    @Schema(description = "秒标准工价")
    private BigDecimal secondStandPrice;

    @Schema(description = "货号状态表主键")
    private String articleStatusId;

    @Schema(description = "图片列表")
    private List<String> imageList;

    @Schema(description = "工价总额")
    private BigDecimal sumWages;

    @Schema(description = "是否存在人机的状态")
    private Integer existRankFlag;

    @Schema(description = "是否存在人机的状态名称")
    private String existRankFlagName;

    @Schema(description = "是否存在派工的状态")
    private Integer existDispatchFlag;

    @Schema(description = "是否存在派工的状态名称")
    private String existDispatchFlagName;

    @Schema(description = "配套派工状态名称(未同步，部分同步，已同步)")
    private String matchingDispatchStatusName;

    @Schema(description = "货号状态表更新人")
    private String articleUpdateName;

    @Schema(description = "货号状态表更新时间")
    private String articleUpdateTime;

    @Schema(description = "货号分析表状态")
    private Integer articleStatus;

    @Schema(description = "货号分析表审核状态")
    private Integer articleAuditStatus;

    @Schema(description = "货号分析表审核状态名称")
    private String articleAuditStatusName;

    @Schema(description = "是否同步状态")
    private Integer syncFlag;

    @Schema(description = "是否同步状态-中文")
    private String syncFlagName;

    @Schema(description = "确认人")
    private String confirmPerson;

    @Schema(description = "确认人名称")
    private String confirmPersonName;

    @Schema(description = "确认完成时间")
    private LocalDateTime confirmTime;

    @Schema(description = "数据行颜色")
    private Integer rowColorType;

    @Schema(description = "预估工价")
    private BigDecimal estimateWages;


    @Schema(description = "套装标识")
    private String suit;

    @Schema(description = "工段列")
    private String workshopName;

    @Schema(description = "工段id")
    private String workshop;

    @Schema(description = "是否拆分按照货号推送工价(默认0:否 1:是)")
    private Boolean splitArticleNoStatus;

    @Schema(description = "是否拆分按照货号推送工价(默认0:否 1:是)")
    private String splitArticleNoStatusName;

    @Schema(description = "生产订单数量")
    private Integer orderQuantity;

    @Schema(description = "货号审核列表")
    private List<ModelAnalysisOperateAuditGetVo> auditList;

    @Schema(description = "生产货号")
    private String produceArticleNo;

    @Schema(description = "版本号")
    private Integer versionNumber;
}
