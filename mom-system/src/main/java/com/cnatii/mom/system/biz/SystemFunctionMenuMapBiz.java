package com.cnatii.mom.system.biz;

import com.cnatii.mom.system.entity.SystemFunctionMenuMap;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.system.dto.add.SystemFunctionMenuMapAddDto;
import com.cnatii.mom.common.system.dto.modify.SystemFunctionMenuMapModifyDto;
import com.cnatii.mom.common.system.dto.query.SystemFunctionMenuMapQueryDto;
import com.cnatii.mom.common.system.dto.view.SystemFunctionMenuMapViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 功能菜单映射 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-12-26
 */
public interface SystemFunctionMenuMapBiz extends IService<SystemFunctionMenuMap> {

    /**
     * 新增功能菜单映射信息
     *
     * @param addSystemFunctionMenuMapDto 新增功能菜单映射信息
     * @return 新增功能菜单映射信息
     */
    Boolean add(SystemFunctionMenuMapAddDto addSystemFunctionMenuMapDto);


    /**
     * 批量新增功能菜单映射信息
     *
     * @param addSystemFunctionMenuMapDtoList 批量新增功能菜单映射信息
     * @return 批量新增功能菜单映射信息
     */
    Boolean batchAdd(List<SystemFunctionMenuMapAddDto> addSystemFunctionMenuMapDtoList);


    /**
     * 更新功能菜单映射信息
     *
     * @param modifySystemFunctionMenuMapDto 更新功能菜单映射信息
     * @return 更新功能菜单映射信息
     */
    Boolean update(SystemFunctionMenuMapModifyDto modifySystemFunctionMenuMapDto);


    /**
     * 删除功能菜单映射信息
     *
     * @param id 功能菜单映射Id
     * @return 删除功能菜单映射信息
     */
    Boolean delete(String id);


    /**
     * 根据功能菜单映射ID查询功能菜单映射信息
     *
     * @param id 功能菜单映射ID
     * @return 根据功能菜单映射ID查询功能菜单映射信息
     */
    SystemFunctionMenuMap queryById(String id);


    /**
     * 根据条件查询功能菜单映射 信息
     *
     * @param querySystemFunctionMenuMapDto 查询功能菜单映射dto
     * @return 功能菜单映射 信息
     */
    SystemFunctionMenuMap queryByModel(SystemFunctionMenuMapQueryDto querySystemFunctionMenuMapDto);


    /**
     * 查询功能菜单映射列表（不分页）
     *
     * @param querySystemFunctionMenuMapDto 查询功能菜单映射dto
     * @return 功能菜单映射列表
     */
    List<SystemFunctionMenuMap> queryList(SystemFunctionMenuMapQueryDto querySystemFunctionMenuMapDto);


    /**
     * 分页查询功能菜单映射列表
     *
     * @param querySystemFunctionMenuMapDto 查询功能菜单映射dto
     * @return 功能菜单映射列表
     */
    PageInfo<SystemFunctionMenuMapViewDto> querySystemFunctionMenuMapPage(SystemFunctionMenuMapQueryDto querySystemFunctionMenuMapDto);

}
