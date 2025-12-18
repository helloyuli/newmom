package com.cnatii.mom.crop.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 裁片超市VO
 * </p>
 *
 * @author csy
 * @since 2023-10-26
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "裁片超市VO")
@AllArgsConstructor
@NoArgsConstructor
public class SupermarketInOutGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "季度-字典表详情-name")
    private String quarterDictionaryDetailName;

    @Schema(description = "阶段-字典表详情-name")
    private String stageDictionaryDetailName;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "布种")
    private String partCode;

    @Schema(description = "顺序号")
    private Integer nextId;

    @Schema(description = "款式部位主键")
    private String modelPartId;

    @Schema(description = "款式部位名称")
    private String modelPartName;

    @Schema(description = "计划件数")
    private Integer planNum;

    @Schema(description = "入库件数")
    private Integer inNumber;

    @Schema(description = "出库件数")
    private Integer outNumber;

    @Schema(description = "库存数")
    private Integer stockNum;

    @Schema(description = "入库时间")
    private LocalDateTime createTime;

    @Schema(description = "是否出库")
    private String isOutName;

    @Schema(description = "出库时间")
    private LocalDate outTime;

    @Schema(description = "配送员")
    private String createName;

    @Schema(description = "时间区间")
    private List<String> createTimeList;

    @Schema(description = "当日入库件数")
    private Integer todayInNum;
}
