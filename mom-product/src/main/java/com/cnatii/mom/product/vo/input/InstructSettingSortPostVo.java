package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 工作指令单裁款式设置VO
 * </p>
 *
 * @author fyname
 * @since 2023-11-02
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增工作指令单裁款式设置VO")
public class InstructSettingSortPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    //@NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;


    @Schema(description = "工作指令单主键")
    @NotBlank(message = "工作指令单主键不能为空")
    private String instructFormId;


    @Schema(description = "国家合并规则品牌主键")
    @NotBlank(message = "国家合并规则品牌主键为空")
    private String mergingRuleBrandId;

    @Schema(description = "品牌名称")
    @NotBlank(message = "品牌名称为空")
    private String brandName;

    @Schema(description = "手工维护,最大顺序号")
    //@NotNull(message = "手工维护,最大顺序号不能为空")
    private Integer maxNumber;


    /**
     * 唛架配比批次表主键
     */
    @Schema(description = "唛架批次id")
    private String markerPropBatchId;
    @Schema(description = "唛架批次编码")
    private String batchNo;


    @Schema(description = "布种")
    @NotBlank(message = "布种不能为空")
    private String partCode;

    @Schema(description = "最大件数")
    //@NotNull(message = "最大件数不能为空")
    private Integer maxNum;

    @Schema(description = "最小件数")
    //@NotNull(message = "最小件数不能为空")
    private Integer minNum;

    @Schema(description = "创建人")
    //@NotBlank(message = "创建人不能为空")
    private String creator;

    @Schema(description = "创建人名称")
    //@NotBlank(message = "创建人名称不能为空")
    private String createName;

    @Schema(description = "修改人")
    //@NotBlank(message = "修改人不能为空")
    private String updater;

    @Schema(description = "修改人名称")
    //@NotBlank(message = "修改人名称不能为空")
    private String updateName;

}
