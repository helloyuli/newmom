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
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * <p>
 * 研发机构薪资表VO
 * </p>
 *
 * @author zyj
 * @since 2025-09-16
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新研发机构薪资表VO")
public class AgencySalaryPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")

    private String id;
    @Schema(description = "机构编码(字典表)")
    @NotBlank(message = "机构编码不能为空")
    private String agencyCode;

    @Schema(description = "薪资类型(1固定薪资|2计件薪资)")
    @NotNull(message = "薪资类型不能为空")
    private Integer salaryType;

    @Schema(description = "固定额度")
    private BigDecimal fixedSalary;

}
