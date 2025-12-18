package com.cnatii.mom.crop.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 裁片超市区域库位VO
 * </p>
 *
 * @author csy
 * @since 2023-10-12
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "裁片超市区域库位VO")
@AllArgsConstructor
@NoArgsConstructor
public class SupermarketRegionLocationGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "区域名称")
    private String name;

    @Schema(description = "区域下所有库位")
    private List<SupermarketLocationCbGetVo> children;
}
