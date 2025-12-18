package com.cnatii.mom.account.dao;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.cnatii.mom.account.entity.UserRole;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 用户角色权限表 Dao 接口
 * </p>
 *
 * @author liyang
 * @since 2023-09-11
 */
@Mapper
public interface UserRoleDao extends BaseMapper<UserRole> {

    /**
     * 查询用户列表
     *
     * @param queryWrapper 查询包装器
     * @return {@link List }<{@link AccountUserViewDto }>
     */
    List<AccountUserViewDto> queryUserList(@Param(Constants.WRAPPER) Wrapper<UserRole> queryWrapper);
}
