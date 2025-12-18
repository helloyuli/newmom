package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 销售订单表DTO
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
public class OrderQueryDto extends CommonQueryDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    /**
     * 页码
     */
    private Boolean delFlag;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 销售订单表主键
     */
    @QueryWrapperConfig(field = "id", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String id;

    /**
     * 销售订单表主键列表
     */
    @QueryWrapperConfig(field = "id", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> idList;

    /**
     * 租户号
     */
    @QueryWrapperConfig(field = "tenant_id", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String tenantId;
    /**
     * 精准匹配
     */
    @QueryWrapperConfig(field = "tenant_id", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String eqTenantId;

    /**
     * 销售订单号
     */
    @QueryWrapperConfig(field = "order_number", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String orderNumber;

    /**
     * 销售订单列表
     */
    private List<String> orderNumberList;

    /**
     * 精准匹配
     */
    @QueryWrapperConfig(field = "order_number", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String eqOrderNumber;

    /**
     * 来源订单号
     */
    @QueryWrapperConfig(field = "source_number", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String sourceNumber;
    /**
     * 精准匹配
     */
    @QueryWrapperConfig(field = "source_number", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String eqSourceNumber;

    /**
     * 款式主键
     */
    @QueryWrapperConfig(field = "style_id", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String styleId;
    /**
     * 精准匹配
     */
    @QueryWrapperConfig(field = "style_id", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String eqStyleId;

    /**
     * 款式主键列表
     */
    @QueryWrapperConfig(field = "style_id", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> styleIdList;

    /**
     * 订单属性
     */
    @QueryWrapperConfig(field = "order_attribute", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String orderAttribute;
    /**
     * 精准匹配
     */
    @QueryWrapperConfig(field = "order_attribute", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String eqOrderAttribute;

    /**
     * 销售类型
     */
    @QueryWrapperConfig(field = "sale_type", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String saleType;
    /**
     * 精准匹配
     */
    @QueryWrapperConfig(field = "sale_type", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String eqSaleType;

    /**
     * 入库仓库
     */
    @QueryWrapperConfig(field = "warehouse_id", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String warehouseId;
    /**
     * 精准匹配
     */
    @QueryWrapperConfig(field = "warehouse_id", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String eqWarehouseId;

    /**
     * 客户名称
     */
    @QueryWrapperConfig(field = "customer_id", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String customerId;
    /**
     * 精准匹配
     */
    @QueryWrapperConfig(field = "customer_id", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String eqCustomerId;

    /**
     * 送达方名称
     */
    @QueryWrapperConfig(field = "service_customer_id", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String serviceCustomerId;
    /**
     * 精准匹配
     */
    @QueryWrapperConfig(field = "service_customer_id", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String eqServiceCustomerId;

    /**
     * 需求合同交期
     */
    @QueryWrapperConfig(field = "delivery_time", queryWrapperEnum = QueryWrapperEnum.EQ)
    private LocalDate deliveryTime;

    /**
     * 下单时间
     */
    @QueryWrapperConfig(field = "order_time", queryWrapperEnum = QueryWrapperEnum.EQ)
    private LocalDate orderTime;

    /**
     * 是否免费
     */
    @QueryWrapperConfig(field = "free_flag", queryWrapperEnum = QueryWrapperEnum.EQ)
    private Boolean freeFlag;

    /**
     * 客户参考
     */
    @QueryWrapperConfig(field = "customer_example", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String customerExample;
    /**
     * 精准匹配
     */
    @QueryWrapperConfig(field = "customer_example", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String eqCustomerExample;

    /**
     * 计件单位
     */
    @QueryWrapperConfig(field = "order_unit", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String orderUnit;
    /**
     * 精准匹配
     */
    @QueryWrapperConfig(field = "order_unit", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String eqOrderUnit;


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
     * 来源
     */
    private String source;

    /**
     * 品牌
     */
    @QueryWrapperConfig(ignore = true)
    private String brandId;

    /**
     * 季度
     */
    @QueryWrapperConfig(ignore = true)
    private String quarter;

    /**
     * 阶段
     */
    @QueryWrapperConfig(ignore = true)
    private String stage;

    /**
     * 品名
     */
    @QueryWrapperConfig(ignore = true)
    private String styleClassifyName;

    /**
     * 订单批次
     */
    private String orderBatch;

    /**
     * 订单批次中文
     */
    private String orderBatchName;

    /**
     * 款号
     */
    @QueryWrapperConfig(ignore = true)
    private String modelCode;

    /**
     * 销售需求号
     */
    private String saleNum;

    /**
     * 销售需求行项目号
     */
    private String salePackage;


    /**
     * 国家主键
     */
    private String countryId;

    /**
     * 国家主键列表
     */
    private List<String> countryIdList;

    /**
     * 国家名称
     */
    private String countryName;


    /**
     * 调拨款号拼接
     */
    @QueryWrapperConfig(ignore = true)
    private String transferArticleNo;

    /**
     * 待采购订单主键
     */
    private String procurementOrderId;

    /**
     * 待采订单主键列表
     */
    private List<String> procurementOrderIdList;

    /**
     * 审核状态(false:未审核|true:已审核)
     */
    private Boolean auditStatus;

    /**
     * 生产订单列表
     * */
    private List<String> productNumberList;

    /**
     * 生产订单
     * */
    @QueryWrapperConfig(ignore = true)
    private String productNumber;
    /**
     * 生产订单(模糊查询)
     * */
    private String likeProductNumber;

    /**
     * 生产订单主键
     */
    @QueryWrapperConfig(ignore = true)
    private String productionOrderId;

    /**
     * ESCM ID
     */
    private String escmId;


    /**
     * 销售需求号
     */
    private List<String> saleNumList;

    /**
     * 销售需求行号
     */
    private List<String> salePackageList;

    /**
     * 系列
     */
    @QueryWrapperConfig(ignore = true)
    private String seriesId;
}
