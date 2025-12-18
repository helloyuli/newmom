package com.cnatii.mom.common.data.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 流程配置表DTO
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ProcessConfigQueryDto extends CommonQueryDto implements Serializable {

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
     * 主键
     */
    private String id;

    /**
     * 主键列表
     */
    private List<String> idList;


    /**
     * 流程类型(1-打样流程)
     */
    private Byte processType;

    /**
     * 流程类型列表
     */
    private List<Byte> processTypeList;

    /**
     * 流程名称
     */
    private String processName;


    /**
     * 是否启用(0-否,1-是)
     */
    private Boolean openFlag;

    /**
     * 排序号
     */
    private Integer sortNum;

    /**
     * 默认责任人类型
     */
    private Byte defaultResponsibilityType;

    /**
     * 默认责任人主键
     */
    private String defaultResponsibilityPersonId;


    /**
     * 默认责任人名称
     */
    private String defaultResponsibilityPersonName;


    /**
     * 计划开始提醒(0-关,1-开)
     */
    private Boolean planBeginReminderTimeFlag;

    /**
     * 提前预警天数
     */
    private Integer advanceWarningDays;

    /**
     * 提醒方式
     */
    private String reminderMethod;

    /**
     * 是否禁用(0-否,1-是)
     */
    private Boolean disableStatus;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 流程编码
     */
    private String processCode;
    /**
     * 流程编码列表
     */
    private List<String> processCodeList;

    /**
     * 流程编码
     */
    private List<String> neProcessCodeList;


    /**
     * 流程配置id
     */
    @QueryWrapperConfig(ignore = true)
    private String dataProcessConfigId;
}
