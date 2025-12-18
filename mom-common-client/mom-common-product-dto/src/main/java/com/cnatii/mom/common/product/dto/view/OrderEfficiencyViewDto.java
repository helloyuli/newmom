package com.cnatii.mom.common.product.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 订单时效信息DTO
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class OrderEfficiencyViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 订单时效信息主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 班组定位主键
     */
    private String teamPositioningId;

    /**
     * 班组主键
     */
    private String lineId;

    /**
     * 款式品类主键
     */
    private String dataStyleClassifyId;


    /**
     * 款式品类主键集合
     */
    private List<String> dataStyleClassifyIdList;

    /**
     * 订单数量
     */
    private Integer orderQuantity;

    /**
     * 10小时计划效率
     */
    private BigDecimal tenHoursEfficiency;

    /**
     * 前端参数配置(btnStatus,key,styleClassifyType,rowSelection_cellConfig)
     */
    private String frontEndParameters;

    /**
     * btnStatus 前端参数配置 业务忽略
     */
    private String btnStatus;

    /**
     * key 前端参数配置 业务忽略
     */
    private String key;

    /**
     * styleClassifyType 前端参数配置 业务忽略"
     */
    private String styleClassifyType;

    /**
     * styleType 前端参数配置 业务忽略"
     */
    private String styleType;

    /**
     * valueType 前端参数配置 业务忽略"
     */
    private String valueType;

    /**
     * rowSelection_cellConfig 前端参数配置 业务忽略"
     */
    private transient Map<String, Object> rowSelection_cellConfig;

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
     * 删除标识(1-已删除,0-未删除)
     */
    private Boolean delFlag;

    /**
     * 前端 入库款是否编辑限制参数 true 不可编辑
     */
    private Boolean orderQuantityEdit;

}
