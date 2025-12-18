package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 生产订单关联国家
 * </p>
 *
 * @author hcy
 * @since 2025-08-11
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ProductionOrderCountry extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 生产订单主键
     */
    private String productionOrderId;

    /**
     * 生产订单号
     */
    private String productionNumber;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 款式编码
     */
    private String modelCode;

    /**
     * 套装款号
     */
    private String suitModelCode;


    /**
     * 货号
     */
    private String articleNo;


    /**
     * 套装标识
     */
    private String suit;


    /**
     * 国家代码
     */
    private String countryCode;


    /**
     * 国家名称
     */
    private String countryName;

    /**
     * 翻单状态(0-否,1-是)
     * */
    private Integer replicationStatus;

    /**
     * 季度代码
     * */
    private String quarterCode;

    /**
     * 季度名称
     * */
    private String quarterName;

    /**
     * 订单唯一性标识(production_number,suit_model_code,article_no,delivery_time,country_code)
     */
    private String orderUnique;

    /**
     * 销售和分销凭证号
     * */
    private String vbeln;

    /**
     * 销售和分销凭证的项目号
     * */
    private String posnr;

    /**
     * 同步状态(0未同步|1已同步)
     */
    private Boolean syncStatus;

    /**
     * 删除标识
     */
    @TableLogic
    @TableField("del_flag")
    private Boolean delFlag;
}
