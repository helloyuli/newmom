package com.cnatii.mom.common.product.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 采购销售订单DTO
 * </p>
 *
 * @author lfh
 * @since 2024-05-10
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ProcurementOrderViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 采购销售订单表主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 销售订单表主键
     */
    private String productOrderId;

    /**
     * 销售订单号
     */
    private String orderNumber;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式编号
     */
    private String modelCode;

    /**
     * 审批状态(0:待提交 1:待审批 2:已通过 3:已取消 4:驳回)
     */
    private Integer approvalStatus;

    /**
     * 审核状态中文
     * */
    private String approvalStatusName;

    /**
     * 季度name
     */
    private String quarterDictionaryDetailName;

    /**
     * 阶段name
     */
    private String stageDictionaryDetailName;

    /**
     * 针梭织name
     */
    private String knitWovenDictionaryDetailName;

    /**
     * 大货成衣厂
     */
    private String developDictionaryDetailName;

    /**
     * 国家名称
     */
    private String countryName;

    /**
     * 国家代码
     */
    private String countryCode;

    /**
     * 品牌
     */
    private String brandName;

    /**
     * 品名
     */
    private String styleClassifyName;

    /**
     * 订单数量
     */
    private Long orderQuality;

    /**
     * 订单批次中文
     */
    private String orderBatchName;

    /**
     * 款式图片集合
     */
    private List<String> imgUrlList;

    /**
     * 计件单位
     */
    private String orderUnitName;

    /**
     * 销售类型中文
     */
    private String saleTypeName;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 订单属性中文
     */
    private String orderAttributeName;

    /**
     * 入库仓库中文
     */
    private String warehouseName;

    /**
     * 基础数据业务板块-主键
     */
    private String businessPieceName;

    /**
     * 基础数据系列-主键
     */
    private String seriesName;

    /**
     * 故事包
     */
    private String storyPack;

    /**
     * 客户名称中文
     */
    private String customerName;

    /**
     * 下单时间
     */
    private LocalDate orderTime;

    /**
     * 来源
     */
    private String source;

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
     * 品牌主键
     * */
    private String brandId;

    /**
     * 品类主键
     * */
    private String styleClassifyId;

    /**
     * 季度-字典表详情-code
     * */
    private String quarterDictionaryDetailCode;

    /**
     * 阶段-字典表详情-code
     * */
    private String stageDictionaryDetailCode;

    /**
     * 联查条件
     * */
    private String selectParam;

    /**
     * 审批意见
     * */
    private String approvalReason;

    /**
     * 按钮是否可用(0:显示编辑,作废按钮 1:显示编辑 2.重构 3:无按钮)
     */
    private Integer btnsStatus;
}
