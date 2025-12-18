package com.cnatii.mom.common.wms.dto.query;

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
 * 面料调整单DTO
 * </p>
 *
 * @author lfh
 * @since 2024-10-14
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class FabricAdjustmentQueryDto extends CommonQueryDto implements Serializable {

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
     * 面料调整单id
     */
    private String id;

    /**
     * 面料调整单id列表
     */
    private List<String> idList;

    /**
     * 租户ID
     */
    private String tenantId;


    /**
     * 调整单号
     */
    private String adjustNumber;


    /**
     * 商品编号
     */
    private String productCode;


    /**
     * 物料编号
     */
    private String materialCode;


    /**
     * 物料名称
     */
    private String materialName;


    /**
     * 颜色
     */
    private String color;


    /**
     * 物料类型
     */
    private String materialType;


    /**
     * 供应商名称
     */
    private String customer;


    /**
     * 缸号
     */
    private String deliveryDyelot;


    /**
     * 卷号
     */
    private String volumeNumber;


    /**
     * 原款号
     */
    private String oldModelCode;


    /**
     * 现款号
     */
    private String newModelCode;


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
