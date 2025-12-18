package com.cnatii.mom.account.remote;


import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.account.biz.*;
import com.cnatii.mom.account.entity.*;
import com.cnatii.mom.account.mapper.*;
import com.cnatii.mom.account.service.SyncUserInfoService;
import com.cnatii.mom.common.account.dto.add.SyncMenuPostDto;
import com.cnatii.mom.common.account.dto.add.SyncUserPostDto;
import com.cnatii.mom.common.account.dto.query.*;
import com.cnatii.mom.common.core.http.RestResult;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 获取用户同步请求信息的远程接口
 *
 * @author WangY
 * @date 2024/07/31
 */
@RestController
@RequestMapping("/remote/syncUser")
public class SyncUserRemote {

    @Resource
    private UserBiz userBiz;

    @Resource
    private MenuBiz menuBiz;

    @Resource
    private MenuButtonBiz menuButtonBiz;

    @Resource
    private MenuColumnBiz menuColumnBiz;

    @Resource
    private RoleBiz roleBiz;

    @Resource
    private SyncUserInfoService syncUserInfoService;


    /**
     * 同步用户
     *
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/user")
    public void syncUser(@RequestBody SyncUserPostDto postDto) {
        syncUserInfoService.syncUser(postDto);
    }


    /**
     * 同步菜单
     *
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/menu")
    public void syncMenu(@RequestBody SyncMenuPostDto postDto) {
        syncUserInfoService.syncMenu(postDto);
    }


    /**
     * 获取用户同步请求信息
     * todo 接口改造
     *
     * @return {@link SyncUserPostDto }
     */
    @PostMapping("/requestSyncUserInfo")
    public SyncUserPostDto requestSyncUserInfo(@RequestBody SyncUserParam param) {
        SyncUserPostDto syncUserPostDto = new SyncUserPostDto();
        //获取用户信息
        getUserInfo(param, syncUserPostDto);
        //获取权限信息
        getRoleInfo(param, syncUserPostDto);
        return syncUserPostDto;
    }

    /**
     * 获取菜单同步请求信息
     *
     * @return {@link SyncMenuPostDto }
     */
    @PostMapping("/requestSyncMenuInfo")
    public SyncMenuPostDto requestSyncMenuInfo(@RequestBody SyncUserParam param) {
        SyncMenuPostDto syncMenuPostDto = new SyncMenuPostDto();
        //获取菜单信息
        getMenuInfo(param, syncMenuPostDto);
        //获取菜单按钮信息
        getMenuButtonInfo(param, syncMenuPostDto);
        //获取菜单显示列信息
        getMenuColumnInfo(param, syncMenuPostDto);
        return syncMenuPostDto;
    }


    /**
     * 获取角色信息
     */
    private void getRoleInfo(SyncUserParam param, SyncUserPostDto syncUserPostDto) {
        //获取权限新增信息
        List<Role> roleAddList = roleBiz.queryList(AccountRoleQueryDto.builder().startCreateTime(param.getStartTime())
                .endCreateTime(param.getEndTime()).tenantId(param.getTenantId()).build());
        syncUserPostDto.setRoleAddList(RoleMapper.INSTANCE.entityList2ViewDtoList(roleAddList));
        //获取权限修改信息
        List<String> roleIdList = null;
        if (CollUtil.isNotEmpty(roleAddList)) {
            roleIdList = roleAddList.stream().map(Role::getId).toList();
        }
        List<Role> roles = roleBiz.queryList(AccountRoleQueryDto.builder().neIdList(roleIdList)
                .startUpdateTime(param.getStartTime()).endUpdateTime(param.getEndTime()).tenantId(param.getTenantId()).build());
        syncUserPostDto.setRoleUpdateList(RoleMapper.INSTANCE.entityList2ViewDtoList(roles));
        //获取权限删除信息
        List<Role> deleteRoleList = roleBiz.queryDeleteList(AccountRoleQueryDto.builder().startUpdateTime(param.getStartTime())
                .endUpdateTime(param.getEndTime()).tenantId(param.getTenantId()).build());
        if (CollUtil.isNotEmpty(deleteRoleList)) {
            syncUserPostDto.setRoleDeleteIdList(deleteRoleList.stream().map(Role::getId).toList());
        }
    }

    /**
     * 获取用户信息
     */
    private void getUserInfo(SyncUserParam param, SyncUserPostDto syncUserPostDto) {
        //获取用户新增的记录
        List<User> userAddList = userBiz.queryList(AccountUserQueryDto.builder().startCreateTime(param.getStartTime())
                .endCreateTime(param.getEndTime()).tenantId(param.getTenantId()).build());
        syncUserPostDto.setUserAddList(UserMapper.INSTANCE.entityList2ViewDtoList(userAddList));
        //获取用户修改的记录
        List<String> userIdList = null;
        if (CollUtil.isNotEmpty(userAddList)) {
            userIdList = userAddList.stream().map(User::getId).toList();
        }
        List<User> userUpdateList = userBiz.queryList(AccountUserQueryDto.builder().neIdList(userIdList)
                .startUpdateTime(param.getStartTime()).endUpdateTime(param.getEndTime()).tenantId(param.getTenantId()).build());
        syncUserPostDto.setUserUpdateList(UserMapper.INSTANCE.entityList2ViewDtoList(userUpdateList));
        //获取用户删除的记录
        List<User> deleteUserList = userBiz.queryDeleteList(AccountUserQueryDto.builder()
                .startUpdateTime(param.getStartTime()).endUpdateTime(param.getEndTime()).tenantId(param.getTenantId()).build());
        if (CollUtil.isNotEmpty(deleteUserList)) {
            syncUserPostDto.setUserDeleteIdList(deleteUserList.stream().map(User::getId).toList());
        }
    }


    /**
     * 获取菜单显示列信息
     */
    private void getMenuColumnInfo(SyncUserParam param, SyncMenuPostDto syncMenuPostDto) {
        //获取菜单列新增记录
        List<MenuColumn> menuColumnAddList = menuColumnBiz.queryList(MenuColumnQueryDto.builder()
                .startCreateTime(param.getStartTime()).endCreateTime(param.getEndTime()).tenantId(param.getTenantId()).build());
        syncMenuPostDto.setMenuColumnAddList(MenuColumnMapper.INSTANCE.entityList2ViewDtoList(menuColumnAddList));
        //获取菜单列更新记录
        List<String> menuColumnIdList = null;
        if (CollUtil.isNotEmpty(menuColumnAddList)) {
            menuColumnIdList = menuColumnAddList.stream().map(MenuColumn::getId).toList();
        }
        List<MenuColumn> menuColumnUpdateList = menuColumnBiz.queryList(MenuColumnQueryDto.builder()
                .neIdList(menuColumnIdList).startUpdateTime(param.getStartTime()).endUpdateTime(param.getEndTime())
                .tenantId(param.getTenantId()).build());
        syncMenuPostDto.setMenuColumnUpdateList(MenuColumnMapper.INSTANCE.entityList2ViewDtoList(menuColumnUpdateList));
        //获取菜单列删除记录
        List<MenuColumn> deleteMenuColumnList = menuColumnBiz.queryDeleteList(MenuColumnQueryDto.builder()
                .startUpdateTime(param.getStartTime()).endUpdateTime(param.getEndTime()).tenantId(param.getTenantId()).build());
        if (CollUtil.isNotEmpty(deleteMenuColumnList)) {
            syncMenuPostDto.setMenuColumnDeleteList(deleteMenuColumnList.stream().map(MenuColumn::getId).toList());
        }
    }

    /**
     * 获取菜单按钮信息
     */
    private void getMenuButtonInfo(SyncUserParam param, SyncMenuPostDto syncMenuPostDto) {
        //获取菜单按钮新增记录
        List<MenuButton> menuButtonAddList = menuButtonBiz.queryList(MenuButtonQueryDto.builder()
                .startCreateTime(param.getStartTime()).endCreateTime(param.getEndTime()).build());
        syncMenuPostDto.setMenuButtonAddList(MenuButtonMapper.INSTANCE.entityList2ViewDtoList(menuButtonAddList));
        //获取菜单按钮更新记录
        List<String> menuButtonIdList = null;
        if (CollUtil.isNotEmpty(menuButtonAddList)) {
            menuButtonIdList = menuButtonAddList.stream().map(MenuButton::getId).toList();
        }
        List<MenuButton> menuButtonUpdateList = menuButtonBiz.queryList(MenuButtonQueryDto.builder()
                .neIdList(menuButtonIdList).startUpdateTime(param.getStartTime()).endUpdateTime(param.getEndTime())
                .build());
        syncMenuPostDto.setMenuButtonUpdateList(MenuButtonMapper.INSTANCE.entityList2ViewDtoList(menuButtonUpdateList));
        //获取菜单按钮删除记录
        List<MenuButton> deleteMenuButtonList = menuButtonBiz.queryDeleteList(MenuButtonQueryDto.builder()
                .startUpdateTime(param.getStartTime()).endUpdateTime(param.getEndTime())
                .build());
        if (CollUtil.isNotEmpty(deleteMenuButtonList)) {
            syncMenuPostDto.setMenuButtonDeleteList(deleteMenuButtonList.stream().map(MenuButton::getId).toList());
        }
    }

    /**
     * 获取菜单信息
     */
    private void getMenuInfo(SyncUserParam param, SyncMenuPostDto syncMenuPostDto) {
        //获取菜单新增记录
        List<Menu> menuAddList = menuBiz.queryList(AccountMenuQueryDto.builder().startCreateTime(param.getStartTime())
                .endCreateTime(param.getEndTime()).tenantId(param.getTenantId()).build());
        syncMenuPostDto.setMenuAddList(MenuMapper.INSTANCE.entityList2ViewDtoList(menuAddList));
        //获取菜单更新记录
        List<String> menuIdList = null;
        if (CollUtil.isNotEmpty(menuAddList)) {
            menuIdList = menuAddList.stream().map(Menu::getId).toList();
        }
        List<Menu> menuUpdateList = menuBiz.queryList(AccountMenuQueryDto.builder().neIdList(menuIdList)
                .startUpdateTime(param.getStartTime()).endUpdateTime(param.getEndTime()).tenantId(param.getTenantId()).build());
        syncMenuPostDto.setMenuUpdateList(MenuMapper.INSTANCE.entityList2ViewDtoList(menuUpdateList));
        //获取删除的菜单记录
        List<Menu> menus = menuBiz.queryDeleteList(AccountMenuQueryDto.builder().startUpdateTime(param.getStartTime())
                .endUpdateTime(param.getEndTime()).tenantId(param.getTenantId()).build());
        if (CollUtil.isNotEmpty(menus)) {
            syncMenuPostDto.setMenuDeleteList(menus.stream().map(Menu::getId).toList());
        }
    }


}
