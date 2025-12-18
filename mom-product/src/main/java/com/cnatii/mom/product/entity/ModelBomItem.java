package com.cnatii.mom.product.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;


/**
 * <p>
 * 款式BOM-关联明细
 * </p>
 *
 * @author hcy
 * @since 2023-09-19
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ModelBomItem extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 款式BOM-关联明细主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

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
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;

}
