package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.ModelSamplingTaskEmbroidery;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskEmbroideryAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskEmbroideryModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskEmbroideryQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskEmbroideryViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 开发订单印绣花任务表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-06-10
 */
public interface ModelSamplingTaskEmbroideryBiz extends IService<ModelSamplingTaskEmbroidery> {

    /**
     * 新增开发订单印绣花任务表信息
     *
     * @param addModelSamplingTaskEmbroideryDto 新增开发订单印绣花任务表信息
     * @return 新增开发订单印绣花任务表信息
     */
    Boolean add(ModelSamplingTaskEmbroideryAddDto addModelSamplingTaskEmbroideryDto);


    /**
     * 批量新增开发订单印绣花任务表信息
     *
     * @param addModelSamplingTaskEmbroideryDtoList 批量新增开发订单印绣花任务表信息
     * @return 批量新增开发订单印绣花任务表信息
     */
    Boolean batchAdd(List<ModelSamplingTaskEmbroideryAddDto> addModelSamplingTaskEmbroideryDtoList);


    /**
     * 更新开发订单印绣花任务表信息
     *
     * @param modifyModelSamplingTaskEmbroideryDto 更新开发订单印绣花任务表信息
     * @return 更新开发订单印绣花任务表信息
     */
    Boolean update(ModelSamplingTaskEmbroideryModifyDto modifyModelSamplingTaskEmbroideryDto);


    /**
     * 删除开发订单印绣花任务表信息
     *
     * @param id 开发订单印绣花任务表Id
     * @return 删除开发订单印绣花任务表信息
     */
    Boolean delete(String id);


    /**
     * 根据开发订单印绣花任务表ID查询开发订单印绣花任务表信息
     *
     * @param id 开发订单印绣花任务表ID
     * @return 根据开发订单印绣花任务表ID查询开发订单印绣花任务表信息
     */
    ModelSamplingTaskEmbroidery queryById(String id);


    /**
     * 根据条件查询开发订单印绣花任务表 信息
     *
     * @param queryModelSamplingTaskEmbroideryDto 查询开发订单印绣花任务表dto
     * @return 开发订单印绣花任务表 信息
     */
    ModelSamplingTaskEmbroidery queryByModel(ModelSamplingTaskEmbroideryQueryDto queryModelSamplingTaskEmbroideryDto);


    /**
     * 查询开发订单印绣花任务表列表（不分页）
     *
     * @param queryModelSamplingTaskEmbroideryDto 查询开发订单印绣花任务表dto
     * @return 开发订单印绣花任务表列表
     */
    List<ModelSamplingTaskEmbroidery> queryList(ModelSamplingTaskEmbroideryQueryDto queryModelSamplingTaskEmbroideryDto);


    /**
     * 分页查询开发订单印绣花任务表列表
     *
     * @param queryModelSamplingTaskEmbroideryDto 查询开发订单印绣花任务表dto
     * @return 开发订单印绣花任务表列表
     */
    PageInfo<ModelSamplingTaskEmbroideryViewDto> queryModelSamplingTaskEmbroideryPage(ModelSamplingTaskEmbroideryQueryDto queryModelSamplingTaskEmbroideryDto);

}
