package com.cnatii.mom.data.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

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
@Schema(description = "合并规则(品牌国家)表VO")
public class MergingRuleCountryGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "品牌国家关联合并主键")
    private String id;
    private String tenantId;

    @Schema(description = "合并规则品牌表主键")
    private String mergingRuleBrandId;

    @Schema(description = "国家id")
    private String countryId;

    @Schema(description = "国家代码")
    private String countryCode;

    @Schema(description = "国家名称")
    private String countryName;

    @Schema(description = "排序")
    private Integer sort;


}
