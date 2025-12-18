package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * 公共工段回显对象
 *
 * @author WangY
 * @date 2025/03/31
 */
@Data
public class CommonWorkshopGetVo {

    @Schema(description = "工段ID")
    private String workshopId;

    @Schema(description = "工段编码")
    private String workshopCode;

    @Schema(description = "工段名称")
    private String workshopName;

    @Schema(description = "工段负责人下拉")
    private List<CommonOwnerGetVo> ownerList;
}
