package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * @Description: 款式工序法分析工段表
 * @Author: sxm
 * @Date: 2024/3/22 15:38
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "款式工序法分析工段表VO")
public class ModelAnalysisWorkshopGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "款式工序分析表主键")
    private String analysisId;

    @Schema(description = "工段")
    private String workshop;

    @Schema(description = "工段名称")
    private String workshopName;

    /**
     * 款式工序分析审核状态(1-待审核,2-审核通过,3-审核失败)
     */
    @Schema(description = "审核状态")
    private Integer processStatus;

    @Schema(description = "审核状态名称")
    private String statusName;
}
