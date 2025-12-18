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
 * 出入库明细DTO
 * </p>
 *
 * @author lfh
 * @since 2024-06-13
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class OutInDetailsQueryDto extends CommonQueryDto implements Serializable {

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
     * 出入库明细id
     */
    private String id;

    /**
     * 出入库明细id列表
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
    private String warehouseAreaId;
    /**
     * 精准匹配
     */
    private String eqWarehouseAreaId;

    /**
     * 库位id
     */
    private String warehouseLocationId;
    /**
     * 精准匹配
     */
    private String eqWarehouseLocationId;

    /**
     * 操作数量
     */
    private BigDecimal operationsQuantity;

    /**
     * 出入库标识(0:入库 1:出库)
     */
    private Integer inoutStatus;

    /**
     * 出入库类型(数据字典)
     */
    private String inoutReceiptType;
    /**
     * 精准匹配
     */
    private String eqInoutReceiptType;

    /**
     * 物料编号
     */
    private String materialCode;
    /**
     * 精准匹配
     */
    private String eqMaterialCode;

    /**
     * 物料名称
     */
    private String materialName;
    /**
     * 精准匹配
     */
    private String eqMaterialName;

    /**
     * 缸号
     */
    private String dyelot;
    /**
     * 精准匹配
     */
    private String eqDyelot;

    /**
     * 货号
     */
    private String articleNo;
    /**
     * 精准匹配
     */
    private String eqArticleNo;

    /**
     * 颜色
     */
    private String color;
    /**
     * 精准匹配
     */
    private String eqColor;

    /**
     * 门幅
     */
    private String width;
    /**
     * 精准匹配
     */
    private String eqWidth;

    /**
     * 克重
     */
    private String gram;

    /**
     * 包装信息
     */
    private String packaging;
    /**
     * 精准匹配
     */
    private String eqPackaging;

    /**
     * 等级(ABCD)
     */
    private String grade;
    /**
     * 精准匹配
     */
    private String eqGrade;

    /**
     * 单位
     */
    private String unit;
    /**
     * 精准匹配
     */
    private String eqUnit;

    /**
     * 物料类型
     */
    private String materialType;
    /**
     * 精准匹配
     */
    private String eqMaterialType;

    /**
     * 款号
     */
    private String modelCode;
    /**
     * 精准匹配
     */
    private String eqModelCode;

    /**
     * 品名
     */
    private String styleClassifyName;
    /**
     * 精准匹配
     */
    private String eqStyleClassifyName;

    /**
     * 供应商名称
     */
    private String customer;
    /**
     * 精准匹配
     */
    private String eqCustomer;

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
    private Byte delFlag;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 时间查询区间集合
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> timeList;

    /**
     * 是否查询NULL值
     */
    @QueryWrapperConfig(ignore = true)
    private Boolean isItNull;

    /**
     * 卷号
     */
    private String volumeNumber;

    /**
     * 库存详细id
     */
    private String stockDetailsReceiptId;


}
