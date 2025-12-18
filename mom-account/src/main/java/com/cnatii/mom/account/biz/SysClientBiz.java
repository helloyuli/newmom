package com.cnatii.mom.account.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.account.entity.SysClient;
import com.cnatii.mom.common.account.dto.add.AccountSysClientAddDto;
import com.cnatii.mom.common.account.dto.modify.AccountSysClientModifyDto;
import com.cnatii.mom.common.account.dto.query.AccountSysClientQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountSysClientViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 系统授权表 服务类
 * </p>
 *
 * @author liyang
 * @since 2023-09-14
 */
public interface SysClientBiz extends IService<SysClient> {

        /**
         * 新增系统授权表信息
         *
         * @param addSysClientDto 新增系统授权表信息
         * @return 新增系统授权表信息
         */
        Boolean add(AccountSysClientAddDto addSysClientDto);


        /**
         * 批量新增系统授权表信息
         *
         * @param addSysClientDtoList 批量新增系统授权表信息
         * @return 批量新增系统授权表信息
         */
        Boolean batchAdd(List<AccountSysClientAddDto> addSysClientDtoList);


        /**
         * 更新系统授权表信息
         *
         * @param modifySysClientDto 更新系统授权表信息
         * @return 更新系统授权表信息
         */
        Boolean update(AccountSysClientModifyDto modifySysClientDto);


        /**
         * 删除系统授权表信息
         *
         * @param id 系统授权表Id
         * @return 删除系统授权表信息
         */
        Boolean delete(String id);


        /**
         * 根据系统授权表ID查询系统授权表信息
         *
         * @param id 系统授权表ID
         * @return 根据系统授权表ID查询系统授权表信息
         */
    SysClient queryById(String id);


        /**
         * 根据条件查询系统授权表 信息
         *
         * @param querySysClientDto 查询系统授权表dto
         * @return 系统授权表 信息
         */
    SysClient queryByModel(AccountSysClientQueryDto querySysClientDto);


        /**
         * 查询系统授权表列表（不分页）
         *
         * @param querySysClientDto 查询系统授权表dto
         * @return 系统授权表列表
         */
        List<SysClient> queryList(AccountSysClientQueryDto querySysClientDto);


        /**
         * 分页查询系统授权表列表
         *
         * @param querySysClientDto 查询系统授权表dto
         * @return 系统授权表列表
         */
        PageInfo<AccountSysClientViewDto> querySysClientPage(AccountSysClientQueryDto querySysClientDto);

        }
