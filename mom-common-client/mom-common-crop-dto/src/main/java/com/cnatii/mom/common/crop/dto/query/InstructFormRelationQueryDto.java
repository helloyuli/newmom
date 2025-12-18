package com.cnatii.mom.common.crop.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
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
 * 裁剪床次报工记录表DTO
 * </p>
 *
 * @author liyang
 * @since 2023-10-30
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class InstructFormRelationQueryDto implements Serializable {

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
     * 裁剪指令单主键
     */
    private String id;

    /**
     * 裁剪指令单主键列表
     */
    private List<String> idList;

    /**
     * 租户id
     */
    private String tenantId;
    /**
     * 精准匹配
     */
    private String eqTenantId;

    /**
     * 款式主键
     */
    private String modelId;
    /**
     * 精准匹配
     */
    private String eqModelId;

    /**
     * 裁剪指令单主键
     */
    private String instructFormId;
    /**
     * 精准匹配
     */
    private String eqInstructFormId;

    /**
     * 指令单号(床次)
     */
    private Integer bedNum;

    /**
     * 款式号
     */
    private String modelCode;
    /**
     * 精准匹配
     */
    private String eqModelCode;

    /**
     * 裁剪单号
     */
    private String cropCode;
    /**
     * 精准匹配
     */
    private String eqCropCode;

    /**
     * 货号
     */
    private String articleNo;
    /**
     * 精准匹配
     */
    private String eqArticleNo;
    /**
     * 顺序号
     */
    @QueryWrapperConfig(ignore = true)
    private Integer nextId;
    /**
     * 布种
     */
    private String partCode;
    /**
     * 精准匹配
     */
    private String eqPartCode;

    /**
     * 裁次
     */
    private Integer cropTimes;

    /**
     * 创建人
     */
    private String creator;
    /**
     * 精准匹配
     */
    private String eqCreator;

    /**
     * 创建人名称
     */
    private String createName;
    /**
     * 精准匹配
     */
    private String eqCreateName;

    /**
     * 修改人
     */
    private String updater;
    /**
     * 精准匹配
     */
    private String eqUpdater;

    /**
     * 修改人名称
     */
    private String updateName;
    /**
     * 精准匹配
     */
    private String eqUpdateName;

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
     * 拉布机编号列表
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> spreaderCodeList;

    /**
     * 流水id ---> 按照款式递增
     */
    @QueryWrapperConfig(ignore = true)
    private Integer flowingId;

    /**
     * 拉布状态
     */
    @QueryWrapperConfig(ignore = true)
    private List<Integer> spreaderStatusList;

    /**
     * 拉布机编号
     */
    @QueryWrapperConfig(ignore = true)
    private String spreaderCode;

    /**
     * 任务分配id
     */
    @QueryWrapperConfig(ignore = true)
    private String instructFormAllocationId;

    private List<String> instructFormAllocationIdList;

}
