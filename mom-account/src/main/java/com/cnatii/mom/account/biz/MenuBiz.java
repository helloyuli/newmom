package com.cnatii.mom.account.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.account.entity.Menu;
import com.cnatii.mom.common.account.dto.add.AccountMenuAddDto;
import com.cnatii.mom.common.account.dto.modify.AccountMenuModifyDto;
import com.cnatii.mom.common.account.dto.query.AccountMenuQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountMenuViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 菜单表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-11
 */
public interface MenuBiz extends IService<Menu> {

    /**
     * 新增菜单表信息
     *
     * @param addAccountMenuDto 新增菜单表信息
     * @return 新增菜单表信息
     */
    Boolean add(AccountMenuAddDto addAccountMenuDto);


    /**
     * 批量新增菜单表信息
     *
     * @param addAccountMenuDtoList 批量新增菜单表信息
     * @return 批量新增菜单表信息
     */
    Boolean batchAdd(List<AccountMenuAddDto> addAccountMenuDtoList);


    /**
     * 更新菜单表信息
     *
     * @param modifyAccountMenuDto 更新菜单表信息
     * @return 更新菜单表信息
     */
    Boolean update(AccountMenuModifyDto modifyAccountMenuDto);


    /**
     * 删除菜单表信息
     *
     * @param id 菜单表Id
     * @return 删除菜单表信息
     */
    Boolean delete(String id);


    /**
     * 根据菜单表ID查询菜单表信息
     *
     * @param id 菜单表ID
     * @return 根据菜单表ID查询菜单表信息
     */
    Menu queryById(String id);


    /**
     * 根据条件查询菜单表 信息
     *
     * @param queryAccountMenuDto 查询菜单表dto
     * @return 菜单表 信息
     */
    Menu queryByModel(AccountMenuQueryDto queryAccountMenuDto);


    /**
     * 查询菜单表列表（不分页）
     *
     * @param queryAccountMenuDto 查询菜单表dto
     * @return 菜单表列表
     */
    List<Menu> queryList(AccountMenuQueryDto queryAccountMenuDto);

    /**
     * 查询删除列表
     *
     * @param queryAccountMenuDto 查询帐户菜单dto
     * @return {@link List }<{@link Menu }>
     */
    List<Menu> queryDeleteList(AccountMenuQueryDto queryAccountMenuDto);

    /**
     * 分页查询菜单表列表
     *
     * @param queryAccountMenuDto 查询菜单表dto
     * @return 菜单表列表
     */
    PageInfo<AccountMenuViewDto> queryAccountMenuPage(AccountMenuQueryDto queryAccountMenuDto);

    /**
     * 根据用户id获取菜单url
     */
    long getMenuUrlByMenuId(String userId, Integer minRoleUploadFlag);
}
