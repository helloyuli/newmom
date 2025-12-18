package com.cnatii.mom.system.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * <p>
 * 接口列表VO
 * </p>
 *
 * @author lfh
 * @since 2024-09-24
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新接口列表VO")
public class InterfaceTabulationPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "接口列表主键")
    @NotBlank(message = "接口列表主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "接口名称")
    @NotBlank(message = "接口列表主键不能为空")
    private String interfaceName;

    @Schema(description = "请求方式(0:post 1:get 2:put 3.delete,数据来源：数据字典)")
    @NotBlank(message = "请求方式不能为空")
    private String requestType;

    @Schema(description = "路径")
    @NotBlank(message = "路径不能为空")
    private String interfaceRoute;

    @Schema(description = "功能描述")
    private String functionDescription;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

}
