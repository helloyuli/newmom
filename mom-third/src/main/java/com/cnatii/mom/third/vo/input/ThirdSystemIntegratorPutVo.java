package com.cnatii.mom.third.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 三方接口应用信息VO
 * </p>
 *
 * @author fyname
 * @since 2023-09-21
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新三方接口应用信息VO")
public class ThirdSystemIntegratorPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @NotNull(message = "主键不能为空")
    private Integer id;

    @Schema(description = "租户编码")
    private String tenantId;

    @Schema(description = "应用名称")
    private String appName;

    @Schema(description = "应用地址")
    private String appHost;

    /**
     * appId
     */
    private String appId;
    /**
     * appKey
     */
    private String appKey;
    /**
     * appSecret
     */
    private String appSecret;

    @Schema(description = "备注")
    private String appDesc;

}
