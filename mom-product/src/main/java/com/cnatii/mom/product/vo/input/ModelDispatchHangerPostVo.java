package com.cnatii.mom.product.vo.input;

import com.cnatii.mom.product.vo.output.ModelDispatchHangerGetVo;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 款式信息-车缝派工VO
 * </p>
 *
 * @author LiYang
 * @since 2024-06-12
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增款式信息-车缝派工VO")
public class ModelDispatchHangerPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式基础信息主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "工序主键")
    private String processId;

    @Schema(description = "工序代码")
    private String processCode;

    @Schema(description = "工序名称")
    private String processName;

    @Schema(description = "派工人id,多个逗号隔开")
    private String userIds;

    @Schema(description = "派工人name,多个逗号隔开")
    private String userNames;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "产线id")
    private String lineId;

    @Schema(description = "产线名称")
    private String lineName;

    @Schema(description = "复制货号")
    private String copyArticleNo;

    @Schema(description = "当前派工列表")
    private List<ModelDispatchHangerGetVo> currentList;
}
