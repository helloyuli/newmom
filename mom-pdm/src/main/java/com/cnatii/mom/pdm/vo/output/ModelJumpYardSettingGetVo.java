package com.cnatii.mom.pdm.vo.output;

import com.cnatii.mom.pdm.dto.ModelJumpYardSizeHeaderDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 跳码配置主表VO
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
@Schema(description = "跳码配置主表VO")
public class ModelJumpYardSettingGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String jumpYardId;

    @Schema(description = "基础尺码ID")
    private String baseSizeId;

    @Schema(description = "基础尺码label")
    private String baseSizeLabel;

    @Schema(description = "基础尺码下拉选项")
    private List<SelectOption> baseSizeSelectOption;

    @Schema(description = "跳码基础码-尺码表头")
    private List<ModelJumpYardSizeHeaderDto> columns;

    @Builder.Default
    @Schema(description = "扁平化key-value格式尺码数据行")
    private List<Map<String, Object>> dataRows = List.of();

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
