package com.cnatii.mom.hanger.vo.output;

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
 * 吊挂跨线配置VO
 * </p>
 *
 * @author csy
 * @since 2023-10-23
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "吊挂跨线配置VO")
@AllArgsConstructor
@NoArgsConstructor
public class CrossLineGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "吊挂跨线表主键")
    private String id;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "前置产线ID")
    private String preLineId;
    @Schema(description = "前置产线-name")
    private String preLineName;

    @Schema(description = "后置产线ID")
    private String backLineId;
    @Schema(description = "后置产线-name")
    private String backLineName;

    @Schema(description = "启用状态(0:停用|1:启用)")
    private Boolean crossStatus;

    @Schema(description = "备注")
    private String remarks;


}
