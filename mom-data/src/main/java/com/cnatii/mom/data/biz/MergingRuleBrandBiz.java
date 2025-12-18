package com.cnatii.mom.data.biz;

import com.cnatii.mom.common.data.dto.add.DataMergingRuleBrandAddDto;
import com.cnatii.mom.common.data.dto.modify.DataMergingRuleBrandModifyDto;
import com.cnatii.mom.common.data.dto.query.DataMergingRuleBrandQueryDto;
import com.cnatii.mom.common.data.dto.view.DataMergingRuleBrandViewDto;
import com.cnatii.mom.data.entity.MergingRuleBrand;
import com.baomidou.mybatisplus.extension.service.IService;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 合并规则品牌表 服务类
 * </p>
 *
 * @author hcy
 * @since 2023-11-02
 */
public interface MergingRuleBrandBiz extends IService<MergingRuleBrand> {

    /**
     * 新增合并规则品牌表信息
     *
     * @param addMergingRuleBrandDto 新增合并规则品牌表信息
     * @return 新增合并规则品牌表信息
     */
    String add(DataMergingRuleBrandAddDto addMergingRuleBrandDto);


    /**
     * 批量新增合并规则品牌表信息
     *
     * @param addMergingRuleBrandDtoList 批量新增合并规则品牌表信息
     * @return 批量新增合并规则品牌表信息
     */
    Boolean batchAdd(List<DataMergingRuleBrandAddDto> addMergingRuleBrandDtoList);


    /**
     * 更新合并规则品牌表信息
     *
     * @param modifyMergingRuleBrandDto 更新合并规则品牌表信息
     * @return 更新合并规则品牌表信息
     */
    Boolean update(DataMergingRuleBrandModifyDto modifyMergingRuleBrandDto);


    /**
     * 删除合并规则品牌表信息
     *
     * @param id 合并规则品牌表Id
     * @return 删除合并规则品牌表信息
     */
    Boolean delete(String id);


    /**
     * 根据合并规则品牌表ID查询合并规则品牌表信息
     *
     * @param id 合并规则品牌表ID
     * @return 根据合并规则品牌表ID查询合并规则品牌表信息
     */
    MergingRuleBrand queryById(String id);


    /**
     * 根据条件查询合并规则品牌表 信息
     *
     * @param queryMergingRuleBrandDto 查询合并规则品牌表dto
     * @return 合并规则品牌表 信息
     */
    MergingRuleBrand queryByModel(DataMergingRuleBrandQueryDto queryMergingRuleBrandDto);


    /**
     * 查询合并规则品牌表列表（不分页）
     *
     * @param queryMergingRuleBrandDto 查询合并规则品牌表dto
     * @return 合并规则品牌表列表
     */
    List<MergingRuleBrand> queryList(DataMergingRuleBrandQueryDto queryMergingRuleBrandDto);


    /**
     * 分页查询合并规则品牌表列表
     *
     * @param queryMergingRuleBrandDto 查询合并规则品牌表dto
     * @return 合并规则品牌表列表
     */
    PageInfo<DataMergingRuleBrandViewDto> queryMergingRuleBrandPage(DataMergingRuleBrandQueryDto queryMergingRuleBrandDto);

}
