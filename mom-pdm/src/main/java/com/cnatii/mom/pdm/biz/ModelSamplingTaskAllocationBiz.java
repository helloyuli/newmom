package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.ModelSamplingTaskAllocation;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskAllocationAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskAllocationModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskAllocationQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskAllocationViewDto;
import com.cnatii.mom.pdm.vo.input.SampleCapacityPutVo;
import com.cnatii.mom.pdm.vo.output.SampleCapacitySummaryVo;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 款式打样任务缝制分配 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface ModelSamplingTaskAllocationBiz extends IService<ModelSamplingTaskAllocation> {

    /**
     * 新增款式打样任务缝制分配信息
     *
     * @param addModelSamplingTaskAllocationDto 新增款式打样任务缝制分配信息
     * @return 新增款式打样任务缝制分配信息
     */
    Boolean add(ModelSamplingTaskAllocationAddDto addModelSamplingTaskAllocationDto);


    /**
     * 批量新增款式打样任务缝制分配信息
     *
     * @param addModelSamplingTaskAllocationDtoList 批量新增款式打样任务缝制分配信息
     * @return 批量新增款式打样任务缝制分配信息
     */
    Boolean batchAdd(List<ModelSamplingTaskAllocationAddDto> addModelSamplingTaskAllocationDtoList);


    /**
     * 更新款式打样任务缝制分配信息
     *
     * @param modifyModelSamplingTaskAllocationDto 更新款式打样任务缝制分配信息
     * @return 更新款式打样任务缝制分配信息
     */
    Boolean update(ModelSamplingTaskAllocationModifyDto modifyModelSamplingTaskAllocationDto);


    /**
     * 删除款式打样任务缝制分配信息
     *
     * @param id 款式打样任务缝制分配Id
     * @return 删除款式打样任务缝制分配信息
     */
    Boolean delete(String id);


    /**
     * 根据款式打样任务缝制分配ID查询款式打样任务缝制分配信息
     *
     * @param id 款式打样任务缝制分配ID
     * @return 根据款式打样任务缝制分配ID查询款式打样任务缝制分配信息
     */
    ModelSamplingTaskAllocation queryById(String id);


    /**
     * 根据条件查询款式打样任务缝制分配 信息
     *
     * @param queryModelSamplingTaskAllocationDto 查询款式打样任务缝制分配dto
     * @return 款式打样任务缝制分配 信息
     */
    ModelSamplingTaskAllocation queryByModel(ModelSamplingTaskAllocationQueryDto queryModelSamplingTaskAllocationDto);


    /**
     * 查询款式打样任务缝制分配列表（不分页）
     *
     * @param queryModelSamplingTaskAllocationDto 查询款式打样任务缝制分配dto
     * @return 款式打样任务缝制分配列表
     */
    List<ModelSamplingTaskAllocation> queryList(ModelSamplingTaskAllocationQueryDto queryModelSamplingTaskAllocationDto);


    /**
     * 分页查询款式打样任务缝制分配列表
     *
     * @param queryModelSamplingTaskAllocationDto 查询款式打样任务缝制分配dto
     * @return 款式打样任务缝制分配列表
     */
    PageInfo<ModelSamplingTaskAllocationViewDto> queryModelSamplingTaskAllocationPage(ModelSamplingTaskAllocationQueryDto queryModelSamplingTaskAllocationDto);

    /**
     *  样衣产能汇总
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link SampleCapacitySummaryVo }>
     */
    List<ModelSamplingTaskAllocationViewDto> querySampleSummaryList(ModelSamplingTaskAllocationQueryDto queryDto);

    /**
     * 分页查询款式打样任务缝制分配列表
     *
     * @param queryModelSamplingTaskAllocationDto 查询款式打样任务缝制分配dto
     * @return 款式打样任务缝制分配列表
     */
    PageInfo<ModelSamplingTaskAllocationViewDto> queryTaskItemPage(ModelSamplingTaskAllocationQueryDto queryModelSamplingTaskAllocationDto);


    /**
     *  样衣任务列表
     *
     * @param queryModelSamplingTaskAllocationDto 查询dto
     * @return {@link List }<{@link ModelSamplingTaskAllocationViewDto }>
     */
    List<ModelSamplingTaskAllocationViewDto> queryTaskItemList(ModelSamplingTaskAllocationQueryDto queryModelSamplingTaskAllocationDto);
}
