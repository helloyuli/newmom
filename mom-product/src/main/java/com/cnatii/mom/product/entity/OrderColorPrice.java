package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 销售订单颜色金额表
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
public class OrderColorPrice extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 销售订单颜色金额表主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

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
     * 删除标识
     */
    @TableLogic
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
    @TableField("scm_required_contract_date")
    private LocalDateTime scmRequiredContractDate;

    /**
     * FOB价格
     */
    @TableField("fob_price")
    private BigDecimal fobPrice;

    /**
     * FOB币种
     */
    @TableField("fob_unit")
    private String fobUnit;

    /**
     * 税率
     */
    @TableField("tax_rate")
    private BigDecimal taxRate;

    /**
     * 大概数量
     */
    @TableField("approximate_quantity")
    private Integer approximateQuantity;

    /**
     * 责任方
     */
    @TableField("responsible_party")
    private String responsibleParty;

    /**
     * 原因分类
     */
    @TableField("reason_category")
    private String reasonCategory;

    /**
     * 二级供应商
     */
    @TableField("secondary_supplier")
    private String secondarySupplier;

    /**
     * 二选备料数量
     */
    @TableField("second_option_material_quantity")
    private Integer secondOptionMaterialQuantity;

    /**
     * 销售需求编号
     */
    @TableField("sales_requirement_id")
    private String salesRequirementId;

    /**
     * 销售需求行号
     */
    @TableField("sales_requirement_line_num")
    private String salesRequirementLineNum;

    /**
     * 采购单号
     */
    @TableField("po_number")
    private String poNumber;

    /**
     * 行项目
     */
    @TableField("line_item")
    private String lineItem;

    /**
     * 面料
     */
    @TableField("material")
    private String material;

    /**
     * 面料确认配套期
     */
    @TableField("fabric_confirmation")
    private String fabricConfirmation;

    /**
     * 物料确认配套期
     */
    @TableField("material_confirmation")
    private String materialConfirmation;

    /**
     * 瓶颈
     */
    @TableField("bottleneck")
    private String bottleneck;

    /**
     * 供应商采购实体
     */
    @TableField("supplier_procurement_entity")
    private String supplierProcurementEntity;

    /**
     * 供应商采购主体编码
     */
    @TableField("supplier_procurement_code")
    private String supplierProcurementCode;

    /**
     * 采购主体代码
     */
    @TableField("procurement_entity_code")
    private String procurementEntityCode;

    /**
     * 采购主体
     */
    @TableField("procurement_entity")
    private String procurementEntity;

    /**
     * 备注
     */
    @TableField("memo")
    private String memo;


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
     * 特殊工艺
     */
    private String specialProcess;
}
