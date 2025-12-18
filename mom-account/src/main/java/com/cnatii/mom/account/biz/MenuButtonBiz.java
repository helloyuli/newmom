package com.cnatii.mom.account.biz;

import com.cnatii.mom.account.entity.MenuButton;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.account.dto.add.MenuButtonAddDto;
import com.cnatii.mom.common.account.dto.modify.MenuButtonModifyDto;
import com.cnatii.mom.common.account.dto.query.MenuButtonQueryDto;
import com.cnatii.mom.common.account.dto.view.MenuButtonViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 菜单按钮表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-03-07
 */
public interface MenuButtonBiz extends IService<MenuButton> {

    /**
     * 新增菜单按钮表信息
     *
     * @param addMenuButtonDto 新增菜单按钮表信息
     * @return 新增菜单按钮表信息
     */
    Boolean add(MenuButtonAddDto addMenuButtonDto);


    /**
     * 批量新增菜单按钮表信息
     *
     * @param addMenuButtonDtoList 批量新增菜单按钮表信息
     * @return 批量新增菜单按钮表信息
     */
    List<MenuButton> batchAdd(List<MenuButtonAddDto> addMenuButtonDtoList);


    /**
     * 更新菜单按钮表信息
     *
     * @param modifyMenuButtonDto 更新菜单按钮表信息
     * @return 更新菜单按钮表信息
     */
    Boolean update(MenuButtonModifyDto modifyMenuButtonDto);


    /**
     * 删除菜单按钮表信息
     *
     * @param id 菜单按钮表Id
     * @return 删除菜单按钮表信息
     */
    Boolean delete(String id);


    /**
     * 根据菜单按钮表ID查询菜单按钮表信息
     *
     * @param id 菜单按钮表ID
     * @return 根据菜单按钮表ID查询菜单按钮表信息
     */
    MenuButton queryById(String id);


    /**
     * 根据条件查询菜单按钮表 信息
     *
     * @param queryMenuButtonDto 查询菜单按钮表dto
     * @return 菜单按钮表 信息
     */
    MenuButton queryByModel(MenuButtonQueryDto queryMenuButtonDto);


    /**
     * 查询菜单按钮表列表（不分页）
     *
     * @param queryMenuButtonDto 查询菜单按钮表dto
     * @return 菜单按钮表列表
     */
    List<MenuButton> queryList(MenuButtonQueryDto queryMenuButtonDto);


    /**
     * 查询菜单按钮删除列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link MenuButton }>
     */
    List<MenuButton> queryDeleteList(MenuButtonQueryDto queryDto);

    /**
     * 分页查询菜单按钮表列表
     *
     * @param queryMenuButtonDto 查询菜单按钮表dto
     * @return 菜单按钮表列表
     */
    PageInfo<MenuButtonViewDto> queryMenuButtonPage(MenuButtonQueryDto queryMenuButtonDto);

}
