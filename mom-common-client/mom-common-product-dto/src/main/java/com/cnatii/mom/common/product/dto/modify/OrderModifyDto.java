package com.cnatii.mom.common.product.dto.modify;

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
public class OrderModifyDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 销售订单表主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 销售订单号
     */
    private String orderNumber;

    /**
     * 待采购订单主键
     * */
    private String procurementOrderId;

    /**
     * 来源订单号
     */
    private String sourceNumber;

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
     * 备注
     */
    private String memo;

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
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 动态尺码表格
     */
    private transient Object trendsTable;

    /**
     * 单位名称
     */
    private String orderUnitName;

    /**
     * 来源
     * */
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
     * 开放日期
     * */
    private LocalDateTime openDate;


    /**
     * 订单排产状态
     */
    private Integer plantWaitStatus;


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
