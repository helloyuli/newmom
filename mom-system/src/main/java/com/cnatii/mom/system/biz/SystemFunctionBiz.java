package com.cnatii.mom.system.biz;

import com.cnatii.mom.system.entity.SystemFunction;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.system.dto.add.SystemFunctionAddDto;
import com.cnatii.mom.common.system.dto.modify.SystemFunctionModifyDto;
import com.cnatii.mom.common.system.dto.query.SystemFunctionQueryDto;
import com.cnatii.mom.common.system.dto.view.SystemFunctionViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2024-12-16
 */
public interface SystemFunctionBiz extends IService<SystemFunction> {

    /**
     * 新增信息
     *
     * @param addSystemFunctionDto 新增信息
     * @return 新增信息
     */
    Boolean add(SystemFunctionAddDto addSystemFunctionDto);


    /**
     * 批量新增信息
     *
     * @param addSystemFunctionDtoList 批量新增信息
     * @return 批量新增信息
     */
    Boolean batchAdd(List<SystemFunctionAddDto> addSystemFunctionDtoList);


    /**
     * 更新信息
     *
     * @param modifySystemFunctionDto 更新信息
     * @return 更新信息
     */
    Boolean update(SystemFunctionModifyDto modifySystemFunctionDto);


    /**
     * 删除信息
     *
     * @param id Id
     * @return 删除信息
     */
    Boolean delete(String id);


    /**
     * 根据ID查询信息
     *
     * @param id ID
     * @return 根据ID查询信息
     */
    SystemFunction queryById(String id);


    /**
     * 根据条件查询 信息
     *
     * @param querySystemFunctionDto 查询dto
     * @return 信息
     */
    SystemFunction queryByModel(SystemFunctionQueryDto querySystemFunctionDto);


    /**
     * 查询列表（不分页）
     *
     * @param querySystemFunctionDto 查询dto
     * @return 列表
     */
    List<SystemFunction> queryList(SystemFunctionQueryDto querySystemFunctionDto);


    /**
     * 分页查询列表
     *
     * @param querySystemFunctionDto 查询dto
     * @return 列表
     */
    PageInfo<SystemFunctionViewDto> querySystemFunctionPage(SystemFunctionQueryDto querySystemFunctionDto);

}
