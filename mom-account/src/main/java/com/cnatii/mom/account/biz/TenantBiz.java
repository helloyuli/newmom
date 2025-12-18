package com.cnatii.mom.account.biz;

import com.cnatii.mom.account.entity.Tenant;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.account.dto.add.AccountTenantAddDto;
import com.cnatii.mom.common.account.dto.modify.AccountTenantModifyDto;
import com.cnatii.mom.common.account.dto.query.AccountTenantQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountTenantViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 租户表 服务类
 * </p>
 *
 * @author liyang
 * @since 2023-09-14
 */
public interface TenantBiz extends IService<Tenant> {

        /**
         * 新增租户表信息
         *
         * @param addAccountTenantDto 新增租户表信息
         * @return 新增租户表信息
         */
        Boolean add(AccountTenantAddDto addAccountTenantDto);


        /**
         * 批量新增租户表信息
         *
         * @param addAccountTenantDtoList 批量新增租户表信息
         * @return 批量新增租户表信息
         */
        Boolean batchAdd(List<AccountTenantAddDto> addAccountTenantDtoList);


        /**
         * 更新租户表信息
         *
         * @param modifyAccountTenantDto 更新租户表信息
         * @return 更新租户表信息
         */
        Boolean update(AccountTenantModifyDto modifyAccountTenantDto);


        /**
         * 删除租户表信息
         *
         * @param id 租户表Id
         * @return 删除租户表信息
         */
        Boolean delete(String id);


        /**
         * 根据租户表ID查询租户表信息
         *
         * @param id 租户表ID
         * @return 根据租户表ID查询租户表信息
         */
    Tenant queryById(String id);


        /**
         * 根据条件查询租户表 信息
         *
         * @param queryAccountTenantDto 查询租户表dto
         * @return 租户表 信息
         */
    Tenant queryByModel(AccountTenantQueryDto queryAccountTenantDto);


        /**
         * 查询租户表列表（不分页）
         *
         * @param queryAccountTenantDto 查询租户表dto
         * @return 租户表列表
         */
        List<Tenant> queryList(AccountTenantQueryDto queryAccountTenantDto);


        /**
         * 分页查询租户表列表
         *
         * @param queryAccountTenantDto 查询租户表dto
         * @return 租户表列表
         */
        PageInfo<AccountTenantViewDto> queryAccountTenantPage(AccountTenantQueryDto queryAccountTenantDto);

        }
