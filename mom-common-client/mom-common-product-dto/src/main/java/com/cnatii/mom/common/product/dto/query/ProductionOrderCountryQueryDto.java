package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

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
public class ProductionOrderCountryQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 主键ID
     */
    private String id;

    /**
     * 主键ID列表
     */
    private List<String> idList;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 生产订单主键
     */
    private String productionOrderId;

    /**
     * 生产订单主键
     */
    private List<String> productionOrderIdList;

    /**
     * 生产订单号
     */
    private String productionNumber;

    /**
     * 生产订单号列表
     */
    private List<String> productionNumberList;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 款式编码
     */
    private String modelCode;


    /**
     * 款式编码
     */
    @QueryWrapperConfig(field = "model_code", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String likeModelCode;

    /**
     * 款式编码列表
     */
    private List<String> modelCodeList;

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
     * 季度代码列表
     * */
    private List<String> quarterCodeList;

    /**
     * 季度名称
     * */
    private String quarterName;

    /**
     * 需求合同交期
     */
    private LocalDate deliveryTime;

    /**
     * sap订单号
     */
    private String sapNo;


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

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
