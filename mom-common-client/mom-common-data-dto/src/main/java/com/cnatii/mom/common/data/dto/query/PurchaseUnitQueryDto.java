package com.cnatii.mom.common.data.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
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
 * 计量单位采购单位关联表DTO
 * </p>
 *
 * @author zyj
 * @since 2025-08-02
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class PurchaseUnitQueryDto extends CommonQueryDto implements Serializable {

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
     * 计量单位采购单位关联表
     */
    private String id;

    /**
     * 计量单位采购单位关联表列表
     */
    private List<String> idList;

    /**
     * 租户ID
     */
    private String tenantId;


    /**
     * 计量单位主键
     */
    private String unitId;

    /**
     * 计量单位主键
     */
    @QueryWrapperConfig(field = "unit_id", queryWrapperEnum = QueryWrapperEnum.NE)
    private String neUnitId;

    /**
     * 计量单位主键列表
     */
    private List<String> unitIdList;

    /**
     * 计量单位code
     */
    private String unitCode;


    /**
     * 计量单位name
     */
    private String unitName;


    /**
     * 采购单位
     */
    private String purchaseUnit;

    /**
     * 采购单位列表
     */
    private List<String> purchaseUnitList;

    /**
     * 禁用状态
     */
    private Boolean disableStatus;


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

}
