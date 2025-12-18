package com.cnatii.mom.common.report.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * <p>
 * 吊挂产量上报表VO
 * </p>
 *
 * @author csy
 * @since 2023-12-22
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class YieldApproveOutLineUndoneDto implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 租户编号
     */
    private String tenantId;
    /**
     * 产线ID
     */
    private String lineId;
    /**
     * 产线编号
     */
    private String lineCode;
    /**
     * 产线名称
     */
    private String lineName;
    /**
     * 货号
     */
    private String articleNo;

    /**
     * 顺序号
     */
    private Integer printNextId;

    private Integer approveStatus;

    private String approveStatusName;

    /**
     * 生产日期
     */
    private LocalDate productionDate;
}
