package com.cnatii.mom.system.vo.output;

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
 * 应用接口白名单VO
 * </p>
 *
 * @author csy
 * @since 2023-09-20
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "应用接口白名单VO")
@AllArgsConstructor
@NoArgsConstructor
public class AppWhiteGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "白名单主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "应用授权ID")
    private String authorizeId;

    @Schema(description = "接口名称")
    private String interName;

    @Schema(description = "接口URL")
    private String interUrl;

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
