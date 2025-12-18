package com.cnatii.mom.data.vo.output;

import com.cnatii.mom.common.data.dto.view.DataMergingRuleCountryViewDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 合并规则品牌表VO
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
@Schema(description = "合并规则品牌表VO")
public class MergingRuleBrandGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "品牌国家关联合并主键")
    private String id;

    @Schema(description = "品牌国家关联合并主键")
    private String mergingRuleBrandId;

    private String tenantId;

    @Schema(description = "品牌id")
    private String brandId;

    @Schema(description = "品牌代码")
    private String brandCode;

    @Schema(description = "品牌名称")
    private String brandName;

    @Schema(description = "国家列表name拼接(中国、其他国家)")
    private String countryName;

    @Schema(description = "国家列表id列表")
    private List<String> countryIdList;

    @Schema(description = "合并规则(品牌国家)列表")
    private List<MergingRuleCountryGetVo> mergingRuleCountryList;
}
