package com.cnatii.mom.pdm.vo.output;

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
 * 样衣打样管理VO
 * </p>
 *
 * @author csy
 * @since 2024-06-07
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "样衣打样管理VO")
public class PdmSampleMakingGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "打样ID")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "样衣名称")
    private String sampleName;

    @Schema(description = "创建人ID")
    private String creator;

    @Schema(description = "创建人名")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人ID")
    private String updater;

    @Schema(description = "修改人名")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;


}
