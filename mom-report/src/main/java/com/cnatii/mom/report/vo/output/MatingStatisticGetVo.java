package com.cnatii.mom.report.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 报工记录表VO
 * </p>
 *
 * @author liyang
 * @since 2023-10-18
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "报工记录表VO")
public class MatingStatisticGetVo implements Serializable {

    private static final long serialVersionUID = 1L;
    @Schema(description = "主键")
    private String id;
    @Schema(description = "款id")
    private String modelId;
    @Schema(description = "款号")
    private String modelCode;
    @Schema(description = "订单数量")
    private Integer orderNum;
    @Schema(description = "工作指令单")
    private String instructFormCode;

    @Schema(description = "详情列表")
    private transient List<ProcessInfo> detailsList;

    @Data
    @Builder
    public static class ProcessInfo {
        /**
         * 工段id
         */
        private String workshopId;
        @Schema(description = "显示标题")
        private String title;
        @Schema(description = "显示颜色")
        private String titleColor;
        @Schema(description = "总数量")
        private Integer totalNum;
        @Schema(description = "当前数量")
        private Integer currentQuantity;
//        @Schema(description = "配套比例")
//        private String currentPercentage;
//        @Schema(description = "未配套比例")
//        private String notCurrentPercentage;
    }


}
