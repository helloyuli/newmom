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
import java.util.List;

/**
 * <p>
 * 吊挂产线管理VO
 * </p>
 *
 * @author csy
 * @since 2023-10-23
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增吊挂产线管理VO")
public class LinePostVo implements Serializable {

    private static final long serialVersionUID = 1L;


    @Schema(description = "产线编号")
    @NotBlank(message = "产线编号不能为空")
    private String lineCode;

    @Schema(description = "产线名称")
    @NotBlank(message = "产线名称不能为空")
    private String lineName;

    @Schema(description = "产线状态(0:未启用|默认1:已启用)")
    @NotNull(message = "产线状态(0:未启用|默认1:已启用)不能为空")
    private Boolean lineStatus;

//    @Schema(description = "部门班组拼接(1,2,3)")
//    @NotBlank(message = "部门班组ID不能为空")
//    private String deptId;


    @Schema(description = "产线课长ID")
    private String sectionChiefId;

    @Schema(description = "负责CIID列表")
    private List<String> sectionCiIdList;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "顺序号")
    private Integer sortNum;

    @Schema(description = "科室编号(来源:数据字典)")
    private String departmentCode;

    @Schema(description = "计划显示(0:否 1:是)")
    private Boolean displayFlag;

    @Schema(description = "吊挂产线部门")
    @NotNull(message = "吊挂产线部门不能为空")
    private List<LineDeptPostVo> lineDeptList;
}
