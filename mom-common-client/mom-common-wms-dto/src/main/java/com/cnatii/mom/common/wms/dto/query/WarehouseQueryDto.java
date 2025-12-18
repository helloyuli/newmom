package com.cnatii.mom.common.wms.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * WMS仓库表DTO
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
public class WarehouseQueryDto extends CommonQueryDto implements Serializable {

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
     * 仓库id
     */
    private String id;

    /**
     * 仓库id列表
     */
    @QueryWrapperConfig(field = "id", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> idList;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 仓库编码
     */
    private String warehouseCode;
    /**
     * 精准匹配
     */
    @QueryWrapperConfig(field = "warehouse_code", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String eqWarehouseCode;

    /**
     * 仓库名称
     */
    private String warehouseName;
    /**
     * 精准匹配
     */
    @QueryWrapperConfig(field = "warehouse_name", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String eqWarehouseName;

    /**
     * 仓库类型(1:成品仓2:面料仓3:辅料仓4:暂存仓)
     */
    private String warehouseType;
    /**
     * 精准匹配
     */
    @QueryWrapperConfig(field = "warehouse_type", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String eqWarehouseType;

    /**
     * 仓库容量
     */
    private BigDecimal warehouseSum;

    /**
     * 可用容量
     */
    private BigDecimal warehouseUsesum;

    /**
     * 仓库地址
     */
    private String warehouseAddres;
    /**
     * 精准匹配
     */
    @QueryWrapperConfig(field = "warehouse_addres", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String eqWarehouseAddres;

    /**
     * 计量单位
     */
    private String warehouseUnit;

    /**
     * 仓库状态(1:启用 0:禁用)
     */
    private Boolean warehouseStatus;

    /**
     * 联系人
     */
    private String contacter;
    /**
     * 精准匹配
     */
    @QueryWrapperConfig(field = "contacter", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String eqContacter;

    /**
     * 联系人电话
     */
    private String contacterPhone;
    /**
     * 精准匹配
     */
    @QueryWrapperConfig(field = "contacter_phone", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String eqContacterPhone;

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
    @QueryWrapperConfig(field = "creator", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String eqCreator;

    /**
     * 创建人名称
     */
    private String createName;
    /**
     * 精准匹配
     */
    @QueryWrapperConfig(field = "create_name", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String eqCreateName;

    /**
     * 修改人
     */
    private String updater;
    /**
     * 精准匹配
     */
    @QueryWrapperConfig(field = "updater", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String eqUpdater;

    /**
     * 修改人名称
     */
    private String updateName;
    /**
     * 精准匹配
     */
    @QueryWrapperConfig(field = "update_name", queryWrapperEnum = QueryWrapperEnum.EQ)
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
    @QueryWrapperConfig(field = "create_time", queryWrapperEnum = QueryWrapperEnum.GE)
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    @QueryWrapperConfig(field = "create_time", queryWrapperEnum = QueryWrapperEnum.LE)
    private LocalDateTime endCreateTime;

}
