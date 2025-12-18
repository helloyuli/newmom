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
 * 款式BOM-关联明细DTO
 * </p>
 *
 * @author hcy
 * @since 2023-09-19
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelBomItemModifyDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 应用授权主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式基础信息主键
     */
    private String modelId;

    /**
     * 款式bom主键
     */
    private String modelBomId;

    /**
     * 款式色域主键
     */
    private String modelColourGroupId;

    /**
     * 色域货号
     */
    private String colourArticleNo;

    /**
     * 老的套装货号
     */
    private String oldArticleNo;

    /**
     * 套装标识单个
     */
    private String suit;


    /**
     * 色域信息
     */
    private String colourDetails;

    /**
     * 色组号
     */
    private String colourDictionaryDetailCode;

    /**
     * 色组名称
     */
    private String colourDictionaryDetailName;


    /**
     * 色组值
     */
    private String colourDictionaryDetailValue;

    /**
     * 颜色信息(bom手动填写)
     */
    private String itemColour;

    /**
     * 排序
     */
    private Integer sort;

    /**
     * 分配库存
     */
    private Integer allocationNumber;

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

}
