package com.cnatii.mom.account.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.account.biz.MenuBiz;
import com.cnatii.mom.account.biz.MenuButtonBiz;
import com.cnatii.mom.account.biz.RoleBiz;
import com.cnatii.mom.account.biz.RoleDetailButtonBiz;
import com.cnatii.mom.account.entity.Menu;
import com.cnatii.mom.account.entity.MenuButton;
import com.cnatii.mom.account.entity.Role;
import com.cnatii.mom.account.entity.RoleDetailButton;
import com.cnatii.mom.account.service.RoleDetailButtonService;
import com.cnatii.mom.account.service.RoleLogService;
import com.cnatii.mom.common.account.dto.add.RoleDetailButtonAddDto;
import com.cnatii.mom.common.account.dto.query.AccountMenuQueryDto;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.enums.account.OperateType;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 权限详情按钮表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-03-08
 */
@Service
public class RoleDetailButtonServiceImpl implements RoleDetailButtonService {

    @Resource
    private RoleDetailButtonBiz biz;

    @Resource
    private RoleLogService roleLogService;

    @Resource
    private MenuButtonBiz menuButtonBiz;

    @Resource
    private MenuBiz menuBiz;

    @Resource
    private RoleBiz roleBiz;

    /**
     * 新增按钮
     *
     * @param addDto 添加dto
     */
    @Override
    public void create(RoleDetailButtonAddDto addDto) {
        SaveLogInfo logInfo = getSaveLogInfo(addDto);
        roleLogService.initAndSave(addDto.getRoleId(), OperateType.ROLE.getCode(), "角色(" + logInfo.role().getName() + ")新增页面(" + logInfo.menu().getTitle() + ")按钮(" + logInfo.menuButton().getButtonName() + ")关联");
        biz.add(addDto);
    }


    /**
     * 获取保存日志信息
     *
     * @param addDto 添加dto
     * @return {@link SaveLogInfo }
     */
    private SaveLogInfo getSaveLogInfo(RoleDetailButtonAddDto addDto) {
        //获取菜单按钮
        MenuButton menuButton = menuButtonBiz.queryById(addDto.getMenuButtonId());
        if (menuButton == null) {
            throw new CheckedException("没有获取到对应的菜单按钮");
        }
        //获取菜单
        Menu menu = menuBiz.queryByModel(AccountMenuQueryDto.builder()
                .targetId(menuButton.getTargetId())
                .clientId(menuButton.getClientId())
                .build());
        //获取角色
        Role role = roleBiz.queryById(addDto.getRoleId());
        return new SaveLogInfo(menuButton, menu, role);
    }

    private record SaveLogInfo(MenuButton menuButton, Menu menu, Role role) {
    }

    /**
     * 删除按钮
     *
     * @param addDto 添加dto
     */
    @Override
    public void delete(RoleDetailButtonAddDto addDto) {
        SaveLogInfo logInfo = getSaveLogInfo(addDto);
        roleLogService.initAndSave(addDto.getRoleId(), OperateType.ROLE.getCode(), "角色(" + logInfo.role().getName() + ")取消页面(" + logInfo.menu().getTitle() + ")按钮(" + logInfo.menuButton().getButtonName() + ")关联");
        biz.remove(new LambdaQueryWrapper<RoleDetailButton>()
                .eq(RoleDetailButton::getMenuButtonId, addDto.getMenuButtonId())
                .eq(RoleDetailButton::getRoleId, addDto.getRoleId()));
    }
}
