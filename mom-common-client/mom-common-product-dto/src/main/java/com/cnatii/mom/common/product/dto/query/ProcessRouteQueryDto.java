package com.cnatii.mom.common.product.dto.query;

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
public class ProcessRouteQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID=1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 主键id
     */
    private String id;

    /**
     * 不等于的主键id
     */
    private String neId;

    /**
     * 主键id列表
     */
    private List<String> idList;

    /**
     * 租户id
     */
    private String tenantId;

    /**
     * 款式id
     */
    private String modelId;

    /**
     * 款式主键列表
     */
    private List<String> modelIdList;

    /**
     * 款式code
     */
    private String styleCode;


    /**
     * 货号
     */
    private String articleNo;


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
     * 外发供应商
     */
    private String suppliersOut;

    /**
     * sap同步状态(0=未同步,1=已同步)
     */
    private Boolean sapSyncStatus;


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
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
