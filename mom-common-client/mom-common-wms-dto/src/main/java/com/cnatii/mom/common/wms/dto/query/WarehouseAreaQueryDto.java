package com.cnatii.mom.common.wms.dto.query;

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
 * WMS仓储库区表DTO
 * </p>
 *
 * @author lfh
 * @since 2024-04-10
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class WarehouseAreaQueryDto extends CommonQueryDto implements Serializable {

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
     * 库区id
     */
    private String id;

    /**
     * 库区id列表
     */
    private List<String> idList;

    /**
     * 租户ID
     */
    private String tenantId;
    /**
     * 精准匹配
     */
    private String eqTenantId;

    /**
     * 库区编号
     */
    private String areaCode;
    /**
     * 精准匹配
     */
    private String eqAreaCode;

    /**
     * 库区名称
     */
    private String areaName;
    /**
     * 精准匹配
     */
    private String eqAreaName;

    /**
     * 库区类型(来源:数据字典）
     */
    private String areaType;
    /**
     * 精准匹配
     */
    private String eqAreaType;

    /**
     * 库区状态(1:启用 0:禁用)
     */
    private Boolean areaStatus;

    /**
     * 所属仓库id（来源:wms_warehouse）
     */
    private String warehouseId;
    /**
     * 精准匹配
     */
    private String eqWarehouseId;

    /**
     *  所属仓库id集合
     */
    private List<String> warehouseIdList;

    /**
     * 所属仓库名称
     */
    @QueryWrapperConfig(ignore = true)
    private String warehouseName;

    /**
     * 备注
     */
    private String remarks;
    /**
     * 精准匹配
     */
    private String eqRemarks;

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

}
