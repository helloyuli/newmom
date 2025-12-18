package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.ModelSamplingTaskUserMatching;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskUserMatchingAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskUserMatchingModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskUserMatchingQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskUserMatchingViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 打版任务用户匹配表 服务类
 * </p>
 *
 * @author lfh
 * @since 2025-11-10
 */
public interface ModelSamplingTaskUserMatchingBiz extends IService<ModelSamplingTaskUserMatching> {

    /**
     * 新增打版任务用户匹配表信息
     *
     * @param addModelSamplingTaskUserMatchingDto 新增打版任务用户匹配表信息
     * @return 新增打版任务用户匹配表信息
     */
    Boolean add(ModelSamplingTaskUserMatchingAddDto addModelSamplingTaskUserMatchingDto);


    /**
     * 批量新增打版任务用户匹配表信息
     *
     * @param addModelSamplingTaskUserMatchingDtoList 批量新增打版任务用户匹配表信息
     * @return 批量新增打版任务用户匹配表信息
     */
    Boolean batchAdd(List<ModelSamplingTaskUserMatchingAddDto> addModelSamplingTaskUserMatchingDtoList);


    /**
     * 更新打版任务用户匹配表信息
     *
     * @param modifyModelSamplingTaskUserMatchingDto 更新打版任务用户匹配表信息
     * @return 更新打版任务用户匹配表信息
     */
    Boolean update(ModelSamplingTaskUserMatchingModifyDto modifyModelSamplingTaskUserMatchingDto);


    /**
     * 删除打版任务用户匹配表信息
     *
     * @param id 打版任务用户匹配表Id
     * @return 删除打版任务用户匹配表信息
     */
    Boolean delete(String id);


    /**
     * 根据打版任务用户匹配表ID查询打版任务用户匹配表信息
     *
     * @param id 打版任务用户匹配表ID
     * @return 根据打版任务用户匹配表ID查询打版任务用户匹配表信息
     */
    ModelSamplingTaskUserMatching queryById(String id);


    /**
     * 根据条件查询打版任务用户匹配表 信息
     *
     * @param queryModelSamplingTaskUserMatchingDto 查询打版任务用户匹配表dto
     * @return 打版任务用户匹配表 信息
     */
    ModelSamplingTaskUserMatching queryByModel(ModelSamplingTaskUserMatchingQueryDto queryModelSamplingTaskUserMatchingDto);


    /**
     * 查询打版任务用户匹配表列表（不分页）
     *
     * @param queryModelSamplingTaskUserMatchingDto 查询打版任务用户匹配表dto
     * @return 打版任务用户匹配表列表
     */
    List<ModelSamplingTaskUserMatching> queryList(ModelSamplingTaskUserMatchingQueryDto queryModelSamplingTaskUserMatchingDto);


    /**
     * 分页查询打版任务用户匹配表列表
     *
     * @param queryModelSamplingTaskUserMatchingDto 查询打版任务用户匹配表dto
     * @return 打版任务用户匹配表列表
     */
    PageInfo<ModelSamplingTaskUserMatchingViewDto> queryModelSamplingTaskUserMatchingPage(ModelSamplingTaskUserMatchingQueryDto queryModelSamplingTaskUserMatchingDto);

}
