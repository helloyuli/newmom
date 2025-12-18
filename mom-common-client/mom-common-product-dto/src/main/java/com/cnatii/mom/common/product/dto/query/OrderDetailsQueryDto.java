package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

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
public class OrderDetailsQueryDto implements Serializable {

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
     * 销售订单详情主键
     */
    private String id;

    /**
     * 销售订单详情主键列表
     */
    private List<String> idList;

    /**
     * 订单主键
     */
    private String orderId;
    /**
     * 订单主键
     */
    private String eqOrderId;

    /**
     * 订单表主键列表
     */
    private List<String> orderIdList;

    /**
     * 款式主键
     */
    private String styleId;
    /**
     * 精准匹配
     */
    private String eqStyleId;

    /**
     * 款式主键列表
     */
    private List<String> styleIdList;

    /**
     * 货号(款号+色组)
     */
    private String articleNo;
    private List<String> articleNoList;
    /**
     * 精准匹配
     */
    private String eqArticleNo;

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
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 款号 前端返回订单id
     */
    @QueryWrapperConfig(ignore = true)
    private String transferModelCode;



    /**
     * 排序状态
     */
    @QueryWrapperConfig(ignore = true)
    private Boolean sortStatus;

    /**
     * 查询字段
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> selectColumns;

    /**
     * 分组字段
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> groupByColumns;


    /**
     * 款号列表
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> modelCodeList;

    /**
     * 款号
     * */
    @QueryWrapperConfig(ignore = true)
    private String modelCode;



    /**
     * ESCM ID
     */
    private String escmId;

    /**
     * escmIdList
     * */
    private List<String> escmIdList;
}
