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
 * 报工汇总查询表VO
 * </p>
 *
 * @author LiYang
 * @since 2024-06-17
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增报工汇总查询表VO")
public class ReportGroupPrintPostVo implements Serializable {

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

    @Schema(description = "色域信息")
    @NotBlank(message = "色域信息不能为空")
    private String colourDetails;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "尺码")
    @NotBlank(message = "尺码不能为空")
    private String measures;

    @Schema(description = "顺序号")
    @NotNull(message = "顺序号不能为空")
    private Integer printNextId;

    @Schema(description = "工序库主键")
    @NotBlank(message = "工序库主键不能为空")
    private String processLibId;

    @Schema(description = "工序编码")
    @NotBlank(message = "工序编码不能为空")
    private String processLibCode;

    @Schema(description = "工序名")
    @NotBlank(message = "工序名不能为空")
    private String processLibName;

    @Schema(description = "工段id")
    @NotBlank(message = "工段id不能为空")
    private String workshopId;

    @Schema(description = "工段code")
    @NotBlank(message = "工段code不能为空")
    private String workshopCode;

    @Schema(description = "工段name")
    @NotBlank(message = "工段name不能为空")
    private String workshopName;

    @Schema(description = "报工类型:3 配套线外,6车缝线外,7车缝线内")
    @NotNull(message = "报工类型:3 配套线外,6车缝线外,7车缝线内不能为空")
    private Byte reportType;

    @Schema(description = "用户主键")
    @NotBlank(message = "用户主键不能为空")
    private String userId;

    @Schema(description = "员工工号")
    @NotBlank(message = "员工工号不能为空")
    private String workNo;

    @Schema(description = "用户名称")
    @NotBlank(message = "用户名称不能为空")
    private String userName;

    @Schema(description = "吊挂产线or部门主键")
    @NotBlank(message = "吊挂产线or部门主键不能为空")
    private String productLineId;

    @Schema(description = "产线名称or部门名称")
    @NotBlank(message = "产线名称or部门名称不能为空")
    private String lineName;

    @Schema(description = "报工数量")
    @NotNull(message = "报工数量不能为空")
    private Integer reportCount;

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
