package com.cnatii.mom.system.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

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
@Schema(description = "接口列表VO")
public class InterfaceTabulationGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "接口列表主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "接口名称")
    private String interfaceName;

    @Schema(description = "请求方式(0:post 1:get 2:put 3.delete,数据来源：数据字典)")
    private String requestType;

    @Schema(description = "请求方式Name")
    private String requestTypeName;

    @Schema(description = "路径")
    private String interfaceRoute;

    @Schema(description = "功能描述")
    private String functionDescription;

    @Schema(description = "备注")
    private String remark;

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
