package com.cnatii.mom.product.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 主计划-季度计划尺码明细DTO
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
public class MasterPlanQuarterSizeDetailQueryDto extends CommonQueryDto implements Serializable {

    @Serial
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
     * 季度计划尺码ID
     */
    private String masterPlanQuarterSizeId;

    /**
     * 季度计划尺码ID列表
     */
    private List<String> masterPlanQuarterSizeIdList;


    /**
     * 尺码
     */
    private String measures;


    /**
     * 总数量
     */
    private Long totalNum;

    /**
     * 剩余数量
     */
    private Integer remainingNum;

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
