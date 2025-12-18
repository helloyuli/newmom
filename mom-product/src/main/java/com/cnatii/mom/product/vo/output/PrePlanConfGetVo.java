package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 产前计划-计划配置VO
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "产前计划-计划配置VO")
public class PrePlanConfGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "产前计划主键")
    private String planId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "是否启用(0-否,1-是)")
    private Boolean activeFlag;

    @Schema(description = "流程编码")
    private String processCode;

    @Schema(description = "流程名称")
    private String processName;

    @Schema(description = "责任人")
    private String responsiblePerson;

    @Schema(description = "责任人名称")
    private String responsiblePersonName;

    @Schema(description = "计划完成时间")
    private LocalDate planFinishDate;

    @Schema(description = "确认人")
    private String confirmPerson;

    @Schema(description = "确认人名称")
    private String confirmPersonName;

    @Schema(description = "实际完成时间")
    private LocalDate realFinishDate;

    @Schema(description = "状态(0-未完成,1-已完成)")
    private Byte status;

    @Schema(description = "状态中文名称 (0-未完成,1-已完成)")
    private String statusName;

    @Schema(description = "备注")
    private String memo;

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

    @Schema(description = "附件地址")
    private List<String> fileUrl;

    @Schema(description = "品牌-name")
    private String brandName;

    @Schema(description = "季度-字典表详情-name")
    private String quarterDictionaryDetailName;

    @Schema(description = "品类-name")
    private String styleClassifyName;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "计划单号")
    private String planNo;

    @Schema(description = "确认按钮(0-启用,1-禁用)")
    private Integer btnsStatus;

    @Schema(description = "计划类型(1-产前会前, 2-产前会)")
    private Integer processType;

    @Schema(description = "附件集合")
    private List<String> imgUrlList;

    @Schema(description = "排序")
    private Integer sort;
}
