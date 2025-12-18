package com.cnatii.mom.common.hanger.dto.query;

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
 * 鸟勾存储站位库存DTO
 * </p>
 *
 * @author lfh
 * @since 2024-03-27
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class BirdStorageQueryDto extends CommonQueryDto implements Serializable {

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
     * 鸟勾存储站位库存id
     */
    private String id;

    /**
     * 鸟勾存储站位库存id列表
     */
    @QueryWrapperConfig(field = "model_code", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> idList;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 站位编号
     */
    private String stationCode;
    /**
     * 精准匹配
     */
    @QueryWrapperConfig(field = "station_code", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String eqStationCode;

    /**
     * 站位名称
     */
    private String stationName;
    /**
     * 精准匹配
     */
    @QueryWrapperConfig(field = "station_name", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String eqStationName;

    /**
     * 站位id
     */
    private String stationId;

    /**
     * 产线名称
     */
    private String lineName;
    /**
     * 精准匹配
     */
    @QueryWrapperConfig(field = "line_name", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String eqLineName;

    /**
     * 产线id
     */
    private String lineId;

    /**
     * 产线编号
     */
    private String lineCode;

    /**
     * 衣架数量
     */
    private Integer bridStorageSum;

    /**
     * 款号
     */
    private String style;
    /**
     * 精准匹配
     */
    @QueryWrapperConfig(field = "style", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String eqStyle;

    /**
     * 货号
     */
    private String articleNo;
    /**
     * 精准匹配
     */
    @QueryWrapperConfig(field = "article_no", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String eqArticleNo;

    /**
     * 颜色
     */
    private String color;
    /**
     * 精准匹配
     */
    @QueryWrapperConfig(field = "color", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String eqColor;

    /**
     * 尺码
     */
    private String measures;
    /**
     * 精准匹配
     */
    @QueryWrapperConfig(field = "measures", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String eqMeasures;

    /**
     * 品名
     */
    private String styleClassifyName;
    /**
     * 精准匹配
     */
    @QueryWrapperConfig(field = "style_classify_name", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String eqStyleClassifyName;

    /**
     * 国家名称
     */
    private String countryName;
    /**
     * 精准匹配
     */
    @QueryWrapperConfig(field = "country_name", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String eqCountryName;

    /**
     * 国家编号
     */
    private String countryCode;
    /**
     * 精准匹配
     */
    @QueryWrapperConfig(field = "country_code", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String eqCountryCode;


    /**
     * 备注
     */
    private String remarks;
    /**
     * 精准匹配
     */
    @QueryWrapperConfig(field = "remarks", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String eqRemarks;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 鸟勾仓储id集合
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> bridStorageIds;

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
    @QueryWrapperConfig(field = "create_time", queryWrapperEnum = QueryWrapperEnum.GE)
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    @QueryWrapperConfig(field = "create_time", queryWrapperEnum = QueryWrapperEnum.LE)
    private LocalDateTime endCreateTime;

}
