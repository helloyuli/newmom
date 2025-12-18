package com.cnatii.mom.account.biz;

import com.cnatii.mom.account.entity.TenantAuthorize;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.account.dto.add.TenantAuthorizeAddDto;
import com.cnatii.mom.common.account.dto.query.TenantAuthorizeQueryDto;
import com.cnatii.mom.common.account.dto.view.TenantAuthorizeViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2024-10-30
 */
public interface TenantAuthorizeBiz extends IService<TenantAuthorize> {

    /**
     * 新增信息
     *
     * @param addTenantAuthorizeDto 新增信息
     * @return 新增信息
     */
    Boolean add(TenantAuthorizeAddDto addTenantAuthorizeDto);


    /**
     * 批量新增信息
     *
     * @param addTenantAuthorizeDtoList 批量新增信息
     * @return 批量新增信息
     */
    Boolean batchAdd(List<TenantAuthorizeAddDto> addTenantAuthorizeDtoList);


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
    TenantAuthorize queryById(String id);


    /**
     * 根据条件查询 信息
     *
     * @param queryTenantAuthorizeDto 查询dto
     * @return 信息
     */
    TenantAuthorize queryByModel(TenantAuthorizeQueryDto queryTenantAuthorizeDto);


    /**
     * 查询列表（不分页）
     *
     * @param queryTenantAuthorizeDto 查询dto
     * @return 列表
     */
    List<TenantAuthorize> queryList(TenantAuthorizeQueryDto queryTenantAuthorizeDto);


    /**
     * 分页查询列表
     *
     * @param queryTenantAuthorizeDto 查询dto
     * @return 列表
     */
    PageInfo<TenantAuthorizeViewDto> queryTenantAuthorizePage(TenantAuthorizeQueryDto queryTenantAuthorizeDto);

}
