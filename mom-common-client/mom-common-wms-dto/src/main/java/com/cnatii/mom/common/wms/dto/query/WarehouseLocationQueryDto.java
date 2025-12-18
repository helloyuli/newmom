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
 * WMS仓储库位表DTO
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
public class WarehouseLocationQueryDto extends CommonQueryDto implements Serializable {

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
     * 库位id
     */
    private String id;

    /**
     * 库位id列表
     */
    private List<String> idList;

    /**
     * 库位id列表
     */
    @QueryWrapperConfig(field = "id", queryWrapperEnum = QueryWrapperEnum.NOTIN)
    private List<String> notIdList;

    /**
     * 租户ID
     */
    private String tenantId;
    /**
     * 精准匹配
     */
    @QueryWrapperConfig(field = "tenant_id", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String eqTenantId;

    /**
     * 库位编号
     */
    private String locationCode;
    /**
     * 精准匹配
     */
    @QueryWrapperConfig(field = "location_code", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String eqLocationCode;

    /**
     * 库位名称
     */
    private String locationName;
    /**
     * 精准匹配
     */
    @QueryWrapperConfig(field = "location_name", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String eqLocationName;

    /**
     * 所属库区id
     */
    private String areaId;
    /**
     * 精准匹配
     */
    @QueryWrapperConfig(field = "area_id", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String eqAreaId;

    /**
     * 所属库区id集合
     */
    @QueryWrapperConfig(field = "area_id", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> areaIdList;

    /**
     * 所属仓库id
     */
    private String warehouseId;
    /**
     * 精准匹配
     */
    @QueryWrapperConfig(field = "warehouse_id", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String eqWarehouseId;

    /**
     * 最低库存
     */
    private BigDecimal minStock;

    /**
     * 最高库存
     */
    private BigDecimal maxStock;

    /**
     * 计量单位
     */
    private String locationUnit;
    /**
     * 精准匹配
     */
    @QueryWrapperConfig(field = "location_unit", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String eqLocationUnit;

    /**
     * 库位状态(1:启用 0:禁用)
     */
    private Boolean locationStatus;

    /**
     * 备注
     */
    private String remarks;
    /**
     * 精准匹配
     */
    @QueryWrapperConfig(field = "remarks", queryWrapperEnum = QueryWrapperEnum.EQ)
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

    /**
     * 二维码code
     */
    @QueryWrapperConfig(field = "id", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String qrCode;
}
