package com.cnatii.mom.common.product.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 配套统计
 * </p>
 *
 * @author zhuangwj
 * @since 2023-11-22
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ReportRecordGroupByPrintView implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 工段id
     */
    private String workshopId;
    /**
     * 工段code
     */
    private String workshopCode;
    /**
     * 工段name
     */
    private String workshopName;
    /**
     * 包次id
     */
    private String printId;

}
