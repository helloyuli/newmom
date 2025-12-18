package com.cnatii.mom.common.report.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

/**
 * <p>
 * 吊挂产量上报表DTO
 * </p>
 *
 * @author csy
 * @since 2023-12-22
 */
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class YieldApproveProcessSummaryQueryDto extends CommonQueryDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    /**
     * 工序代码
     */
    private List<String> processLibCodeList;
    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 组别ID
     */
    private String lineId;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 状态
     */
    private Integer approveStatus;

    /**
     * 不在这个报工日期的（审核和上报的时候需要排查判断）
     */
    private LocalDate nePresentDate;
    /**
     * 报工日期起
     */
    private LocalDate startPresentDate;

    /**
     * 报工日期止
     */
    private LocalDate endPresentDate;

    /**
     * 账单日期(年月日)
     */
    private LocalDate billDate;
    /**
     * 账单日期起
     */
    private LocalDate startBillDate;

    /**
     * 账单日期止
     */
    private LocalDate endBillDate;

    /**
     * 报工类型 1-线内报工  2-线外报工
     */
    private Integer reportType;
}
