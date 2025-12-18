package com.cnatii.mom.common.product.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 配套线外报工记录表DTO
 * </p>
 *
 * @author liyang
 * @since 2024-05-10
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ReportRecordCropUnSyncViewDto implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 货号
     */
    private String articleNo;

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
     * 报工类型:1 裁剪车间验片,2 印绣花验片,3 配套线外,4 编号报工,5 分包报工, 6车缝线外
     */
    private Byte reportType;

    /**
     * 是否上传工价
     */
    private Boolean pushWagePrice;

    /**
     * 生产货号
     */
    private String produceArticleNo;
    /**
     * 部门代码
     */
    private String wageDeptNo;

    /**
     * 工序类别代码
     */
    private String wageRouteType;

    /**
     * 工序类别名称
     */
    private String wageRouteTypeNm;
    /**
     * 部门名称
     */
    private String wageDeptNm;

}
