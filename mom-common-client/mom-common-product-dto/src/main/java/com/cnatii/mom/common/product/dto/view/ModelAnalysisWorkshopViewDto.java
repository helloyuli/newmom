package com.cnatii.mom.common.product.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * @Description: 款式工序法分析工段表DTO
 * @Author: sxm
 * @Date: 2024/3/22 15:38
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelAnalysisWorkshopViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 款式工序分析表主键
     */
    private String analysisId;

    /**
     * 工段
     */
    private String workshop;

    /**
     * 工段名称
     */
    private String workshopName;

    /**
     * 款式工序分析审核状态(1-待审核,2-审核通过,3-审核失败)
     */
    private Integer processStatus;

    /**
     * @Description: 审核状态
     * @Author: sxm
     * @Date: 2024/3/22 15:38
     */
    private String statusName;
}
