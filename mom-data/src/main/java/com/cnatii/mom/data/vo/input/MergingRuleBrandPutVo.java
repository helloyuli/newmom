package com.cnatii.mom.data.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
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
@Schema(description = "更新合并规则品牌表VO")
public class MergingRuleBrandPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "品牌国家关联合并主键")
    @NotBlank(message = "品牌国家关联合并主键不能为空")
    private String id;
    private String tenantId;

    @Schema(description = "品牌id")
    private String brandId;

    @Schema(description = "品牌代码")
    private String brandCode;

    @Schema(description = "品牌名称")
    private String brandName;

    @Schema(description = "国家id列表")
    private List<String> countryIdList;

    @Schema(description = "国家名称列表")
    private List<String> countryNameList;

}
