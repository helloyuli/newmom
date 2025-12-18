package com.cnatii.mom.hanger.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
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
@Schema(description = "吊挂产线管理VO")
@AllArgsConstructor
@NoArgsConstructor
public class LineGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "吊挂产线表主键")
    private String id;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "产线编号")
    private String lineCode;

    @Schema(description = "产线名称")
    private String lineName;

    @Schema(description = "产线状态(0:未启用|默认1:已启用)")
    private Boolean lineStatus;
    @Schema(description = "产线状态-name")
    private String lineStatusName;

    @Schema(description = "部门班组拼接(1,2,3)")
    private String deptId;

    @Schema(description = "部门班组拼接(1,2,3)")
    private String deptName;

    @Schema(description = "产线课长ID")
    private String sectionChiefId;

    @Schema(description = "产线课长name")
    private String sectionChiefName;

    @Schema(description = "产线负责CIID")
    private String sectionCiId;

    @Schema(description = "产线负责CIName")
    private String sectionCiName;

    @Schema(description = "产线负责CIID列表")
    private List<String> sectionCiIdList;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "顺序号")
    private Integer sortNum;

    @Schema(description = "科室编号(来源:数据字典)")
    private String departmentCode;

    @Schema(description = "科室Name(来源:数据字典)")
    private String departmentCodeName;

    @Schema(description = "计划显示(0:否 1:是)")
    private Boolean displayFlag;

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


    @Schema(description = "吊挂产线班组")
    private List<LineDeptGetVo> lineDeptList;

}
