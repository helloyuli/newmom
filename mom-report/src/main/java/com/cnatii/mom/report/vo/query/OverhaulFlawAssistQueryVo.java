package com.cnatii.mom.report.vo.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

/**
 * @Description: 品质管理报表VO
 * @Author: sxm
 * @Date: 2024/4/12 13:20
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "品质管理报表VO")
public class OverhaulFlawAssistQueryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "月份")
    private LocalDate month;
    @Schema(description = "日期")
    private LocalDate day;
    @Schema(description = "排序(排名默认倒叙) 1：倒序 2：升序")
    private Integer sort;
    @Schema(description = "课室编码集合")
    private List<Integer> classRoomCodeList;

    @Schema(description = "课室编码")
    private Integer classRoomCode;

    @Schema(description = "班组主键")
    private String lineId;
    @Schema(description = "检修类型")
    private Integer overhaulType;

    @Schema(description = "产线主键列表")
    private List<String> lineIdList;
}
