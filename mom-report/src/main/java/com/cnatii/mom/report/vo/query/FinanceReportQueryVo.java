package com.cnatii.mom.report.vo.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * 财务报表查询条件VO
 *
 * @author WangY
 * @date 2024/09/12
 */
@Data
public class FinanceReportQueryVo {

    /**
     * 页码
     */
    @Schema(description = "页码")
    private Integer index;

    /**
     * 每页大小
     */
    @Schema(description = "每页大小")
    private Integer size;


    @Schema(description = "车间产量报表筛选月份")
    private String date;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "课室")
    private Integer classRoomCode;

    @Schema(description = "日期列表")
    private List<String> dateList;

    @Schema(description = "金额列表")
    private List<String> amountList;

    @Schema(description = "车缝过滤(0-否，1-是)")
    private Integer productFlag;

    @Schema(description = "主键列表")
    private List<String> idList;

    @Schema(description = "考勤状态(0缺勤|1出勤)")
    private Boolean attendStatus;

    @Schema(description = "工号")
    private String workNo;

    @Schema(description = "员工姓名")
    private String userName;

    @Schema(description = "产线")
    private String lineId;

}
