package com.cnatii.mom.account.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.account.biz.*;
import com.cnatii.mom.account.entity.*;
import com.cnatii.mom.account.service.RoleDetailService;
import com.cnatii.mom.account.service.RoleLogService;
import com.cnatii.mom.common.account.dto.add.AccountRoleDetailAddDto;
import com.cnatii.mom.common.account.dto.modify.RoleDetailDeleteDto;
import com.cnatii.mom.common.account.dto.query.AccountMenuQueryDto;
import com.cnatii.mom.common.account.dto.query.AccountRoleDetailQueryDto;
import com.cnatii.mom.common.account.dto.query.RoleDetailButtonQueryDto;
import com.cnatii.mom.common.account.dto.query.RoleDetailColumnQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountRoleViewDto;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.enums.account.OperateType;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 角色权限明细表 服务实现类
 * </p>
 *
 * @author liyang
 * @since 2023-09-16
 */
@Service
public class RoleDetailServiceImpl implements RoleDetailService {

    @Resource
    private RoleDetailBiz biz;

    @Resource
    private RoleBiz roleBiz;

    @Resource
    private MenuBiz menuBiz;

    @Resource
    private MenuButtonBiz menuButtonBiz;

    @Resource
    private RoleDetailButtonBiz roleDetailButtonBiz;

    @Resource
    private RoleDetailColumnBiz roleDetailColumnBiz;

    @Resource
    private RoleLogService roleLogService;

    /**
     * 新增角色明细
     *
     * @param addDto 添加dto
     */
    @Override
    public void create(AccountRoleDetailAddDto addDto) {
        //记录日志
        Menu menu = menuBiz.queryById(addDto.getMenuId());
        if (menu == null) {
            throw new CheckedException("找不到对应的菜单记录");
        }
        //补齐clientId
        addDto.setClientId(menu.getClientId());
        Role role = roleBiz.queryById(addDto.getRoleId());
        if (role == null) {
            throw new CheckedException("找不到对应的角色记录");
        }
        //查询当前已有的菜单权限
        List<RoleDetail> roleDetails = biz.queryList(AccountRoleDetailQueryDto.builder()
                .eqRoleId(addDto.getRoleId()).build());
        List<String> existMenuIdList = null;
        if (CollUtil.isNotEmpty(roleDetails)) {
            existMenuIdList = roleDetails.stream().map(RoleDetail::getMenuId).toList();
        }
        //考虑子菜单同步新增权限的问题
        List<AccountRoleDetailAddDto> batchAddList = new ArrayList<>();
        List<Menu> menus = menuBiz.queryList(AccountMenuQueryDto.builder().rightLikeWholeCode(menu.getWholeCode()).build());
        if (CollUtil.isNotEmpty(menus)) {
            for (Menu tmpMenu : menus) {
                AccountRoleDetailAddDto tmpAdd = new AccountRoleDetailAddDto();
                tmpAdd.setClientId(menu.getClientId());
                tmpAdd.setRoleId(addDto.getRoleId());
                tmpAdd.setMenuId(tmpMenu.getId());
                if (CollUtil.isEmpty(existMenuIdList) || (CollUtil.isNotEmpty(existMenuIdList) && !existMenuIdList.contains(tmpMenu.getId()))) {
                    batchAddList.add(tmpAdd);
                }
            }
        }
        if (CollUtil.isNotEmpty(batchAddList)) {
            biz.batchAdd(batchAddList);
        }
        List<String> finalExistMenuIdList = existMenuIdList;
        String titleStr = menus.stream().filter(i -> CollUtil.isNotEmpty(finalExistMenuIdList) && !finalExistMenuIdList.contains(i.getId())).map(Menu::getTitle).collect(Collectors.joining(","));
        roleLogService.initAndSave(addDto.getRoleId(), OperateType.ROLE.getCode(), "角色(" + role.getName() + ")新增页面(" + titleStr + ")关联");
    }

    /**
     * 权限明细
     *
     * @param roleDetailDeleteDto 角色详细信息删除dto
     */
    @Override
    public void delete(RoleDetailDeleteDto roleDetailDeleteDto) {
        //记录日志
        Menu menuData = menuBiz.queryById(roleDetailDeleteDto.getMenuId());
        Role role = roleBiz.queryById(roleDetailDeleteDto.getRoleId());
        //查询当前已有的权限明细
        //查询子记录，如果存在子记录，子记录也要删除
        List<Menu> menuList = menuBiz.queryList(AccountMenuQueryDto.builder().rightLikeWholeCode(menuData.getWholeCode()).build());
        List<String> removeMenuIdList = null;
        String title = null;
        if (CollUtil.isNotEmpty(menuList)) {
            removeMenuIdList = menuList.stream().map(Menu::getId).toList();
            List<RoleDetail> roleDetails = biz.queryList(AccountRoleDetailQueryDto.builder()
                    .roleId(roleDetailDeleteDto.getRoleId())
                    .menuIdList(removeMenuIdList).build());
            if (CollUtil.isNotEmpty(roleDetails)) {
                List<String> existMenuIdList = roleDetails.stream().map(RoleDetail::getMenuId).distinct().toList();
                title = menuList.stream().filter(i -> existMenuIdList.contains(i.getId()))
                        .map(Menu::getTitle)
                        .collect(Collectors.joining(","));
            }
        }

        if (CollUtil.isNotEmpty(removeMenuIdList)) {
            biz.remove(new LambdaQueryWrapper<RoleDetail>()
                    .eq(RoleDetail::getRoleId, roleDetailDeleteDto.getRoleId())
                    .in(RoleDetail::getMenuId, removeMenuIdList));

            //删除按钮权限（通过targetId+clientId查询MenuButton，因为MenuButton表已去除租户隔离）
            if (CollUtil.isNotEmpty(menuList)) {
                // 收集所有需要删除的Menu的targetId和clientId组合
                List<String> targetIdList = menuList.stream().map(Menu::getTargetId)
                        .filter(StrUtil::isNotBlank)
                        .toList();

                if (CollUtil.isNotEmpty(targetIdList)) {
                    // 使用targetId查询MenuButton
                    List<MenuButton> menuButtonList = menuButtonBiz.list(
                            new LambdaQueryWrapper<MenuButton>()
                                    .in(MenuButton::getTargetId, targetIdList)
                                    .in(MenuButton::getClientId, menuData.getClientId())
                                    .select(MenuButton::getId)
                    );
                    if (CollUtil.isNotEmpty(menuButtonList)) {
                        List<String> menuButtonIdList = menuButtonList.stream().map(MenuButton::getId).toList();
                        roleDetailButtonBiz.remove(new LambdaQueryWrapper<RoleDetailButton>()
                                .eq(RoleDetailButton::getRoleId, roleDetailDeleteDto.getRoleId())
                                .in(RoleDetailButton::getMenuButtonId, menuButtonIdList));
                    }
                }
            }
        }
        roleLogService.initAndSave(roleDetailDeleteDto.getRoleId(), OperateType.ROLE.getCode(), "角色(" + role.getName() + ")取消页面(" + title + ")关联");

    }

    /**
     * 按角色id查询菜单，按钮，显示列的权限主键
     *
     * @param queryDto 查询dto
     * @return {@link AccountRoleViewDto}
     */
    @Override
    public AccountRoleViewDto queryByRoleId(AccountRoleDetailQueryDto queryDto) {
        List<RoleDetail> roleDetailList = biz.queryList(queryDto);
        List<RoleDetailButton> roleDetailButtons = roleDetailButtonBiz.queryList(RoleDetailButtonQueryDto.builder().eqRoleId(queryDto.getRoleId()).build());
        List<RoleDetailColumn> roleDetailColumns = roleDetailColumnBiz.queryList(RoleDetailColumnQueryDto.builder().eqRoleId(queryDto.getRoleId()).build());
        AccountRoleViewDto accountRoleViewDto = new AccountRoleViewDto();
        if (CollUtil.isNotEmpty(roleDetailList)) {
            accountRoleViewDto.setMenuIdList(roleDetailList.stream().map(RoleDetail::getMenuId).toList());
        }
        if (CollUtil.isNotEmpty(roleDetailButtons)) {
            accountRoleViewDto.setButtonIdList(roleDetailButtons.stream().map(RoleDetailButton::getMenuButtonId).toList());
        }
        if (CollUtil.isNotEmpty(roleDetailColumns)) {
            accountRoleViewDto.setColumnIdList(roleDetailColumns.stream().map(RoleDetailColumn::getMenuColumnId).toList());
        }
        return accountRoleViewDto;
    }


}
