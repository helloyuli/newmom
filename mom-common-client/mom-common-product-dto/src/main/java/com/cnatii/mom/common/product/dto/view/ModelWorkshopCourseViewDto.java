package com.cnatii.mom.common.product.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 款式-加工方案-裁片流向状态表DTO
 * </p>
 *
 * @author hcy
 * @since 2023-11-15
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelWorkshopCourseViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 款式加工方案裁片流向主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式基础信息主键
     */
    private String modelId;

    /**
     * 款式加工方案主键
     */
    private String workSchemeId;

    /**
     * 款式裁片主键
     */
    private String modelPartId;

    /**
     * 布种名称(布种)
     */
    private String partCode;

    /**
     * 裁片名称
     */
    private String partName;

    /**
     * 包装备注
     */
    private String packageMemo;

    /**
     * 状态(1-是, 0-否)
     */
    private Boolean status;

    /**
     * 基础数据工段主键
     */
    private String dataWorkshopId;


    /**
     * 基础数据工段code
     */
    private String dataWorkshopCode;


    /**
     * 基础数据工段名称
     */
    private String dataWorkshopName;

    /**
     * 基础数据工段-简称(缩写)
     */
    private String dataWorkshopAbbreviation;

    /**
     * 展示打菲状态
     */
    private Boolean showStatus;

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
     * 分配责任负责人
     */
    private String accountUserId;

    /**
     * 工段排序
     */
    private Integer dataWorkshopSort;
}
