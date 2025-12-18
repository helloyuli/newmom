package com.cnatii.mom.account.dao;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.cnatii.mom.account.entity.User;
import com.cnatii.mom.common.account.dto.view.AccountUserCountDto;
import com.cnatii.mom.common.account.dto.view.AccountUserDeptInfoDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 用户表 Dao 接口
 * </p>
 *
 * @author liyang
 * @since 2023-09-10
 */
@Mapper
public interface UserDao extends BaseMapper<User> {

    /**
     * 根据菜单主键查询用户列表
     *
     * @param menuId 菜单id
     * @return {@link List}<{@link User}>
     */
    List<User> queryListByMenuId(@Param("menuId")String menuId);

    /**
     * 获取用户总数
     *
     * @param tenantId 租户ID
     * @return 菜单总数
     */
    List<AccountUserCountDto> getUserCount(@Param("tenantId") String tenantId);

    /**
     * 获取用户部门信息
     *
     * @param tenantId 租户ID
     * @param workNoList 工号数组
     * @return 用户部门信息列表
     */
    List<AccountUserDeptInfoDto> getUserDeptInfo(@Param("tenantId") String tenantId,
                                                   @Param("workNoList") List<String> workNoList);

    /**
     * 查询删除列表
     *
     * @param queryWrapper 查询包装器
     * @return {@link List }<{@link User }>
     */
    List<User> queryDeleteList(@Param(Constants.WRAPPER) Wrapper<User> queryWrapper);

}
