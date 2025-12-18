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
 * 配套线外报工记录表VO
 * </p>
 *
 * @author liyang
 * @since 2024-05-10
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增配套线外报工记录表VO")
public class ReportRecordCropPostVo implements Serializable {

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

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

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

    @Schema(description = "报工类型:1 裁剪车间验片,2 印绣花验片,3 配套线外,4 编号报工,5 分包报工, 6车缝线外")
    @NotNull(message = "报工类型:1 裁剪车间验片,2 印绣花验片,3 配套线外,4 编号报工,5 分包报工, 6车缝线外不能为空")
    private Byte reportType;

    @Schema(description = "吊挂产线主键")
    @NotBlank(message = "吊挂产线主键不能为空")
    private String productLineId;

    @Schema(description = "用户主键")
    @NotBlank(message = "用户主键不能为空")
    private String userId;

    @Schema(description = "部门id")
    @NotBlank(message = "部门id不能为空")
    private String deptId;

    @Schema(description = "员工工号")
    @NotBlank(message = "员工工号不能为空")
    private String workNo;

    @Schema(description = "用户名称")
    @NotBlank(message = "用户名称不能为空")
    private String userName;

    @Schema(description = "床次")
    @NotNull(message = "床次不能为空")
    private Integer bedNumber;

    @Schema(description = "款式部位编码")
    @NotBlank(message = "款式部位编码不能为空")
    private String modelPartCode;

    @Schema(description = "款式部位名称")
    @NotBlank(message = "款式部位名称不能为空")
    private String modelPartName;

    @Schema(description = "包次id")
    @NotBlank(message = "包次id不能为空")
    private String printId;
    private String instructFormId;

    @Schema(description = "裁次")
    @NotNull(message = "裁次不能为空")
    private Integer printCropTimes;

    @Schema(description = "布种")
    @NotBlank(message = "布种不能为空")
    private String printPartCode;

    @Schema(description = "顺序号")
    @NotNull(message = "顺序号不能为空")
    private Integer printNextId;

    @Schema(description = "包次")
    @NotBlank(message = "包次不能为空")
    private String printPackageNumber;

    @Schema(description = "件数")
    @NotNull(message = "件数不能为空")
    private Integer printNumber;

    @Schema(description = "件/ 份")
    @NotBlank(message = "件/ 份不能为空")
    private String printPiecesCopy;

    @Schema(description = "包每次")
    @NotBlank(message = "包每次不能为空")
    private String printPgNumber;

    @Schema(description = "流转方向")
    @NotBlank(message = "流转方向不能为空")
    private String printFlowDirection;

    @Schema(description = "床次顺序号")
    @NotNull(message = "床次顺序号不能为空")
    private Integer printSort;

    @Schema(description = "编码")
    @NotBlank(message = "编码不能为空")
    private String printCode;

    @Schema(description = "包的唯一性:由mom_crop. crop_instruct_form_print表instruct_form_id,bed_number,next_id,model_part_id字段组成")
    @NotBlank(message = "包的唯一性:由mom_crop. crop_instruct_form_print表instruct_form_id,bed_number,next_id,model_part_id字段组成不能为空")
    private String bagUnique;

    @Schema(description = "包类型:1小包次,2裁片部件包")
    @NotNull(message = "包类型:1小包次,2裁片部件包不能为空")
    private Byte bagType;

    @Schema(description = "尺码")
    @NotBlank(message = "尺码不能为空")
    private String measures;

    @Schema(description = "报工数量")
    @NotNull(message = "报工数量不能为空")
    private Integer reportCount;

    @Schema(description = "报工日期")
    @NotBlank(message = "报工日期不能为空")
    private String reportDate;

    @Schema(description = "裁剪单号")
    @NotBlank(message = "裁剪单号不能为空")
    private String cropCode;

    @Schema(description = "审核状态: 0未审核,1审核成功")
    @NotNull(message = "审核状态: 0未审核,1审核成功不能为空")
    private Integer auditStatus;

    @Schema(description = "工序完成状态: 0未完成,1已完成")
    @NotNull(message = "工序完成状态: 0未完成,1已完成不能为空")
    private Byte finished;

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
