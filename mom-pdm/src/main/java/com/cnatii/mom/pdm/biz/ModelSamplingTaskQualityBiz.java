package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.ModelSamplingTaskQuality;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskQualityAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskQualityModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQualityQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskQualityViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 打样管理样衣质检返工表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-06-16
 */
public interface ModelSamplingTaskQualityBiz extends IService<ModelSamplingTaskQuality> {

    /**
     * 新增打样管理样衣质检返工表信息
     *
     * @param addModelSamplingTaskQualityDto 新增打样管理样衣质检返工表信息
     * @return 新增打样管理样衣质检返工表信息
     */
    Boolean add(ModelSamplingTaskQualityAddDto addModelSamplingTaskQualityDto);


    /**
     * 批量新增打样管理样衣质检返工表信息
     *
     * @param addModelSamplingTaskQualityDtoList 批量新增打样管理样衣质检返工表信息
     * @return 批量新增打样管理样衣质检返工表信息
     */
    Boolean batchAdd(List<ModelSamplingTaskQualityAddDto> addModelSamplingTaskQualityDtoList);


    /**
     * 更新打样管理样衣质检返工表信息
     *
     * @param modifyModelSamplingTaskQualityDto 更新打样管理样衣质检返工表信息
     * @return 更新打样管理样衣质检返工表信息
     */
    Boolean update(ModelSamplingTaskQualityModifyDto modifyModelSamplingTaskQualityDto);


    /**
     * 删除打样管理样衣质检返工表信息
     *
     * @param id 打样管理样衣质检返工表Id
     * @return 删除打样管理样衣质检返工表信息
     */
    Boolean delete(String id);


    /**
     * 根据打样管理样衣质检返工表ID查询打样管理样衣质检返工表信息
     *
     * @param id 打样管理样衣质检返工表ID
     * @return 根据打样管理样衣质检返工表ID查询打样管理样衣质检返工表信息
     */
    ModelSamplingTaskQuality queryById(String id);


    /**
     * 根据条件查询打样管理样衣质检返工表 信息
     *
     * @param queryModelSamplingTaskQualityDto 查询打样管理样衣质检返工表dto
     * @return 打样管理样衣质检返工表 信息
     */
    ModelSamplingTaskQuality queryByModel(ModelSamplingTaskQualityQueryDto queryModelSamplingTaskQualityDto);


    /**
     * 查询打样管理样衣质检返工表列表（不分页）
     *
     * @param queryModelSamplingTaskQualityDto 查询打样管理样衣质检返工表dto
     * @return 打样管理样衣质检返工表列表
     */
    List<ModelSamplingTaskQuality> queryList(ModelSamplingTaskQualityQueryDto queryModelSamplingTaskQualityDto);


    /**
     * 分页查询打样管理样衣质检返工表列表
     *
     * @param queryModelSamplingTaskQualityDto 查询打样管理样衣质检返工表dto
     * @return 打样管理样衣质检返工表列表
     */
    PageInfo<ModelSamplingTaskQualityViewDto> queryModelSamplingTaskQualityPage(ModelSamplingTaskQualityQueryDto queryModelSamplingTaskQualityDto);

    /**
     *  查询质检返工记录
     *
     * @param queryDto 查询参数
     * @return {@link PageInfo }<{@link ModelSamplingTaskQuality }>
     */
    PageInfo<ModelSamplingTaskQualityViewDto> queryQualityDefectPage(ModelSamplingTaskQualityQueryDto queryDto);
}
