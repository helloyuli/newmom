package com.cnatii.mom.account.dao;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.cnatii.mom.account.entity.Role;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 角色权限表 Dao 接口
 * </p>
 *
 * @author liyang
 * @since 2023-09-11
 */
@Mapper
public interface RoleDao extends BaseMapper<Role> {


    /**
     * 查询删除的记录
     *
     * @param queryWrapper 查询包装器
     * @return {@link List }<{@link Role }>
     */
    List<Role> queryDeleteList(@Param(Constants.WRAPPER) Wrapper<Role> queryWrapper);

}
