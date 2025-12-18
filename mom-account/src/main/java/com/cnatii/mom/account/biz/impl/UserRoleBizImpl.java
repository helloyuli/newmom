package com.cnatii.mom.account.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.account.biz.UserRoleBiz;
import com.cnatii.mom.account.dao.UserRoleDao;
import com.cnatii.mom.account.entity.UserRole;
import com.cnatii.mom.account.mapper.UserRoleMapper;
import com.cnatii.mom.common.account.dto.add.AccountUserRoleAddDto;
import com.cnatii.mom.common.account.dto.modify.AccountUserRoleModifyDto;
import com.cnatii.mom.common.account.dto.query.AccountUserRoleQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserRoleViewDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 用户角色权限表 服务实现类
 * </p>
 *
 * @author liyang
 * @since 2023-09-11
 */
@Service
public class UserRoleBizImpl extends ServiceImpl<UserRoleDao, UserRole> implements UserRoleBiz {

    private final UserRoleDao dao;

    @Autowired(required = false)
    public UserRoleBizImpl(UserRoleDao dao) {
        this.dao = dao;
    }


    /**
     * 新增用户角色权限表信息
     *
     * @param addAccountUserRoleDto 新增用户角色权限表信息
     * @return 新增用户角色权限表信息
     */
    @Override
    public Boolean add(AccountUserRoleAddDto addAccountUserRoleDto) {
        UserRole info = UserRoleMapper.INSTANCE.addDto2Entity(addAccountUserRoleDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setUserId(StringUtils.defaultString(info.getUserId()));
        info.setRoleId(StringUtils.defaultString(info.getRoleId()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增用户角色权限表信息
     *
     * @param addAccountUserRoleDtoList 批量新增用户角色权限表信息
     * @return 批量新增用户角色权限表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<AccountUserRoleAddDto> addAccountUserRoleDtoList) {
        List<UserRole> infoList = UserRoleMapper.INSTANCE.addDtoList2Entity(addAccountUserRoleDtoList);
        VOUtil.fillCreateList(infoList);
        return saveBatch(infoList);
    }


    /**
     * 更新用户角色权限表信息
     *
     * @param modifyAccountUserRoleDto 更新用户角色权限表信息
     * @return 更新用户角色权限表信息
     */
    @Override
    public Boolean update(AccountUserRoleModifyDto modifyAccountUserRoleDto) {
        UserRole info = UserRoleMapper.INSTANCE.modifyDto2Entity(modifyAccountUserRoleDto);

        UpdateWrapper<UserRole> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(UserRole::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除用户角色权限表信息
     *
     * @param id 用户角色权限表Id
     * @return 删除用户角色权限表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<UserRole> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(UserRole::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询用户角色权限表 信息
     *
     * @param queryAccountUserRoleDto 查询用户角色权限表dto
     * @return 用户角色权限表 信息
     */
    @Override
    public UserRole queryByModel(AccountUserRoleQueryDto queryAccountUserRoleDto) {
        QueryWrapper<UserRole> queryWrapper = buildQueryWrapper(queryAccountUserRoleDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据用户角色权限表ID查询用户角色权限表信息
     *
     * @param id 用户角色权限表ID
     * @return 根据用户角色权限表ID查询用户角色权限表信息
     */
    @Override
    public UserRole queryById(String id) {
        QueryWrapper<UserRole> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(UserRole::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询用户角色权限表列表（不分页）
     *
     * @param queryAccountUserRoleDto 查询用户角色权限表dto
     * @return 用户角色权限表列表
     */
    @Override
    public List<UserRole> queryList(AccountUserRoleQueryDto queryAccountUserRoleDto) {

        // 1、查询用户角色权限表列表信息
        return dao.selectList(buildQueryWrapper(queryAccountUserRoleDto));
    }


    /**
     * 分页查询用户角色权限表列表
     *
     * @param queryAccountUserRoleDto 查询用户角色权限表dto
     * @return 用户角色权限表列表
     */
    @Override
    public PageInfo<AccountUserRoleViewDto> queryAccountUserRolePage(AccountUserRoleQueryDto queryAccountUserRoleDto) {
        if (queryAccountUserRoleDto.getIndex() != null && queryAccountUserRoleDto.getSize() != null) {
            PageHelper.startPage(queryAccountUserRoleDto.getIndex(), queryAccountUserRoleDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询用户角色权限表列表信息
        List<UserRole> infoList = dao.selectList(buildQueryWrapper(queryAccountUserRoleDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<UserRole> srcPageInfo = new PageInfo<>(infoList);

        return UserRoleMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 查询用户列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link AccountUserViewDto }>
     */
    @Override
    public List<AccountUserViewDto> queryUserList(AccountUserRoleQueryDto queryDto) {
        QueryWrapper<UserRole> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("a.del_flag", 0);
        if (CollUtil.isNotEmpty(queryDto.getRoleNameList())) {
            queryWrapper.in("c.name", queryDto.getRoleNameList());
        }
        return dao.queryUserList(queryWrapper);
    }


    /**
     * 组装查询用户角色权限表条件信息
     *
     * @param queryAccountUserRoleDto 查询用户角色权限表dto
     * @return 查询用户角色权限表条件
     */
    private QueryWrapper<UserRole> buildQueryWrapper(AccountUserRoleQueryDto queryAccountUserRoleDto) {
        QueryWrapper<UserRole> queryWrapper = QueryWrapperUtil.buildQueryWrapperNoSort(queryAccountUserRoleDto);

        //权限失效时间
        if (queryAccountUserRoleDto.getCheckRoleExpireTime() != null) {
            queryWrapper.gt("role_expire_time", queryAccountUserRoleDto.getCheckRoleExpireTime());
        }
        if (queryAccountUserRoleDto.getRoleExpireTimeTo() != null) {
            queryWrapper.lt("role_expire_time", queryAccountUserRoleDto.getRoleExpireTimeTo());
        }

        queryWrapper.orderByAsc("role_expire_time");

        return queryWrapper;
    }
}
