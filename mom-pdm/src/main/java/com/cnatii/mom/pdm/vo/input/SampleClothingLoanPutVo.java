package com.cnatii.mom.pdm.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * <p>
 * 样衣借出表VO
 * </p>
 *
 * @author hcy
 * @since 2024-06-28
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新样衣借出表VO")
public class SampleClothingLoanPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @NotBlank(message = "主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "库位主键")
    private String localId;

    @Schema(description = "库位代码")
    private String localCode;

    @Schema(description = "样衣编号")
    private String sampleNo;

    @Schema(description = "款式主键")
    private String modelId;

    /**
     * 款式code
     */
    private String modelCode;

    @Schema(description = "归还时间")
    private LocalDate returnTime;

    @Schema(description = "借出人id")
    private String loanPersonId;

    @Schema(description = "借出人姓名")
    private String loanPersonName;

    @Schema(description = "借出状态 0-借入 1-归还 2-借出")
    private Integer loanStatus;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

}
