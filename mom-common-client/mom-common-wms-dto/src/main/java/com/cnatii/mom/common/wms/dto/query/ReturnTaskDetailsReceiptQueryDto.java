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
 * 退货任务明细(退货单)DTO
 * </p>
 *
 * @author lfh
 * @since 2024-12-27
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ReturnTaskDetailsReceiptQueryDto extends CommonQueryDto implements Serializable {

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
     * 退货任务明细id
     */
    private String id;

    /**
     * 退货任务明细id列表
     */
    private List<String> idList;

    /**
     * 租户ID
     */
    private String tenantId;


    /**
     * 退货明细单号
     */
    private String returnDetailNumber;


    /**
     * 退货数量
     */
    private BigDecimal returnQuantity;

    /**
     * 退货是否完成(0:未完成,1:已完成)
     */
    private Integer returnDetailStatus;

    /**
     * 库存明细主键
     */
    private String stockDetailsReceiptId;


    /**
     * 发货明细id(物料二维码)
     */
    private String shippingOrderDetailsId;

    /**
     * 发货明细id(物料二维码) 集合
     */
    private List<String> shippingOrderDetailsIdList;


    /**
     * 备注
     */
    private String remark;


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
     * 创建时间起
     */
    private LocalDateTime startUpdateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endUpdateTime;

    /**
     * 退货任务id
     */
    private String returnTaskReceiptId;


    /**
     * 退货任务id集合
     */
    private List<String> returnTaskReceiptIdList;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 供应商
     */
    private String customer;

    /**
     * 采购单号
     */
    private String procureCode;

    /**
     * 操作时间区间
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> updateTimeList;

    /**
     * 物料编号
     */
    private String materialCode;

    /**
     * 物料名称
     */
    private String materialName;


}
