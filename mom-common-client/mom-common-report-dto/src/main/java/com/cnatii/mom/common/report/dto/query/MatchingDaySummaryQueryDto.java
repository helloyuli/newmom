package com.cnatii.mom.common.report.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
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
 * 配套日产量报表DTO
 * </p>
 *
 * @author lfh
 * @since 2025-09-11
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class MatchingDaySummaryQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 配套日产量报表主键
     */
    private String id;

    /**
     * 配套日产量报表主键列表
     */
    private List<String> idList;

    /**
     * 租户ID
     */
    private String tenantId;


    /**
     * 款式id
     */
    private String modelId;

    /**
     * 款式id集合
     */
    @QueryWrapperConfig(field = "model_id", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> modelIdList;

    /**
     * 款式编号
     */
    private String modelCode;

    /**
     * 部门名称
     */
    private String deptName;


    /**
     * 部门id
     */
    private String deptId;

    /**
     * 部门id集合
     */
    @QueryWrapperConfig(field = "dept_id", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> deptIdList;


    /**
     * 日期
     */
    private LocalDate dayDate;

    /**
     * 车缝WIP
     */
    private Integer sewingWip;

    /**
     * 配套WIP
     */
    private Integer supportingWip;

    /**
     * 裁剪WIP
     */
    private Integer cuttingWip;

    /**
     * 车缝WIP天数
     */
    private BigDecimal sewingWipDays;

    /**
     * 配送数
     */
    private Integer deliveryQuantity;

    /**
     * 总配套数
     */
    private Integer totalDeliveryQuantity;

    /**
     * 车缝完成数
     */
    private Integer sewingCompleted;

    /**
     * 总车缝完成数
     */
    private Integer totalSewingCompleted;

    /**
     * 裁剪完成数
     */
    private Integer cropCompleted;

    /**
     * 日目标量
     */
    private Integer solarScalar;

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
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
