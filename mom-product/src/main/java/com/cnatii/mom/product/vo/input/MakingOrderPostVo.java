package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 生产制单表VO
 * </p>
 *
 * @author hucj
 * @since 2025-11-04
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增生产制单表VO")
public class MakingOrderPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "制单号")
    @NotBlank(message = "制单号不能为空")
    private String makingNumber;

    @Schema(description = "生产订单号")
    @NotBlank(message = "生产订单号不能为空")
    private String productionNumber;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款式编码")
    @NotBlank(message = "款式编码不能为空")
    private String modelCode;

    @Schema(description = "品类主键")
    @NotBlank(message = "品类主键不能为空")
    private String styleClassifyId;

    @Schema(description = "品类-name")
    @NotBlank(message = "品类-name不能为空")
    private String styleClassifyName;

    @Schema(description = "阶段-字典表详情-name")
    @NotBlank(message = "阶段-字典表详情-name不能为空")
    private String stageDictionaryDetailName;

    @Schema(description = "阶段-字典表详情-code")
    @NotBlank(message = "阶段-字典表详情-code不能为空")
    private String stageDictionaryDetailCode;

    @Schema(description = "国家代码")
    @NotBlank(message = "国家代码不能为空")
    private String countryCode;

    @Schema(description = "国家名称")
    @NotBlank(message = "国家名称不能为空")
    private String countryName;

    @Schema(description = "订单数量")
    @NotNull(message = "订单数量不能为空")
    private Integer orderQuantity;

    @Schema(description = "工序版本")
    @NotBlank(message = "工序版本不能为空")
    private String processVersion;

    @Schema(description = "货号集合")
    @NotBlank(message = "货号集合不能为空")
    private String articleNo;

    @Schema(description = "基础数据品牌-主键")
    @NotBlank(message = "基础数据品牌-主键不能为空")
    private String brandId;

    @Schema(description = "品牌-name")
    @NotBlank(message = "品牌-name不能为空")
    private String brandName;

    @Schema(description = "季度-字典表详情-name")
    @NotBlank(message = "季度-字典表详情-name不能为空")
    private String quarterDictionaryDetailName;

    @Schema(description = "季度-字典表详情-code")
    @NotBlank(message = "季度-字典表详情-code不能为空")
    private String quarterDictionaryDetailCode;

    @Schema(description = "同步状态 0-未同步 1-已同步")
    private Integer syncStatus;

    @Schema(description = "同步时间")
    private java.time.LocalDateTime syncTime;

}
