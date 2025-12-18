package com.cnatii.mom.data.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.data.dto.add.DataCountryAddDto;
import com.cnatii.mom.common.data.dto.modify.DataCountryModifyDto;
import com.cnatii.mom.common.data.dto.query.DataCountryQueryDto;
import com.cnatii.mom.common.data.dto.view.DataCountryViewDto;
import com.cnatii.mom.data.entity.Country;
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
public interface CountryBiz extends IService<Country> {

    /**
     * 新增国家信息
     *
     * @param addCountryDto 新增国家信息
     * @return 新增国家信息
     */
    Boolean add(DataCountryAddDto addCountryDto);


    /**
     * 批量新增国家信息
     *
     * @param addCountryDtoList 批量新增国家信息
     * @return 批量新增国家信息
     */
    Boolean batchAdd(List<DataCountryAddDto> addCountryDtoList);


    /**
     * 更新国家信息
     *
     * @param modifyCountryDto 更新国家信息
     * @return 更新国家信息
     */
    Boolean update(DataCountryModifyDto modifyCountryDto);


    /**
     * 删除国家信息
     *
     * @param id 国家Id
     * @return 删除国家信息
     */
    Boolean delete(String id);


    /**
     * 根据国家ID查询国家信息
     *
     * @param id 国家ID
     * @return 根据国家ID查询国家信息
     */
    Country queryById(String id);


    /**
     * 根据条件查询国家 信息
     *
     * @param queryCountryDto 查询国家dto
     * @return 国家 信息
     */
    Country queryByModel(DataCountryQueryDto queryCountryDto);


    /**
     * 查询国家列表（不分页）
     *
     * @param queryCountryDto 查询国家dto
     * @return 国家列表
     */
    List<Country> queryList(DataCountryQueryDto queryCountryDto);


    /**
     * 分页查询国家列表
     *
     * @param queryCountryDto 查询国家dto
     * @return 国家列表
     */
    PageInfo<DataCountryViewDto> queryCountryPage(DataCountryQueryDto queryCountryDto);

}
