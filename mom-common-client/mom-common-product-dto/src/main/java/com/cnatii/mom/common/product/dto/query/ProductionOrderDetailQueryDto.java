package com.cnatii.mom.common.product.dto.query;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.io.Serial;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 生产订单详情表DTO
 * </p>
 *
 * @author WangY
 * @since 2025-06-22
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ProductionOrderDetailQueryDto extends CommonQueryDto implements Serializable {

    @Serial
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
     * 主键ID
     */
    private String id;

    /**
     * 主键ID列表
     */
    private List<String> idList;


    /**
     * 生产订单号
     */
    private String productionNumber;


    /**
     * 生产订单主键
     */
    private String productionOrderId;

    /**
     * 生产订单主键列表
     * */
    private List<String> productionOrderIdList;

    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 款式编码
     */
    private String modelCode;


    /**
     * 货号(款号+色组)
     */
    private String articleNo;


    /**
     * 预订单数量
     */
    private Integer preOrderQuantity;

    /**
     * 初订单数量
     */
    private Integer firstOrderQuantity;

    /**
     * 最终订单数量
     */
    private Integer finalOrderQuantity;

    /**
     * 正式订单数量
     */
    private Integer confirmOrderQuantity;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
