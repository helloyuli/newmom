package com.cnatii.mom.account.dao;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.cnatii.mom.account.entity.MenuColumn;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 菜单显示列表 Dao 接口
 * </p>
 *
 * @author WangY
 * @since 2024-03-07
 */
@Mapper
public interface MenuColumnDao extends BaseMapper<MenuColumn> {

    /**
     * 查询删除列表
     *
     * @param queryWrapper 查询包装器
     * @return {@link List }<{@link MenuColumn }>
     */
    List<MenuColumn> queryDeleteList(@Param(Constants.WRAPPER) Wrapper<MenuColumn> queryWrapper);
}
