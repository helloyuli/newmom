package com.cnatii.mom.common.hanger.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 鸟勾存储站位库存DTO
 * </p>
 *
 * @author lfh
 * @since 2024-03-27
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class BirdStorageViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 鸟勾存储站位库存id
     */
    private String id;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 站位编号
     */
    private String stationCode;

    /**
     * 站位名称
     */
    private String stationName;

    /**
     * 站位id
     */
    private String stationId;

    /**
     * 产线名称
     */
    private String lineName;

    /**
     * 产线id
     */
    private String lineId;

    /**
     * 产线编号
     */
    private String lineCode;

    /**
     * 衣架数量
     */
    private Integer bridStorageSum;

    /**
     * 款号
     */
    private String style;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 颜色
     */
    private String color;

    /**
     * 尺码
     */
    private String measures;

    /**
     * 品名
     */
    private String styleClassifyName;

    /**
     * 国家名称
     */
    private String countryName;

    /**
     * 国家编号
     */
    private String countryCode;

    /**
     * 备注
     */
    private String remarks;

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
     * 出入库汇总统计-库存数量
     */
    private Integer inventory;

    /**
     * 出入库汇总统计-入库数量
     */
    private Integer putInventory;

    /**
     * 出入库汇总统计-出库数量
     */
    private Integer outInventory;

}
