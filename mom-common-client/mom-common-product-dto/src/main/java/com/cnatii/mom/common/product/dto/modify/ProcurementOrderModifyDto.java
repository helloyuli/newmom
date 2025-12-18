package com.cnatii.mom.common.product.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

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
public class ProcurementOrderModifyDto implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 是否跳过自动填充数据（更新人，更新时间等）
     */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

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
     * 品牌主键
     * */
    private String brandId;

    /**
     * 品牌名称
     * */
    private String brandName;

    /**
     * 品类主键
     * */
    private String styleClassifyId;

    /**
     * 品类-name
     * */
    private String styleClassifyName;

    /**
     * 季度-字典表详情-name
     * */
    private String quarterDictionaryDetailName;

    /**
     * 季度-字典表详情-code
     * */
    private String quarterDictionaryDetailCode;

    /**
     * 阶段-字典表详情-name
     * */
    private String stageDictionaryDetailName;

    /**
     * 阶段-字典表详情-code
     * */
    private String stageDictionaryDetailCode;

    /**
     * 国家代码
     * */
    private String countryCode;

    /**
     * 国家名称
     * */
    private String countryName;

    /**
     * 审批状态(0:待提交 1:待审批 2:已通过 3:已取消 4:驳回)
     */
    private Integer approvalStatus;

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
     * 联查条件
     * */
    private String selectParam;

    /**
     * 审批意见
     * */
    private String approvalReason;
}
