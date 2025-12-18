package com.cnatii.mom.hanger.vo.input;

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
 * 吊挂完工流水表信息VO
 * </p>
 *
 * @author liyang
 * @since 2023-12-02
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增吊挂完工流水表信息VO")
public class DoneLogPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户ID")
    @NotBlank(message = "租户ID不能为空")
    private String tenantId;

    @Schema(description = "hanger_carrier主键")
    @NotBlank(message = "hanger_carrier主键不能为空")
    private String carrierId;

    @Schema(description = "衣架编号")
    @NotBlank(message = "衣架编号不能为空")
    private String carrierCode;

    @Schema(description = "当前产线id")
    @NotBlank(message = "当前产线id不能为空")
    private String currentLineId;

    @Schema(description = "产线类型")
    @NotNull(message = "产线类型不能为空")
    private Byte lineType;

    @Schema(description = "当前产线编码")
    @NotBlank(message = "当前产线编码不能为空")
    private String currentLineCode;

    @Schema(description = "当前站位")
    @NotBlank(message = "当前站位不能为空")
    private String currentStationId;

    @Schema(description = "当前站位编码")
    @NotBlank(message = "当前站位编码不能为空")
    private String currentStationCode;

    @Schema(description = "上一站")
    @NotBlank(message = "上一站不能为空")
    private String prevStationId;

    @Schema(description = "下一站")
    @NotBlank(message = "下一站不能为空")
    private String nextStationId;

    @Schema(description = "人机排位主表主键")
    @NotBlank(message = "人机排位主表主键不能为空")
    private String rankId;

    @Schema(description = "人机排位站位表主键")
    @NotBlank(message = "人机排位站位表主键不能为空")
    private String rankStationId;

    @Schema(description = "部门班组主键")
    @NotBlank(message = "部门班组主键不能为空")
    private String deptId;

    @Schema(description = "部门班组名称")
    @NotBlank(message = "部门班组名称不能为空")
    private String deptName;

    @Schema(description = "用户主键")
    @NotBlank(message = "用户主键不能为空")
    private String userId;

    @Schema(description = "员工工号")
    @NotBlank(message = "员工工号不能为空")
    private String workNo;

    @Schema(description = "用户名称")
    @NotBlank(message = "用户名称不能为空")
    private String userName;

    @Schema(description = "工序库主键")
    @NotBlank(message = "工序库主键不能为空")
    private String processLibId;

    @Schema(description = "工序编码")
    @NotBlank(message = "工序编码不能为空")
    private String processLibCode;

    @Schema(description = "工序名")
    @NotBlank(message = "工序名不能为空")
    private String processLibName;

    @Schema(description = "标准工时")
    @NotNull(message = "标准工时不能为空")
    private Integer processStandTime;

    @Schema(description = "工段id")
    @NotBlank(message = "工段id不能为空")
    private String workshopId;

    @Schema(description = "工段code")
    @NotBlank(message = "工段code不能为空")
    private String workshopCode;

    @Schema(description = "工段name")
    @NotBlank(message = "工段name不能为空")
    private String workshopName;

    @Schema(description = "工序顺序号")
    @NotNull(message = "工序顺序号不能为空")
    private Integer sortNum;

    @Schema(description = "部件主键")
    @NotBlank(message = "部件主键不能为空")
    private String componentId;

    @Schema(description = "部件代码")
    @NotBlank(message = "部件代码不能为空")
    private String componentCode;

    @Schema(description = "部件名称")
    @NotBlank(message = "部件名称不能为空")
    private String componentName;

    @Schema(description = "上一道工序主键")
    @NotBlank(message = "上一道工序主键不能为空")
    private String beforeProcessId;

    @Schema(description = "下一道工序主键")
    @NotBlank(message = "下一道工序主键不能为空")
    private String nextProcessId;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款式代码")
    @NotBlank(message = "款式代码不能为空")
    private String modelCode;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "颜色")
    @NotBlank(message = "颜色不能为空")
    private String color;

    @Schema(description = "款式部位主键")
    @NotBlank(message = "款式部位主键不能为空")
    private String modelPartId;

    @Schema(description = "款式部位编码")
    @NotBlank(message = "款式部位编码不能为空")
    private String modelPartCode;

    @Schema(description = "款式部位名称")
    @NotBlank(message = "款式部位名称不能为空")
    private String modelPartName;

    @Schema(description = "小包码ID")
    @NotBlank(message = "小包码ID不能为空")
    private String minPackageId;

    @Schema(description = "大包码ID")
//    @NotBlank(message = "大包码ID不能为空")
    private String maxPackageId;

    @Schema(description = "尺码")
    @NotBlank(message = "尺码不能为空")
    private String measures;

    @Schema(description = "裁次")
    @NotNull(message = "裁次不能为空")
    private Integer cropTimes;

    @Schema(description = "布种")
    @NotBlank(message = "布种不能为空")
    private String partCode;

    @Schema(description = "面料code")
    @NotBlank(message = "面料code不能为空")
    private String materialCode;

    @Schema(description = "面料名称")
    @NotBlank(message = "面料名称不能为空")
    private String materialName;

    @Schema(description = "品类主键")
    @NotBlank(message = "品类主键不能为空")
    private String styleClassifyId;

    @Schema(description = "品类名称")
    @NotBlank(message = "品类名称不能为空")
    private String styleClassifyName;

    @Schema(description = "床次")
    @NotNull(message = "床次不能为空")
    private Integer bedNumber;

    @Schema(description = "顺序号")
    @NotNull(message = "顺序号不能为空")
    private Integer nextId;

    @Schema(description = "包次")
    @NotNull(message = "包次不能为空")
    private String packageNumber;

    @Schema(description = "件/份")
    @NotBlank(message = "件/份不能为空")
    private String piecesCopy;

    @Schema(description = "包每次")
    @NotBlank(message = "包每次不能为空")
    private String pgNumber;

    @Schema(description = "总件数")
    @NotNull(message = "总件数不能为空")
    private Integer number;

    @Schema(description = "床次顺序号")
    @NotNull(message = "床次顺序号不能为空")
    private Integer sort;

    @Schema(description = "编码")
    @NotBlank(message = "编码不能为空")
    private String code;

    @Schema(description = "完成数量")
    @NotNull(message = "完成数量不能为空")
    private Integer doneCount;

    @Schema(description = "完成日期")
    @NotBlank(message = "完成日期不能为空")
    private String doneDate;

    @Schema(description = "备注")
    @NotBlank(message = "备注不能为空")
    private String remarks;

    @Schema(description = "吊挂品牌(默认:INA)(字典code)")
    @NotBlank(message = "吊挂品牌(默认:INA)(字典code)不能为空")
    private String hangerBrandCode;

    @Schema(description = "吊挂品牌(默认:INA)(字典name)")
    @NotBlank(message = "吊挂品牌(默认:INA)(字典name)不能为空")
    private String hangerBrandName;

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

    @Schema(description = "单件流ID")
    private String singleFlowId;

    @Schema(description = "单件流code")
    private String singleFlowCode;
}
