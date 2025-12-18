package com.cnatii.mom.common.report.dto.view;

import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 领裁日志
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-29
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ReceiveLogViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String id;
    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 季度-字典表详情-name
     */
    private String quarterDictionaryDetailName;

    /**
     * 阶段-字典表详情-code
     */
    private String stageDictionaryDetailName;

    /**
     * 货号
     */
    private String articleNo;
    /**
     * 日期
     */
    private LocalDate receiveDate;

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
     * 部门编号
     */
    private String deptId;
    /**
     * 部门编号
     */
    private String deptCode;

    /**
     * 部门名称
     */
    private String deptName;

    /**
     * 颜色
     */
    private String color;
    /**
     * 尺码
     */
    private String size;
    /**
     * 顺序号
     */
    private Integer serialNumber;

    /**
     * 数量
     */
    private Integer num;
    /**
     * 是否进入生产
     */
    private Boolean isProduction;
    /**
     * 生产日期
     */
    private LocalDate productionDate;

    /**
     * 租户编号
     */
    private String tenantId;

    /**
     * 创建者
     */
    private String creator;
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新者
     */
    private String updater;
    private String updateName;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

}
