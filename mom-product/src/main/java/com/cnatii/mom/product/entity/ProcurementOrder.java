package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 采购销售订单
 * </p>
 *
 * @author lfh
 * @since 2024-05-10
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ProcurementOrder extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 采购销售订单表主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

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
     * 联查条件
     * */
    private String selectParam;

    /**
     * 审批意见
     * */
    private String approvalReason;

}
