package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.SampleClothingQuality;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.SampleClothingQualityAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SampleClothingQualityModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SampleClothingQualityQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SampleClothingQualityViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 样衣品质分析 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-10-15
 */
public interface SampleClothingQualityBiz extends IService<SampleClothingQuality> {

    /**
     * 新增样衣品质分析信息
     *
     * @param addSampleClothingQualityDto 新增样衣品质分析信息
     * @return 新增样衣品质分析信息
     */
    Boolean add(SampleClothingQualityAddDto addSampleClothingQualityDto);


    /**
     * 批量新增样衣品质分析信息
     *
     * @param addSampleClothingQualityDtoList 批量新增样衣品质分析信息
     * @return 批量新增样衣品质分析信息
     */
    Boolean batchAdd(List<SampleClothingQualityAddDto> addSampleClothingQualityDtoList);


    /**
     * 更新样衣品质分析信息
     *
     * @param modifySampleClothingQualityDto 更新样衣品质分析信息
     * @return 更新样衣品质分析信息
     */
    Boolean update(SampleClothingQualityModifyDto modifySampleClothingQualityDto);


    /**
     * 删除样衣品质分析信息
     *
     * @param id 样衣品质分析Id
     * @return 删除样衣品质分析信息
     */
    Boolean delete(String id);


    /**
     * 根据样衣品质分析ID查询样衣品质分析信息
     *
     * @param id 样衣品质分析ID
     * @return 根据样衣品质分析ID查询样衣品质分析信息
     */
    SampleClothingQuality queryById(String id);


    /**
     * 根据条件查询样衣品质分析 信息
     *
     * @param querySampleClothingQualityDto 查询样衣品质分析dto
     * @return 样衣品质分析 信息
     */
    SampleClothingQuality queryByModel(SampleClothingQualityQueryDto querySampleClothingQualityDto);


    /**
     * 查询样衣品质分析列表（不分页）
     *
     * @param querySampleClothingQualityDto 查询样衣品质分析dto
     * @return 样衣品质分析列表
     */
    List<SampleClothingQuality> queryList(SampleClothingQualityQueryDto querySampleClothingQualityDto);


    /**
     * 分页查询样衣品质分析列表
     *
     * @param querySampleClothingQualityDto 查询样衣品质分析dto
     * @return 样衣品质分析列表
     */
    PageInfo<SampleClothingQualityViewDto> querySampleClothingQualityPage(SampleClothingQualityQueryDto querySampleClothingQualityDto);

}
