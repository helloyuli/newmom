package com.cnatii.mom.pdm.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * <p>
 * 款式消息消费表VO
 * </p>
 *
 * @author WangY
 * @since 2024-07-08
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增款式消息消费表VO")
public class ModelMessageConsumptionPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "消息父主键")
    @NotBlank(message = "消息父主键不能为空")
    private String messagePidId;

    @Schema(description = "消费者主键")
    @NotBlank(message = "消费者主键不能为空")
    private String consumerId;

    @Schema(description = "消费者名称")
    @NotBlank(message = "消费者名称不能为空")
    private String consumerName;

    @Schema(description = "状态(0-未读,1-已读)")
    @NotNull(message = "状态(0-未读,1-已读)不能为空")
    private Integer status;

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
