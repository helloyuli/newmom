package com.cnatii.mom.account.biz;

import com.cnatii.mom.account.entity.RoleDetail;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.account.dto.add.AccountRoleDetailAddDto;
import com.cnatii.mom.common.account.dto.modify.AccountRoleDetailModifyDto;
import com.cnatii.mom.common.account.dto.query.AccountRoleDetailQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountRoleDetailViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 角色权限明细表 服务类
 * </p>
 *
 * @author liyang
 * @since 2023-09-16
 */
public interface RoleDetailBiz extends IService<RoleDetail> {

    /**
     * 新增角色权限明细表信息
     *
     * @param addAccountRoleDetailDto 新增角色权限明细表信息
     * @return 新增角色权限明细表信息
     */
    Boolean add(AccountRoleDetailAddDto addAccountRoleDetailDto);


    /**
     * 批量新增角色权限明细表信息
     *
     * @param addAccountRoleDetailDtoList 批量新增角色权限明细表信息
     * @return 批量新增角色权限明细表信息
     */
    Boolean batchAdd(List<AccountRoleDetailAddDto> addAccountRoleDetailDtoList);


    /**
     * 更新角色权限明细表信息
     *
     * @param modifyAccountRoleDetailDto 更新角色权限明细表信息
     * @return 更新角色权限明细表信息
     */
    Boolean update(AccountRoleDetailModifyDto modifyAccountRoleDetailDto);


    /**
     * 删除角色权限明细表信息
     *
     * @param id 角色权限明细表Id
     * @return 删除角色权限明细表信息
     */
    Boolean delete(String id);


    /**
     * 根据角色权限明细表ID查询角色权限明细表信息
     *
     * @param id 角色权限明细表ID
     * @return 根据角色权限明细表ID查询角色权限明细表信息
     */
    RoleDetail queryById(String id);


    /**
     * 根据条件查询角色权限明细表 信息
     *
     * @param queryAccountRoleDetailDto 查询角色权限明细表dto
     * @return 角色权限明细表 信息
     */
    RoleDetail queryByModel(AccountRoleDetailQueryDto queryAccountRoleDetailDto);


    /**
     * 查询角色权限明细表列表（不分页）
     *
     * @param queryAccountRoleDetailDto 查询角色权限明细表dto
     * @return 角色权限明细表列表
     */
    List<RoleDetail> queryList(AccountRoleDetailQueryDto queryAccountRoleDetailDto);
    /**
     * 分页查询角色权限明细表列表
     *
     * @param queryAccountRoleDetailDto 查询角色权限明细表dto
     * @return 角色权限明细表列表
     */
    PageInfo<AccountRoleDetailViewDto> queryAccountRoleDetailPage(AccountRoleDetailQueryDto queryAccountRoleDetailDto);

}
