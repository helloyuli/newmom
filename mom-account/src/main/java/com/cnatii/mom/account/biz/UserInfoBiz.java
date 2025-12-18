package com.cnatii.mom.account.biz;

import com.cnatii.mom.account.entity.UserInfo;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.account.dto.add.UserInfoAddDto;
import com.cnatii.mom.common.account.dto.modify.UserInfoModifyDto;
import com.cnatii.mom.common.account.dto.query.UserInfoQueryDto;
import com.cnatii.mom.common.account.dto.view.UserInfoViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2024-08-30
 */
public interface UserInfoBiz extends IService<UserInfo> {

    /**
     * 新增信息
     *
     * @param addUserInfoDto 新增信息
     * @return 新增信息
     */
    Boolean add(UserInfoAddDto addUserInfoDto);


    /**
     * 批量新增信息
     *
     * @param addUserInfoDtoList 批量新增信息
     * @return 批量新增信息
     */
    Boolean batchAdd(List<UserInfoAddDto> addUserInfoDtoList);


    /**
     * 更新信息
     *
     * @param modifyUserInfoDto 更新信息
     * @return 更新信息
     */
    Boolean update(UserInfoModifyDto modifyUserInfoDto);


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
    UserInfo queryById(String id);


    /**
     * 根据条件查询 信息
     *
     * @param queryUserInfoDto 查询dto
     * @return 信息
     */
    UserInfo queryByModel(UserInfoQueryDto queryUserInfoDto);


    /**
     * 查询列表（不分页）
     *
     * @param queryUserInfoDto 查询dto
     * @return 列表
     */
    List<UserInfo> queryList(UserInfoQueryDto queryUserInfoDto);


    /**
     * 分页查询列表
     *
     * @param queryUserInfoDto 查询dto
     * @return 列表
     */
    PageInfo<UserInfoViewDto> queryUserInfoPage(UserInfoQueryDto queryUserInfoDto);

}
