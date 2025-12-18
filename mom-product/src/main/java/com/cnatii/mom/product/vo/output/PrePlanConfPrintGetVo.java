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
 * 产前任务-菲票表VO
 * </p>
 *
 * @author lfh
 * @since 2024-10-17
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = " 产前任务-菲票表VO")
public class PrePlanConfPrintGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "产前计划主键")
    private String planId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "计划尺码主键")
    private String planSizeId;

    @Schema(description = "产前任务主键")
    private String jobId;

    @Schema(description = "流程编码")
    private String processCode;

    @Schema(description = "流程名称")
    private String processName;

    @Schema(description = "打印次数")
    private Integer printNum;

    @Schema(description = "数量")
    private Integer quantity;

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

    @Schema(description = "是否报工完成(0-否,1-是)")
    private Integer finishFlag;

    @Schema(description = "尺码")
    private String measure;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "季度")
    private String quarterDictionaryDetailName;

    @Schema(description = "品牌")
    private String brandName;

    @Schema(description = "二维码编码")
    private String qrCode;

    @Schema(description = "任务单号")
    private String jobNo;

    @Schema(description = "计划完成时间")
    private LocalDate planFinishDate;

    @Schema(description = "完成数量")
    private Integer finishCount;

    @Schema(description = "图片列表")
    private List<String> imageUrlList;
}
