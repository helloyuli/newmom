package com.cnatii.mom.common.pdm.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 开发问题汇总明细表DTO
 * </p>
 *
 * @author hcy
 * @since 2024-10-15
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DevelopProblemItemQueryDto extends CommonQueryDto implements Serializable {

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
     * 租户号
     */
    private String tenantId;


    /**
     * 开发问题汇总主表主键
     */
    private String developProblemId;
    /**
     * 开发问题汇总主表主键
     */
    private List<String> developProblemIdList;

    /**
     * 基础数据流程配置表Id
     */
    private String dataProcessConfigId;


    /**
     * 流程名称
     */
    private String processName;

    /**
     * 问题分类代码
     */
    private String problemReasonCode;

    /**
     * 问题分类代码列表
     */
    private List<String> problemReasonCodeList;


    /**
     * 问题描述
     */
    private String problemDescribe;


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

    /**
     * 季度列表
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> quarterCodedList;

    /**
     * 阶段列表
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> stageCodedList;
}
