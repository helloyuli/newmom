package com.cnatii.mom.data.service;

import com.cnatii.mom.common.data.dto.add.DataCountryAddDto;
import com.cnatii.mom.common.data.dto.modify.DataCountryModifyDto;
import com.cnatii.mom.common.data.dto.query.DataCountryQueryDto;
import com.cnatii.mom.common.data.dto.view.DataCountryViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 国家 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
public interface CountryService {
    /**
     * 同步SAP品牌数据
     *
     * @return {@link Boolean}
     */
    Boolean syncSap();

    /**
     * 列表查询国家
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link DataCountryViewDto}>
     */
    List<DataCountryViewDto> queryList(DataCountryQueryDto queryDto);


    /**
     * 分页查询国家
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link DataCountryViewDto}>
     */
    PageInfo<DataCountryViewDto> queryPage(DataCountryQueryDto queryDto);

    /**
     * 创建国家
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    Boolean createCountry(DataCountryAddDto addDto);


    /**
     * 修改国家
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    Boolean modifyCountry(DataCountryModifyDto modifyDto);

}
