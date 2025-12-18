package com.cnatii.mom.crop.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * 分配裁床申请对象
 *
 * @author WangY
 * @date 2023/11/11
 */
@Data
public class AllocationCropBedPostVo {

    @Schema(description = "主键列表")
    private List<String> idList;

    @Schema(description = "拉布机编码")
    private String spreaderId;

    @Schema(description = "拉布机名称")
    private String spreaderName;

    @Schema(description = "拉布计划时间区间")
    private List<String> spreaderTime;

    @Schema(description = "裁剪计划时间区间")
    private List<String> cropTime;
}
