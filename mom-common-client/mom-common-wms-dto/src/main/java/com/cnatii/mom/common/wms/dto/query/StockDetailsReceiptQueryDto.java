package com.cnatii.mom.common.wms.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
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
 * 库存详情表DTO
 * </p>
 *
 * @author lfh
 * @since 2024-07-24
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class StockDetailsReceiptQueryDto extends CommonQueryDto implements Serializable {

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
     * 库存详情id
     */
    private String id;

    /**
     * 库存详情id列表
     */
    private List<String> idList;

    /**
     * 租户ID
     */
    private String tenantId;


    /**
     * 库存主表id
     */
    private String stockReceiptId;

    /**
     * 库存主表id集合
     */
    private List<String> stockReceiptIdList;


    /**
     * 库存数量
     */
    private BigDecimal stockQuantity;

    /**
     * 缸号
     */
    private String deliveryDyelot;


    /**
     * 颜色
     */
    private String color;


    /**
     * 门幅
     */
    private String width;


    /**
     * 克重
     */
    private String gram;


    /**
     * 单位
     */
    private String unit;


    /**
     * 物料类型
     */
    private String materialType;


    /**
     * 卷号
     */
    private String volumeNumber;


    /**
     * 入库单id
     */
    private String inReceiptId;

    /**
     * 入库单id集合
     */
    private List<String> inReceiptIdList;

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
     * 发货单详情id
     */
    private String shippingOrderDetailsId;

    /**
     * 发货单详情id集合
     */
    private List<String> shippingOrderDetailsIdList;

    /**
     * 款号
     */
    @QueryWrapperConfig(ignore = true)
    private String modelCode;

    /**
     * 物料编号
     */
    @QueryWrapperConfig(ignore = true)
    private String materialCode;

    /**
     * 物料名称
     */
    @QueryWrapperConfig(ignore = true)
    private String materialName;

    /**
     * 货号
     */
    @QueryWrapperConfig(ignore = true)
    private String articleNo;

    /**
     * 入库时间区间集合
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> inPutTimeList;

    /**
     * 客户名称
     */
    private String customer;

    /**
     * 库存数量 不能为0
     */
    private Boolean stockQuantityNotZero;

    /**
     * 是否生成退货标识(0:否 1:是)
     */
    private Integer returnStatus;

    /**
     *
     * 选择款式信息
     */
    @QueryWrapperConfig(ignore = true)
    private List<ModelViewDto> modelViewDtoList;

}
