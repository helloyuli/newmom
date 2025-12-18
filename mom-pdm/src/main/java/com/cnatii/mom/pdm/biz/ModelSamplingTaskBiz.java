package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.ModelSamplingTask;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 款式打样任务表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface ModelSamplingTaskBiz extends IService<ModelSamplingTask> {

    /**
     * 新增款式打样任务表信息
     *
     * @param addModelSamplingTaskDto 新增款式打样任务表信息
     * @return 新增款式打样任务表信息
     */
    Boolean add(ModelSamplingTaskAddDto addModelSamplingTaskDto);


    /**
     * 批量新增款式打样任务表信息
     *
     * @param addModelSamplingTaskDtoList 批量新增款式打样任务表信息
     * @return 批量新增款式打样任务表信息
     */
    Boolean batchAdd(List<ModelSamplingTaskAddDto> addModelSamplingTaskDtoList);


    /**
     * 更新款式打样任务表信息
     *
     * @param modifyModelSamplingTaskDto 更新款式打样任务表信息
     * @return 更新款式打样任务表信息
     */
    Boolean update(ModelSamplingTaskModifyDto modifyModelSamplingTaskDto);


    /**
     * 删除款式打样任务表信息
     *
     * @param id 款式打样任务表Id
     * @return 删除款式打样任务表信息
     */
    Boolean delete(String id);


    Boolean batchDelete(List<String> idList);


    /**
     * 根据款式打样任务表ID查询款式打样任务表信息
     *
     * @param id 款式打样任务表ID
     * @return 根据款式打样任务表ID查询款式打样任务表信息
     */
    ModelSamplingTask queryById(String id);


    /**
     * 根据条件查询款式打样任务表 信息
     *
     * @param queryModelSamplingTaskDto 查询款式打样任务表dto
     * @return 款式打样任务表 信息
     */
    ModelSamplingTask queryByModel(ModelSamplingTaskQueryDto queryModelSamplingTaskDto);


    /**
     * 查询款式打样任务表列表（不分页）
     *
     * @param queryModelSamplingTaskDto 查询款式打样任务表dto
     * @return 款式打样任务表列表
     */
    List<ModelSamplingTask> queryList(ModelSamplingTaskQueryDto queryModelSamplingTaskDto);


    /**
     * 分页查询款式打样任务表列表
     *
     * @param queryModelSamplingTaskDto 查询款式打样任务表dto
     * @return 款式打样任务表列表
     */
    PageInfo<ModelSamplingTaskViewDto> queryModelSamplingTaskPage(ModelSamplingTaskQueryDto queryModelSamplingTaskDto);

    int totoalCount(ModelSamplingTaskQueryDto queryModelSamplingTaskDto);

    PageInfo<ModelSamplingTaskViewDto> queryProcessCompleteTaskPage(ModelSamplingTaskQueryDto samplingTaskQueryDto);

    PageInfo<ModelSamplingTaskViewDto> queryProgressTracking(ModelSamplingTaskQueryDto queryModelSamplingTaskDto);

    /**
     * 查询进度跟踪列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelSamplingTaskViewDto }>
     */
    List<ModelSamplingTaskViewDto> queryProgressTrackingList(ModelSamplingTaskQueryDto queryDto);
}
