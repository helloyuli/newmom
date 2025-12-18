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
 * 物料调拨单DTO
 * </p>
 *
 * @author lfh
 * @since 2024-07-08
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class TransferReceiptQueryDto extends CommonQueryDto implements Serializable {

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
     * 物料调拨单id
     */
    private String id;

    /**
     * 物料调拨单id列表
     */
    private List<String> idList;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 调出物料库存id
     */
    private String stockDetailsReceiptId;


    /**
     * 调拨单编号
     */
    private String transferOrderNumber;


    /**
     * 物料编号
     */
    private String materialCode;


    /**
     * 物料名称
     */
    private String materialName;


    /**
     * 物料类型
     */
    private String materialType;


    /**
     * 款号
     */
    private String modelCode;


    /**
     * 货号
     */
    private String articleNo;


    /**
     * 颜色
     */
    private String color;


    /**
     * 库存数量
     */
    private BigDecimal stockQuantity;

    /**
     * 调拨数量
     */
    private BigDecimal transferQuantity;

    /**
     * 调拨款号
     */
    private String transferModelCode;

    /**
     * 调拨货号
     */
    private String transferArticleNo;


    /**
     * 调拨审核状态(0:待审核 1:已审核)
     */
    private Integer transferStatus;

    /**
     * 调拨审核结果(0:不通过 1:通过)
     */
    private Integer transferResult;

    /**
     * 审核人
     */
    private String reviewedBy;


    /**
     * 审核时间
     */
    private LocalDateTime auditTime;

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

    /**
     * 审核时间区间集合
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> auditTimeList;

    /**
     * 审核时间起
     */
    private LocalDateTime startAuditTime;

    /**
     * 审核时间止
     */
    private LocalDateTime endAuditTime;

}
