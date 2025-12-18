package com.cnatii.mom.common.report.dto.query;

import com.fasterxml.jackson.databind.node.ObjectNode;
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
public class AppProductOrderQueryDto {


    /**
     * 款号、品名
     */
    private String paramCode;

    /**
     * 工段
     */
    private String workshopCode;

    /**
     * 时间区间
     */
    private List<LocalDate> dateRange;

    /**
     * 日期
     * */
    private LocalDate dayDate;

    /**
     * 二级页面跳转参数
     */
    private ObjectNode nodeParam;

    /**
     * 标识(0:车缝WIP列 1:裁剪WIP列)
     */
    private Integer sign;
}
