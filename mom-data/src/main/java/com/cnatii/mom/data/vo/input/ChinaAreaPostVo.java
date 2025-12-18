package com.cnatii.mom.data.vo.input;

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
 * 中国城市四级信息表VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-12
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增中国城市四级信息表VO")
public class ChinaAreaPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "编码", required = true)
    @NotBlank(message = "编码不能为空")
    private String code;

    @Schema(description = "名称",  required = true)
    @NotBlank(message = "名称不能为空")
    private String name;

    @Schema(description = "区域编码", required = true)
    @NotBlank(message = "区域编码不能为空")
    private String areaCode;

    @Schema(description = "区域编码", required = true)
    @NotBlank(message = "区域编码不能为空")
    private String areaName;

    @Schema(description = "城市编码",  required = true)
    @NotBlank(message = "城市编码不能为空")
    private String cityCode;

    @Schema(description = "城市名称",  required = true)
    @NotBlank(message = "城市名称不能为空")
    private String cityName;

    @Schema(description = "省编码", required = true)
    @NotBlank(message = "省编码不能为空")
    private String provinceCode;

    @Schema(description = "省名称",  required = true)
    @NotBlank(message = "省名称不能为空")
    private String provinceName;

    @Schema(description = "国家", required = true)
    @NotBlank(message = "国家不能为空")
    private String country;

    @Schema(description = "等级 1：省,2：市,3：区县,4：街道", required = true)
    @NotNull(message = "等级 1：省,2：市,3：区县,4：街道不能为空")
    private Integer level;
}
