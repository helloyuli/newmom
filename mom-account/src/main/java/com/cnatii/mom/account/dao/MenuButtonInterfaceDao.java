package com.cnatii.mom.account.dao;

import com.cnatii.mom.account.entity.MenuButtonInterface;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 菜单按钮接口表 Dao 接口
 * </p>
 *
 * @author WangY
 * @since 2024-03-07
 */
@Mapper
public interface MenuButtonInterfaceDao extends BaseMapper<MenuButtonInterface> {

    /**
     * 按用户id查询接口列表
     *
     * @param userId 用户id
     * @return {@link List}<{@link MenuButtonInterface}>
     */
    List<MenuButtonInterface> queryInterfaceListByUserId(@Param("userId") String userId);

    List<String> getOpenMenuUrlByMenuIdUserId(@Param("userId") String userId);
}
