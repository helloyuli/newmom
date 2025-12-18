package com.cnatii.mom.pdm.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 跳码配置基础码详情表VO
 * </p>
 *
 * @author hucj
 * @since 2025-08-07
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新跳码配置基础码详情表VO")
public class ModelJumpYardSizeDetailPutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @NotBlank(message = "主键不能为空")
    private String id;

    @Schema(description = "跳码主表ID")
    private String jumpYardId;

    @Schema(description = "跳码基础尺码主键")
    private String jumpYardSizeId;

    @Schema(description = "尺码")
    private String sizeLabel;

    @Schema(description = "尺码数据")
    private String sizeData;

    @Schema(description = "尺码类型：1-正常尺码 2-基础尺码")
    private Integer sizeType;

    @Schema(description = "排序号")
    private Integer sortNum;

}
