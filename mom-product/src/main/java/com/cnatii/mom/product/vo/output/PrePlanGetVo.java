package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 产前计划VO
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "产前计划VO")
public class PrePlanGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "计划单号")
    private String planNo;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "品类主键")
    private String styleClassifyId;

    @Schema(description = "品类-name")
    private String styleClassifyName;

    @Schema(description = "基础数据品牌-主键")
    private String brandId;

    @Schema(description = "品牌-name")
    private String brandName;

    @Schema(description = "季度-字典表详情-name")
    private String quarterDictionaryDetailName;

    @Schema(description = "季度-字典表详情-code")
    private String quarterDictionaryDetailCode;

    @Schema(description = "封样数量")
    private Integer sealedSampleNum;

    @Schema(description = "封样完成数量")
    private Integer sealedSampleCompletedNum;

    @Schema(description = "产前样数量")
    private Integer preProductSampleNum;

    @Schema(description = "产前样完成数量")
    private Integer preProductSampleCompletedNum;

    @Schema(description = "当前进度")
    private String currentProgress;

    @Schema(description = "当前责任人")
    private String currentResponsiblePerson;

    @Schema(description = "检验结果")
    private String inspectionResults;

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

    @Schema(description = "产前计划-尺码DTO")
    private List<PrePlanSizeGetVo> prePlanSizePutVos;

    @Schema(description = "产前计划-bomDTO")
    private List<PrePlanBomGetVo> prePlanBomPutVos;

    @Schema(description = "产前计划-印绣花信息DTO")
    private List<PrePlanPrintInfoGetVo> prePlanPrintInfoPutVos;

    @Schema(description = "产前计划-计划配置DTO")
    private List<PrePlanConfGetVo> prePlanConfPutVos;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "对接人")
    private String contactPerson;

    @Schema(description = "对接人名称")
    private String contactPersonName;

    @Schema(description = "对接人名称")
    private String printInfo;

    @Schema(description = "封样预计完成时间")
    private LocalDate sealedSampleFinishDate;

    @Schema(description = "产前样预计完成时间")
    private LocalDate preProductSampleFinishDate;

    @Schema(description = "下发状态(0-未下发,1-已下发)")
    private Integer dispatchStatus;

    @Schema(description = "下发状态中文")
    private String dispatchStatusName;

    @Schema(description = "按钮类型")
    private Integer btnsStatus;
}
