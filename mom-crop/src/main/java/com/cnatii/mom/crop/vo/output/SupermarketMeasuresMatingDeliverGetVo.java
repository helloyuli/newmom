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
@Schema(description = "配套交接尺码配套详情数据")
public class SupermarketMeasuresMatingDeliverGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "顺序号")
    private Integer nextId;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "尺码排序")
    private String measuresSort;

    @Schema(description = "数量")
    private Integer number;


    @Schema(description = "裁片汇总")
    private transient List<SupermarketPartSummaryInfo> supermarketPartSummaryList;

    @Data
    public static class SupermarketPartSummaryInfo {

        @Schema(description = "裁片Id")
        private String modelPartId;

        @Schema(description = "裁片名称")
        private String modelPartName;


        @Schema(description = "裁片车")
        private String carCode;

        @Schema(description = "裁片车Id")
        private String carId;
    }


}
