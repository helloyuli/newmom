package com.cnatii.mom.data.biz;

import com.cnatii.mom.data.entity.ProcessConfig;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.data.dto.add.ProcessConfigAddDto;
import com.cnatii.mom.common.data.dto.modify.ProcessConfigModifyDto;
import com.cnatii.mom.common.data.dto.query.ProcessConfigQueryDto;
import com.cnatii.mom.common.data.dto.view.ProcessConfigViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 流程配置表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface ProcessConfigBiz extends IService<ProcessConfig> {

    /**
     * 新增流程配置表信息
     *
     * @param addProcessConfigDto 新增流程配置表信息
     * @return 新增流程配置表信息
     */
    Boolean add(ProcessConfigAddDto addProcessConfigDto);


    /**
     * 批量新增流程配置表信息
     *
     * @param addProcessConfigDtoList 批量新增流程配置表信息
     * @return 批量新增流程配置表信息
     */
    Boolean batchAdd(List<ProcessConfigAddDto> addProcessConfigDtoList);


    /**
     * 更新流程配置表信息
     *
     * @param modifyProcessConfigDto 更新流程配置表信息
     * @return 更新流程配置表信息
     */
    Boolean update(ProcessConfigModifyDto modifyProcessConfigDto);


    /**
     * 删除流程配置表信息
     *
     * @param id 流程配置表Id
     * @return 删除流程配置表信息
     */
    Boolean delete(String id);


    /**
     * 根据流程配置表ID查询流程配置表信息
     *
     * @param id 流程配置表ID
     * @return 根据流程配置表ID查询流程配置表信息
     */
    ProcessConfig queryById(String id);


    /**
     * 根据条件查询流程配置表 信息
     *
     * @param queryProcessConfigDto 查询流程配置表dto
     * @return 流程配置表 信息
     */
    ProcessConfig queryByModel(ProcessConfigQueryDto queryProcessConfigDto);


    /**
     * 查询流程配置表列表（不分页）
     *
     * @param queryProcessConfigDto 查询流程配置表dto
     * @return 流程配置表列表
     */
    List<ProcessConfig> queryList(ProcessConfigQueryDto queryProcessConfigDto);


    /**
     * 分页查询流程配置表列表
     *
     * @param queryProcessConfigDto 查询流程配置表dto
     * @return 流程配置表列表
     */
    PageInfo<ProcessConfigViewDto> queryProcessConfigPage(ProcessConfigQueryDto queryProcessConfigDto);

}
