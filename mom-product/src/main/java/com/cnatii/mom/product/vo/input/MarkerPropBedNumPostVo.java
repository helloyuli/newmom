package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 唛架配比床次尺码数量表VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增唛架配比床次尺码数量表VO")
public class MarkerPropBedNumPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String styleId;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "唛架配比表主键")
    @NotBlank(message = "唛架配比表主键不能为空")
    private String propId;

    @Schema(description = "唛架配比床次表主键")
    @NotBlank(message = "唛架配比床次表主键不能为空")
    private String propBedId;

    @Schema(description = "部位代码")
    private String partCode;

    @Schema(description = "床次")
    @NotNull(message = "床次不能为空")
    private Integer bedCode;

    @Schema(description = "尺码")
    @NotBlank(message = "尺码不能为空")
    private String measures;

    @Schema(description = "尺码的马克配比")
    @NotNull(message = "尺码的马克配比不能为空")
    private Integer sizeMaker;

    @Schema(description = "本批次当前尺码待排件数")
    private Long quality;

    @Schema(description = "下单数量")
    @NotNull(message = "下单数量不能为空")
    private Integer orderNumber;

    @Schema(description = "排版数量")
    @NotNull(message = "排版数量不能为空")
    private Integer setNumber;

    @Schema(description = "创建人")
    @NotBlank(message = "创建人不能为空")
    private String creator;

    @Schema(description = "创建人名称")
    @NotBlank(message = "创建人名称不能为空")
    private String createName;

    @Schema(description = "修改人")
    @NotBlank(message = "修改人不能为空")
    private String updater;

    @Schema(description = "修改人名称")
    @NotBlank(message = "修改人名称不能为空")
    private String updateName;

}
