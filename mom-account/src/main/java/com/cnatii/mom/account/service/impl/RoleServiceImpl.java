package com.cnatii.mom.account.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.account.biz.RoleBiz;
import com.cnatii.mom.account.biz.RoleDetailBiz;
import com.cnatii.mom.account.entity.Role;
import com.cnatii.mom.account.entity.RoleDetail;
import com.cnatii.mom.account.mapper.RoleMapper;
import com.cnatii.mom.account.service.RoleService;
import com.cnatii.mom.common.account.dto.query.AccountRoleDetailQueryDto;
import com.cnatii.mom.common.account.dto.query.AccountRoleQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountRoleViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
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
public class RoleServiceImpl implements RoleService {

    private final RoleBiz roleBiz;

    private final RoleDetailBiz roleDetailBiz;

    @Autowired
    public RoleServiceImpl(RoleBiz roleBiz, RoleDetailBiz roleDetailBiz) {
        this.roleBiz = roleBiz;
        this.roleDetailBiz = roleDetailBiz;
    }

    /**
     * 权限列表查询结果
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link AccountRoleViewDto}>
     */
    @Override
    public List<AccountRoleViewDto> queryList(AccountRoleQueryDto queryDto) {
        if (initQuery(queryDto)){
            return new ArrayList<>();
        }

        List<Role> roles = roleBiz.queryList(queryDto);
        if (CollUtil.isEmpty(roles)) {
            return new ArrayList<>();
        }
        return RoleMapper.INSTANCE.entityList2ViewDtoList(roles);
    }

    /**
     * 权限列表分页查询结果
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link AccountRoleViewDto}>
     */
    @Override
    public PageInfo<AccountRoleViewDto> queryPage(AccountRoleQueryDto queryDto) {
        if (initQuery(queryDto)) {
            return null;
        }
        return roleBiz.queryAccountRolePage(queryDto);
    }


    /**
     * 初始化查询
     *
     * @param queryDto 查询dto
     * @return boolean
     */
    private boolean initQuery(AccountRoleQueryDto queryDto) {
        if (StrUtil.isNotBlank(queryDto.getMenuId())) {
            List<RoleDetail> roleDetails = roleDetailBiz.queryList(AccountRoleDetailQueryDto.builder().eqMenuId(queryDto.getMenuId()).build());
            if (CollUtil.isNotEmpty(roleDetails)) {
                queryDto.setIdList(roleDetails.stream().map(RoleDetail::getRoleId).distinct().toList());
            }else {
                return true;
            }
        }
        return false;
    }


}
