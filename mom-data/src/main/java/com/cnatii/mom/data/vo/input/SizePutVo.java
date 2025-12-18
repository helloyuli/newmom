package com.cnatii.mom.data.vo.input;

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
 * 尺码表VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "更新尺码表VO")
@AllArgsConstructor
@NoArgsConstructor
public class SizePutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "尺码主键")
    @NotBlank(message = "尺码主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "尺码名称")
    private String name;

    @Schema(description = "尺码类型")
    private String sizeType;

    @Schema(description = "尺码类型的枚举主键")
    private String sizeTypeDictId;

    @Schema(description = "排序")
    private Integer sort;

    @Schema(description = "来源")
    private String source;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "特殊码标志(0-否,1-是)")
    private Integer specialFlag;

    @Schema(description = "基码标志(0-否,1-是)")
    private Integer basicSizeFlag;

}
