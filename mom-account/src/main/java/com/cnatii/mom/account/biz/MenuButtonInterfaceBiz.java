package com.cnatii.mom.account.biz;

import com.cnatii.mom.account.entity.MenuButtonInterface;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.account.dto.add.MenuButtonInterfaceAddDto;
import com.cnatii.mom.common.account.dto.modify.MenuButtonInterfaceModifyDto;
import com.cnatii.mom.common.account.dto.query.MenuButtonInterfaceQueryDto;
import com.cnatii.mom.common.account.dto.view.MenuButtonInterfaceViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 菜单按钮接口表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-03-07
 */
public interface MenuButtonInterfaceBiz extends IService<MenuButtonInterface> {

    /**
     * 新增菜单按钮接口表信息
     *
     * @param addMenuButtonInterfaceDto 新增菜单按钮接口表信息
     * @return 新增菜单按钮接口表信息
     */
    Boolean add(MenuButtonInterfaceAddDto addMenuButtonInterfaceDto);


    /**
     * 批量新增菜单按钮接口表信息
     *
     * @param addMenuButtonInterfaceDtoList 批量新增菜单按钮接口表信息
     * @return 批量新增菜单按钮接口表信息
     */
    Boolean batchAdd(List<MenuButtonInterfaceAddDto> addMenuButtonInterfaceDtoList);


    /**
     * 更新菜单按钮接口表信息
     *
     * @param modifyMenuButtonInterfaceDto 更新菜单按钮接口表信息
     * @return 更新菜单按钮接口表信息
     */
    Boolean update(MenuButtonInterfaceModifyDto modifyMenuButtonInterfaceDto);


    /**
     * 删除菜单按钮接口表信息
     *
     * @param id 菜单按钮接口表Id
     * @return 删除菜单按钮接口表信息
     */
    Boolean delete(String id);


    /**
     * 根据菜单按钮接口表ID查询菜单按钮接口表信息
     *
     * @param id 菜单按钮接口表ID
     * @return 根据菜单按钮接口表ID查询菜单按钮接口表信息
     */
    MenuButtonInterface queryById(String id);


    /**
     * 根据条件查询菜单按钮接口表 信息
     *
     * @param queryMenuButtonInterfaceDto 查询菜单按钮接口表dto
     * @return 菜单按钮接口表 信息
     */
    MenuButtonInterface queryByModel(MenuButtonInterfaceQueryDto queryMenuButtonInterfaceDto);


    /**
     * 查询菜单按钮接口表列表（不分页）
     *
     * @param queryMenuButtonInterfaceDto 查询菜单按钮接口表dto
     * @return 菜单按钮接口表列表
     */
    List<MenuButtonInterface> queryList(MenuButtonInterfaceQueryDto queryMenuButtonInterfaceDto);

    /**
     * 通过用户ID查按钮的列表
     *
     * @param userId 用户id
     * @return {@link List}<{@link MenuButtonInterface}>
     */
    List<MenuButtonInterface> queryListByUserId(String userId);


    /**
     * 分页查询菜单按钮接口表列表
     *
     * @param queryMenuButtonInterfaceDto 查询菜单按钮接口表dto
     * @return 菜单按钮接口表列表
     */
    PageInfo<MenuButtonInterfaceViewDto> queryMenuButtonInterfacePage(MenuButtonInterfaceQueryDto queryMenuButtonInterfaceDto);

    /**
     * 通过菜单id和用户id查询菜单按钮接口列表
     * @param userId
     * @return
     */
    List<String> getOpenMenuUrlByMenuIdUserId(String userId);
}
