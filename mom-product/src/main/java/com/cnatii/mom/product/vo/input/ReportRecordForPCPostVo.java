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
 * 报工记录表VO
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
@Schema(description = "新增报工记录表VO")
public class ReportRecordForPCPostVo implements Serializable {

    private static final long serialVersionUID = 1L;


    @Schema(description = "报工主键")
    @NotBlank(message = "主键不能为空")
    private String id;

    @Schema(description = "报工日期")
    @NotBlank(message = "报工日期不能为空")
    private String reportDate;

    @Schema(description = "用户主键")
    @NotBlank(message = "用户主键不能为空")
    private String userId;

    @Schema(description = "报工数量")
    @NotNull(message = "报工数量不能为空")
    private Integer reportCount;

    @Schema(description = "产线id")
    private String productLineId;

    @Schema(description = "工序编码")
    private String processLibCode;

    @Schema(description = "工序名")
    private String processLibName;
    @Schema(description = "审核状态（：0-待审核，1-已审核）")
    private Integer auditStatus;

    @Schema(description = "部门id")
    private String productDeptId;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "报工id")
    private String reportRecordCropId;

    @Schema(description = "顺序号")
    private Integer printNextId;

    @Schema(description = "款式id")
    private String modelId;

    @Schema(description = "尺码")
    private String measures;

}
