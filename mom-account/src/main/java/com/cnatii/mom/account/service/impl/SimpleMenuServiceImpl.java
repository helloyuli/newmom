package com.cnatii.mom.account.service.impl;


import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.account.biz.MenuBiz;
import com.cnatii.mom.account.biz.SimpleMenuBiz;
import com.cnatii.mom.account.entity.Menu;
import com.cnatii.mom.account.entity.SimpleMenu;
import com.cnatii.mom.account.service.SimpleMenuService;
import com.cnatii.mom.common.account.dto.add.SimpleMenuAddDto;
import com.cnatii.mom.common.account.dto.query.AccountMenuQueryDto;
import com.cnatii.mom.common.account.dto.query.SimpleMenuQueryDto;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


/**
 * <p>
 * 快捷菜单表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-09-09
 */
@Service
public class SimpleMenuServiceImpl implements SimpleMenuService {

    @Resource
    private SimpleMenuBiz simpleMenuBiz;

    @Resource
    private MenuBiz menuBiz;

    /**
     * 批量添加
     *
     * @param addDto 添加dto
     */
    @Override
    public void batchAdd(SimpleMenuAddDto addDto) {
        if (CollUtil.isEmpty(addDto.getMenuIdList())) {
            throw new CheckedException("请选择菜单");
        }
        if (addDto.getMenuIdList().size() > 8) {
            throw new CheckedException("最多添加8个快捷菜单");
        }
        //查询当前用户已有的快捷菜单
        int currentCount = 0;
        List<SimpleMenu> simpleMenus = simpleMenuBiz.queryList(SimpleMenuQueryDto.builder().userId(LoginHelper.getUserId()).build());
        if (CollUtil.isNotEmpty(simpleMenus)) {
            currentCount = simpleMenus.size();
        }
        if (currentCount + addDto.getMenuIdList().size() > 8) {
            throw new CheckedException("最多添加8个快捷菜单");
        }
        List<SimpleMenu> checkList = simpleMenus.stream().filter(i -> addDto.getMenuIdList().contains(i.getMenuId())).toList();
        if (CollUtil.isNotEmpty(checkList)) {
            throw new CheckedException("一下快捷菜单已存在:" + checkList.stream().map(SimpleMenu::getTitle).collect(Collectors.joining(",")));
        }
        List<Menu> menus = menuBiz.queryList(AccountMenuQueryDto.builder().idList(addDto.getMenuIdList()).build());
        if (CollUtil.isEmpty(menus)) {
            throw new CheckedException("找不到对应菜单");
        }
        List<SimpleMenuAddDto> batchAddList = new ArrayList<>();
        for (Menu menu : menus) {
            SimpleMenuAddDto tmpAdd = new SimpleMenuAddDto();
            tmpAdd.setUserId(LoginHelper.getUserId());
            tmpAdd.setMenuId(menu.getId());
            tmpAdd.setTargetId(menu.getTargetId());
            tmpAdd.setTitle(menu.getTitle());
            batchAddList.add(tmpAdd);
        }
        if (CollUtil.isNotEmpty(batchAddList)) {
            simpleMenuBiz.batchAdd(batchAddList);
        }

    }
}
