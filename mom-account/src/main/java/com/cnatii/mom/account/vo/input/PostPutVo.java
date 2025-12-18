package com.cnatii.mom.account.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 岗位VO
 * </p>
 *
 * @author liyang
 * @since 2023-09-11
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新岗位VO")
public class PostPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "岗位序号", required = true)
    @NotBlank(message = "岗位序号不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "岗位名称", required = true)
    @NotBlank(message = "岗位名称不能为空")
    private String name;

    @Schema(description = "机构编码")
    private String agencyCode;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "修改人")
    private String updater;

}
