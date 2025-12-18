package com.cnatii.mom.hanger.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * <p>
 * 入库规则VO
 * </p>
 *
 * @author lfh
 * @since 2024-03-11
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "入库规则VO")
public class RulesGetVo {
    private static final long serialVersionUID = 1L;

    @Schema(description = "规则字段名称")
    private String id;

    @Schema(description = "规则中文名称")
    private String name;
}
