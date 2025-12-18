package com.cnatii.mom.common.report.dto.view;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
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
@ExcelIgnoreUnannotated
public class YieldApproveUserSummaryViewDto implements Serializable {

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
    @ExcelProperty(value = "货号")
    private String articleNo;
    /**
     * 工序ID
     */
    private String processLibId;

    /**
     * 工序编码
     */
    @ExcelProperty(value = "工序编码")
    private String processLibCode;

    /**
     * 工序名
     */
    @ExcelProperty(value = "工序名")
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
    @ExcelProperty(value = "产线名称")
    private String lineName;

    /**
     * 员工ID
     */
    private String userId;

    /**
     * 员工工号
     */
    @ExcelProperty(value = "员工工号")
    private String userWorkCode;

    /**
     * 员工名称
     */
    @ExcelProperty(value = "员工名称")
    private String userName;

    /**
     * 汇总产量
     */
    @ExcelProperty(value = "汇总产量")
    private Integer summaryNum;
    /**
     * 报工类型 1-线内报工  2-线外报工
     */
    @ExcelProperty(value = "报工类型")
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
