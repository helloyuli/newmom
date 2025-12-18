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
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 采购订单详情料率表DTO
 * </p>
 *
 * @author WangY
 * @since 2024-05-16
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class PurchaseDetailRateQueryDto extends CommonQueryDto implements Serializable {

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
     * 采购订单详情料率主键
     */
    private String id;

    /**
     * 采购订单详情料率主键列表
     */
    private List<String> idList;

    /**
     * 采购订单明细表主键
     */
    private String purchaseDetailId;

    /**
     * 采购订单明细表主键
     * */
    private List<String> purchaseDetailIdList;

    /**
    * 精准匹配
    */
    private String  eqPurchaseDetailId;

    /**
     * 待采订单主键
     * */
    private String procurementOrderId;

    /**
     * 待采订单主键列表
     * */
    private List<String> procurementOrderIdList;

    /**
     * 待采订单货号主键
     * */
    private String purchaseOrderArticleId;

    /**
     * 货号
     * */
    private String articleNo;

    /**
     * 料率名称
     */
    private String passRateName;
    /**
    * 精准匹配
    */
    private String  eqPassRateName;

    /**
     * 料率
     */
    private BigDecimal passRate;

    /**
     * 下单数
     */
    private BigDecimal singleQuantity;

    /**
     * 差值
     */
    private BigDecimal different;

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
