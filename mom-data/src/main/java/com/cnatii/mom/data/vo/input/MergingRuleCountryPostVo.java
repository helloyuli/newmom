package com.cnatii.mom.data.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

/**
 * <p>
 * 合并规则(品牌国家)表VO
 * </p>
 *
 * @author hcy
 * @since 2023-11-02
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增合并规则(品牌国家)表VO")
public class MergingRuleCountryPostVo implements Serializable {

    private static final long serialVersionUID = 1L;
    private String tenantId;

    @Schema(description = "合并规则品牌表主键")
    @NotBlank(message = "合并规则品牌表主键不能为空")
    private String mergingRuleBrandId;

    @Schema(description = "国家id")
    @NotBlank(message = "国家id不能为空")
    private String countryId;

    @Schema(description = "国家代码")
    @NotBlank(message = "国家代码不能为空")
    private String countryCode;

    @Schema(description = "国家名称")
    @NotBlank(message = "国家名称不能为空")
    private String countryName;

    @Schema(description = "排序")
    @NotNull(message = "排序不能为空")
    private Integer sort;

}
