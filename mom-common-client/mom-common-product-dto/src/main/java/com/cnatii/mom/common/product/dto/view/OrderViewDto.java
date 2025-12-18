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
public class OrderViewDto implements Serializable {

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
     */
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

//    /**
//     * 客户国家名称
//     * */
//    private String customerCountryName;
//
//    /**
//     * 客户国家代码
//     * */
//    private String customerCountryCode;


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
     * 是否免费名称
     */
    private String freeFlagName;

    /**
     * 客户参考
     */
    private String customerExample;

    /**
     * 计件单位
     */
    private String orderUnit;

    /**
     * 单位名称
     */
    private String orderUnitName;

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
     * 审批状态(0:待提交 1:待审批 2:已通过 3:已取消 4:驳回)
     */
    private String approvalStatus;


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
     * 动态尺码表格
     */
    private transient Object trendsTable;

    /**
     * 动态尺码表格
     */
    private transient Object trendsDetailTable;

    /**
     * 订单数量
     */
    private Long orderQuality;

    /**
     * 品牌名称
     */
    private String brandName;

    /**
     * 品名
     */
    private String styleClassifyName;


    /**
     * 季度代码
     */
    private String quarterDictionaryDetailCode;

    /**
     * 季度
     */
    private String quarterDictionaryDetailName;

    /**
     * 阶段
     */
    private String stageDictionaryDetailName;

//    /**
//     * 图片
//     */
//    private String image;

    /**
     * 款式图片集合
     */
    private List<String> imgUrlList;

    /**
     * 针梭织-字典表详情-name
     */
    private String knitWovenDictionaryDetailName;

    /**
     * 系列
     */
    private String seriesName;

    /**
     * 业务板块
     */
    private String businessPieceName;

    /**
     * 来源
     */
    private String source;

    /**
     * 来源名称
     */
    private String sourceName;

    /**
     * 选择的款式详情
     */
    private List<ModelViewDto> modelList;

    /**
     * 货号明细
     */
    private List<OrderColorPriceViewDto> priceList;

    /**
     * 订单明细列表
     * */
    private List<OrderDetailsViewDto> detailList;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 主题
     */
    private String topicName;

    /**
     * 故事包
     */
    private String storyPack;

    /**
     * 订单批次
     */
    private String orderBatch;

    /**
     * 订单批次中文
     */
    private String orderBatchName;


    /**
     * 采购订单号
     */
    private String poNum;

    /**
     * 采购订单行项目号
     */
    private String poPackage;

    /**
     * 销售需求号
     */
    private String saleNum;

    /**
     * 销售需求行项目号
     */
    private String salePackage;

    /**
     * 大货款号
     */
    private String larStyleNo;

    /**
     * 大货成衣厂
     */
    private String larFactory;

    /**
     * 下单数量
     */
    private Integer totalQuantity;

    /**
     * 模糊数量
     */
    private Integer prospectQuantity;

    /**
     * 预下单数量
     */
    private Integer preQty;

    /**
     * 合同号
     */
    private String contractNo;

    /**
     * 确认合同状态
     */
    private Boolean checkContract;

    /**
     * 确认合同人
     */
    private String checkContractUser;

    /**
     * 确认合同日期
     */
    private LocalDateTime checkContractDate;

    /**
     * 确认合同期
     */
    private LocalDateTime confirmContractDate;


    /**
     * 国家主键
     */
    private String countryId;

    /**
     * 国家代码
     */
    private String countryCode;

    /**
     * 国家名称
     */
    private String countryName;

    /**
     * @describe 该订单能否编辑
     * @author sxm
     * @date 2024/1/5 16:50
     **/
    private Integer btnsStatus;

    /**
     * 开放日期
     */
    private LocalDateTime openDate;

    /**
     * 订单排产状态
     */
    private Integer plantWaitStatus;

    /**
     * 审核状态
     */
    private Boolean auditStatus;

    /**
     * 审核状态名称
     */
    private String auditStatusName;

    /**
     * 订单审核人
     */
    private String auditor;

    /**
     * 订单审核人名称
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
     * 翻单状态(0-否,1-是)
     * */
    private Integer replicationStatus;


    /**
     * ESCM ID
     */
    private String escmId;


    /**
     * 短出数
     */
    private Integer shortage;

    /**
     * 订单名称
     */
    private String orderName;

    /**
     * 套装标识
     */
    private String suit;

    /**
     * 套装款号
     */
    private String suitModelCode;


    /**
     * 加数列表
     */
    private List<OrderAddQuantityViewDto> addQuantityList;
}
