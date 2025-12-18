package com.cnatii.mom.common.product.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 销售订单详情表DTO
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class OrderDetailsViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 销售订单详情主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 订单主键
     */
    private String orderId;

    /**
     * 款式主键
     */
    private String styleId;

    /**
     * 货号(款号+色组)
     */
    private String articleNo;

    /**
     * 套装货号拼接(T1-1,T2-1)
     */
    private String articleNoSuitJoint ;

    /**
     * 颜色
     */
    private String colour;

    /**
     * 尺码
     */
    private String measures;

    /**
     * 数量
     */
    private Long number;

    /**
     * 按尺码汇总的数量
     * */
    private Long sumNumber;

    /**
     * 所有批次合计数量
     * */
    private Long batchNumber;

    /**
     * 当此待排的数量
     * */
    private Long currentNumber;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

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
     * 合同交付日期
     */
    private LocalDateTime deliveryTime;

    /**
     * 款号
     * */
    private String modelCode;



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
     * 国家
     * */
    private String countryCode;

    /**
     * 国家
     */
    private String countryName;

    /**
     * 合同交期
     * */
    private LocalDate deliveryDate;


    /**
     * escm 主键
     * */
    private String escmId;
}
