package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.cnatii.mom.common.mybatis.typeHandler.BooleanToTinyintHandler;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 销售订单表
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
@TableName(autoResultMap = true)
public class Order extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 销售订单表主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 销售订单号
     */
    private String orderNumber;

    /**
     * 来源订单号
     */
    private String sourceNumber;

    /**
     * 待采购订单主键
     * */
    private String procurementOrderId;

    /**
     * 款式主键
     */
    private String styleId;

    /**
     * 订单属性
     */
    private String orderAttribute;

    /**
     * 销售类型
     */
    private String saleType;

    /**
     * 入库仓库
     */
    private String warehouseId;

    /**
     * 客户名称
     */
    private String customerId;

    /**
     * 送达方名称
     */
    private String serviceCustomerId;

    /**
     * 需求合同交期
     */
    private LocalDate deliveryTime;

    /**
     * 工厂交付日期
     */
    private LocalDate factoryDeliveryTime;

    /**
     * 下单时间
     */
    private LocalDate orderTime;

    /**
     * 是否免费
     */
    private Boolean freeFlag;

    /**
     * 客户参考
     */
    private String customerExample;

    /**
     * 计件单位
     */
    private String orderUnit;


    /**
     * 订单属性中文
     */
    private String orderAttributeName;

    /**
     * 销售类型中文
     */
    private String saleTypeName;

    /**
     * 入库仓库中文
     */
    private String warehouseName;

    /**
     * 客户名称中文
     */
    private String customerName;

    /**
     * 送达方中文
     */
    private String serviceCustomerName;

    /**
     * 备注
     */
    private String memo;

    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;

    /**
     * orderUnitName
     */
    private String orderUnitName;

    /**
     * 来源
     */
    private String source;

    /**
     * 订单批次
     * */
    private String orderBatch;

    /**
     * 订单批次中文
     * */
    private String orderBatchName;

    /**
     * 采购订单号
     * */
    private String poNum;

    /**
     * 采购订单行项目号
     * */
    private String poPackage;

    /**
     * 销售需求号
     * */
    private String saleNum;

    /**
     * 销售需求行项目号
     * */
    private String salePackage;

    /**
     * 大货款号
     * */
    private String larStyleNo;

    /**
     * 大货成衣厂
     * */
    private String larFactory;

    /**
     * 下单数量
     * */
    private Integer totalQuantity;

    /**
     * 模糊数量
     * */
    private Integer prospectQuantity;

    /**
     * 预下单数量
     * */
    private Integer preQty;

    /**
     * 合同号
     * */
    private String contractNo;

    /**
     * 确认合同状态
     * */
    private Boolean checkContract;

    /**
     * 确认合同人
     * */
    private String checkContractUser;

    /**
     * 确认合同日期
     * */
    private LocalDateTime checkContractDate;

    /**
     * 确认合同期
     * */
    private LocalDateTime confirmContractDate;

    /**
     * 开放日期
     * */
    private LocalDateTime openDate;

    /**
     * 国家主键
     * */
    private String countryId;

    /**
     * 国家代码
     * */
    private String countryCode;

    /**
     * 国家名称
     * */
    private String countryName;

    /**
     * 订单排产状态 1-待排  2-已排 3-计划中
     */
    private Integer plantWaitStatus;

    /**
     * 审核状态(默认0:未审核,|1:已审核)
     */
    @TableField(typeHandler = BooleanToTinyintHandler.class)
    private Boolean auditStatus;

    /**
     * 订单审核人
     */
    private String auditor;

    /**
     * 订单审核人姓名
     */
    private String auditName;

    /**
     * 订单审核时间
     */
    private LocalDateTime auditTime;

    /**
     * 生产订单号
     */
    private String productNumber;

    /**
     * 开发款号
     * */
    private String developmentStyleNo;

    /**
     * 吊牌品名
     * */
    private String itemName;

    /**
     * 开发成品供应商
     * */
    private String finishedProductSupplier;

    /**
     * 快反类型
     * */
    private String quickResponseType;

    /**
     * sap业务类型
     * */
    private String sapBusinessType;

    /**
     * sap订单号
     */
    private String sapNo;

    /**
     * 赛事
     * */
    private String game;

    /**
     * 计划业务类型
     * */
    private String planBusinessCategory;

    /**
     * 应季类型
     * */
    private String seasonalType;

    /**
     * 上市波段
     * */
    private String launchWave;

    /**
     * 子系列
     * */
    private String subSeries;

    /**
     * ESCM ID
     */
    private String escmId;

    /**
     * 订单名称
     */
    private String orderName;
}
