package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 款式信息-派工VO
 * </p>
 *
 * @author leon
 * @since 2023-10-13
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "款式信息-派工VO")
@AllArgsConstructor
@NoArgsConstructor
public class ModelDispatchGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式基础信息主键")
    private String modelId;

    @Schema(description = "工序库主键")
    private String processLibId;

    @Schema(description = "派工人id,多个逗号隔开")
    private String userIds;

    @Schema(description = "派工人name,多个逗号隔开")
    private String userNames;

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


}
