package com.cnatii.mom.common.data.dto.query;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 中国城市四级信息表DTO
 * </p>
 *
 * @author WangY
 * @since 2023-09-12
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DataChinaAreaQueryDto implements Serializable {

    @Serial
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
     * 编码
     */
    private String code;

    /**
     * 编码列表
     */
    private List<String> codeList;

    /**
     * 名称
     */
    private String name;
    /**
     * 精准匹配
     */
    private String eqName;

    /**
     * 区域编码
     */
    private String areaCode;
    /**
     * 精准匹配
     */
    private String eqAreaCode;

    /**
     * 区域编码
     */
    private String areaName;
    /**
     * 精准匹配
     */
    private String eqAreaName;

    /**
     * 城市编码
     */
    private String cityCode;
    /**
     * 精准匹配
     */
    private String eqCityCode;

    /**
     * 城市名称
     */
    private String cityName;
    /**
     * 精准匹配
     */
    private String eqCityName;

    /**
     * 省编码
     */
    private String provinceCode;
    /**
     * 精准匹配
     */
    private String eqProvinceCode;

    /**
     * 省名称
     */
    private String provinceName;
    /**
     * 精准匹配
     */
    private String eqProvinceName;

    /**
     * 国家
     */
    private String country;
    /**
     * 精准匹配
     */
    private String eqCountry;

    /**
     * 等级 1：省,2：市,3：区县,4：街道
     */
    private Integer level;

    /**
     * 等级 1：省,2：市,3：区县,4：街道列表
     */
    private List<Integer> levelList;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
