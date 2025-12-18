package com.cnatii.mom.common.product.dto.query;

import lombok.*;
import lombok.experimental.Accessors;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.io.Serial;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 销售订单加数表DTO
 * </p>
 *
 * @author WangY
 * @since 2025-06-21
 */
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class OrderAddQuantityQueryDto extends CommonQueryDto implements Serializable {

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
     * 销售订单加数表主键
     */
    private String id;

    /**
     * 销售订单加数表主键列表
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;


    /**
     * 生产订单主键
     */
    private String productionOrderId;
    private List<String> productionOrderIdList;



    /**
     * 生产订单号
     */
    private String productionOrderNumber;

    /**
     * 生产订单号
     */
    private List<String> productionOrderNumberList;

    /**
     * 款式主键
     */
    private String styleId;

    /**
     * 开发款号
     * */
    private String developmentStyleNo;


    /**
     * 货号(款号+色组)
     */
    private String articleNo;


    /**
     * 套装货号拼接(T1-1,T2-1)
     */
    private String articleNoSuitJoint;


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

}
