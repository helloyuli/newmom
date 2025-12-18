package com.cnatii.mom.common.hanger.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 转款效率指定时间表DTO
 * </p>
 *
 * @author lfh
 * @since 2024-08-19
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class TransferEfficiencySpecifyTimeQueryDto extends CommonQueryDto implements Serializable {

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
     * 转款效率指定时间主表id
     */
    private String id;

    /**
     * 转款效率指定时间主表id列表
     */
    @QueryWrapperConfig(field = "id", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> idList;

    /**
     * 租户id
     */
    private String tenantId;


    /**
     * 时间类型(0:选择时间范围 1:单选天)
     */
    private Integer timeType;

    /**
     * 单选天集合(例：1,2,3,4,5)
     */
    private String recordDays;


    /**
     * 时间范围天开始
     */
    private Integer startDay;

    /**
     * 时间范围天结束
     */
    private Integer endDay;

    /**
     * 上班工时(0:不展示 1:展示)
     */
    private Boolean workingHoursShow;

    /**
     * 产出工时(0:不展示 1:展示)
     */
    private Boolean outputHoursShow;

    /**
     * 效率(0:不展示 1:展示)
     */
    private Boolean efficiencyShow;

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
    @QueryWrapperConfig(field = "create_time", queryWrapperEnum = QueryWrapperEnum.GE)
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    @QueryWrapperConfig(field = "create_time", queryWrapperEnum = QueryWrapperEnum.LE)
    private LocalDateTime endCreateTime;

}
