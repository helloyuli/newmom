package com.cnatii.mom.common.product.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * @Description: 款式工序法分析工序按货号分组
 * @Author: sxm
 * @Date: 2024/3/22 15:38
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelAnalysisProcessByArticleNoViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 款式工序分析表主键
     */
    private String articleNo;

    /**
     * 货号颜色
     */
    private String color;

    /**
     * @Description: 货号对应的工序集合
     * @Author: sxm
     * @Date: 2024/3/22 16:09
     */
    private List<ModelAnalysisProcessViewDto> processList;
}
