package com.cnatii.mom.account.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.account.biz.RoleBiz;
import com.cnatii.mom.account.dao.RoleDao;
import com.cnatii.mom.account.entity.Role;
import com.cnatii.mom.account.mapper.RoleMapper;
import com.cnatii.mom.common.account.dto.add.AccountRoleAddDto;
import com.cnatii.mom.common.account.dto.modify.AccountRoleModifyDto;
import com.cnatii.mom.common.account.dto.query.AccountRoleQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountRoleViewDto;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 角色权限表 服务实现类
 * </p>
 *
 * @author liyang
 * @since 2023-09-11
 */
@Service
public class RoleBizImpl extends ServiceImpl<RoleDao, Role> implements RoleBiz {

    private final RoleDao dao;

    @Autowired(required = false)
    public RoleBizImpl(RoleDao dao) {
        this.dao = dao;
    }


    /**
     * 新增角色权限表信息
     *
     * @param addAccountRoleDto 新增角色权限表信息
     * @return 新增角色权限表信息
     */
    @Override
    public Boolean add(AccountRoleAddDto addAccountRoleDto) {
        Role info = RoleMapper.INSTANCE.addDto2Entity(addAccountRoleDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setName(StringUtils.defaultString(info.getName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增角色权限表信息
     *
     * @param addAccountRoleDtoList 批量新增角色权限表信息
     * @return 批量新增角色权限表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<AccountRoleAddDto> addAccountRoleDtoList) {
        List<Role> infoList = RoleMapper.INSTANCE.addDtoList2Entity(addAccountRoleDtoList);

        int size = infoList.size();
        int count = 0;
        for (Role info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setName(StringUtils.defaultString(info.getName()));

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新角色权限表信息
     *
     * @param modifyAccountRoleDto 更新角色权限表信息
     * @return 更新角色权限表信息
     */
    @Override
    public Boolean update(AccountRoleModifyDto modifyAccountRoleDto) {
        Role info = RoleMapper.INSTANCE.modifyDto2Entity(modifyAccountRoleDto);

        UpdateWrapper<Role> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(Role::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除角色权限表信息
     *
     * @param id 角色权限表Id
     * @return 删除角色权限表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<Role> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Role::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询角色权限表 信息
     *
     * @param queryAccountRoleDto 查询角色权限表dto
     * @return 角色权限表 信息
     */
    @Override
    public Role queryByModel(AccountRoleQueryDto queryAccountRoleDto) {
        QueryWrapper<Role> queryWrapper = buildQueryWrapper(queryAccountRoleDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据角色权限表ID查询角色权限表信息
     *
     * @param id 角色权限表ID
     * @return 根据角色权限表ID查询角色权限表信息
     */
    @Override
    public Role queryById(String id) {
        QueryWrapper<Role> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Role::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询角色权限表列表（不分页）
     *
     * @param queryAccountRoleDto 查询角色权限表dto
     * @return 角色权限表列表
     */
    @Override
    public List<Role> queryList(AccountRoleQueryDto queryAccountRoleDto) {

        // 1、查询角色权限表列表信息
        return dao.selectList(buildQueryWrapper(queryAccountRoleDto));
    }

    /**
     * 查询删除列表
     *
     * @param queryAccountRoleDto 查询帐户角色dto
     * @return {@link List }<{@link Role }>
     */
    @Override
    public List<Role> queryDeleteList(AccountRoleQueryDto queryAccountRoleDto) {
        QueryWrapper<Role> roleQueryWrapper = buildQueryWrapper(queryAccountRoleDto);
        roleQueryWrapper.lambda().eq(Role::getDelFlag, BooleanEnum.YES.getIntCode());
        return dao.queryDeleteList(roleQueryWrapper);
    }


    /**
     * 分页查询角色权限表列表
     *
     * @param queryAccountRoleDto 查询角色权限表dto
     * @return 角色权限表列表
     */
    @Override
    public PageInfo<AccountRoleViewDto> queryAccountRolePage(AccountRoleQueryDto queryAccountRoleDto) {
        if (queryAccountRoleDto.getIndex() != null && queryAccountRoleDto.getSize() != null) {
            PageHelper.startPage(queryAccountRoleDto.getIndex(), queryAccountRoleDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询角色权限表列表信息
        List<Role> infoList = dao.selectList(buildQueryWrapper(queryAccountRoleDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<Role> srcPageInfo = new PageInfo<>(infoList);

        return RoleMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询角色权限表条件信息
     *
     * @param queryAccountRoleDto 查询角色权限表dto
     * @return 查询角色权限表条件
     */
    private QueryWrapper<Role> buildQueryWrapper(AccountRoleQueryDto queryAccountRoleDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryAccountRoleDto);
    }
}
