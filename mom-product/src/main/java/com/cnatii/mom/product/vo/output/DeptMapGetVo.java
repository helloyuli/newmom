package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * VO
 * </p>
 *
 * @author zhuangwj
 * @since 2023-10-25
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "VO")
@AllArgsConstructor
@NoArgsConstructor
public class DeptMapGetVo implements Serializable {

    private static final long serialVersionUID = 1L;
    private String id;
    private String productLineId;
    private String productLineCode;
    private String productLineName;
    private String wageCode;
    private String wageName;
    private String tenantId;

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
