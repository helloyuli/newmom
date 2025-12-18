package com.cnatii.mom.account.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.account.biz.MenuBiz;
import com.cnatii.mom.account.biz.MenuColumnBiz;
import com.cnatii.mom.account.biz.RoleBiz;
import com.cnatii.mom.account.biz.RoleDetailColumnBiz;
import com.cnatii.mom.account.entity.*;
import com.cnatii.mom.account.service.RoleDetailColumnService;
import com.cnatii.mom.account.service.RoleLogService;
import com.cnatii.mom.common.account.dto.add.RoleDetailColumnAddDto;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.enums.account.OperateType;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;


/**
 * <p>
 * 权限详情显示列表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-03-08
 */
@Service
public class RoleDetailColumnServiceImpl implements RoleDetailColumnService {

    @Resource
    private RoleDetailColumnBiz biz;

    @Resource
    private RoleLogService roleLogService;

    @Resource
    private MenuColumnBiz menuColumnBiz;

    @Resource
    private MenuBiz menuBiz;

    @Resource
    private RoleBiz roleBiz;

    /**
     * 新增显示列
     *
     * @param addDto 添加dto
     */
    @Override
    public void create(RoleDetailColumnAddDto addDto) {
        SaveLogInfo logInfo = getSaveLogInfo(addDto);
        roleLogService.initAndSave(addDto.getRoleId(), OperateType.ROLE.getCode(), "角色(" + logInfo.role().getName() + ")新增页面(" + logInfo.menu().getTitle() + ")显示列("+ logInfo.menuColumn().getColumnName()+")关联");
        biz.add(addDto);
    }

    /**
     * 删除显示列
     *
     * @param addDto 添加dto
     */
    @Override
    public void delete(RoleDetailColumnAddDto addDto) {
        SaveLogInfo logInfo = getSaveLogInfo(addDto);
        roleLogService.initAndSave(addDto.getRoleId(), OperateType.ROLE.getCode(), "角色(" + logInfo.role().getName() + ")取消页面(" + logInfo.menu().getTitle() + ")显示列("+ logInfo.menuColumn().getColumnName()+")关联");
        biz.remove(new LambdaQueryWrapper<RoleDetailColumn>()
                .eq(RoleDetailColumn::getMenuColumnId, addDto.getMenuColumnId())
                .eq(RoleDetailColumn::getRoleId, addDto.getRoleId()));
    }



    /**
     * 获取保存日志信息
     *
     * @param addDto 添加dto
     * @return {@link SaveLogInfo }
     */
    private SaveLogInfo getSaveLogInfo(RoleDetailColumnAddDto addDto) {
        //获取菜单按钮
        MenuColumn menuColumn = menuColumnBiz.queryById(addDto.getMenuColumnId());
        if (menuColumn == null) {
            throw new CheckedException("没有获取到对应的菜单显示列");
        }
        //获取菜单
        Menu menu = menuBiz.queryById(menuColumn.getMenuId());
        //获取角色
        Role role = roleBiz.queryById(addDto.getRoleId());
        return new SaveLogInfo(menuColumn, menu, role);
    }

    private record SaveLogInfo(MenuColumn menuColumn, Menu menu, Role role) {
    }
}
