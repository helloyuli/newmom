package com.cnatii.mom.data.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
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
@Schema(description = "更新中国城市四级信息表VO")
public class ChinaAreaPutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @NotBlank(message = "主键不能为空")
    private String id;

    @Schema(description = "编码", required = true)
    private String code;

    @Schema(description = "名称")
    private String name;

    @Schema(description = "区域编码")
    private String areaCode;

    @Schema(description = "区域编码")
    private String areaName;

    @Schema(description = "城市编码")
    private String cityCode;

    @Schema(description = "城市名称")
    private String cityName;

    @Schema(description = "省编码")
    private String provinceCode;

    @Schema(description = "省名称")
    private String provinceName;

    @Schema(description = "国家")
    private String country;

    @Schema(description = "等级 1：省,2：市,3：区县,4：街道")
    private Integer level;

}
