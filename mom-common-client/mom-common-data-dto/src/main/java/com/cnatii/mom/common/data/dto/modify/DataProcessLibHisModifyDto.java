package com.cnatii.mom.common.data.dto.modify;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 工序库历史表DTO
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DataProcessLibHisModifyDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 工序库历史表主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 工序库主键
     */
    private String processId;

    /**
     * 工序版本
     */
    private Integer version;

    /**
     * 工序代码
     */
    private String processCode;

    /**
     * 工序名称
     */
    private String processName;

    /**
     * 机种
     */
    private String machineType;

    /**
     * 工段
     */
    private String workshop;

    /**
     * 分析时间
     */
    private Integer analysisTime;

    /**
     * 宽放
     */
    private BigDecimal widthSite;

    /**
     * 工序等级
     */
    private String processLevel;

    /**
     * 难度系数
     */
    private BigDecimal difficultyLevel;

    /**
     * 标准时间
     */
    private Integer standTime;

    /**
     * 工价
     */
    private BigDecimal wages;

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
     * 款式类型
     */
    private String styleType;

    /**
     * 部件
     */
    private String component;

    /**
     * 创建人主键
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

}
