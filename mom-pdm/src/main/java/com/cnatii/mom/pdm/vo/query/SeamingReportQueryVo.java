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
import java.util.List;

/**
 * <p>
 * 缝制报工表VO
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
@Schema(description = "缝制报工表VO")
public class SeamingReportQueryVo extends CommonQueryVo implements Serializable {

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

    @Schema(description = "款式id")
    private String modelId;

    @Schema(description = "款式编码")
    private String modelCode;

    @Schema(description = "款条码主键")
    private String modelBarcodeId;

    @Schema(description = "款条码主键")
    private List<String> modelBarcodeIdList;

    @Schema(description = "款式样衣码编号")
    private String modelSampleNo;

    @Schema(description = "打样任务id")
    private String sampleingTaskId;

    @Schema(description = "套装标识")
    private String suit;

    @Schema(description = "领料表id")
    private String pickMaterialId;

    @Schema(description = "报工人id")
    private String reportPersonId;

    @Schema(description = "报工人名称")
    private String reportPersonName;

    @Schema(description = "报工数量")
    private Integer reportNum;

    @Schema(description = "报工审核状态(0-待审核,1-审核通过,2-审核不通过)")
    private Byte reportStatus;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "报工时间", example = "[2021-08-20,2021-08-20]")
    private List<LocalDate> reportDateList;

    @Schema(description = "报工状态(0-未完成 1-已完成)")
    private Integer reportCompletedStatus;

    @Schema(description = "查询细码订单数量(0-否|1-是)")
    private Boolean detailSizeStatus;

    /**
     * 复版(0-否 1-是)
     */
    @Schema(description = "复版(0-否 1-是)")
    private Boolean repeatType;

    @Schema(description = "季度-字典表详情-code")
    private String quarterDictionaryDetailCode;

    @Schema(description = "阶段-字典表详情-code")
    private String stageDictionaryDetailCode;

    @Schema(description = "品牌id")
    private String brandId;

    @Schema(description = "品类id")
    private String styleClassifyId;

    @Schema(description = "报工人名称 (模糊匹配)")
    private String likeReportPersonName;

}
