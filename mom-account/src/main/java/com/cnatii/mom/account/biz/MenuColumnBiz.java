package com.cnatii.mom.account.biz;

import com.cnatii.mom.account.entity.MenuColumn;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.account.dto.add.MenuColumnAddDto;
import com.cnatii.mom.common.account.dto.modify.MenuColumnModifyDto;
import com.cnatii.mom.common.account.dto.query.MenuColumnQueryDto;
import com.cnatii.mom.common.account.dto.view.MenuColumnViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 菜单显示列表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-03-07
 */
public interface MenuColumnBiz extends IService<MenuColumn> {

    /**
     * 新增菜单显示列表信息
     *
     * @param addMenuColumnDto 新增菜单显示列表信息
     * @return 新增菜单显示列表信息
     */
    MenuColumn add(MenuColumnAddDto addMenuColumnDto);


    /**
     * 批量新增菜单显示列表信息
     *
     * @param addMenuColumnDtoList 批量新增菜单显示列表信息
     * @return 批量新增菜单显示列表信息
     */
    Boolean batchAdd(List<MenuColumnAddDto> addMenuColumnDtoList);


    /**
     * 更新菜单显示列表信息
     *
     * @param modifyMenuColumnDto 更新菜单显示列表信息
     * @return 更新菜单显示列表信息
     */
    Boolean update(MenuColumnModifyDto modifyMenuColumnDto);


    /**
     * 删除菜单显示列表信息
     *
     * @param id 菜单显示列表Id
     * @return 删除菜单显示列表信息
     */
    Boolean delete(String id);


    /**
     * 根据菜单显示列表ID查询菜单显示列表信息
     *
     * @param id 菜单显示列表ID
     * @return 根据菜单显示列表ID查询菜单显示列表信息
     */
    MenuColumn queryById(String id);


    /**
     * 根据条件查询菜单显示列表 信息
     *
     * @param queryMenuColumnDto 查询菜单显示列表dto
     * @return 菜单显示列表 信息
     */
    MenuColumn queryByModel(MenuColumnQueryDto queryMenuColumnDto);


    /**
     * 查询菜单显示列表列表（不分页）
     *
     * @param queryMenuColumnDto 查询菜单显示列表dto
     * @return 菜单显示列表列表
     */
    List<MenuColumn> queryList(MenuColumnQueryDto queryMenuColumnDto);


    /**
     * 获取删除记录
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link MenuColumn }>
     */
    List<MenuColumn> queryDeleteList(MenuColumnQueryDto queryDto);

    /**
     * 分页查询菜单显示列表列表
     *
     * @param queryMenuColumnDto 查询菜单显示列表dto
     * @return 菜单显示列表列表
     */
    PageInfo<MenuColumnViewDto> queryMenuColumnPage(MenuColumnQueryDto queryMenuColumnDto);

}
