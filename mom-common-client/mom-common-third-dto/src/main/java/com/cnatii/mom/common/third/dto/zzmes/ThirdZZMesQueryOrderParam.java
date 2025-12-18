package com.cnatii.mom.common.third.dto.zzmes;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * 获取AISC订单数据
 */

@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ThirdZZMesQueryOrderParam implements Serializable {
    /**
     * 审核时间
     */
    private LocalDate auditDate;
    /**
     * 款号
     */
    private String modelCode;

    /**
     * 款号-模糊
     */
    private String likeModelCode;

    /**
     * 系列
     */
    private String seriesName;
    /**
     * 阶段-字典表详情-code
     */
    private String stageDictionaryDetailCode;

    /**
     * 阶段-字典表详情-code
     */
    private String stageDictionaryDetailName;
}
