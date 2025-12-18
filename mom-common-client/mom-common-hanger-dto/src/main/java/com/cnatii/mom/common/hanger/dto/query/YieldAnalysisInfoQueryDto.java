package com.cnatii.mom.common.hanger.dto.query;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

/**
 * @Description: 产量明细管理报表
 * @Author: sxm
 * @Date: 2024/4/12 13:20
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class YieldAnalysisInfoQueryDto implements Serializable {
    private LocalDate year;
    private LocalDate month;
    private LocalDate day;
    private List<Integer> classRoomCodeList;
    private String modelId;
    private Integer sort;
    private List<String> lineIdList;
}
