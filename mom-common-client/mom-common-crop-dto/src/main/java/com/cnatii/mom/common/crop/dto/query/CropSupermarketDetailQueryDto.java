package com.cnatii.mom.common.crop.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 裁片超市详情DTO
 * </p>
 *
 * @author csy
 * @since 2023-11-10
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class CropSupermarketDetailQueryDto extends CommonQueryDto implements Serializable {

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
     * 精准匹配
     */
    private String eqTenantId;

    /**
     * 裁片超市主表主键列表
     */
    private List<String> supermarketIdList;

    /**
     * 出入库类型(0:出库|1:入库)
     */
    private Integer inOutType;

    /**
     * 区域ID
     */
    private String regId;
    /**
     * 精准匹配
     */
    private String eqRegId;

    /**
     * 区域名称
     */
    private String regName;
    /**
     * 精准匹配
     */
    private String eqRegName;

    /**
     * 库位ID
     */
    private String locationId;
    /**
     * 精准匹配
     */
    private String eqLocationId;

    /**
     * 库位名称
     */
    private String locationName;
    /**
     * 精准匹配
     */
    private String eqLocationName;

    /**
     * 款式部位主键
     */
    private String modelPartId;
    /**
     * 精准匹配
     */
    private String eqModelPartId;

    /**
     * 裁片编码
     */
    private String modelPartCode;
    /**
     * 精准匹配
     */
    private String eqModelPartCode;

    /**
     * 裁片名称
     */
    @QueryWrapperConfig(ignore = true)
    private String modelPartName;

    /**
     * 款式主键
     */
    private String modelId;
    /**
     * 精准匹配
     */
    private String eqModelId;

    /**
     * 款号
     */
    private String modelCode;
    /**
     * 精准匹配
     */
    private String eqModelCode;

    @QueryWrapperConfig(field = "model_code", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String likeModelCode;

    /**
     * 货号
     */
    private String articleNo;
    /**
     * 精准匹配
     */
    private String eqArticleNo;

    /**
     * 布种
     */
    private String partCode;
    /**
     * 精准匹配
     */
    private String eqPartCode;

    /**
     * 面料code
     */
    private String materialCode;
    /**
     * 精准匹配
     */
    private String eqMaterialCode;

    /**
     * 面料名称
     */
    private String materialName;
    /**
     * 精准匹配
     */
    private String eqMaterialName;

    /**
     * 品名
     */
    private String styleClassifyName;
    /**
     * 精准匹配
     */
    private String eqStyleClassifyName;

    /**
     * 创建时间组
     * <p>
     * ["2023-10-19 05:07:33"，"2023-11-22 05:07:33"]
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> createTimes;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 组合查询(裁片名称、裁片编码、对应布料、款号)
     */
    @QueryWrapperConfig(ignore = true)
    private String composeQuery;

    /**
     * 顺序号
     */
    @QueryWrapperConfig(ignore = true)
    private Integer nextId;

    /**
     * 颜色
     */
    private String color;


    /**
     * 品牌
     */
    private String brandId;
    private List<String> brandIdList;

    /**
     * 季度code
     */
    private String quarterDictionaryDetailCode;

    /**
     * 季度code
     */
    private List<String> quarterDictionaryDetailCodeList;

    /**
     * 国家id
     * */
    private String countryId;

    /**
     * 国家名称
     * */
    private String countryName;

    /**
     * 尺码
     * */
    private String measures;

}
