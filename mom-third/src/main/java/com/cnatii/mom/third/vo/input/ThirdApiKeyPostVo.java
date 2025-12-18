package com.cnatii.mom.third.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 三方API密钥表VO
 * </p>
 *
 * @author WangY
 * @since 2025-01-07
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增三方API密钥表VO")
public class ThirdApiKeyPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "应用名称")
    private String appName;

    @Schema(description = "状态")
    private Integer status;

    @Schema(description = "备注")
    private String remark;


}
