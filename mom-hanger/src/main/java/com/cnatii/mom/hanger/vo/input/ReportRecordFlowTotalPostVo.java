package com.cnatii.mom.hanger.vo.input;

import com.cnatii.mom.common.product.dto.view.ReportGroupCheckViewDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 线外单件流报工表VO
 * </p>
 *
 * @author hhm
 * @since 2025-06-9
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增线外单件流报工表VO")
public class ReportRecordFlowTotalPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "派工主键")
    private String dispatchId;

    @Schema(description = "工序编码")
    private String processCode;

    @Schema(description = "报工数量")
    private Integer reportNum;

    @Schema(description = "检验类型(1-组检,2-总检)")
    private Integer checkType;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "尺码")
    private String measure;

    @Schema(description = "报工尺码明细")
    private List<SizeCount> sizeCounts;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "组检总数")
    private Integer groupCount;

    @Schema(description = "总检已报数")
    private Integer totalCheckCount;

    @Schema(description = "剩余可报数")
    private Integer remainingCount;

    /**
     * 单个尺码报工数量
     */
    @Data
    @Schema(description = "单个尺码的总检报工数量")
    public static class SizeCount {
        @Schema(description = "尺码名称，例如：L, XL")
        private String size;
        @Schema(description = "总检报工数量")
        private Integer totalCheckCount;
        @Schema(description = "剩余可报数")
        private Integer remainingCount;
    }

}
