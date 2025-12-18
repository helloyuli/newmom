package com.cnatii.mom.data.vo.output;

import com.cnatii.mom.common.data.dto.view.DataChinaAreaViewDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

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
@Schema(description = "中国城市四级信息表VO")
@AllArgsConstructor
@NoArgsConstructor
public class ChinaAreaGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "编码")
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

    @Schema(description = "子节点")
    private List<DataChinaAreaViewDto> children;
}
