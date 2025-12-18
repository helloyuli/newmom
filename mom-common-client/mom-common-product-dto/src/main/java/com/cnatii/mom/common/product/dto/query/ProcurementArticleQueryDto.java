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
 * 待采购订单货号表DTO
 * </p>
 *
 * @author WangY
 * @since 2024-05-14
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ProcurementArticleQueryDto extends CommonQueryDto implements Serializable {

    @Serial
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
     * 采购订单货号表
     */
    private String id;

    /**
     * 采购订单货号表列表
     */
    private List<String> idList;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 待采购订单主键
     */
    private String procurementOrderId;

    /**
     * 待采购订单主键
     * */
    private List<String> procurementOrderIdList;

    /**
     * 预下单数量
     */
    private Long preOrderQuantity;

    /**
     * 精准数量
     */
    private Long accurateQuantity;

    /**
     * 变更数量
     */
    private Long changeQuantity;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
