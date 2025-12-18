package com.cnatii.mom.common.wms.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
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
 * 发货单明细DTO
 * </p>
 *
 * @author fyname
 * @since 2023-10-13
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class FabricPickingDetailItemQueryDto extends CommonQueryDto implements Serializable {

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
     * 领料单详情明细主键
     */
    private String id;

    /**
     * 领料单详情明细主键列表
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
     * 领料单详情主键
     */
    private String fabricPickingDetailId;
    private List<String> fabricPickingDetailIdList;

//    /**
//     * 精准匹配
//     */
//    private String eqFabricPickingDetailId;

    /**
     * 物料编码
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
     * 物料颜色
     */
    private String materialColor;
    /**
     * 精准匹配
     */
    private String eqMaterialColor;

    /**
     * 单位
     */
    private String unit;
    /**
     * 精准匹配
     */
    private String eqUnit;

    /**
     * 缸号
     */
    private String cylinderNumber;

    /**
     * 卷数
     */
    private Integer rollsNumber;

    /**
     * 库存数量
     */
    private BigDecimal inventoryNumber;

    /**
     * 发货数量
     */
    private BigDecimal issuedNumber;

    /**
     * 剩余数量
     */
    private BigDecimal surplusNumber;

    /**
     * 打印地址
     */
    private String printUrl;

    /**
     * 布种
     */
    private String partCode;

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
