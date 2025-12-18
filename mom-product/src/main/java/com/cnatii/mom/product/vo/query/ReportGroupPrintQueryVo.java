package com.cnatii.mom.product.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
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
@Schema(description = "报工汇总查询表VO")
public class ReportGroupPrintQueryVo extends CommonQueryVo implements Serializable {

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

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "色域信息")
    private String colourDetails;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "顺序号")
    private Integer printNextId;

    @Schema(description = "工序库主键")
    private String processLibId;

    @Schema(description = "工序编码")
    private String processLibCode;

    @Schema(description = "工序名")
    private String processLibName;

    @Schema(description = "工段id")
    private String workshopId;

    @Schema(description = "工段code")
    private String workshopCode;

    @Schema(description = "工段name")
    private String workshopName;

    @Schema(description = "报工类型:3 配套线外,6车缝线外,7车缝线内")
    private Byte reportType;

    @Schema(description = "用户主键")
    private String userId;

    @Schema(description = "员工工号")
    private String workNo;

    @Schema(description = "用户名称")
    private String userName;

    @Schema(description = "吊挂产线or部门主键")
    private String productLineId;

    @Schema(description = "产线名称or部门名称")
    private String lineName;

    @Schema(description = "报工数量")
    private Integer reportCount;

    @Schema(description = "报工日期")
    private String reportDate;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

}
