package com.cnatii.mom.report.vo.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.time.LocalDate;
import java.util.List;

/**
 * @Description:
 * @Author: sxm
 * @Date: 2024/4/24 15:32
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "查询条件对象")
public class ReportCommonQueryVo {
    @Schema(description = "课室")
    private Integer classRoomCode;
    @Schema(description = "款号")
    private String modelCode;
    @Schema(description = "款式主键")
    private String modelId;
    @Schema(description = "货号")
    private String articleNo;
    @Schema(description = "班组主键")
    private String lineId;
    @Schema(description = "尺码")
    private String size;
    @Schema(description = "开始至结束日期集合")
    private List<LocalDate> dateList;
    @Schema(description = "日期")
    private LocalDate date;

    @Schema(description = "品牌主键")
    private String brandId;

    @Schema(description = "季度")
    private String quarter;
    @Schema(description = "品牌")
    private String brandName;

    @Schema(description = "周开始至结束日期集合")
    private List<String> weeksDateList;

    @Schema(description = "课室代码列表")
    private List<Integer> classRoomCodeList;

    @Schema(description = "班组主键列表")
    private List<String> lineIdList;

    @Schema(description = "季度列表")
    private List<String> brandIdList;
    @Schema(description = "季度列表")
    private List<String> quarterDictionaryDetailCodeList;

    @Schema(description = "尺码")
    private String measure;

    @Schema(description = "月报表时间")
    private String monthDate;

    @Schema(description = "组别id集合")
    private List<String> deptIdList;
}
