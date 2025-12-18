package com.cnatii.mom.data.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.data.dto.add.DataMergingRuleCountryAddDto;
import com.cnatii.mom.common.data.dto.modify.DataMergingRuleCountryModifyDto;
import com.cnatii.mom.common.data.dto.query.DataMergingRuleCountryQueryDto;
import com.cnatii.mom.common.data.dto.view.DataMergingRuleCountryViewDto;
import com.cnatii.mom.data.entity.MergingRuleCountry;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 合并规则(品牌国家)表 服务类
 * </p>
 *
 * @author hcy
 * @since 2023-11-02
 */
public interface MergingRuleCountryBiz extends IService<MergingRuleCountry> {

    /**
     * 新增合并规则(品牌国家)表信息
     *
     * @param addMergingRuleCountryDto 新增合并规则(品牌国家)表信息
     * @return 新增合并规则(品牌国家)表信息
     */
    Boolean add(DataMergingRuleCountryAddDto addMergingRuleCountryDto);


    /**
     * 批量新增合并规则(品牌国家)表信息
     *
     * @param addMergingRuleCountryDtoList 批量新增合并规则(品牌国家)表信息
     * @return 批量新增合并规则(品牌国家)表信息
     */
    Boolean batchAdd(List<DataMergingRuleCountryAddDto> addMergingRuleCountryDtoList);


    /**
     * 更新合并规则(品牌国家)表信息
     *
     * @param modifyMergingRuleCountryDto 更新合并规则(品牌国家)表信息
     * @return 更新合并规则(品牌国家)表信息
     */
    Boolean update(DataMergingRuleCountryModifyDto modifyMergingRuleCountryDto);


    /**
     * 删除合并规则(品牌国家)表信息
     *
     * @param id 合并规则(品牌国家)表Id
     * @return 删除合并规则(品牌国家)表信息
     */
    Boolean delete(String id);


    /**
     * 根据合并规则(品牌国家)表ID查询合并规则(品牌国家)表信息
     *
     * @param id 合并规则(品牌国家)表ID
     * @return 根据合并规则(品牌国家)表ID查询合并规则(品牌国家)表信息
     */
    MergingRuleCountry queryById(String id);


    /**
     * 根据条件查询合并规则(品牌国家)表 信息
     *
     * @param queryMergingRuleCountryDto 查询合并规则(品牌国家)表dto
     * @return 合并规则(品牌国家)表 信息
     */
    MergingRuleCountry queryByModel(DataMergingRuleCountryQueryDto queryMergingRuleCountryDto);


    /**
     * 查询合并规则(品牌国家)表列表（不分页）
     *
     * @param queryMergingRuleCountryDto 查询合并规则(品牌国家)表dto
     * @return 合并规则(品牌国家)表列表
     */
    List<MergingRuleCountry> queryList(DataMergingRuleCountryQueryDto queryMergingRuleCountryDto);


    /**
     * 分页查询合并规则(品牌国家)表列表
     *
     * @param queryMergingRuleCountryDto 查询合并规则(品牌国家)表dto
     * @return 合并规则(品牌国家)表列表
     */
    PageInfo<DataMergingRuleCountryViewDto> queryMergingRuleCountryPage(DataMergingRuleCountryQueryDto queryMergingRuleCountryDto);

    List<DataMergingRuleCountryViewDto> queryGroupByRuleBrandId(String brandId);
}
