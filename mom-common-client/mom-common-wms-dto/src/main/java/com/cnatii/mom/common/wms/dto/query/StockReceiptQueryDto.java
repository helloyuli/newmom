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
 * WMS库存表DTO
 * </p>
 *
 * @author lfh
 * @since 2024-04-20
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class StockReceiptQueryDto extends CommonQueryDto implements Serializable {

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
     * 库存id
     */
    private String id;

    /**
     * 库存id列表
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
     * 仓库id
     */
    private String warehouseId;
    /**
     * 精准匹配
     */
    private String eqWarehouseId;

    /**
     * 库区id
     */
    private String areaId;
    /**
     * 精准匹配
     */
    private String eqAreaId;

    /**
     * 库位id
     */
    private String locationId;
    /**
     * 精准匹配
     */
    private String eqLocationId;

    /**
     * 库位id列表
     */
    private List<String> locationIdList;

    /**
     * 最低库存
     */
    private BigDecimal minStock;

    /**
     * 库存数量
     */
    private BigDecimal stockQuantity;

    /**
     * 最高库存
     */
    private BigDecimal maxStock;

    /**
     * 入库人
     */
    private String inputUserName;
    /**
     * 精准匹配
     */
    private String eqInputUserName;

    /**
     * 入库人id
     */
    private String inputUserId;
    /**
     * 精准匹配
     */
    private String eqInputUserId;

    /**
     * 入库时间
     */
    private LocalDateTime inputTime;

    /**
     * 物料编号
     */
    private String materialCode;
    /**
     * 精准匹配
     */
    private String eqMaterialCode;

    /**
     * 物料编号列表
     */
    private List<String> materialCodeList;

    /**
     * 物料名称
     */
    private String materialName;
    /**
     * 精准匹配
     */
    private String eqMaterialName;

    /**
     * 款号
     */
    private String modelCode;
    /**
     * 款号集合
     */
    private List<String> modelCodeList;

    /**
     * 货号
     */
    private String articleNo;
    /**
     * 货号集合
     */
    private List<String> articleNoList;

    /**
     * 缸号
     */
    private String deliveryDyelot;
    /**
     * 缸号列表
     */
    private List<String> deliveryDyelotList;

    /**
     * 品名
     */
    private String styleClassifyName;

    /**
     * 物料类型
     */
    private String materialType;

    /**
     * 供应商名称
     */
    private String customer;

    /**
     * 颜色
     */
    private String color;

    /**
     * 门幅
     */
    private String width;

    /**
     * 克重
     */
    private String gram;

    /**
     * 单位
     */
    private String unit;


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
     * 入库时间区间集合
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> inPutTimeList;

    /**
     * 入库时间起
     */
    @QueryWrapperConfig(field = "input_time", queryWrapperEnum = QueryWrapperEnum.GE)
    private LocalDateTime startinPutTime;

    /**
     * 入库时间止
     */
    @QueryWrapperConfig(field = "input_time", queryWrapperEnum = QueryWrapperEnum.LE)
    private LocalDateTime endinPutTime;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 是否查询NULL值
     */
    @QueryWrapperConfig(ignore = true)
    private Boolean isItNull;

    /**
     * 货号/款号模糊查询
     */
    private String transferArticleNo;

    /**
     * 库龄查询区间
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> stockAgeList;

    /**
     * 查询字段
     */
    private List<String> selectColumns;

    /**
     * 分组字段
     */
    private List<String> groupByColumns;

}
