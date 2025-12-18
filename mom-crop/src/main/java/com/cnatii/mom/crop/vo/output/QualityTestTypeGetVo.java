package com.cnatii.mom.crop.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 质检分类VO
 * </p>
 *
 * @author WangY
 * @since 2023-10-13
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "质检分类VO")
@AllArgsConstructor
@NoArgsConstructor
public class QualityTestTypeGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "质检分类主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "分类代码")
    private String code;

    @Schema(description = "分类名称")
    private String name;

    @Schema(description = "工段主键")
    private String workshopId;

    @Schema(description = "工段名称")
    private String workshopName;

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

    @Schema(description = "质检工序集合")
    private List<QualityTestProjectGetVo> testProjectGetVoList;

}
