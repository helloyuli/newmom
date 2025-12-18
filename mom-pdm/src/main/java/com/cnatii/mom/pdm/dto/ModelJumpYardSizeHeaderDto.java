package com.cnatii.mom.pdm.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 跳码配置基础码表VO
 * </p>
 *
 * @author hucj
 * @since 2025-08-05
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "跳码配置基础码表VO")
public class ModelJumpYardSizeHeaderDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "标题")
    private String title;

    @Schema(description = "字段名")
    private String dataIndex;

    @Builder.Default
    @Schema(description = "宽度")
    private int width = 120;

    @Schema(description = "值类型")
    private String valueType;

    @Builder.Default
    @Schema(description = "下拉选项")
    private List<SelectOption> selectOptions = List.of();

    /**
     * 下拉选项
     */
    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    @Schema(description = "下拉选项")
    public static class SelectOption implements Serializable {

        @Serial
        private static final long serialVersionUID = 1L;

        @Schema(description = "显示名称")
        private String name;

        @Schema(description = "选项值")
        private String code;
    }
}
