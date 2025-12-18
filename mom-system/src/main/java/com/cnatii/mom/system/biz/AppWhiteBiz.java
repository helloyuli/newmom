package com.cnatii.mom.system.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.system.dto.add.SystemAppWhiteAddDto;
import com.cnatii.mom.common.system.dto.modify.SystemAppWhiteModifyDto;
import com.cnatii.mom.common.system.dto.query.SystemAppWhiteQueryDto;
import com.cnatii.mom.common.system.dto.view.SystemAppWhiteViewDto;
import com.cnatii.mom.system.entity.AppWhite;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 应用接口白名单 服务类
 * </p>
 *
 * @author csy
 * @since 2023-09-20
 */
public interface AppWhiteBiz extends IService<AppWhite> {

    /**
     * 新增应用接口白名单信息
     *
     * @param addAppWhiteDto 新增应用接口白名单信息
     * @return 新增应用接口白名单信息
     */
    Boolean add(SystemAppWhiteAddDto addAppWhiteDto);


    /**
     * 批量新增应用接口白名单信息
     *
     * @param addAppWhiteDtoList 批量新增应用接口白名单信息
     * @return 批量新增应用接口白名单信息
     */
    Boolean batchAdd(List<SystemAppWhiteAddDto> addAppWhiteDtoList);


    /**
     * 更新应用接口白名单信息
     *
     * @param modifyAppWhiteDto 更新应用接口白名单信息
     * @return 更新应用接口白名单信息
     */
    Boolean update(SystemAppWhiteModifyDto modifyAppWhiteDto);


    /**
     * 删除应用接口白名单信息
     *
     * @param id 应用接口白名单Id
     * @return 删除应用接口白名单信息
     */
    Boolean delete(String id);


    /**
     * 根据应用接口白名单ID查询应用接口白名单信息
     *
     * @param id 应用接口白名单ID
     * @return 根据应用接口白名单ID查询应用接口白名单信息
     */
    AppWhite queryById(String id);


    /**
     * 根据条件查询应用接口白名单 信息
     *
     * @param queryAppWhiteDto 查询应用接口白名单dto
     * @return 应用接口白名单 信息
     */
    AppWhite queryByModel(SystemAppWhiteQueryDto queryAppWhiteDto);


    /**
     * 查询应用接口白名单列表（不分页）
     *
     * @param queryAppWhiteDto 查询应用接口白名单dto
     * @return 应用接口白名单列表
     */
    List<AppWhite> queryList(SystemAppWhiteQueryDto queryAppWhiteDto);


    /**
     * 分页查询应用接口白名单列表
     *
     * @param queryAppWhiteDto 查询应用接口白名单dto
     * @return 应用接口白名单列表
     */
    PageInfo<SystemAppWhiteViewDto> queryAppWhitePage(SystemAppWhiteQueryDto queryAppWhiteDto);

}
