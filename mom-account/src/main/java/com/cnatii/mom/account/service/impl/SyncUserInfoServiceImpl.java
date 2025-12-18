package com.cnatii.mom.account.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.account.biz.*;
import com.cnatii.mom.account.entity.*;
import com.cnatii.mom.account.mapper.*;
import com.cnatii.mom.account.service.SyncUserInfoService;
import com.cnatii.mom.common.account.dto.add.SyncMenuPostDto;
import com.cnatii.mom.common.account.dto.add.SyncUserPostDto;
import com.cnatii.mom.common.account.dto.query.*;
import com.cnatii.mom.common.mybatis.VOUtil;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 同步用户以及用户相关信息接口实现类
 *
 * @author WangY
 * @date 2024/07/31
 */
@Service
public class SyncUserInfoServiceImpl implements SyncUserInfoService {

    @Resource
    private UserBiz userBiz;

    @Resource
    private RoleBiz roleBiz;

    @Resource
    private MenuBiz menuBiz;

    @Resource
    private MenuButtonBiz menuButtonBiz;

    @Resource
    private MenuColumnBiz menuColumnBiz;


    /**
     * 同步用户
     *
     * @param postVo 邮政信箱
     */
    @Override
    @DS("ct-local")
    public void syncUser(SyncUserPostDto postVo) {
        //新增用户
        if (CollUtil.isNotEmpty(postVo.getUserAddList())) {
            List<User> users = UserMapper.INSTANCE.viewDtoList2EntityList(postVo.getUserAddList());

            //查询过滤掉已存在的菜单id
            List<User> userList = userBiz.queryList(AccountUserQueryDto.builder().idList(users.stream().map(User::getId).toList()).build());
            if (CollUtil.isNotEmpty(userList)) {
                List<String> userIdList = userList.stream().map(User::getId).toList();
                users = users.stream().filter(user -> !userIdList.contains(user.getId())).toList();
            }
            if (CollUtil.isNotEmpty(users)) {
                VOUtil.fillCreateListSpecial(users);
                userBiz.saveBatch(users);
            }
        }
        //更新用户
        if (CollUtil.isNotEmpty(postVo.getUserUpdateList())) {
            List<User> users = UserMapper.INSTANCE.viewDtoList2EntityList(postVo.getUserUpdateList());
            VOUtil.fillUpdateListSpecial(users);
            userBiz.updateBatchById(users);
        }
        //删除用户
        if (CollUtil.isNotEmpty(postVo.getUserDeleteIdList())) {
            userBiz.remove(new LambdaQueryWrapper<User>().in(User::getId, postVo.getUserDeleteIdList()));
        }
        //权限新增
        if (CollUtil.isNotEmpty(postVo.getRoleAddList())) {
            List<Role> roles = RoleMapper.INSTANCE.viewDtoList2EntityList(postVo.getRoleAddList());

            //查询过滤掉已存在的菜单id
            List<Role> roleList = roleBiz.queryList(AccountRoleQueryDto.builder().idList(roles.stream().map(Role::getId).toList()).build());
            if (CollUtil.isNotEmpty(roleList)) {
                List<String> roleIdList = roleList.stream().map(Role::getId).toList();
                roles = roles.stream().filter(role -> !roleIdList.contains(role.getId())).toList();
            }
            if (CollUtil.isNotEmpty(roles)) {
                VOUtil.fillCreateListSpecial(roles);
                roleBiz.saveBatch(roles);
            }
        }
        //权限更新
        if (CollUtil.isNotEmpty(postVo.getRoleUpdateList())) {
            List<Role> roles = RoleMapper.INSTANCE.viewDtoList2EntityList(postVo.getRoleUpdateList());
            VOUtil.fillUpdateListSpecial(roles);
            roleBiz.updateBatchById(roles);
        }
        //删除权限
        if (CollUtil.isNotEmpty(postVo.getRoleDeleteIdList())) {
            roleBiz.remove(new LambdaQueryWrapper<Role>().in(Role::getId, postVo.getRoleDeleteIdList()));
        }
    }

    /**
     * 同步菜单
     *
     * @param postVo 邮政信箱
     */
    @Override
    @DS("ct-local")
    public void syncMenu(SyncMenuPostDto postVo) {
        handleMenu(postVo);
        handleMenuButton(postVo);
        handleMenuColumn(postVo);
    }

    private void handleMenuColumn(SyncMenuPostDto postVo) {
        if (CollUtil.isNotEmpty(postVo.getMenuColumnAddList())) {
            List<MenuColumn> menuColumns = MenuColumnMapper.INSTANCE.viewDtoList2EntityList(postVo.getMenuColumnAddList());

            //查询过滤掉已存在的菜单列表字段
            List<MenuColumn> menuColumnList = menuColumnBiz.queryList(MenuColumnQueryDto.builder().idList(menuColumns.stream().map(MenuColumn::getId).toList()).build());
            if (CollUtil.isNotEmpty(menuColumnList)) {
                List<String> menuColumnIdList = menuColumnList.stream().map(MenuColumn::getId).toList();
                menuColumns = menuColumns.stream().filter(f -> !menuColumnIdList.contains(f.getId())).toList();
            }
            if (CollUtil.isNotEmpty(menuColumns)) {
                VOUtil.fillCreateListSpecial(menuColumns);
                menuColumnBiz.saveBatch(menuColumns);
            }
        }
        if (CollUtil.isNotEmpty(postVo.getMenuColumnUpdateList())) {
            List<MenuColumn> menuColumns = MenuColumnMapper.INSTANCE.viewDtoList2EntityList(postVo.getMenuColumnUpdateList());
            VOUtil.fillUpdateListSpecial(menuColumns);
            menuColumnBiz.updateBatchById(menuColumns);
        }
        if (CollUtil.isNotEmpty(postVo.getMenuColumnDeleteList())) {
            menuColumnBiz.remove(new LambdaQueryWrapper<MenuColumn>().in(MenuColumn::getId, postVo.getMenuColumnDeleteList()));
        }
    }

    private void handleMenuButton(SyncMenuPostDto postVo) {
        if (CollUtil.isNotEmpty(postVo.getMenuButtonAddList())) {
            List<MenuButton> menuButtons = MenuButtonMapper.INSTANCE.viewDtoList2EntityList(postVo.getMenuButtonAddList());
            //查询过滤掉已存在的菜单按钮id
            List<MenuButton> menuButtonList = menuButtonBiz.queryList(MenuButtonQueryDto.builder().idList(menuButtons.stream().map(MenuButton::getId).toList()).build());
            if (CollUtil.isNotEmpty(menuButtonList)) {
                List<String> menuButtonIdList = menuButtonList.stream().map(MenuButton::getId).toList();
                menuButtons = menuButtons.stream().filter(f -> !menuButtonIdList.contains(f.getId())).toList();
            }
            if (CollUtil.isNotEmpty(menuButtons)) {
                VOUtil.fillCreateListSpecial(menuButtons);
                menuButtonBiz.saveBatch(menuButtons);
            }
        }
        if (CollUtil.isNotEmpty(postVo.getMenuButtonUpdateList())) {
            List<MenuButton> menuButtons = MenuButtonMapper.INSTANCE.viewDtoList2EntityList(postVo.getMenuButtonUpdateList());
            VOUtil.fillUpdateListSpecial(menuButtons);
            menuButtonBiz.updateBatchById(menuButtons);
        }
        if (CollUtil.isNotEmpty(postVo.getMenuButtonDeleteList())) {
            menuButtonBiz.remove(new LambdaQueryWrapper<MenuButton>().in(MenuButton::getId, postVo.getMenuButtonDeleteList()));
        }
    }

    private void handleMenu(SyncMenuPostDto postVo) {
        if (CollUtil.isNotEmpty(postVo.getMenuAddList())) {
            List<Menu> menus = MenuMapper.INSTANCE.viewDtoList2EntityList(postVo.getMenuAddList());
            //查询过滤掉已存在的菜单id
            List<Menu> menuList = menuBiz.queryList(AccountMenuQueryDto.builder().idList(menus.stream().map(Menu::getId).toList()).build());
            if (CollUtil.isNotEmpty(menuList)) {
                List<String> menuIdList = menuList.stream().map(Menu::getId).toList();
                menus = menus.stream().filter(menu -> !menuIdList.contains(menu.getId())).toList();
            }
            if (CollUtil.isNotEmpty(menus)) {
                VOUtil.fillCreateListSpecial(menus);
                menuBiz.saveBatch(menus);
            }
        }
        if (CollUtil.isNotEmpty(postVo.getMenuUpdateList())) {
            List<Menu> menus = MenuMapper.INSTANCE.viewDtoList2EntityList(postVo.getMenuUpdateList());
            VOUtil.fillUpdateListSpecial(menus);
            menuBiz.updateBatchById(menus);
        }
        if (CollUtil.isNotEmpty(postVo.getMenuDeleteList())) {
            menuBiz.remove(new LambdaQueryWrapper<Menu>().in(Menu::getId, postVo.getMenuDeleteList()));
        }
    }
}
