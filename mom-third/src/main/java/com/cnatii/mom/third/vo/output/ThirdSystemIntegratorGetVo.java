package com.cnatii.mom.third.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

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
@Schema(description = "三方接口应用信息VO")
@AllArgsConstructor
@NoArgsConstructor
public class ThirdSystemIntegratorGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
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

    @Schema(description = "备注")
    private String appDesc;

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
