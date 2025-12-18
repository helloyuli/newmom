package com.cnatii.mom.report.vo.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

/**
 * @Description: 产量明细管理报表VO
 * @Author: sxm
 * @Date: 2024/4/12 13:20
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "产量明细管理报表VO")
public class YieldAnalysisInfoQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "年度")
    private LocalDate year;

    @Schema(description = "月份")
    private LocalDate month;

    @Schema(description = "日期")
    private LocalDate day;
    @Schema(description = "排序(排名默认倒叙) 1：倒序 2：升序")
    private Integer sort;
    @Schema(description = "课室编码集合")
    private List<Integer> classRoomCodeList;

    @Schema(description = "班组主键集合")
    private List<String> lineIdList;

    @Schema(description = "款式主键")
    private String modelId;

}
