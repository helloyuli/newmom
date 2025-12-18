package com.cnatii.mom.report.vo.query;

import com.fasterxml.jackson.databind.node.ObjectNode;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

/**
 * 在产订单报表查询对象
 *
 * @author WangY
 * @date 2024/04/25
 */
@Data
public class AppProductOrderQueryVo {

    @Schema(description = "款号、品名")
    private String paramCode;

    @Schema(description = "工段")
    private String workshopCode;

    @Schema(description = "时间区间")
    private List<LocalDate> dateRange;

    @Schema(description = "日期")
    private LocalDate dayDate;

    @Schema(description = "二级页面跳转参数")
    private ObjectNode nodeParam;

    @Schema(description = "标识(0:车缝WIP列 1:裁剪WIP列)")
    private Integer sign;
}
