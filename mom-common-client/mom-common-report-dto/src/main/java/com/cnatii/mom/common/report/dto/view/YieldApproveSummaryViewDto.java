package com.cnatii.mom.common.report.dto.view;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 吊挂产量上报汇总表DTO
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-30
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class YieldApproveSummaryViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 货号
     */
    private String articleNo;
    /**
     * 工序ID
     */
    private String processLibId;

    /**
     * 工序编码
     */
    private String processLibCode;

    /**
     * 工序名
     */
    private String processLibName;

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
     * 领裁数
     */
    private Integer lineTotalNum;
    /**
     * 差异数量
     */
    private Integer differenceNum;
    /**
     * 未报工数量
     */
    private Integer undoneNum;
    /**
     * 汇总产量
     */
    private Integer summaryNum;
    /**
     * 报工类型 1-线内报工  2-线外报工
     */
    private Integer reportType;
    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改人名称
     */
    private String updateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

}
