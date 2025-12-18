package com.cnatii.mom.crop.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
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
@Schema(description = "配套交接裁片车扫码返回")
public class SupermarketMatingDeliverGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "裁片车id")
    private String carId;

    @Schema(description = "裁片车name")
    private String carCode;

    @Schema(description = "裁片汇总")
    private transient List<SupermarketSummaryInfo> supermarketSummaryList;

    @Data
    public static class SupermarketSummaryInfo {

        @Schema(description = "款id")
        private String modelId;
        @Schema(description = "款code")
        private String modelCode;

        @Schema(description = "裁片车id")
        private String carId;

        @Schema(description = "裁片车name")
        private String carCode;

        @Schema(description = "货号")
        private String articleNo;

        @Schema(description = "顺序号")
        private Integer nextId;

        @Schema(description = "顺序号+布种")
        private String partCodeAndNextId;

        @Schema(description = "尺码")
        private String measures;

        @Schema(description = "尺码排序")
        private String measuresSort;

        @Schema(description = "尺码和尺码排序")
        private String measuresAndSort;


        @Schema(description = "数量")
        private Integer supermarketNumber;

        @Schema(description = "部位数量")
        private Integer partNumber;

        @Schema(description = "国家id")
        private String countryId;

        @Schema(description = "国家name")
        private String countryName;

        @Schema(description = "布种代码")
        private String partCode;

        @Schema(description = "裁片列表")
        private List<PartInfo> modelPartList;
    }

    @Data
    public static class PartInfo {
        /**
         * 款式部位主键
         */
        @Schema(description = "款式部位主键")
        private String modelPartId;

        /**
         * 款式部位编码
         */
        @Schema(description = "款式部位编码")
        private String modelPartCode;

        /**
         * 款式部位名称
         */
        @Schema(description = "款式部位名称")
        private String modelPartName;
    }

}
