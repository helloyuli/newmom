package com.cnatii.mom.pdm.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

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
@Schema(description = "新增样衣借出表VO")
public class SampleClothingLoanPostVo implements Serializable {

    private static final long serialVersionUID = 1L;



//    @Schema(description = "库位主键")
//    @NotBlank(message = "库位主键不能为空")
//    private String localId;
//
//    @Schema(description = "库位代码")
//    private String localCode;

    @Schema(description = "样衣编号")
    @NotBlank(message = "样衣编号不能为空")
    private String sampleNo;

//    @Schema(description = "款式主键")
//    @NotBlank(message = "款式主键不能为空")
//    private String modelId;

    /**
     * 款式code
     */
//    @Schema(description = "款式code")
//    private String modelCode;

//    @Schema(description = "归还时间")
//    private LocalDate returnTime;

    @Schema(description = "借出人id")
    @NotBlank(message = "借出人id不能为空")
    private String loanPersonId;

//    @Schema(description = "借出人姓名")
//    private String loanPersonName;

//    @Schema(description = "借出状态 0-借入 1-归还 2-借出")
//    private Integer loanStatus;

}
