package com.cnatii.mom.common.product.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 销售订单颜色金额表DTO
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
public class OrderColorPriceViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 销售订单颜色金额表主键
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
     * 金额
     */
    private BigDecimal price;

    /**
     * 货号下的数量合计
     * */
    private Long sumNumber;


    /**
     * 预估数量
     */
    private Long estimatedQuantity;

    /**
     * 预下单数量
     */
    private Long preOrderQuantity;

    /**
     * 精准数量
     * */
    private Long accurateQuantity;

    /**
     * 合计数量
     * */
    private Long sumQuantity;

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
     * 开发货号
     * */
    private String styleNum;

    /**
     * 上传文件ID
     * */
    private String uplid;

    /**
     * 行号
     * */
    private String lineId;

    /**
     * 销售和分销凭证号
     * */
    private String vbeln;

    /**
     * 销售和分销凭证的项目号
     * */
    private String posnr;

    /**
     * 确认合同日期
     */
    private LocalDateTime confirmContractDate;


    /**
     * 订单下发颜色
     * */
    private String orderAssignedColor;

    /**
     * 要求交期
     * */
    private LocalDateTime requiredDeliveryDate;

    /**
     * 合同号
     */
    private String contractNo;

    /**
     * SCM要求合同日期
     */
    private LocalDateTime scmRequiredContractDate;

    /**
     * FOB价格
     */
    private BigDecimal fobPrice;

    /**
     * FOB币种
     */
    private String fobUnit;

    /**
     * 税率
     */
    private BigDecimal taxRate;

    /**
     * 大概数量
     */
    private Integer approximateQuantity;

    /**
     * 责任方
     */
    private String responsibleParty;

    /**
     * 原因分类
     */
    private String reasonCategory;

    /**
     * 二级供应商
     */
    private String secondarySupplier;

    /**
     * 二选备料数量
     */
    private Integer secondOptionMaterialQuantity;

    /**
     * 销售需求编号
     */
    private String salesRequirementId;

    /**
     * 销售需求行号
     */
    private String salesRequirementLineNum;

    /**
     * 采购单号
     */
    private String poNumber;

    /**
     * 行项目
     */
    private String lineItem;

    /**
     * 面料
     */
    private String material;

    /**
     * 面料确认配套期
     */
    private String fabricConfirmation;

    /**
     * 物料确认配套期
     */
    private String materialConfirmation;

    /**
     * 瓶颈
     */
    private String bottleneck;

    /**
     * 供应商采购主体编码
     */
    private String supplierProcurementCode;

    /**
     * 供应商采购实体
     */
    private String supplierProcurementEntity;

    /**
     * 采购主体代码
     */
    private String procurementEntityCode;

    /**
     * 采购主体
     */
    private String procurementEntity;

    /**
     * 备注
     */
    private String memo;


    /**
     * 模糊数量
     * */
    private Integer prospectQuantity;


    /**
     * 材料要求配套期
     */
    private LocalDate materialRequirementMatchingPeriod;

    /**
     * 材料配套交货期
     * */
    private LocalDate materialDeliveryPeriod;

    /**
     * 成衣厂复材料期
     * */
    private LocalDate garmentFactoryMaterialConfirmationPeriod;

    /**
     * 成衣厂复期
     * */
    private LocalDate garmentFactoryConfirmationPeriod;

    /**
     * 要求最晚材料配套期
     * */
    private LocalDate latestMaterialMatchingPeriod;

    /**
     * 要求需求合同期
     * */
    private LocalDate requiredContractPeriod;

    /**
     * FILASAM
     * */
    private String filasam;

    /**
     * FILA成衣生产周期
     * */
    private String filaGarmentProductionCycle;

    /**
     * FILA生产周期
     * */
    private String filaProductionCycle;

    /**
     * 导入主键
     * */
    private String importPrimaryKey;


    /**
     * escm 主键
     * */
    private String escmId;


    /**
     * 交货日期
     */
    private LocalDate deliveryTime;

    /**
     * 特殊工艺
     */
    private String specialProcess;

    /**
     * 款号
     */
    private String modelCode;
}
