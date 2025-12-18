package com.cnatii.mom.system.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.system.dto.add.SystemAppAuthorizeAddDto;
import com.cnatii.mom.common.system.dto.modify.SystemAppAuthorizeModifyDto;
import com.cnatii.mom.common.system.dto.query.SystemAppAuthorizeQueryDto;
import com.cnatii.mom.common.system.dto.view.SystemAppAuthorizeViewDto;
import com.cnatii.mom.system.entity.AppAuthorize;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 应用授权 服务类
 * </p>
 *
 * @author csy
 * @since 2023-09-17
 */
public interface AppAuthorizeBiz extends IService<AppAuthorize> {

    /**
     * 新增应用授权信息
     *
     * @param addAppAuthorizeDto 新增应用授权信息
     * @return 新增应用授权信息
     */
    Boolean add(SystemAppAuthorizeAddDto addAppAuthorizeDto);


    /**
     * 批量新增应用授权信息
     *
     * @param addAppAuthorizeDtoList 批量新增应用授权信息
     * @return 批量新增应用授权信息
     */
    Boolean batchAdd(List<SystemAppAuthorizeAddDto> addAppAuthorizeDtoList);


    /**
     * 更新应用授权信息
     *
     * @param modifyAppAuthorizeDto 更新应用授权信息
     * @return 更新应用授权信息
     */
    Boolean update(SystemAppAuthorizeModifyDto modifyAppAuthorizeDto);


    /**
     * 删除应用授权信息
     *
     * @param id 应用授权Id
     * @return 删除应用授权信息
     */
    Boolean delete(String id);


    /**
     * 根据应用授权ID查询应用授权信息
     *
     * @param id 应用授权ID
     * @return 根据应用授权ID查询应用授权信息
     */
    AppAuthorize queryById(String id);


    /**
     * 根据条件查询应用授权 信息
     *
     * @param queryAppAuthorizeDto 查询应用授权dto
     * @return 应用授权 信息
     */
    AppAuthorize queryByModel(SystemAppAuthorizeQueryDto queryAppAuthorizeDto);


    /**
     * 查询应用授权列表（不分页）
     *
     * @param queryAppAuthorizeDto 查询应用授权dto
     * @return 应用授权列表
     */
    List<AppAuthorize> queryList(SystemAppAuthorizeQueryDto queryAppAuthorizeDto);


    /**
     * 分页查询应用授权列表
     *
     * @param queryAppAuthorizeDto 查询应用授权dto
     * @return 应用授权列表
     */
    PageInfo<SystemAppAuthorizeViewDto> queryAppAuthorizePage(SystemAppAuthorizeQueryDto queryAppAuthorizeDto);

}
