package com.cnatii.mom.account.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.account.biz.*;
import com.cnatii.mom.account.entity.*;
import com.cnatii.mom.account.mapper.MenuButtonMapper;
import com.cnatii.mom.account.mapper.MenuColumnMapper;
import com.cnatii.mom.account.mapper.MenuMapper;
import com.cnatii.mom.account.service.MenuService;
import com.cnatii.mom.account.vo.output.*;
import com.cnatii.mom.common.account.dto.add.AccountMenuAddDto;
import com.cnatii.mom.common.account.dto.add.RoleDetailButtonAddDto;
import com.cnatii.mom.common.account.dto.modify.AccountMenuModifyDto;
import com.cnatii.mom.common.account.dto.query.*;
import com.cnatii.mom.common.account.dto.view.AccountMenuViewDto;
import com.cnatii.mom.common.core.domain.model.LoginUser;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.enums.account.MenuTypeEnum;
import com.cnatii.mom.common.enums.account.MinRoleUploadFlag;
import com.cnatii.mom.common.lower.dto.view.LowerCodePageViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 菜单表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-11
 */
@Component
public class MenuServiceImpl implements MenuService {


    private final MenuBiz menuBiz;

    private final UserRoleBiz userRoleBiz;

    private final RoleDetailBiz roleDetailBiz;

    private final RoleDetailButtonBiz roleDetailButtonBiz;

    private final RoleDetailColumnBiz roleDetailColumnBiz;

    private final MenuButtonBiz menuButtonBiz;

    private final MenuColumnBiz menuColumnBiz;

    private final SysClientBiz sysClientBiz;

    @Autowired
    public MenuServiceImpl(MenuBiz menuBiz, UserRoleBiz userRoleBiz, RoleDetailBiz roleDetailBiz, RoleDetailButtonBiz roleDetailButtonBiz, RoleDetailColumnBiz roleDetailColumnBiz, MenuButtonBiz menuButtonBiz, MenuColumnBiz menuColumnBiz, SysClientBiz sysClientBiz) {
        this.menuBiz = menuBiz;
        this.userRoleBiz = userRoleBiz;
        this.roleDetailBiz = roleDetailBiz;
        this.roleDetailButtonBiz = roleDetailButtonBiz;
        this.roleDetailColumnBiz = roleDetailColumnBiz;
        this.menuButtonBiz = menuButtonBiz;
        this.menuColumnBiz = menuColumnBiz;
        this.sysClientBiz = sysClientBiz;
    }

    @Override
    public QueryMenuInfoVo queryMenuInfo(String clientId) {
        LoginUser loginUser = LoginHelper.getLoginUser();

        UserSimpleVO userSimpleVO = UserSimpleVO.builder()
                .id(loginUser.getUserId())
                .name(loginUser.getNickname())
                .tenantId(loginUser.getTenantId())
                .workNo(loginUser.getUsername()).build();
        List<MenuVo> getAccountMenuVo = getMenuVos(clientId, loginUser);
        List<MenuButtonGetVo> userPermissions = getMenuButtonGetVos(loginUser);

        return QueryMenuInfoVo.builder()
                .user(userSimpleVO)
                .userMenus(getAccountMenuVo)
                .userMenuButton(userPermissions)
                .build();
    }

    private List<MenuButtonGetVo> getMenuButtonGetVos(LoginUser loginUser) {
        //查询当前角色下所有的权限
        List<String> roleIdList = getRoleIdList(loginUser.getUserId());
        List<RoleDetailButton> existButtonRoleList = null;
        if (CollUtil.isNotEmpty(roleIdList)) {
            existButtonRoleList = roleDetailButtonBiz.queryList(RoleDetailButtonQueryDto.builder().roleIdList(roleIdList).build());
        }
        List<MenuButtonGetVo> userPermissions = null;
        if (CollUtil.isNotEmpty(existButtonRoleList)) {
            List<String> buttonIdList = existButtonRoleList.stream().map(RoleDetailButton::getMenuButtonId).toList();
            List<MenuButton> menuButtons = menuButtonBiz.queryList(MenuButtonQueryDto.builder().idList(buttonIdList).build());
            userPermissions = MenuButtonMapper.INSTANCE.entityList2VoList(menuButtons);
        }
        return userPermissions;
    }

    private List<MenuVo> getMenuVos(String clientId, LoginUser loginUser) {
        List<MenuVo> getAccountMenuVo = new ArrayList<>();
        //初始化查询条件
        AccountMenuQueryDto queryDto = AccountMenuQueryDto.builder().accountId(loginUser.getUserId()).clientId(clientId).build();
        initQuery(queryDto);
        //默认取所有父菜单
        queryDto.setSonPageFlag(Boolean.FALSE);
        List<Menu> menus = menuBiz.queryList(queryDto);
        if (CollUtil.isEmpty(menus)) {

        }
        getAccountMenuVo = MenuMapper.INSTANCE.entityListToVoList(menus);
        return getAccountMenuVo;
    }

    @Override
    public Boolean addMenu(AccountMenuAddDto addDto) {

        String menuId = IdUtil.getSnowflakeNextIdStr();
        addDto.setId(menuId);
        if (StrUtil.isNotBlank(addDto.getParentId())) {
            Menu menu = menuBiz.queryById(addDto.getParentId());
            if (menu == null) {
                throw new ServiceException("参数有误，上级节点找不到对应信息");
            }
            if (!Boolean.TRUE.equals(addDto.getSonPageFlag())) {
                addDto.setWholeCode(menu.getWholeCode() + "," + menuId);
            }
        } else {
            if (!Boolean.TRUE.equals(addDto.getSonPageFlag())) {
                addDto.setWholeCode(menuId);
            }
        }

        return menuBiz.add(addDto);
    }

    /**
     * 批量新增菜单
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean batchAddMenu(AccountMenuAddDto addDto) {
        Menu menu = menuBiz.queryById(addDto.getParentId());
        if (menu == null) {
            throw new ServiceException("请求参数异常，上级参数找不到对应数据");
        }
        for (AccountMenuAddDto menuAddDto : addDto.getMenuList()) {
            String id = IdUtil.getSnowflakeNextIdStr();
            menuAddDto.setId(id);
            menuAddDto.setParentId(addDto.getParentId());
            menuAddDto.setWholeCode(menu.getWholeCode() + "," + id);
        }

        return menuBiz.batchAdd(addDto.getMenuList());
    }

    /**
     * 更新数据
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean update(AccountMenuModifyDto modifyDto) {
        //1. 查询当前元素
        Menu currentMenu = menuBiz.queryById(modifyDto.getId());

        //如果为子页面，则要走新逻辑
        if (Boolean.FALSE.equals(currentMenu.getSonPageFlag())) {
            //2. 查询当前元素的子元素
            List<Menu> songMenuList = menuBiz.lambdaQuery().likeRight(Menu::getWholeCode, currentMenu.getWholeCode()).ne(Menu::getId, currentMenu.getId()).list();

            //3. 查出目标父级元素,并操作当前元素
            if (StrUtil.isNotBlank(modifyDto.getParentId())) {
                Menu parentMenu = menuBiz.queryById(modifyDto.getParentId());
                modifyDto.setParentId(parentMenu.getId());
                modifyDto.setWholeCode(parentMenu.getWholeCode() + "," + currentMenu.getId());
                if (CollUtil.isNotEmpty(songMenuList)) {
                    for (Menu menu : songMenuList) {
                        menu.setWholeCode(menu.getWholeCode().replace(currentMenu.getWholeCode(), modifyDto.getWholeCode()));
                    }
                    menuBiz.updateBatchById(songMenuList);
                }
            } else {
                modifyDto.setWholeCode(currentMenu.getId());
                modifyDto.setParentId(null);
                if (CollUtil.isNotEmpty(songMenuList)) {
                    for (Menu menu : songMenuList) {
                        menu.setWholeCode(menu.getWholeCode().replace(currentMenu.getWholeCode(), currentMenu.getId()));
                    }
                    menuBiz.updateBatchById(songMenuList);
                }
            }
        }


        return menuBiz.update(modifyDto);
    }

    /**
     * 删除菜单
     *
     * @param id 身份证件
     * @return {@link Boolean}
     */
    @Override
    public Boolean delete(String id) {
        //1. 获取当前菜单对象
        Menu menu = menuBiz.queryById(id);
        if (StrUtil.isNotBlank(menu.getWholeCode())) {
            //2. 获取当前菜单的所有子菜单
            List<Menu> songList = menuBiz.lambdaQuery().likeRight(Menu::getWholeCode, menu.getWholeCode()).ne(Menu::getId, menu.getId()).list();
            if (CollUtil.isNotEmpty(songList)) {
                throw new CheckedException("删除的当前菜单下存在子菜单，请先删除子菜单在进行删除");
            }
        }
        //3. 查询是否存在子页面(songPageFlag = 1)，如果存在则联动删除，否则会存在垃圾数据
        List<Menu> sonPageList = menuBiz.lambdaQuery().eq(Menu::getParentId, menu.getId()).eq(Menu::getSonPageFlag, Boolean.TRUE).list();
        if (CollUtil.isNotEmpty(sonPageList)) {
            menuBiz.remove(new LambdaQueryWrapper<Menu>().in(Menu::getId, sonPageList.stream().map(Menu::getId).toList()));
        }
        //4. 查询是否绑定了权限，如果绑定权限，则权限关联表也要一并删除，否则会存在垃圾数据
        List<RoleDetail> roleDetails = roleDetailBiz.queryList(AccountRoleDetailQueryDto.builder().eqMenuId(menu.getId()).build());
        if (CollUtil.isNotEmpty(roleDetails)) {
            roleDetailBiz.remove(new LambdaQueryWrapper<RoleDetail>().in(RoleDetail::getId, roleDetails.stream().map(RoleDetail::getId).toList()));
        }
        //5. 关联的按钮，按钮关联的接口，显示列都需要一并删除
        //最后删除当前菜单
        return menuBiz.delete(menu.getId());
    }

    /**
     * 查询菜单列表    实现方法
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link AccountMenuViewDto}>
     */
    @Override
    public List<AccountMenuViewDto> queryMenuList(AccountMenuQueryDto queryDto) {
        //初始化查询条件
        if (initQuery(queryDto)) {
            return null;
        }
        //默认取所有父菜单
        queryDto.setSonPageFlag(Boolean.FALSE);
        List<Menu> menus = menuBiz.queryList(queryDto);
        if (CollUtil.isEmpty(menus)) {
            return null;
        }

        List<AccountMenuViewDto> viewDtoList = MenuMapper.INSTANCE.entityList2ViewDtoList(menus);
        if (StrUtil.isNotBlank(queryDto.getTitle()) || StrUtil.isNotBlank(queryDto.getAccountId())) {
            getParentNode(viewDtoList);
        }

        //列表初始化
        initListResult(viewDtoList, queryDto);

        //找出所有的主节点
        List<AccountMenuViewDto> parentList = viewDtoList.stream().filter(i -> StrUtil.isBlank(i.getParentId()))
                .sorted(Comparator.comparing(AccountMenuViewDto::getSort)).toList();
        //主节点遍历
        for (AccountMenuViewDto parentDto : parentList) {
            //用层级代码和父节点的主键进行比对，如果包含则为子节点，不过要去掉自己本身。
            List<AccountMenuViewDto> tmpSonList = viewDtoList.stream().filter(i -> Arrays.asList(i.getWholeCode().split(",")).contains(parentDto.getId()) &&
                    !i.getId().equals(parentDto.getId())).toList();
            //找到所有的子节点并赋予父节点
            initSonList(parentDto, tmpSonList);
        }

        return parentList;
    }

    @Override
    public List<AccountMenuViewDto> queryMenuListTree() {
        List<Menu> menus = menuBiz.queryList(AccountMenuQueryDto.builder().build());
        if (CollUtil.isEmpty(menus)) {
            return null;
        }
        List<AccountMenuViewDto> viewDtoList = MenuMapper.INSTANCE.entityList2ViewDtoList(menus);

        //列表初始化
        this.initTreeResult(viewDtoList);

        //找出所有的主节点
        List<AccountMenuViewDto> parentList = viewDtoList.stream().filter(i -> StrUtil.isBlank(i.getParentId()))
                .sorted(Comparator.comparing(AccountMenuViewDto::getSort)).toList();
        //主节点遍历
        for (AccountMenuViewDto parentDto : parentList) {
            //用层级代码和父节点的主键进行比对，如果包含则为子节点，不过要去掉自己本身。
            List<AccountMenuViewDto> tmpSonList = viewDtoList.stream().filter(i -> Arrays.asList(i.getWholeCode().split(",")).contains(parentDto.getId()) &&
                    !i.getId().equals(parentDto.getId())).toList();
            //找到所有的子节点并赋予父节点
            initSonList(parentDto, tmpSonList);
        }

        return parentList;
    }

    /**
     * 通过JSON，初始化菜单
     *
     * @param clientId 客户端id
     * @param json     json
     */
    @Override
    public void resolveStr(String clientId, String json) {
        JSONArray rootArray = JSONUtil.parseArray(json);
        List<AccountMenuAddDto> addList = new ArrayList<>();
        if (CollUtil.isNotEmpty(rootArray)) {
            for (int i = 0; i < rootArray.size(); i++) {
                JSONObject tmpRootObj = rootArray.getJSONObject(i);
                AccountMenuAddDto tmpAddDto = new AccountMenuAddDto();
                tmpAddDto.setId(IdUtil.getSnowflakeNextIdStr());
                tmpAddDto.setWholeCode(tmpAddDto.getId());
                tmpAddDto.setClientId(clientId);
                tmpAddDto.setSort(i + 1);
                tmpAddDto.setComponent(tmpRootObj.getStr("component"));
                tmpAddDto.setOpenFlag(tmpRootObj.getBool("open"));
                tmpAddDto.setIcon(tmpRootObj.getStr("icon"));
                tmpAddDto.setTargetId(tmpRootObj.getStr("id"));
                tmpAddDto.setTitle(tmpRootObj.getStr("title"));
                addList.add(tmpAddDto);
                JSONArray children = tmpRootObj.getJSONArray("children");
                if (CollUtil.isNotEmpty(children)) {
                    resolveChildren(addList, tmpAddDto, children, clientId);
                }
            }
        }

        if (CollUtil.isNotEmpty(addList)) {
            menuBiz.batchAdd(addList);
        }
    }

    /**
     * 初始化按钮权限
     *
     * @param modifyDto 修改数据
     */
    @Override
    public void initButton(AccountMenuModifyDto modifyDto) {
        //1. 获取菜单详情
        Menu menu = menuBiz.queryById(modifyDto.getId());
        //2. 获取菜单下的按钮信息（使用targetId+clientId查询，因为MenuButton表已去除租户隔离）
        List<MenuButton> menuButtons = menuButtonBiz.queryList(MenuButtonQueryDto.builder()
                .targetId(menu.getTargetId())
                .clientId(menu.getClientId())
                .build());
        if (CollUtil.isEmpty(menuButtons)) {
            throw new CheckedException("当前菜单下没有配置按钮，无法初始化按钮权限");
        }
        List<String> menuButtonIdList = menuButtons.stream().map(MenuButton::getId).toList();
        List<RoleDetailButton> buttonRoleList = roleDetailButtonBiz.queryList(RoleDetailButtonQueryDto.builder().menuButtonIdList(menuButtonIdList).build());
        if (CollUtil.isNotEmpty(buttonRoleList)) {
            throw new CheckedException("当前菜单下的按钮已经配置过权限，无法初始化，请核查");
        }
        //获取拥有这个菜单的角色
        List<RoleDetail> roleDetails = roleDetailBiz.queryList(AccountRoleDetailQueryDto.builder().menuId(menu.getId()).build());
        if (CollUtil.isEmpty(roleDetails)) {
            throw new CheckedException("当前菜单没有配置角色，无法初始化按钮权限");
        }
        List<String> roleIdList = roleDetails.stream().map(RoleDetail::getRoleId).distinct().toList();
        List<RoleDetailButtonAddDto> addList = new ArrayList<>();
        for (String roleId : roleIdList) {
            for (String menuButtonId : menuButtonIdList) {
                RoleDetailButtonAddDto tmpAdd = new RoleDetailButtonAddDto();
                tmpAdd.setRoleId(roleId);
                tmpAdd.setMenuButtonId(menuButtonId);
                addList.add(tmpAdd);
            }
        }
        if (CollUtil.isNotEmpty(addList)) {
            roleDetailButtonBiz.batchAdd(addList);
        }
    }

    /**
     * 根据菜单id获取菜单url
     */
    @Override
    public long getMenuUrlByMenuId(String userId, Integer minRoleUploadFlag) {
        return menuBiz.getMenuUrlByMenuId(userId, minRoleUploadFlag);
    }

    /**
     * 解析子节点
     *
     * @param parentAddDto 父级添加dto
     * @param children     儿童
     * @param clientId     客户端id
     * @param allList      所有列表
     */
    private void resolveChildren(List<AccountMenuAddDto> allList, AccountMenuAddDto parentAddDto, JSONArray children, String clientId) {
        if (CollUtil.isNotEmpty(children)) {
            for (int i = 0; i < children.size(); i++) {
                JSONObject tmpObj = children.getJSONObject(i);
                AccountMenuAddDto tmpAddDto = new AccountMenuAddDto();
                tmpAddDto.setId(IdUtil.getSnowflakeNextIdStr());
                tmpAddDto.setClientId(clientId);
                tmpAddDto.setParentId(parentAddDto.getId());
                tmpAddDto.setWholeCode(parentAddDto.getWholeCode() + "," + tmpAddDto.getId());
                tmpAddDto.setTargetId(tmpObj.getStr("id"));
                tmpAddDto.setSort(i + 1);
                tmpAddDto.setIcon(tmpObj.getStr("icon"));
                tmpAddDto.setOpenFlag(tmpObj.getBool("open"));
                tmpAddDto.setComponent(tmpObj.getStr("component"));
                tmpAddDto.setTitle(tmpObj.getStr("title"));
                allList.add(tmpAddDto);
                JSONArray tmpSonPageArray = tmpObj.getJSONArray("sonPageList");
                if (CollUtil.isNotEmpty(tmpSonPageArray)) {
                    for (int j = 0; j < tmpSonPageArray.size(); j++) {
                        JSONObject jsonObject = tmpSonPageArray.getJSONObject(j);
                        AccountMenuAddDto sonPageAddDto = new AccountMenuAddDto();
                        sonPageAddDto.setId(IdUtil.getSnowflakeNextIdStr());
                        sonPageAddDto.setClientId(clientId);
                        sonPageAddDto.setParentId(tmpAddDto.getId());
                        sonPageAddDto.setTargetId(jsonObject.getStr("id"));
                        sonPageAddDto.setSort(j + 1);
                        sonPageAddDto.setComponent(jsonObject.getStr("component"));
                        sonPageAddDto.setTitle(jsonObject.getStr("title"));
                        sonPageAddDto.setSonPageFlag(Boolean.TRUE);
                        allList.add(sonPageAddDto);
                    }
                }
                JSONArray tmpChildren = tmpObj.getJSONArray("children");
                if (CollUtil.isNotEmpty(tmpChildren)) {
                    resolveChildren(allList, tmpAddDto, tmpChildren, clientId);
                }
            }
        }
    }


    /**
     * 初始化子节点并赋值到父节点
     *
     * @param parentDto 父dto
     * @param sonList   tmp子列表
     */
    private void initSonList(AccountMenuViewDto parentDto, List<AccountMenuViewDto> sonList) {
        if (CollUtil.isNotEmpty(sonList)) {
            for (AccountMenuViewDto sonVo : sonList) {
                List<AccountMenuViewDto> returnList = sonList.stream().filter(i -> i.getParentId().equals(sonVo.getId()))
                        .sorted(Comparator.comparing(AccountMenuViewDto::getSort))
                        .toList();
                if (CollUtil.isNotEmpty(returnList)) {
                    sonVo.setChildren(returnList);
                }
            }
            sonList = sonList.stream().filter(i -> i.getParentId().equals(parentDto.getId()))
                    .sorted(Comparator.comparing(AccountMenuViewDto::getSort)).toList();
            parentDto.setChildren(sonList);
        }
    }

    /**
     * 初始化查询
     *
     * @param queryDto 查询dto
     */
    private Boolean initQuery(AccountMenuQueryDto queryDto) {
        if (StrUtil.isNotBlank(queryDto.getClientId()) && StrUtil.isNotBlank(queryDto.getAccountId())) {
            List<UserRole> userRoles = userRoleBiz.queryList(AccountUserRoleQueryDto.builder().eqUserId(queryDto.getAccountId()).checkRoleExpireTime(LocalDateTime.now()).build());
            if (CollUtil.isEmpty(userRoles)) {
                return Boolean.TRUE;
            }
            List<String> roleList = userRoles.stream().map(UserRole::getRoleId).filter(StrUtil::isNotBlank).distinct().toList();

            List<RoleDetail> roleDetails = roleDetailBiz.queryList(AccountRoleDetailQueryDto.builder().clientId(queryDto.getClientId()).roleIdList(roleList).build());
            if (CollUtil.isEmpty(roleDetails)) {
                return Boolean.TRUE;
            }
            queryDto.setIdList(roleDetails.stream().map(RoleDetail::getMenuId).filter(StrUtil::isNotBlank).distinct().toList());
        }
        return Boolean.FALSE;
    }


    /**
     * 初始化列表查询结果
     *
     * @param viewDtoList 查看dto列表
     */
    private void initListResult(List<AccountMenuViewDto> viewDtoList, AccountMenuQueryDto queryDto) {
        if (CollUtil.isNotEmpty(viewDtoList)) {
            //客户端的键值对
            List<SysClient> sysClients = sysClientBiz.queryList(AccountSysClientQueryDto.builder().build());
            Map<String, SysClient> clientMap = null;
            if (CollUtil.isNotEmpty(sysClients)) {
                clientMap = sysClients.stream().collect(Collectors.toMap(SysClient::getClientId, Function.identity()));
            }

            //查询所有子菜单
            Map<String, List<AccountMenuViewDto>> sonPageMap = getSonPageMap(viewDtoList);


            //查询所有的按钮的键值对及需要显示的按钮键值对
            List<MenuButton> menuButtons = menuButtonBiz.queryList(MenuButtonQueryDto.builder().build());
            //查询当前角色下所有的权限
            List<String> roleIdList = getRoleIdList(queryDto.getAccountId());

            Map<String, List<MenuButton>> buttonMap = null;
            if (CollUtil.isNotEmpty(menuButtons)) {
                // 使用targetId+clientId组合作为key（因为MenuButton表已去除租户隔离）
                buttonMap = menuButtons.stream()
                        .collect(Collectors.groupingBy(
                                button -> button.getTargetId() + "-" + button.getClientId()
                        ));
            }
            //获取角色对应的按钮权限
            Map<String, List<MenuButton>> roleButtonMap = getRoleButtonMap(roleIdList, menuButtons);


            //查询所有的显示列以及需要隐藏的显示列的键值对
            Map<String, List<MenuColumn>> columnMap = null;
            Map<String, List<MenuColumn>> roleColumnMap = null;
            List<MenuColumn> menuColumns = menuColumnBiz.queryList(MenuColumnQueryDto.builder().build());
            List<RoleDetailColumn> existColumnRoleList = null;
            if (CollUtil.isNotEmpty(roleIdList)) {
                existColumnRoleList = roleDetailColumnBiz.queryList(RoleDetailColumnQueryDto.builder().roleIdList(roleIdList).build());
            }
            if (CollUtil.isNotEmpty(menuColumns)) {
                if (CollUtil.isNotEmpty(existColumnRoleList)) {
                    List<String> existColumnIdList = existColumnRoleList.stream().map(RoleDetailColumn::getMenuColumnId).distinct().toList();
                    List<MenuColumn> roleColumnList = menuColumns.stream().filter(i -> existColumnIdList.contains(i.getId())).toList();
                    if (CollUtil.isNotEmpty(roleColumnList)) {
                        roleColumnMap = roleColumnList.stream().collect(Collectors.groupingBy(MenuColumn::getMenuId));
                    }
                }
                columnMap = menuColumns.stream().collect(Collectors.groupingBy(MenuColumn::getMenuId));
            }

            for (AccountMenuViewDto viewDto : viewDtoList) {
                viewDto.setMenuTypeName(MenuTypeEnum.getNameByCode(viewDto.getMenuType()));
                viewDto.setSonPageFlagName(Boolean.TRUE.equals(viewDto.getSonPageFlag()) ? "是" : "否");
                viewDto.setOpenFlagName(Boolean.TRUE.equals(viewDto.getOpenFlag()) ? "是" : "否");

                viewDto.setOpen(viewDto.getOpenFlag());
                initSonPageList(viewDto, sonPageMap);
                //权限按钮列表逻辑：筛选出隐藏的按钮返回给前端。
                initButtonList(viewDto, buttonMap, roleButtonMap);
                initColumnList(viewDto, columnMap, roleColumnMap);
                //端名称赋值
                initClientName(viewDto, clientMap);
            }

        }
    }

    private Map<String, List<MenuButton>> getRoleButtonMap(List<String> roleIdList, List<MenuButton> menuButtons) {
        List<RoleDetailButton> existButtonRoleList = null;
        if (CollUtil.isNotEmpty(roleIdList)) {
            existButtonRoleList = roleDetailButtonBiz.queryList(RoleDetailButtonQueryDto.builder().roleIdList(roleIdList).build());
        }
        Map<String, List<MenuButton>> roleButtonMap = null;
        if (CollUtil.isNotEmpty(menuButtons)) {
            if (CollUtil.isNotEmpty(existButtonRoleList)) {
                List<String> existButtonIdList = existButtonRoleList.stream().map(RoleDetailButton::getMenuButtonId).distinct().toList();
                List<MenuButton> roleButtonList = menuButtons.stream()
                        .filter(i -> existButtonIdList.contains(i.getId()))
                        .toList();
                if (CollUtil.isNotEmpty(roleButtonList)) {
                    // 使用targetId+clientId组合作为key（因为MenuButton表已去除租户隔离）
                    roleButtonMap = roleButtonList.stream().collect(Collectors.groupingBy(
                            button -> button.getTargetId() + "-" + button.getClientId()
                    ));
                }
            }
        }
        return roleButtonMap;
    }

    private List<String> getRoleIdList(String userId) {
        List<UserRole> userRoles = userRoleBiz.queryList(AccountUserRoleQueryDto.builder().eqUserId(userId).build());
        List<String> roleIdList = null;
        if (CollUtil.isNotEmpty(userRoles)) {
            roleIdList = userRoles.stream().map(UserRole::getRoleId).toList();
        }
        return roleIdList;
    }

    private Map<String, List<AccountMenuViewDto>> getSonPageMap(List<AccountMenuViewDto> viewDtoList) {
        Map<String, List<AccountMenuViewDto>> sonPageMap = null;
        List<String> parentIdList = viewDtoList.stream().map(AccountMenuViewDto::getId).toList();
        List<Menu> sonPageList = menuBiz.queryList(AccountMenuQueryDto.builder().sonPageFlag(Boolean.TRUE).parentIdList(parentIdList).build());
        if (CollUtil.isNotEmpty(sonPageList)) {
            List<AccountMenuViewDto> sonPageViewList = MenuMapper.INSTANCE.entityList2ViewDtoList(sonPageList);
            sonPageMap = sonPageViewList.stream().collect(Collectors.groupingBy(AccountMenuViewDto::getParentId));
        }
        return sonPageMap;
    }

    /**
     * 初始化客户端名称
     *
     * @param viewDto 查看dto
     */
    private void initClientName(AccountMenuViewDto viewDto, Map<String, SysClient> clientMap) {
        if (CollUtil.isNotEmpty(clientMap)) {
            SysClient sysClient = clientMap.get(viewDto.getClientId());
            if (sysClient != null) {
                viewDto.setClientName(sysClient.getDeviceType());
            }
        }
    }

    /**
     * 初始化子页面列表
     *
     * @param viewDto    查看dto
     * @param sonPageMap 参数图
     */
    private void initSonPageList(AccountMenuViewDto viewDto, Map<String, List<AccountMenuViewDto>> sonPageMap) {
        if (CollUtil.isNotEmpty(sonPageMap)) {
            List<AccountMenuViewDto> tmpSonPageList = sonPageMap.get(viewDto.getId());
            if (CollUtil.isNotEmpty(tmpSonPageList)) {
                viewDto.setSonPageList(tmpSonPageList);
            }
        }
    }

    /**
     * 初始化显示列逻辑
     *
     * @param viewDto 查看dto
     */
    private void initColumnList(AccountMenuViewDto viewDto, Map<String, List<MenuColumn>> columnMap, Map<String, List<MenuColumn>> roleColumnMap) {
        if (CollUtil.isNotEmpty(columnMap)) {
            List<MenuColumn> tmpColumnList = columnMap.get(viewDto.getId());
            if (CollUtil.isNotEmpty(tmpColumnList)) {
                viewDto.setMenuColumnList(MenuColumnMapper.INSTANCE.entityList2ViewDtoList(tmpColumnList));
                //1. 如果开关开着的页面才走以下逻辑。
                if (MinRoleUploadFlag.YES.getCode().equals(viewDto.getMinRoleUploadFlag())) {
                    //2. 配置的显示列列表在最外层已经校验，如果没有配置则返回为空，则塞入全量显示列。
                    if (CollUtil.isNotEmpty(roleColumnMap)) {
                        List<MenuColumn> tmpExistMenuColumn = roleColumnMap.get(viewDto.getId());
                        //如果获取不到权限，则塞入全量显示列。
                        if (CollUtil.isNotEmpty(tmpExistMenuColumn)) {
                            List<MenuColumn> copyColumnList = new ArrayList<>(tmpColumnList);
                            copyColumnList.removeAll(tmpExistMenuColumn);
                            //如果配置了全量显示列，这里列表做减之后列表为空，需要设置一个标志，来告知最后补数据的逻辑，确实这里权限显示列列表需要返回空。
                            if (CollUtil.isNotEmpty(copyColumnList)) {
                                viewDto.setRoleColumnList(MenuColumnMapper.INSTANCE.entityList2ViewDtoList(copyColumnList));
                            } else {
                                viewDto.setAllColumnFlag(Boolean.TRUE);
                            }
                        }
                    }
                    //修补数据逻辑
                    if (CollUtil.isEmpty(viewDto.getRoleColumnList()) && !Boolean.TRUE.equals(viewDto.getAllColumnFlag())) {
                        viewDto.setRoleColumnList(MenuColumnMapper.INSTANCE.entityList2ViewDtoList(tmpColumnList));
                    }

                }
            }
        }
    }

    /**
     * 初始化按钮逻辑
     *
     * @param viewDto 查看dto
     */
    private void initButtonList(AccountMenuViewDto viewDto, Map<String, List<MenuButton>> buttonMap, Map<String, List<MenuButton>> roleButtonMap) {
        if (CollUtil.isEmpty(buttonMap)) {
            return;
        }
        // 使用targetId+clientId组合来查找MenuButton（因为MenuButton表已去除租户隔离）
        String menuButtonKey = viewDto.getTargetId() + "-" + viewDto.getClientId();
        List<MenuButton> tmpButtonList = buttonMap.get(menuButtonKey);
        if (CollUtil.isEmpty(tmpButtonList)) {
            return;
        }
        viewDto.setMenuButtonList(MenuButtonMapper.INSTANCE.entityList2ViewDtoList(tmpButtonList));
        //1. 如果开关开着的页面才走以下逻辑。
        if (MinRoleUploadFlag.YES.getCode().equals(viewDto.getMinRoleUploadFlag())) {
            //2. 配置的按钮列表在最外层已经校验，如果没有配置则返回为空，则塞入全量按钮。
            if (CollUtil.isNotEmpty(roleButtonMap)) {
                List<MenuButton> tmpExistMenuButton = roleButtonMap.get(menuButtonKey);
                viewDto.setRoleButtonList(MenuButtonMapper.INSTANCE.entityList2ViewDtoList(tmpExistMenuButton));
            }
        }
    }

    /**
     * 参数键值对
     *
     * @author WangY
     * @date 2024/10/10
     */
    private record ParamMap(Map<String, SysClient> clientMap,
                            Map<String, List<AccountMenuViewDto>> sonPageMap,
                            Map<String, List<MenuButton>> buttonMap,
                            Map<String, List<MenuButton>> roleButtonMap,
                            Map<String, List<MenuColumn>> columnMap,
                            Map<String, List<MenuColumn>> roleColumnMap) {
    }

    /**
     * 初始化列表查询结果
     *
     * @param viewDtoList 查看dto列表
     */
    private void initTreeResult(List<AccountMenuViewDto> viewDtoList) {
        if (CollUtil.isNotEmpty(viewDtoList)) {

        }
    }

    /**
     * 获取被筛选掉的父节点
     *
     * @param viewDtoList 查看dto列表
     */
    private void getParentNode(List<AccountMenuViewDto> viewDtoList) {
        if (CollUtil.isNotEmpty(viewDtoList)) {
            //所有查询结果的主键ID
            List<String> allId = viewDtoList.stream().map(AccountMenuViewDto::getId).toList();
            //所有层级节点，并用set的特性筛掉重复的层级ID
            List<String> allWholeCode = viewDtoList.stream().map(AccountMenuViewDto::getWholeCode).filter(StrUtil::isNotBlank).distinct().toList();
            //筛选层级ID
            Set<String> parentIdSet = new HashSet<>();
            List<String> allParentIdList = null;
            if (CollUtil.isNotEmpty(allWholeCode)) {
                for (String wholeCode : allWholeCode) {
                    parentIdSet.addAll(Arrays.stream(wholeCode.split(",")).filter(StrUtil::isNotBlank).distinct().toList());
                }
            }
            //数列做减，获得所有不在查询结果内的ID
            if (CollUtil.isNotEmpty(parentIdSet)) {
                allParentIdList = new ArrayList<>(parentIdSet);
                allParentIdList.removeAll(allId);
            }
            //通过做减得到的逐渐列表查询出结果，放入结果集
            if (CollUtil.isNotEmpty(allParentIdList)) {
                List<Menu> menus = menuBiz.queryList(AccountMenuQueryDto.builder().idList(allParentIdList).build());
                if (CollUtil.isNotEmpty(menus)) {
                    viewDtoList.addAll(MenuMapper.INSTANCE.entityList2ViewDtoList(menus));
                }
            }
        }
    }

    /**
     * 拼装子页面列表
     *
     * @param sonPageList 子页列表
     * @return {@link Object}
     */
    private Object getSonPageObj(List<LowerCodePageViewDto> sonPageList) {
        JSONArray array = JSONUtil.createArray();
        if (CollUtil.isNotEmpty(sonPageList)) {
            for (LowerCodePageViewDto pageViewDto : sonPageList) {
                JSONObject tmpObj = JSONUtil.createObj();
                tmpObj.set("targetId", pageViewDto.getId());
                tmpObj.set("title", pageViewDto.getName());
                tmpObj.set("component", pageViewDto.getComponent());
                tmpObj.set("configUrl", pageViewDto.getConfigUrl());
                array.add(tmpObj);
            }
        }
        return array;
    }

}
