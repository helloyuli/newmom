package com.cnatii.mom.report.vo.query;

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
 * 裁剪指令床次表VO
 * </p>
 *
 * @author WangY
 * @since 2023-11-04
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "裁剪指令床次表VO")
public class MatingStatisticQueryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "页码")
    private Integer index;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "0全部;1未完成;99已完成")
    private Integer state;

    @Schema(description = "季度-字典表详情-code")
    private String quarterDictionaryDetailCode;

    @Schema(description = "基础数据品牌-主键")
    private String brandId;
}
