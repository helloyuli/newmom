package com.cnatii.mom.account.service.impl;

import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cnatii.mom.account.biz.*;
import com.cnatii.mom.account.entity.*;
import com.cnatii.mom.account.mapper.MenuMapper;
import com.cnatii.mom.account.service.MenuButtonInterfaceService;
import com.cnatii.mom.account.vo.input.ImportMEnuAndButtonVo;
import com.cnatii.mom.account.vo.output.ExportMEnuAndButtonVo;
import com.cnatii.mom.common.account.dto.add.MenuButtonInterfaceAddDto;
import com.cnatii.mom.common.account.dto.query.*;
import com.cnatii.mom.common.account.dto.view.AccountMenuViewDto;
import com.cnatii.mom.common.account.dto.view.MenuButtonInterfaceViewDto;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.enums.hanger.RedisConstant;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.redis.utils.RedisUtils;
import com.cnatii.mom.common.system.client.SystemFunctionClient;
import com.cnatii.mom.common.system.client.SystemFunctionMenuMapClient;
import com.cnatii.mom.common.system.dto.add.SystemFunctionMenuMapPostDto;
import com.cnatii.mom.common.system.dto.delete.DeleteFunctionMenuMapDto;
import com.cnatii.mom.common.system.dto.query.SystemFunctionQueryDto;
import com.cnatii.mom.common.system.dto.view.SystemFunctionViewDto;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;


/**
 * <p>
 * 菜单按钮接口表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-03-07
 */
@Slf4j
@Service
@Transactional(rollbackFor = Exception.class)
public class MenuButtonInterfaceServiceImpl implements MenuButtonInterfaceService {

    private final MenuButtonInterfaceBiz menuButtonInterfaceBiz;
    private final MenuButtonBiz menuButtonBiz;
    private final MenuBiz menuBiz;
    private final SysClientBiz sysClientBiz;
    private final SystemFunctionClient systemFunctionClient;
    private final SystemFunctionMenuMapClient systemFunctionMenuMapClient;

    @Autowired
    public MenuButtonInterfaceServiceImpl(MenuButtonInterfaceBiz menuButtonInterfaceBiz, MenuButtonBiz menuButtonBiz, MenuBiz menuBiz, SysClientBiz sysClientBiz, SystemFunctionClient systemFunctionClient, SystemFunctionMenuMapClient systemFunctionMenuMapClient) {
        this.menuButtonInterfaceBiz = menuButtonInterfaceBiz;
        this.menuButtonBiz = menuButtonBiz;
        this.menuBiz = menuBiz;
        this.sysClientBiz = sysClientBiz;
        this.systemFunctionClient = systemFunctionClient;
        this.systemFunctionMenuMapClient = systemFunctionMenuMapClient;
    }

    @Override
    public void add(MenuButtonInterfaceAddDto addMenuButtonInterfaceDto) {
        // 1. 通过 interfacePath 去 systemFunction 的 functionPath 查找
        SystemFunctionViewDto systemFunction = systemFunctionClient.queryByModel(
                SystemFunctionQueryDto.builder()
                        .functionPath(addMenuButtonInterfaceDto.getInterfacePath())
                        .build()
        );
        // 2. 如果找不到，抛出异常"系统功能尚未添加"
        if (systemFunction == null) {
            throw new ServiceException("系统功能尚未添加,请先添加系统功能");
        }
        // 3. 从Menu表获取targetId和clientId（如果menuId不为空）
        Menu menu = null;
        if (StrUtil.isNotBlank(addMenuButtonInterfaceDto.getMenuId())) {
            menu = menuBiz.queryById(addMenuButtonInterfaceDto.getMenuId());
            if (menu != null) {
                addMenuButtonInterfaceDto.setTargetId(menu.getTargetId());
                addMenuButtonInterfaceDto.setClientId(menu.getClientId());
            }
        }
        menuButtonInterfaceBiz.add(addMenuButtonInterfaceDto);
        RedisUtils.setCacheObject(RedisConstant.ACCOUNT_USER_BUTTON_INTERFACEURL + addMenuButtonInterfaceDto.getInterfacePath(), addMenuButtonInterfaceDto.getInterfacePath());

        // 4. 检查并新增 SystemFunctionMenuMap（如果菜单存在）
        // addFunctionMenuMap 方法内部已经包含了存在性检查，如果已存在则直接返回，无需先查询
        if (menu != null && StrUtil.isNotBlank(menu.getTargetId())) {
            try {
                systemFunctionMenuMapClient.addFunctionMenuMap(SystemFunctionMenuMapPostDto.builder()
                        .functionPath(addMenuButtonInterfaceDto.getInterfacePath())
                        .menuId(menu.getId())
                        .statisticsEnabled(Boolean.FALSE)
                        .build());
            } catch (Exception e) {
                log.warn("新增系统功能菜单映射失败，functionPath：{}，menuCode：{}，错误：{}",
                        addMenuButtonInterfaceDto.getInterfacePath(), menu.getTargetId(), e.getMessage());
            }
        }
    }

    @Override
    public void delete(String id) {
        //查询当前接口，是否有被其他按钮配置过，如果没有则删除
        MenuButtonInterface menuButtonInterface = menuButtonInterfaceBiz.queryById(id);
        if (menuButtonInterface == null) {
            return;
        }
        // 获取菜单信息，用于后续删除 SystemFunctionMenuMap
        Menu menu = menuBiz.getOne(new LambdaQueryWrapper<Menu>()
                .eq(Menu::getTargetId, menuButtonInterface.getTargetId())
                .eq(Menu::getClientId, menuButtonInterface.getClientId()));
        if (menu == null) {
            throw new ServiceException("菜单不存在，无法删除");
        }

        long count = menuButtonInterfaceBiz.count(new LambdaQueryWrapper<MenuButtonInterface>()
                .eq(MenuButtonInterface::getInterfacePath, menuButtonInterface.getInterfacePath())
                .ne(MenuButtonInterface::getId, id));
        if (count > 0) {
            RedisUtils.deleteObject(RedisConstant.ACCOUNT_USER_BUTTON_INTERFACEURL + menuButtonInterface.getInterfacePath());
        }
        menuButtonInterfaceBiz.delete(id);


        // 如果只有当前一个按钮接口使用该 interfacePath，且菜单存在，则删除对应的 SystemFunctionMenuMap
        // 使用合并接口，在 system 模块内部完成查询和删除，减少跨服务调用
        if (StrUtil.isNotBlank(menu.getTargetId())) {

            long menuCount = menuButtonInterfaceBiz.count(new LambdaQueryWrapper<MenuButtonInterface>()
                    .eq(MenuButtonInterface::getInterfacePath, menuButtonInterface.getInterfacePath())
                    .eq(MenuButtonInterface::getTargetId, menu.getTargetId())
                    .eq(MenuButtonInterface::getClientId, menuButtonInterface.getClientId())
                    .ne(MenuButtonInterface::getId, id));
            if (menuCount == 0) {
                try {
                    systemFunctionMenuMapClient.deleteFunctionMenuMap(DeleteFunctionMenuMapDto.builder()
                            .functionPath(menuButtonInterface.getInterfacePath())
                            .menuCode(menu.getTargetId())
                            .build());
                } catch (Exception e) {
                    log.error("删除系统功能菜单映射失败，functionPath：{}，menuCode：{}，错误：{}",
                            menuButtonInterface.getInterfacePath(), menu.getTargetId(), e.getMessage());
                }
            }
        }
    }

    /**
     * 通过用户ID获得用户的接口列表
     *
     * @param userId 用户id
     * @return {@link List}<{@link String}>
     */
    @Override
    public List<String> getUrlByUserId(String userId) {

        //查询所有的权限接口
        List<MenuButtonInterface> menuButtonInterfaces = menuButtonInterfaceBiz.queryListByUserId(userId);
        if (CollUtil.isNotEmpty(menuButtonInterfaces)) {
            return menuButtonInterfaces.stream().map(MenuButtonInterface::getInterfacePath).distinct().toList();
        }
        return null;
    }


    @Override
    public List<String> getOpenMenuUrlByMenuIdUserId(String userId) {
        //查询所有的权限接口
        return menuButtonInterfaceBiz.getOpenMenuUrlByMenuIdUserId(userId);
    }

    /**
     * 查询菜单按钮接口
     *
     * @param queryMenuButtonInterfaceDto 查询菜单按钮接口dto
     * @return {@link PageInfo}<{@link MenuButtonInterfaceViewDto}>
     */
    @Override
    public PageInfo<MenuButtonInterfaceViewDto> queryMenuButtonInterfacePage(MenuButtonInterfaceQueryDto queryMenuButtonInterfaceDto) {
        PageInfo<MenuButtonInterfaceViewDto> interfaceViewDtoPageInfo = menuButtonInterfaceBiz.queryMenuButtonInterfacePage(queryMenuButtonInterfaceDto);

        if (interfaceViewDtoPageInfo == null) {
            return null;
        }


        //设置redis  key值数据
        handleRedisSetInterfacePath(interfaceViewDtoPageInfo);

        return interfaceViewDtoPageInfo;
    }

    private void handleRedisSetInterfacePath(PageInfo<MenuButtonInterfaceViewDto> interfaceViewDtoPageInfo) {
        String interfacePath = interfaceViewDtoPageInfo.getList().get(0).getInterfacePath();
        String interfacePathCacheObject = RedisUtils.getCacheObject(RedisConstant.ACCOUNT_USER_BUTTON_INTERFACEURL + interfacePath);
        //历史不存在，全部设置一遍
        if (StrUtil.isBlank(interfacePathCacheObject)) {
            QueryWrapper<MenuButtonInterface> queryWrapper = new QueryWrapper<>();
            queryWrapper.select("DISTINCT interface_path");
            List<MenuButtonInterface> buttonInterfaces = menuButtonInterfaceBiz.list(queryWrapper);
            buttonInterfaces.forEach(menuButtonInterface -> {
                RedisUtils.setCacheObject(RedisConstant.ACCOUNT_USER_BUTTON_INTERFACEURL + menuButtonInterface.getInterfacePath(), menuButtonInterface.getInterfacePath());
            });
        }
    }

    /**
     * 导出按钮接口
     *
     * @param response 响应
     */
    @Override
    public void exportButtonInterface(HttpServletResponse response) {
        //查询页面
        List<Menu> menuList = menuBiz.queryList(AccountMenuQueryDto.builder().build());
        //查询页面按钮
        List<MenuButton> menuButtons = menuButtonBiz.queryList(MenuButtonQueryDto.builder().build());

        // 使用targetId+clientId组合作为key来分组MenuButton（因为MenuButton表已去除租户隔离）
        Map<String, List<MenuButton>> menuButtonGroup;
        if (CollUtil.isNotEmpty(menuButtons)) {
            menuButtonGroup = menuButtons.stream()
                    .filter(button -> StrUtil.isNotBlank(button.getTargetId()) && StrUtil.isNotBlank(button.getClientId()))
                    .collect(Collectors.groupingBy(button -> button.getTargetId() + "-" + button.getClientId(), Collectors.toList()));
        } else {
            menuButtonGroup = new HashMap<>();
        }
        //客户端的键值对
        List<SysClient> sysClients = sysClientBiz.queryList(AccountSysClientQueryDto.builder().build());
        Map<String, String> clientMap;
        if (CollUtil.isNotEmpty(sysClients)) {
            clientMap = sysClients.stream().collect(Collectors.toMap(SysClient::getClientId, SysClient::getDeviceType));
        } else {
            clientMap = new HashMap<>();
        }
        List<AccountMenuViewDto> viewDtoList = MenuMapper.INSTANCE.entityList2ViewDtoList(menuList);
        viewDtoList.forEach(f -> f.setClientName(clientMap.getOrDefault(f.getClientId(), "")));

        List<ExportMEnuAndButtonVo> enuAndButtonVos = new ArrayList<>();
        LinkedHashMap<String, List<AccountMenuViewDto>> linkedHashMap = viewDtoList.stream().sorted(Comparator.comparing(AccountMenuViewDto::getClientName)).collect(Collectors.groupingBy(AccountMenuViewDto::getClientName, LinkedHashMap::new, Collectors.toList()));
        //获取导出列表
        getExprotList(linkedHashMap, menuButtonGroup, enuAndButtonVos);
        //导出
        ExcelUtil.exportExcel(enuAndButtonVos, "导出按钮关联页面", ExportMEnuAndButtonVo.class, response);
    }

    /**
     * 导入按钮接口
     *
     * @param file 响应
     */
    @Override
    public void importButtonInterfaceNew(MultipartFile file) {
        List<ImportMEnuAndButtonVo> importList = getImportMEnuAndButtonVoList(file);

        //查询页面按钮
        List<MenuButton> menuButtons = menuButtonBiz.queryList(MenuButtonQueryDto.builder().build());
        //查询页面
        List<Menu> menuList = menuBiz.queryList(AccountMenuQueryDto.builder().build());


        if (CollUtil.isEmpty(menuList)) {
            throw new ServiceException("没有菜单数据");
        }

        //菜单列表
        Map<String, Menu> memuMap = menuList.stream().collect(Collectors.toMap(g -> g.getTargetId() + "-" + g.getClientId(), Function.identity(), (k1, k2) -> k2));
        //页面绑定按钮（使用targetId+clientId组合作为key，因为MenuButton表已去除租户隔离）
        Map<String, Map<String, MenuButton>> memuButtonGroup = menuButtons.stream()
                .filter(button -> StrUtil.isNotBlank(button.getTargetId()) && StrUtil.isNotBlank(button.getClientId()))
                .collect(Collectors.groupingBy(
                        button -> button.getTargetId() + "-" + button.getClientId(),
                        Collectors.toMap(MenuButton::getButtonCode, Function.identity(), (k1, k2) -> k2)
                ));

        //需要保存处理的按钮
        //处理行按钮数据
        ImportMEnuAndButtonVo importMemuVo = new ImportMEnuAndButtonVo();
        ImportMEnuAndButtonVo importClientVo = new ImportMEnuAndButtonVo();
        List<ImportMEnuAndButtonVo> arrayList = getImportMEnuAndButtonVos(importList, importClientVo, importMemuVo);

        //新增按钮
        List<MenuButton> batchAdd = new ArrayList<>();
        List<MenuButtonInterfaceAddDto> batchInterfaceAdd = new ArrayList<>();


        //遍历处理按钮接口数据
        Map<String, List<ImportMEnuAndButtonVo>> buttonGroup = arrayList.stream().collect(Collectors.groupingBy(g -> g.getClientId() + "-" + g.getTargetId(), Collectors.toList()));
        buttonGroup.forEach((k, v) -> {
            ImportMEnuAndButtonVo importMEnuAndButtonVo = v.get(0);

            String targetId = importMEnuAndButtonVo.getTargetId();
            //查询菜单
            Menu menu = memuMap.get(targetId + "-" + importMEnuAndButtonVo.getClientId());
            if (Objects.isNull(menu)) {
                //没有这个页面
                return;
            }
            //查询按钮id（按照targetId+clientId组合，因为MenuButton表已去除租户隔离）
            String menuButtonKey = targetId + "-" + importMEnuAndButtonVo.getClientId();
            Map<String, MenuButton> menuButtonCodeMap = memuButtonGroup.get(menuButtonKey);
            if (CollUtil.isEmpty(menuButtonCodeMap)) {
                //全部没有按钮，需要帮这个页面新增按钮数据
                menuButtonCodeMap = new HashMap<>();
            }

            //按钮分组
            Map<String, List<ImportMEnuAndButtonVo>> buttonCodeGroup = v.stream().collect(Collectors.groupingBy(ImportMEnuAndButtonVo::getButtonCode, Collectors.toList()));
            //遍历按钮接口，看看是否需要新增或者删除
            Map<String, MenuButton> finalMenuButtonCodeMap = menuButtonCodeMap;
            buttonCodeGroup.forEach((buttonCode, list) -> {

                MenuButton menuButton = finalMenuButtonCodeMap.get(buttonCode);
                if (Objects.isNull(menuButton)) {
                    //页面新增按钮
                    menuButton = MenuButton.builder()
                            .id(IdUtil.getSnowflakeNextIdStr())
                            .targetId(menu.getTargetId())
                            .clientId(menu.getClientId())
                            .buttonCode(importMEnuAndButtonVo.getButtonCode())
                            .buttonName(importMEnuAndButtonVo.getButtonName())
                            .buttonType(importMEnuAndButtonVo.getButtonType())
                            .build();
                    batchAdd.add(menuButton);
                }

                //遍历按钮接口
                MenuButton finalMenuButton = menuButton;
                list.forEach(menuAndButtonVo -> {
                    if (StrUtil.isNotBlank(menuAndButtonVo.getInterfacePath()) && !"-".equals(menuAndButtonVo.getInterfacePath())) {
                        batchInterfaceAdd.add(MenuButtonInterfaceAddDto.builder()
                                .targetId(menu.getTargetId())
                                .clientId(menu.getClientId())
                                .menuButtonId(finalMenuButton.getId())
                                .interfaceName(menuAndButtonVo.getInterfaceName())
                                .interfacePath(menuAndButtonVo.getInterfacePath())
                                .build());
                    }
                });
            });

        });

        if (CollUtil.isNotEmpty(batchAdd)) {
            menuButtonBiz.saveBatch(batchAdd);
        }
        if (CollUtil.isNotEmpty(batchInterfaceAdd)) {
            menuButtonInterfaceBiz.batchAdd(batchInterfaceAdd);
            //导入插入接口
            batchInterfaceAdd.forEach(menuButtonInterfaceAddDto -> {
                RedisUtils.setCacheObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.ACCOUNT_USER_BUTTON_INTERFACEURL + menuButtonInterfaceAddDto.getInterfacePath(), menuButtonInterfaceAddDto.getInterfacePath());
            });

        }
    }

    private static List<ImportMEnuAndButtonVo> getImportMEnuAndButtonVos(List<ImportMEnuAndButtonVo> importList, ImportMEnuAndButtonVo importClientVo, ImportMEnuAndButtonVo importMemuVo) {
        List<ImportMEnuAndButtonVo> arrayList = new ArrayList<>();
        importList.forEach(f -> {
            //client
            if (StrUtil.isNotBlank(f.getClientId())) {
                BeanUtil.copyProperties(f, importClientVo);
                return;
            }
            //页面没有按钮不做处理
            if (StrUtil.isNotBlank(f.getTargetId()) && StrUtil.isBlank(f.getClientId())) {
                BeanUtil.copyProperties(f, importMemuVo);
                return;
            }
            //按钮空缺填充
            f.setClientId(importClientVo.getClientId());
            f.setClientName(importClientVo.getClientName());
            f.setTitle(importMemuVo.getTitle());
            f.setTargetId(importMemuVo.getTargetId());

            arrayList.add(f);
        });
        return arrayList;
    }

    private static List<ImportMEnuAndButtonVo> getImportMEnuAndButtonVoList(MultipartFile file) {
        InputStream fileStream;
        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new ServiceException("文件损坏，无法导入");
        }
        ImportParams params = new ImportParams();
        List<ImportMEnuAndButtonVo> importList;
        try {
            importList = ExcelImportUtil.importExcel(fileStream, ImportMEnuAndButtonVo.class, params);
        } catch (Exception e) {
            throw new ServiceException("按钮接口导入失败：" + e.getMessage());
        }

        if (CollUtil.isEmpty(importList)) {
            throw new ServiceException("导入数据是空数据");
        }
        for (ImportMEnuAndButtonVo vo : importList) {
            if (vo.getButtonType() == null) {
                vo.setButtonType(1);
            }
        }
        return importList;
    }

    /**
     * 获取导出数据
     *
     * @param linkedHashMap
     * @param menuButtonGroup
     * @return
     */
    private static void getExprotList(LinkedHashMap<String, List<AccountMenuViewDto>> linkedHashMap,
                                      Map<String, List<MenuButton>> menuButtonGroup,
                                      List<ExportMEnuAndButtonVo> enuAndButtonVos) {

        linkedHashMap.forEach((clientName, list) -> {

            //找出所有的主节点
            List<AccountMenuViewDto> parentList = list.stream().filter(i -> StrUtil.isBlank(i.getParentId()))
                    .sorted(Comparator.comparing(AccountMenuViewDto::getSort)).toList();
            //主节点遍历
            for (AccountMenuViewDto parentDto : parentList) {
                //用层级代码和父节点的主键进行比对，如果包含则为子节点，不过要去掉自己本身。
                List<AccountMenuViewDto> tmpSonList = list.stream().filter(i -> i.getParentId().contains(parentDto.getId()) &&
                        !i.getId().equals(parentDto.getId())).toList();

                //父级有无按钮
                addExportMenuAndButtonVo(menuButtonGroup, parentDto, ExportMEnuAndButtonVo.builder()
                        .clientId(parentDto.getClientId())
                        .clientName(clientName)
                        .title(parentDto.getTitle())
                        .parentTitle("")
                        .targetId(parentDto.getTargetId())
                        .parentTargetId("").build(), enuAndButtonVos);


                if (CollUtil.isNotEmpty(tmpSonList)) {
                    for (AccountMenuViewDto sonVo : tmpSonList) {

                        //查询有无按钮
                        addExportMenuAndButtonVo(menuButtonGroup, sonVo, ExportMEnuAndButtonVo.builder()
                                .title(sonVo.getTitle())
                                .parentTitle(parentDto.getTitle())
                                .parentTargetId(parentDto.getTargetId())
                                .targetId(sonVo.getTargetId()).build(), enuAndButtonVos);

                        //查询下级有无按钮
                        List<AccountMenuViewDto> returnList = list.stream().filter(i -> i.getParentId().equals(sonVo.getId()))
                                .sorted(Comparator.comparing(AccountMenuViewDto::getSort))
                                .toList();
                        if (CollUtil.isNotEmpty(returnList)) {
                            returnList.forEach(detail -> {
                                addExportMenuAndButtonVo(menuButtonGroup, detail, ExportMEnuAndButtonVo.builder()
                                        .title(detail.getTitle())
                                        .parentTitle(sonVo.getTitle())
                                        .targetId(detail.getTargetId())
                                        .parentTargetId(sonVo.getTargetId()).build(), enuAndButtonVos);

                            });
                        }
                    }
                }
            }
        });
    }

    /**
     * 添加导出数据
     *
     * @param menuButtonGroup
     * @param detail
     * @param parentDto
     * @param enuAndButtonVos
     */
    private static void addExportMenuAndButtonVo(Map<String, List<MenuButton>> menuButtonGroup, AccountMenuViewDto detail, ExportMEnuAndButtonVo parentDto, List<ExportMEnuAndButtonVo> enuAndButtonVos) {
        parentDto.setButtonCode("-");
        parentDto.setButtonName("-");
        parentDto.setInterfacePath("-");
        parentDto.setInterfaceName("-");
        enuAndButtonVos.add(parentDto);

        // 使用targetId+clientId组合作为key来查找MenuButton（因为MenuButton表已去除租户隔离）
        String menuButtonKey = detail.getTargetId() + "-" + detail.getClientId();
        List<MenuButton> buttonList = menuButtonGroup.get(menuButtonKey);
        if (CollUtil.isNotEmpty(buttonList)) {
            for (MenuButton menuButton : buttonList) {
                ExportMEnuAndButtonVo andButtonVo = ExportMEnuAndButtonVo
                        .builder()
                        .buttonCode(menuButton.getButtonCode())
                        .buttonName(menuButton.getButtonName())
                        .interfacePath("")
                        .interfaceName("")
                        .build();
                enuAndButtonVos.add(andButtonVo);
            }
        }
    }


}
