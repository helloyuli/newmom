package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.ModelSamplingTaskProocess;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskProocessAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskProocessModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskProocessQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskProocessViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 款式打样任务流程配置表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface ModelSamplingTaskProocessBiz extends IService<ModelSamplingTaskProocess> {

    /**
     * 新增款式打样任务流程配置表信息
     *
     * @param addModelSamplingTaskProocessDto 新增款式打样任务流程配置表信息
     * @return 新增款式打样任务流程配置表信息
     */
    Boolean add(ModelSamplingTaskProocessAddDto addModelSamplingTaskProocessDto);


    /**
     * 批量新增款式打样任务流程配置表信息
     *
     * @param addModelSamplingTaskProocessDtoList 批量新增款式打样任务流程配置表信息
     * @return 批量新增款式打样任务流程配置表信息
     */
    Boolean batchAdd(List<ModelSamplingTaskProocessAddDto> addModelSamplingTaskProocessDtoList);


    /**
     * 更新款式打样任务流程配置表信息
     *
     * @param modifyModelSamplingTaskProocessDto 更新款式打样任务流程配置表信息
     * @return 更新款式打样任务流程配置表信息
     */
    Boolean update(ModelSamplingTaskProocessModifyDto modifyModelSamplingTaskProocessDto);


    /**
     * 删除款式打样任务流程配置表信息
     *
     * @param id 款式打样任务流程配置表Id
     * @return 删除款式打样任务流程配置表信息
     */
    Boolean delete(String id);


    /**
     * 根据款式打样任务流程配置表ID查询款式打样任务流程配置表信息
     *
     * @param id 款式打样任务流程配置表ID
     * @return 根据款式打样任务流程配置表ID查询款式打样任务流程配置表信息
     */
    ModelSamplingTaskProocess queryById(String id);


    /**
     * 根据条件查询款式打样任务流程配置表 信息
     *
     * @param queryModelSamplingTaskProocessDto 查询款式打样任务流程配置表dto
     * @return 款式打样任务流程配置表 信息
     */
    ModelSamplingTaskProocess queryByModel(ModelSamplingTaskProocessQueryDto queryModelSamplingTaskProocessDto);


    /**
     * 查询款式打样任务流程配置表列表（不分页）
     *
     * @param queryModelSamplingTaskProocessDto 查询款式打样任务流程配置表dto
     * @return 款式打样任务流程配置表列表
     */
    List<ModelSamplingTaskProocess> queryList(ModelSamplingTaskProocessQueryDto queryModelSamplingTaskProocessDto);


    /**
     * 分页查询款式打样任务流程配置表列表
     *
     * @param queryModelSamplingTaskProocessDto 查询款式打样任务流程配置表dto
     * @return 款式打样任务流程配置表列表
     */
    PageInfo<ModelSamplingTaskProocessViewDto> queryModelSamplingTaskProocessPage(ModelSamplingTaskProocessQueryDto queryModelSamplingTaskProocessDto);

    PageInfo<ModelSamplingTaskProocessViewDto> queryMySamplingTaskPage(ModelSamplingTaskProocessQueryDto build);

    /**
     * 查询分页按照其他条件，多表联查
     * @param proocessQueryDto
     * @return
     */
    PageInfo<ModelSamplingTaskProocessViewDto> queryTaskAndProocessPage(ModelSamplingTaskProocessQueryDto proocessQueryDto);



    /**
     * 查询按照其他条件，多表联查（不分页）
     * @param proocessQueryDto 查询dto
     * @return
     */
    List<ModelSamplingTaskProocessViewDto> queryTaskAndProocessList(ModelSamplingTaskProocessQueryDto proocessQueryDto);


    /**
     * 查询按照其他条件，多表联查（不分页）
     * @param processQueryDto 查询dto
     * @return
     */
    List<ModelSamplingTaskProocessViewDto> queryTaskleftProocessList(ModelSamplingTaskProocessQueryDto processQueryDto);

    /**
     *  货号维度区分多表联查（分页）
     *
     * @param proocessQueryDto 查询dto
     * @return {@link PageInfo }<{@link ModelSamplingTaskProocessViewDto }>
     */
    PageInfo<ModelSamplingTaskProocessViewDto> queryTaskAndOrderGroupPage(ModelSamplingTaskProocessQueryDto proocessQueryDto);

    /**
     *  货号维度区分多表联查（分页）
     *
     * @param processQueryDto 查询dto
     * @return {@link PageInfo }<{@link ModelSamplingTaskProocessViewDto }>
     */
    PageInfo<ModelSamplingTaskProocessViewDto> queryArticleNoTaskAndProcessPage(ModelSamplingTaskProocessQueryDto processQueryDto);
}
