package com.cnatii.mom.common.product.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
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
public class PurchaseDetailRateModifyDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;
    /**
    * 是否跳过自动填充数据（更新人，更新时间等）
    */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

    /**
     * 采购订单详情料率主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 采购订单明细表主键
     */
    private String purchaseDetailId;

    /**
     * 待采订单主键
     * */
    private String procurementOrderId;

    /**
     * 待采订单主键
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
     * 料率代码
     * */
    private String passRateCode;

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
     * 是否选择(1-是,0-否)
     * */
    private Integer chooseFlag;

    /**
     * 尺码区间
     */
    private String sizeRange;

    /**
     * 料率值拼接
     */
    private String passRateMontage;
}
