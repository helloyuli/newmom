package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.*;
import lombok.experimental.Accessors;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.io.Serial;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 生产订单表DTO
 * </p>
 *
 * @author WangY
 * @since 2025-06-22
 */
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ProductionOrderQueryDto extends CommonQueryDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

    /**
     * 页码
     */
    @QueryWrapperConfig(ignore = true)
    private Integer index;

    /**
     * 每页大小
     */
    @QueryWrapperConfig(ignore = true)
    private Integer size;


    /**
     * 主键ID
     */
    @QueryWrapperConfig(field = "id", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String id;

    /**
     * 主键ID列表
     */
    @QueryWrapperConfig(field = "id", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> idList;

    /**
     * 租户ID
     */
    @QueryWrapperConfig(field = "tenant_id", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String tenantId;


    /**
     * 生产订单号
     */
    @QueryWrapperConfig(field = "production_number", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String productionNumber;

    /**
     * 生产订单号列表
     * */
    @QueryWrapperConfig(field = "production_number", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> productionNumberList;

    /**
     * 款式主键
     */
    @QueryWrapperConfig(field = "model_id", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String modelId;


    /**
     * 款式编码
     */
    @QueryWrapperConfig(field = "model_code", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String modelCode;

    /**
     * 款式编码模糊查询
     * */
    @QueryWrapperConfig(field = "model_code", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String modelCodeLike;

    /**
     * 套装款号
     */
    @QueryWrapperConfig(field = "suit_model_code", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String suitModelCode;

    /**
     * 套装款号模糊查询
     * */
    @QueryWrapperConfig(field = "suit_model_code", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String likeSuitModelCode;

    /**
     * 预订单数量
     */
    @QueryWrapperConfig(field = "pre_order_quantity", queryWrapperEnum = QueryWrapperEnum.EQ)
    private Integer preOrderQuantity;

    /**
     * 初订单数量
     */
    @QueryWrapperConfig(field = "first_order_quantity", queryWrapperEnum = QueryWrapperEnum.EQ)
    private Integer firstOrderQuantity;

    /**
     * 最终订单数量
     */
    @QueryWrapperConfig(field = "final_order_quantity", queryWrapperEnum = QueryWrapperEnum.EQ)
    private Integer finalOrderQuantity;

    /**
     * 正式订单数量
     */
    @QueryWrapperConfig(field = "order_quantity", queryWrapperEnum = QueryWrapperEnum.EQ)
    private Integer confirmOrderQuantity;

    /**
     * 订单数量
     */
    @QueryWrapperConfig(field = "order_quantity", queryWrapperEnum = QueryWrapperEnum.EQ)
    private Integer orderQuantity;

    /**
     * 生产状态
     */
    @QueryWrapperConfig(field = "production_status", queryWrapperEnum = QueryWrapperEnum.EQ)
    private Integer productionStatus;


    /**
     * 创建时间起
     */
    @QueryWrapperConfig(field = "create_time", queryWrapperEnum = QueryWrapperEnum.GE)
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    @QueryWrapperConfig(field = "create_time", queryWrapperEnum = QueryWrapperEnum.LE)
    private LocalDateTime endCreateTime;

    /**
     * 季度代码
     * */
    private String quarterCode;

    /**
     * 季度代码列表
     * */
    @QueryWrapperConfig(field = "quarter_code", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> quarterCodeList;

    /**
     * 款式代码列表
     * */
    @QueryWrapperConfig(field = "model_code", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> modelCodeList;

    /**
     * 展现类型:1.生产明细，2.颜色汇总，3.国家汇总
     * */
    @QueryWrapperConfig(ignore = true)
    private Integer showType;


    /**
     * 品牌主键
     */
    private String brandId;


    /**
     * 阶段代码
     */
    @QueryWrapperConfig(ignore = true)
    private String stageCode;

    /**
     * 货号
     * */
    @QueryWrapperConfig(ignore = true)
    private String articleNo;


    /**
     * 套装标识单个
     */
    private String suit;

    /**
     * 翻单状态(0-否,1-是)
     * */
    @QueryWrapperConfig(field = "replication_status", queryWrapperEnum = QueryWrapperEnum.EQ)
    private Integer replicationStatus;
}
