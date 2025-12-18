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

/**
 * <p>
 * 工艺路线表DTO
 * </p>
 *
 * @author dsj
 * @since 2025-06-11
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ProcessRouteViewDto implements Serializable {

    private static final long serialVersionUID=1L;

    /**
     * 主键id
     */
    private String id;

    /**
     * 前端逻辑比较ID
     */
    private String key;

    /**
     * 租户id
     */
    private String tenantId;

    /**
     * 款式id
     */
    private String modelId;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 品名
     */
    private String styleClassifyName;


    /**
     * 工厂code
     */
    private String factoryCode;

    /**
     * 工序
     */
    private String processes;

    /**
     * 控制码
     */
    private String controlCode;

    /**
     * 工作中心
     */
    private String workCenter;

    /**
     * 标准文本码
     */
    private String standardText;

    /**
     * 工序描述
     */
    private String processDes;

    /**
     * 外发净价
     */
    private BigDecimal priceOut;

    /**
     * 基本数量
     */
    private BigDecimal basicNumber;

    /**
     * 标准工时
     */
    private BigDecimal standTime;

    /**
     * 单位/分钟
     */
    private String unitMin;

    /**
     * 评估工时
     */
    private BigDecimal evaluateTime;

    /**
     * 评估工时单位/分钟
     */
    private String evaluateTimeUnit;

    /**
     * 计件工价
     */
    private BigDecimal pieceRate;

    /**
     * 单位/块
     */
    private String unitPiece;

    /**
     * 制造费用
     */
    private BigDecimal manufactureCost;

    /**
     * 制造费用单位/块
     */
    private String costUnit;

    /**
     * 外发物料组
     */
    private String materialsOut;

    /**
     * 外发成本要素
     */
    private String costElementsOut;

    /**
     * 供应商简称
     */
    private String simpleName;

    /**
     * 外发供应商
     */
    private String suppliersOut;

    /**
     * sap同步状态(0=未同步,1=已同步)
     */
    private Boolean sapSyncStatus;

    /**
     * sap同步状态名称(0=未同步,1=已同步)
     */
    private String sapSyncStatusName;

    /**
     * sap同步返回消息
     */
    private String sapSyncReturnMessage;

    /**
     * 删除标识0=未删除,1=已删除
     */
    private Boolean delFlag;

    /**
     * 创建者id
     */
    private String creator;

    /**
     * 创建者姓名
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改者id
     */
    private String updater;

    /**
     * 修改者名称
     */
    private String updateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 款式色域集合
     */
    private List<ModelColourGroupViewDto> modelColourGroupList;


}
