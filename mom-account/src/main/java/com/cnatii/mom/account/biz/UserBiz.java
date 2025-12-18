package com.cnatii.mom.account.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.account.entity.User;
import com.cnatii.mom.common.account.dto.add.AccountUserAddDto;
import com.cnatii.mom.common.account.dto.modify.AccountUserModifyDto;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 用户表 服务类
 * </p>
 *
 * @author liyang
 * @since 2023-09-10
 */
public interface UserBiz extends IService<User> {

    /**
     * 新增用户表信息
     *
     * @param addAccountUserDto 新增用户表信息
     * @return 新增用户表信息
     */
    String add(AccountUserAddDto addAccountUserDto);


    /**
     * 批量新增用户表信息
     *
     * @param addAccountUserDtoList 批量新增用户表信息
     * @return 批量新增用户表信息
     */
    Boolean batchAdd(List<AccountUserAddDto> addAccountUserDtoList);


    /**
     * 更新用户表信息
     *
     * @param modifyAccountUserDto 更新用户表信息
     * @return 更新用户表信息
     */
    Boolean update(AccountUserModifyDto modifyAccountUserDto);


    /**
     * 删除用户表信息
     *
     * @param id 用户表Id
     * @return 删除用户表信息
     */
    Boolean delete(String id);


    /**
     * 根据用户表ID查询用户表信息
     *
     * @param id 用户表ID
     * @return 根据用户表ID查询用户表信息
     */
    User queryById(String id);


    /**
     * 根据条件查询用户表 信息
     *
     * @param queryAccountUserDto 查询用户表dto
     * @return 用户表 信息
     */
    User queryByModel(AccountUserQueryDto queryAccountUserDto);


    /**
     * 查询用户表列表（不分页）
     *
     * @param queryAccountUserDto 查询用户表dto
     * @return 用户表列表
     */
    List<User> queryList(AccountUserQueryDto queryAccountUserDto);

    /**
     * 查询删除列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link User }>
     */
    List<User> queryDeleteList(AccountUserQueryDto queryDto);

    /**
     * 分页查询用户表列表
     *
     * @param queryAccountUserDto 查询用户表dto
     * @return 用户表列表
     */
    PageInfo<AccountUserViewDto> queryAccountUserPage(AccountUserQueryDto queryAccountUserDto);

    /**
     * 通过菜单主键查询用户表列表
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link AccountUserViewDto}>
     */
    PageInfo<AccountUserViewDto> queryUserPageByMenuId(AccountUserQueryDto queryDto);

}
