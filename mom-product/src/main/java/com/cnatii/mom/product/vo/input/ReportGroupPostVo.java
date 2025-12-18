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
 * 报工汇总表VO
 * </p>
 *
 * @author liyang
 * @since 2023-10-18
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增报工汇总表VO")
public class ReportGroupPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款号")
    @NotBlank(message = "款号不能为空")
    private String modelCode;

    @Schema(description = "品类主键")
    @NotBlank(message = "品类主键不能为空")
    private String styleClassifyId;

    @Schema(description = "品类-name")
    @NotBlank(message = "品类-name不能为空")
    private String styleClassifyName;

    @Schema(description = "款式基础信息颜色主键")
    @NotBlank(message = "款式基础信息颜色主键不能为空")
    private String modelColourGroupId;

    @Schema(description = "色域信息")
    @NotBlank(message = "色域信息不能为空")
    private String colourDetails;

    @Schema(description = "工序库主键")
    @NotBlank(message = "工序库主键不能为空")
    private String processLibId;

    @Schema(description = "用户主键")
    @NotBlank(message = "用户主键不能为空")
    private String userId;

    @Schema(description = "员工工号")
    private String workNo;

    @Schema(description = "用户名称")
    @NotBlank(message = "用户名称不能为空")
    private String userName;

    @Schema(description = "产线主键")
    @NotBlank(message = "产线主键不能为空")
    private String productLineId;

    @Schema(description = "挂片数量")
    @NotNull(message = "挂片数量不能为空")
    private Integer hangCount;

    @Schema(description = "累计产量")
    @NotNull(message = "累计产量不能为空")
    private Integer sumCount;

    @Schema(description = "报工数量")
    @NotNull(message = "报工数量不能为空")
    private Integer reportCount;

    @Schema(description = "审核产量")
    @NotNull(message = "审核产量不能为空")
    private Integer auditCount;

    @Schema(description = "状态:0待组长审核,1待课长审核,2审核通过,3已上传")
    @NotNull(message = "状态:0待组长审核,1待课长审核,2审核通过,3已上传不能为空")
    private Byte status;

    @Schema(description = "报工日期")
    @NotBlank(message = "报工日期不能为空")
    private String reportDate;

    @Schema(description = "创建人")
    @NotBlank(message = "创建人不能为空")
    private String creator;

    @Schema(description = "创建人名称")
    @NotBlank(message = "创建人名称不能为空")
    private String createName;

    @Schema(description = "修改人")
    @NotBlank(message = "修改人不能为空")
    private String updater;

    @Schema(description = "修改人名称")
    @NotBlank(message = "修改人名称不能为空")
    private String updateName;

}
