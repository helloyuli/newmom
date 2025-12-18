package com.cnatii.mom.product.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 主计划-季度计划尺码DTO
 * </p>
 *
 * @author hucj
 * @since 2025-10-16
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class MasterPlanQuarterSizeQueryDto extends CommonQueryDto implements Serializable {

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
     * 主计划表主键id
     */
    private String id;

    /**
     * 主计划表主键id列表
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;


    /**
     * 生产订单号
     */
    private String productionNumber;


    /**
     * 季度计划ID
     */
    private String masterPlanQuarterId;


    /**
     * 季度计划ID
     */
    private List<String> masterPlanQuarterIdList;

    /**
     * 主计划-季度计划尺码ID列表
     */
    private List<String> masterPlanQuarterSizeIdList;


    /**
     * 国家代码
     */
    private String countryCode;

    /**
     * 国家名称
     */
    private String countryName;

    /**
     * 需求合同交期
     */
    private LocalDate deliveryTime;

    /**
     * 货号(款号+色组)
     */
    private String articleNo;

    /**
     * 套装货号拼接(T1-1,T2-1)
     */
    private String articleNoSuitJoint;

    /**
     * 颜色
     */
    private String colour;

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
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
