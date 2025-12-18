package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * 裁剪计划裁次表VO
 * </p>
 *
 * @author WangY
 * @since 2023-10-10
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新裁剪计划裁次表VO")
public class CropPlanTimesPutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "裁剪计划详情表主键")
    @NotBlank(message = "裁剪计划详情表主键不能为空")
    private String id;

    @Schema(description = "裁剪计划主键")
    private String cropPlanId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "部位代码")
    private String partCode;

    @Schema(description = "工作指令单主键")
    private String instructFormId;

    @Schema(description = "工作指令单床次")
    private Integer instructFormBedNum;

    @Schema(description = "唛架批次主键")
    private String markerBatchId;

    @Schema(description = "唛架批次")
    private String markerBatchName;

    @Schema(description = "裁次")
    private Integer cropTimes;

    @Schema(description = "是否为主身面料(1-是,0-否)")
    private Boolean mainFlag;

    @Schema(description = "裁剪指令单号")
    private String cropInstructFormCode;

    @Schema(description = "裁剪指令单顺序号")
    private String cropInstructFormSort;

    @Schema(description = "唛架床次")
    private Integer markerBedNum;

    @Schema(description = "唛架长度")
    private BigDecimal markerLength;

    @Schema(description = "本次层数")
    private Integer currentStorey;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "裁剪单号")
    private String cropCode;
}
