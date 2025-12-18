package com.cnatii.mom.account.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.account.biz.MenuBiz;
import com.cnatii.mom.account.biz.MenuButtonBiz;
import com.cnatii.mom.account.biz.MenuButtonInterfaceBiz;
import com.cnatii.mom.account.biz.RoleDetailButtonBiz;
import com.cnatii.mom.account.entity.Menu;
import com.cnatii.mom.account.entity.MenuButton;
import com.cnatii.mom.account.entity.MenuButtonInterface;
import com.cnatii.mom.account.entity.RoleDetailButton;
import com.cnatii.mom.account.mapper.MenuButtonInterfaceMapper;
import com.cnatii.mom.account.mapper.MenuButtonMapper;
import com.cnatii.mom.account.mapper.MenuMapper;
import com.cnatii.mom.account.service.MenuSyncService;
import com.cnatii.mom.common.account.dto.gmom.*;
import com.cnatii.mom.common.account.dto.query.AccountMenuQueryDto;
import com.cnatii.mom.common.account.dto.query.MenuButtonInterfaceQueryDto;
import com.cnatii.mom.common.account.dto.query.MenuButtonQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountMenuViewDto;
import com.cnatii.mom.common.account.dto.view.MenuButtonInterfaceViewDto;
import com.cnatii.mom.common.account.dto.view.MenuButtonViewDto;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.system.client.SystemFunctionClient;
import com.cnatii.mom.common.system.client.SystemFunctionMenuMapClient;
import com.cnatii.mom.common.system.dto.query.SystemFunctionMenuMapQueryDto;
import com.cnatii.mom.common.system.dto.query.SystemFunctionQueryDto;
import com.cnatii.mom.common.system.dto.sync.SystemFunctionSyncDto;
import com.cnatii.mom.common.system.dto.view.SystemFunctionMenuMapViewDto;
import com.cnatii.mom.common.system.dto.view.SystemFunctionViewDto;
import com.cnatii.mom.common.third.client.ThirdGmomClient;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 菜单同步服务实现类
 * </p>
 *
 * @author zhuangwj
 * @date 2025/12/03
 */
@Slf4j
@Service
public class MenuSyncServiceImpl implements MenuSyncService {

    @Resource
    private MenuBiz menuBiz;

    @Resource
    private MenuButtonBiz menuButtonBiz;

    @Resource
    private RoleDetailButtonBiz roleDetailButtonBiz;

    @Resource
    private MenuButtonInterfaceBiz menuButtonInterfaceBiz;

    @Resource
    private SystemFunctionClient systemFunctionClient;

    @Resource
    private SystemFunctionMenuMapClient systemFunctionMenuMapClient;

    @Resource
    private ThirdGmomClient thirdMenuSyncClient;

    @Override
    public MenuSyncGetViewDto pushSyncData(String menuId) {
        if (StrUtil.isEmpty(menuId)) {
            throw new ServiceException("菜单ID列表不能为空");
        }
        // 1. 准备数据包
        List<MenuSyncDataViewDto> menuSyncDataList = new ArrayList<>();
        try {
            MenuSyncDataViewDto dataVo = prepareMenuSyncData(menuId);
            if (dataVo != null) {
                menuSyncDataList.add(dataVo);
            }
        } catch (Exception e) {
            log.error("准备菜单[{}]同步数据失败：{}", menuId, e.getMessage(), e);
            throw new ServiceException("准备菜单同步数据失败");
        }

        if (CollUtil.isEmpty(menuSyncDataList)) {
            throw new ServiceException("没有可同步的菜单数据");
        }

        // 2. 构建请求数据包（使用common模块的DTO）
        MenuSyncPostDto syncPostDto = MenuSyncPostDto.builder()
                .menuSyncDataList(menuSyncDataList)
                .build();

        // 3. 调用third服务，由third服务封装HTTP调用
        return thirdMenuSyncClient.pushMenu(syncPostDto);
    }

    /**
     * 准备单个菜单的同步数据
     *
     * @param menuId 菜单ID
     * @return 菜单同步数据包（使用common模块的DTO）
     */
    private MenuSyncDataViewDto prepareMenuSyncData(String menuId) {
        // 1. 查询菜单信息（使用本地Biz）
        Menu menuEntity = menuBiz.queryByModel(
                AccountMenuQueryDto.builder().id(menuId).build());
        if (menuEntity == null) {
            log.warn("菜单[{}]不存在，跳过", menuId);
            return null;
        }
        AccountMenuViewDto menu = MenuMapper.INSTANCE.entity2ViewDto(menuEntity);

        // 2. 查询菜单按钮信息（使用本地Biz）
        List<MenuButton> menuButtonList = menuButtonBiz.queryList(
                MenuButtonQueryDto.builder()
                        .targetId(menu.getTargetId())
                        .clientId(menu.getClientId())
                        .build());
        List<MenuButtonViewDto> menuButtons = MenuButtonMapper.INSTANCE.entityList2ViewDtoList(menuButtonList);

        // 3. 查询菜单按钮接口信息（使用本地Biz）
        List<MenuButtonInterfaceViewDto> menuButtonInterfaces = new ArrayList<>();
        if (CollUtil.isNotEmpty(menuButtons)) {
            List<String> menuButtonIdList = menuButtons.stream()
                    .map(MenuButtonViewDto::getId)
                    .collect(Collectors.toList());
            List<MenuButtonInterface> menuButtonInterfaceList = menuButtonInterfaceBiz.queryList(
                    MenuButtonInterfaceQueryDto.builder()
                            .menuButtonIdList(menuButtonIdList)
                            .build());
            menuButtonInterfaces = MenuButtonInterfaceMapper.INSTANCE.entityList2ViewDtoList(menuButtonInterfaceList);
        }

        List<AccountFunctionMenuMapViewDto> functionMenuMaps = new ArrayList<>();
        List<AccountFunctionViewDto> systemFunctions = new ArrayList<>();
        if (CollUtil.isNotEmpty(menuButtonInterfaces)) {
            // 提取所有不重复的interfacePath
            List<String> functionPathList = menuButtonInterfaces.stream()
                    .map(MenuButtonInterfaceViewDto::getInterfacePath)
                    .filter(StrUtil::isNotBlank)
                    .distinct()
                    .toList();

            // 查询系统功能菜单映射
            if (CollUtil.isNotEmpty(functionPathList)) {
                List<SystemFunctionMenuMapViewDto> systemFunctionMenuMaps = systemFunctionMenuMapClient.queryList(
                        SystemFunctionMenuMapQueryDto.builder()
                                .functionPathList(functionPathList)
                                .build());
                functionMenuMaps = MenuMapper.INSTANCE.systemFunctionMenuMapList2AccountViewDtoList(systemFunctionMenuMaps);


                List<SystemFunctionViewDto> systemFunctionViewDtoList = systemFunctionClient.queryList(
                        SystemFunctionQueryDto.builder()
                                .functionPathList(functionPathList)
                                .build());
                systemFunctions = MenuMapper.INSTANCE.systemFunctionList2AccountViewDtoList(systemFunctionViewDtoList);
            }

        }
        // 4. 查询系统功能菜单映射（通过Client）
        return MenuSyncDataViewDto.builder()
                .menu(menu)
                .menuButtons(menuButtons)
                .menuButtonInterfaces(menuButtonInterfaces)
                .systemFunctionMenuMaps(functionMenuMaps)
                .systemFunctions(systemFunctions)
                .build();
    }

    /**
     * 同步菜单配置（接收数据包并同步）
     *
     * @param postDto 同步请求DTO（包含数据包）
     * @return 同步结果
     */
    @Override
    public MenuSyncGetViewDto syncMenu(MenuSyncPostDto postDto) {
        if (postDto == null) {
            throw new ServiceException("请求参数不能为空");
        }
        if (CollUtil.isEmpty(postDto.getMenuSyncDataList())) {
            throw new ServiceException("菜单同步数据包列表不能为空");
        }

        int successCount = 0;
        int failCount = 0;
        List<String> errorMessages = new ArrayList<>();

        // 遍历数据包列表，逐个同步
        for (MenuSyncDataViewDto dataVo : postDto.getMenuSyncDataList()) {
            try {
                syncSingleMenuData(dataVo);
                successCount++;
            } catch (Exception e) {
                failCount++;
                String menuTitle = dataVo.getMenu() != null ? dataVo.getMenu().getTitle() : "未知";
                String errorMsg = String.format("菜单[%s]同步失败：%s", menuTitle, e.getMessage());
                errorMessages.add(errorMsg);
                log.error(errorMsg, e);
            }
        }

        String message = String.format("同步完成，成功：%d，失败：%d", successCount, failCount);
        if (CollUtil.isNotEmpty(errorMessages)) {
            message += "。失败详情：" + String.join("；", errorMessages);
        }

        return MenuSyncGetViewDto.builder()
                .message(message)
                .successCount(successCount)
                .failCount(failCount)
                .build();
    }

    /**
     * 同步单个菜单数据包
     *
     * @param dataVo 菜单同步数据包
     */
    private void syncSingleMenuData(MenuSyncDataViewDto dataVo) {
        if (dataVo == null || dataVo.getMenu() == null) {
            throw new ServiceException("菜单数据包不能为空");
        }

        AccountMenuViewDto sourceMenu = dataVo.getMenu();

        // 1. 检查目标环境菜单是否存在（通过targetId + clientId + tenantId查询）
        List<Menu> targetMenuList = menuBiz.queryList(
                AccountMenuQueryDto.builder()
                        .targetId(sourceMenu.getTargetId())
                        .clientId(sourceMenu.getClientId())
                        .eqTenantId(sourceMenu.getTenantId())
                        .build());

        Menu targetMenu;
        if (CollUtil.isEmpty(targetMenuList)) {
            // 目标环境不存在菜单，先同步菜单信息
            log.info("目标环境不存在菜单，开始同步菜单信息，targetId：{}，clientId：{}，tenantId：{}",
                    sourceMenu.getTargetId(), sourceMenu.getClientId(), sourceMenu.getTenantId());
            targetMenu = syncMenuInfo(sourceMenu);
        } else {
            targetMenu = targetMenuList.get(0);
        }

        // 2. 同步按钮信息（使用数据包中的按钮数据）
        List<MenuButtonViewDto> sourceButtons = dataVo.getMenuButtons();
        if (CollUtil.isEmpty(sourceButtons)) {
            log.warn("菜单[{}]没有按钮配置，跳过按钮同步", sourceMenu.getTitle());
        } else {
            syncMenuButtons(sourceButtons, targetMenu);
            // 3. 同步按钮接口信息（使用数据包中的接口数据）
            if (CollUtil.isNotEmpty(dataVo.getMenuButtonInterfaces())) {
                syncMenuButtonInterfaces(dataVo.getMenuButtonInterfaces(), targetMenu);
            }
            // 4. 同步系统功能和系统功能菜单映射（转移到system模块处理）
            if (CollUtil.isNotEmpty(dataVo.getSystemFunctions()) || CollUtil.isNotEmpty(dataVo.getSystemFunctionMenuMaps())) {
                // 转换为 SystemFunctionViewDto 和 SystemFunctionMenuMapViewDto
                List<SystemFunctionViewDto> systemFunctions = null;
                if (CollUtil.isNotEmpty(dataVo.getSystemFunctions())) {
                    systemFunctions = MenuMapper.INSTANCE.accountFunctionList2SystemViewDtoList(dataVo.getSystemFunctions());
                }
                List<SystemFunctionMenuMapViewDto> systemFunctionMenuMaps = null;
                if (CollUtil.isNotEmpty(dataVo.getSystemFunctionMenuMaps())) {
                    systemFunctionMenuMaps = MenuMapper.INSTANCE.accountFunctionMenuMapList2SystemViewDtoList(dataVo.getSystemFunctionMenuMaps());
                }
                // 调用system模块的同步接口
                SystemFunctionSyncDto syncDto = SystemFunctionSyncDto.builder()
                        .systemFunctions(systemFunctions)
                        .systemFunctionMenuMaps(systemFunctionMenuMaps)
                        .menuCode(targetMenu.getTargetId())
                        .build();
                systemFunctionClient.syncSystemFunctions(syncDto);
            }
        }

    }

    /**
     * 同步菜单信息
     *
     * @param sourceMenu 源菜单信息
     * @return 目标菜单信息
     */
    private Menu syncMenuInfo(AccountMenuViewDto sourceMenu) {
        // 构建菜单新增DTO，保持targetId和clientId相同，租户ID使用源菜单的租户ID
        Menu addDto = Menu.builder()
                .id(sourceMenu.getId())
                .parentId(sourceMenu.getParentId())
                .title(sourceMenu.getTitle())
                .wholeCode(sourceMenu.getWholeCode())
                .icon(sourceMenu.getIcon())
                .hidden(sourceMenu.getHidden())
                .pageId(sourceMenu.getPageId())
                .sort(sourceMenu.getSort())
                .menuType(sourceMenu.getMenuType())
                .clientId(sourceMenu.getClientId()) // 保持相同
                .component(sourceMenu.getComponent())
                .targetId(sourceMenu.getTargetId()) // 保持相同
                .sonPageFlag(sourceMenu.getSonPageFlag())
                .openFlag(sourceMenu.getOpenFlag())
                .configUrl(sourceMenu.getConfigUrl())
                .minRoleUploadFlag(sourceMenu.getMinRoleUploadFlag())
                .codingRule(sourceMenu.getCodingRule())
                .remark(sourceMenu.getRemark())
                .build();
        addDto.setTenantId(sourceMenu.getTenantId());
        // 如果有父菜单，需要检查上级菜单是否存在（通过targetId+clientId判断）
        if (StrUtil.isNotBlank(sourceMenu.getParentId())) {
            // 查询源环境的父菜单
            Menu sourceParentMenu = menuBiz.queryByModel(
                    AccountMenuQueryDto.builder().id(sourceMenu.getParentId()).build());
            if (sourceParentMenu == null) {
                throw new ServiceException("上级菜单不存在，无法同步菜单。");
            }
        }
        // 调用新增菜单接口
        menuBiz.save(addDto);
        return addDto;
    }

    /**
     * 同步菜单按钮
     *
     * @param sourceButtons 源按钮列表
     * @param targetMenu    目标菜单
     * @return 按钮ID映射关系（源按钮ID -> 目标按钮ID）
     */
    private void syncMenuButtons(List<MenuButtonViewDto> sourceButtons, Menu targetMenu) {
        if (CollUtil.isEmpty(sourceButtons)) {
            return;
        }

        // 查询目标环境已有的按钮（通过targetId + clientId查询）
        List<MenuButton> targetButtonList = menuButtonBiz.list(new LambdaQueryWrapper<MenuButton>()
                .eq(MenuButton::getTargetId, targetMenu.getTargetId())
                .eq(MenuButton::getClientId, targetMenu.getClientId()).select(MenuButton::getId));
        if (CollUtil.isEmpty(targetButtonList)) {
            targetButtonList = new ArrayList<>();
        }

        List<String> targetButtonIdList = targetButtonList.stream().map(MenuButton::getId).toList();
        List<String> sourceButtonIdList = sourceButtons.stream().map(MenuButtonViewDto::getId).toList();

        // 找出需要新增的按钮和需要删除的按钮
        List<MenuButton> addButtonList = new ArrayList<>();
        for (MenuButtonViewDto sourceButton : sourceButtons) {
            if (!targetButtonIdList.contains(sourceButton.getId())) {
                addButtonList.add(MenuButtonMapper.INSTANCE.ViewDto2entity(sourceButton));
            }
        }


        List<String> deleteButtonIdList = new ArrayList<>();
        // 找出需要删除的按钮（targetButtons中有但sourceButtons中没有的）
        for (String targetButtonId : targetButtonIdList) {
            if (!sourceButtonIdList.contains(targetButtonId)) {
                deleteButtonIdList.add(targetButtonId);
            }
        }

        // 批量新增按钮（保留传入数据的ID）
        if (CollUtil.isNotEmpty(addButtonList)) {
            menuButtonBiz.saveBatch(addButtonList);
        }

        // 批量删除多余的按钮
        if (CollUtil.isNotEmpty(deleteButtonIdList)) {
            menuButtonBiz.removeBatchByIds(deleteButtonIdList);

            //删除按钮对应的接口
            menuButtonInterfaceBiz.remove(new LambdaQueryWrapper<>(MenuButtonInterface.class)
                    .in(MenuButtonInterface::getMenuButtonId, deleteButtonIdList));
            //删除角色权限中的按钮关联
            roleDetailButtonBiz.remove(new LambdaQueryWrapper<>(RoleDetailButton.class)
                    .in(RoleDetailButton::getMenuButtonId, deleteButtonIdList));
        }
    }

    /**
     * 同步菜单按钮接口
     *
     * @param sourceInterfaces 源按钮接口列表（来自数据包）
     * @param targetMenu       目标菜单
     */
    private void syncMenuButtonInterfaces(List<MenuButtonInterfaceViewDto> sourceInterfaces,
                                          Menu targetMenu) {
        if (CollUtil.isEmpty(sourceInterfaces)) {
            return;
        }
        List<MenuButtonInterface> targetList = menuButtonInterfaceBiz.list(
                new LambdaQueryWrapper<MenuButtonInterface>()
                        .eq(MenuButtonInterface::getTargetId, targetMenu.getTargetId())
                        .eq(MenuButtonInterface::getClientId, targetMenu.getClientId())
                        .select(MenuButtonInterface::getId));

        List<String> targetIdList = targetList.stream().map(MenuButtonInterface::getId).toList();
        List<String> sourceIdList = sourceInterfaces.stream().map(MenuButtonInterfaceViewDto::getId).toList();


        List<MenuButtonInterface> addInterfaceList = new ArrayList<>();
        for (MenuButtonInterfaceViewDto sourceInterface : sourceInterfaces) {
            if (!targetIdList.contains(sourceInterface.getId())) {
                addInterfaceList.add(MenuButtonInterfaceMapper.INSTANCE.ViewDto2entity(sourceInterface));
            }
        }
        List<String> deleteButtonIdList = new ArrayList<>();
        // 找出需要删除的按钮（targetButtons中有但sourceButtons中没有的）
        for (String targetButtonId : targetIdList) {
            if (!sourceIdList.contains(targetButtonId)) {
                deleteButtonIdList.add(targetButtonId);
            }
        }

        // 批量新增按钮（保留传入数据的ID）
        if (CollUtil.isNotEmpty(addInterfaceList)) {
            menuButtonInterfaceBiz.saveBatch(addInterfaceList);
        }
        if (CollUtil.isNotEmpty(deleteButtonIdList)) {
            menuButtonInterfaceBiz.removeBatchByIds(deleteButtonIdList);
        }
    }

}

