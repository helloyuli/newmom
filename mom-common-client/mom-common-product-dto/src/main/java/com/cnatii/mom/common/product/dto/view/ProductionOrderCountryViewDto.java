package com.cnatii.mom.common.product.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 生产订单关联国家DTO
 * </p>
 *
 * @author hcy
 * @since 2025-08-11
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ProductionOrderCountryViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private String id;

    /**
     * 租户ID
     */
    private String tenantId;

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
     * 品类主键
     */
    private String styleClassifyId;

    /**
     * 品类名称
     */
    private String styleClassifyName;

    /**
     * 基础数据品牌-主键
     */
    private String brandId;

    /**
     * 品牌名称
     */
    private String brandName;

    /**
     * 订单数量
     */
    private Integer orderCount;

    /**
     * 针梭织-字典表详情-code
     */
    private String knitWovenDictionaryDetailCode;

    /**
     * 针梭织-字典表详情-name
     */
    private String knitWovenDictionaryDetailName;


    /**
     * 基础数据业务板块-主键
     */
    private String businessPieceId;

    /**
     * 业务板块名称
     */
    private String businessPieceName;

    /**
     * 基础数据系列-主键
     */
    private String seriesId;

    /**
     * 系列名称
     */
    private String seriesName;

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
     * 需求合同交期
     */
    private LocalDate deliveryTime;

    /**
     * 订单唯一性标识(production_number,model_code,article_no,suit,delivery_time,country_code)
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
     * 创建人主键
     */
    private String creator;

    /**
     * 创建人姓名
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改人主键
     */
    private String updater;

    /**
     * 修改人姓名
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
