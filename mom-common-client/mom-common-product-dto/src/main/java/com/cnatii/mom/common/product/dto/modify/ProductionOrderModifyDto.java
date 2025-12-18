package com.cnatii.mom.common.product.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 生产订单表DTO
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
public class ProductionOrderModifyDto implements Serializable {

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
     * 主键ID
     */
    private String id;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 生产订单号
     */
    private String productionNumber;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式编码
     */
    private String modelCode;

    /**
     * 套装款号
     */
    private String suitModelCode;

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
     * 订单数量
     */
    private Integer orderQuantity;

    /**
     * 生产状态
     */
    private Integer productionStatus;

    /**
     * 创建人主键
     */
    private String creator;

    /**
     * 创建人姓名
     */
    private String createName;

    /**
     * 修改人主键
     */
    private String updater;

    /**
     * 修改人姓名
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
     * 翻单状态(0-否,1-是)
     * */
    private Integer replicationStatus;

    /**
     * 季度代码
     * */
    private String quarterCode;

    /**
     * 季度名称
     * */
    private String quarterName;


    /**
     * 最后订单批次
     */
    private String lastOrderBatch;


    /**
     * 最后订单批次名称
     */
    private String lastOrderBatchName;

    /**
     * 套装标识单个
     */
    private String suit;
}
