package com.cnatii.mom.account.dao;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.cnatii.mom.account.entity.Menu;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 菜单表 Dao 接口
 * </p>
 *
 * @author WangY
 * @since 2023-09-11
 */
@Mapper
public interface MenuDao extends BaseMapper<Menu> {
    /**
     * 获取菜单总数
     *
     * @param tenantId 租户ID
     * @return 菜单总数
     */
    Integer getMenuCount(@Param("tenantId") String tenantId);


    /**
     * 查询删除列表
     *
     * @param queryWrapper 查询包装器
     * @return {@link List }<{@link Menu }>
     */
    List<Menu> queryDeleteList(@Param(Constants.WRAPPER) Wrapper<Menu> queryWrapper);

    long getMenuUrlByMenuId(@Param("userId") String userId,@Param("minRoleUploadFlag") Integer minRoleUploadFlag);
}
