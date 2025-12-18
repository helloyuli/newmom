package com.cnatii.mom.pdm.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

/**
 * <p>
 * 样衣流向日志VO
 * </p>
 *
 * @author hcy
 * @since 2024-06-26
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增样衣流向日志VO")
public class SampleClothingFlowLogPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "样衣流转编码")
    @NotBlank(message = "样衣流转编码不能为空")
    private String logCode;

    @Schema(description = "库位主键")
    @NotBlank(message = "库位主键不能为空")
    private String localId;

    @Schema(description = "库位代码")
    @NotBlank(message = "库位代码不能为空")
    private String localCode;

    @Schema(description = "样衣编号")
    @NotBlank(message = "样衣编号不能为空")
    private String sampleNo;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;
    /**
     * 款式code
     */
    @Schema(description = "款式code")
    private String modelCode;

    @Schema(description = "样衣流转状态 1-入库 2-出库 3-借出 4-归还")
    @NotNull(message = "样衣流转状态 1-入库 2-出库 3-借出 4-归还不能为空")
    private Integer status;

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
