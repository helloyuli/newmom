package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.AllArgsConstructor;
import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.Data;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 裁剪指令单主表DTO
 * </p>
 *
 * @author hcy
 * @since 2025-06-21
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class InstructCropQueryDto extends CommonQueryDto implements Serializable {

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
     * 主键
     */
    private String id;

    /**
     * 主键列表
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;


    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式主键
     */
    private List<String> modelIdList;


    /**
     * 款式code
     * 因为后面款式code可能要精准匹配，modelCode就不能加模糊注解
     */
    private String modelCode;


    /**
     * 款式code(模糊查询)
     */
    @QueryWrapperConfig(field = "model_code", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String likeModelCode;

    /**
     * 裁剪指令单号
     */
    @QueryWrapperConfig(field = "instruct_crop_code", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String instructCropCode;



    /**
     * 品牌主键
     */
    private String brandId;
    private List<String> brandIdList;


    /**
     * 品牌名称
     */
    private String brandName;


    /**
     * 季度code
     */
    private String quarterDictionaryDetailCode;
    private List<String> quarterDictionaryDetailCodeList;



    /**
     * 季度name
     */
    private String quarterDictionaryDetailName;


    /**
     * 阶段code
     */
    private String stageDictionaryDetailCode;
    private List<String> stageDictionaryDetailCodeList;



    /**
     * 阶段name
     */
    private String stageDictionaryDetailName;


    /**
     * 品类主键
     */
    private String styleClassifyId;


    /**
     * 品类-name
     */
    @QueryWrapperConfig(field = "style_classify_name", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String styleClassifyName;


    /**
     * 裁剪指令单类型(1-销售订单 2-补裁 3-培训样)
     */
    private Integer instructCropType;
    private List<Integer> instructCropTypeList;

    /**
     * 裁剪指令单类型(1-销售订单 2-补裁 3-培训样)
     */
    private String instructCropTypeName;


    /**
     * 国家主键
     */
    private String countryId;
    private List<String> countryIdList;

    /**
     * 国家代码
     */
    private String countryCode;

    /**
     * 国家名称
     */
    private String countryName;


    /**
     * 订单批次
     */
    private String orderBatch;


    /**
     * 订单批次中文
     */
    private String orderBatchName;


    /**
     * 指令单状态(1-待唛架 2-待下发 3-部分下发 4-已下发)
     */
    private Integer cropStatus;
    private List<Integer> cropStatusList;

    /**
     * 生产单主键
     */
    private String productionOrderId;


    /**
     * 生产单编码
     */
    private String productionNumber;

    /**
     * 生产单编码
     */
    private List<String> productionNumberList;

    /**
     * 订单id列表
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> orderIdList;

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
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 套装款号
     */
    private String suitModelCode;

    /**
     * 套装标识单个
     */
    private String suit;

}
