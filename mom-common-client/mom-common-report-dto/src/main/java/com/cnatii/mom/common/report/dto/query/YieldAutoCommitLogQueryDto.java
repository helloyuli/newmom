package com.cnatii.mom.common.report.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * DTO
 * </p>
 *
 * @author zhuangwj
 * @since 2024-11-28
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class YieldAutoCommitLogQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID=1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 主键
     */
    private String id;

    /**
     * 主键列表
     */
    private List<String> idList;

    /**
     * 租户ID
     */
    private String tenantId;


    /**
     * 货号
     */
    private String articleNo;


    /**
     * 顺序号(仅线外类型有当前字段)
     */
    private Integer printNextId;

    /**
     * 报工日期(年月日)
     */
    private LocalDate presentDate;

    /**
     * 报工日期(年月日)
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> presentDates;
    /**
     * 报工日期起
     */
    private LocalDate startPresentDate;

    /**
     * 报工日期止
     */
    private LocalDate endPresentDate;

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
     * 状态(默认0:未处理|已处理:99)
     */
    private Integer approveStatus;

    /**
     * 创建人
     */
    private String creator;


    /**
     * 创建人名称
     */
    private String createName;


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

    /**
     * 报工类型 1-线内报工  2-线外报工
     */
    private Integer reportType;

    /**
     * 备注
     */
    private String remark;


    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
