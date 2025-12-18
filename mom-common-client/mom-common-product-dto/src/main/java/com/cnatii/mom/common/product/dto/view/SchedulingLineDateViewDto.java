package com.cnatii.mom.common.product.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.LocalDate;

/**
 * <p>
 * 班组排产日期设置表DTO
 * </p>
 *
 * @author hcy
 * @since 2024-05-26
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class SchedulingLineDateViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 班组排产日期设置表主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 班组产线主键
     */
    private String lineId;

    /**
     * 班组产线code
     */
    private String lineCode;

    /**
     * 班组产线name
     */
    private String lineName;



    /**
     * 自定义日期
     */
    private LocalDate customizeTime;

    /**
     * 已排产开始日期
     */
    private LocalDate startTime;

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

    /**
     * 空挡时间(空余时间)
     */
    private Integer spareDay;

    /**
     * 班组款式品类定位顺序
     */
    private Integer styleClassifyIdNum;


    /**
     * 产线属性(0:吊挂 1:线外)
     */
    private Integer lineAttribute;
    private String lineAttributeName;
}
