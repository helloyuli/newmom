package com.cnatii.mom.account.service.impl;

import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.account.biz.MenuBiz;
import com.cnatii.mom.account.biz.MenuButtonBiz;
import com.cnatii.mom.account.biz.RoleDetailBiz;
import com.cnatii.mom.account.biz.RoleDetailButtonBiz;
import com.cnatii.mom.account.entity.Menu;
import com.cnatii.mom.account.entity.MenuButton;
import com.cnatii.mom.account.entity.RoleDetail;
import com.cnatii.mom.account.entity.RoleDetailButton;
import com.cnatii.mom.account.mapper.MenuButtonMapper;
import com.cnatii.mom.account.service.MenuButtonService;
import com.cnatii.mom.account.vo.input.EasyPoiMenuButtonVo;
import com.cnatii.mom.common.account.dto.add.MenuButtonAddDto;
import com.cnatii.mom.common.account.dto.add.RoleDetailButtonAddDto;
import com.cnatii.mom.common.account.dto.modify.MenuButtonModifyDto;
import com.cnatii.mom.common.account.dto.query.AccountMenuQueryDto;
import com.cnatii.mom.common.account.dto.query.AccountRoleDetailQueryDto;
import com.cnatii.mom.common.account.dto.query.MenuButtonQueryDto;
import com.cnatii.mom.common.account.dto.query.RoleDetailButtonQueryDto;
import com.cnatii.mom.common.account.dto.view.MenuButtonViewDto;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.enums.account.Client;
import com.cnatii.mom.common.enums.account.CommonButtonType;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


/**
 * <p>
 * 菜单按钮表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-03-07
 */
@Service
public class MenuButtonServiceImpl implements MenuButtonService {

    private final MenuButtonBiz menuButtonBiz;

    private final RoleDetailBiz roleDetailBiz;

    private final RoleDetailButtonBiz roleDetailButtonBiz;

    private final MenuBiz menuBiz;

    @Autowired
    public MenuButtonServiceImpl(MenuButtonBiz menuButtonBiz, RoleDetailBiz roleDetailBiz, RoleDetailButtonBiz roleDetailButtonBiz, MenuBiz menuBiz) {
        this.menuButtonBiz = menuButtonBiz;
        this.roleDetailBiz = roleDetailBiz;
        this.roleDetailButtonBiz = roleDetailButtonBiz;
        this.menuBiz = menuBiz;
    }


    /**
     * 创建菜单按钮记录
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean create(MenuButtonAddDto addDto) {
        // 从Menu表获取targetId和clientId
        Menu menu = menuBiz.queryById(addDto.getMenuId());
        if (menu == null) {
            throw new CheckedException("菜单不存在");
        }
        addDto.setTargetId(menu.getId());
        addDto.setClientId(menu.getClientId());
        //校验添加链接的公共按钮在当前页面是否存在（使用targetId+clientId查询）
        List<MenuButton> checkList = menuButtonBiz.lambdaQuery()
                .eq(MenuButton::getTargetId, addDto.getTargetId())
                .eq(MenuButton::getClientId, addDto.getClientId())
                .eq(MenuButton::getButtonCode, addDto.getButtonCode())
                .list();
        if (CollUtil.isNotEmpty(checkList)) {
            String errMsg = checkList.stream().map(MenuButton::getButtonName).collect(Collectors.joining(","));
            throw new CheckedException("公共按钮:" + errMsg + " 在当前页面已存在");
        }
        return menuButtonBiz.add(addDto);
    }

    @Override
    public Boolean update(MenuButtonModifyDto putMenuButtonVo) {
        MenuButton menuButton = menuButtonBiz.getById(putMenuButtonVo.getId());
        if (menuButton == null) {
            throw new CheckedException("菜单按钮不存在");
        }
        menuButton.setButtonName(putMenuButtonVo.getButtonName());
        menuButton.setButtonType(putMenuButtonVo.getButtonType());
        menuButton.setRemark(putMenuButtonVo.getRemark());
        return menuButtonBiz.updateById(menuButton);
    }

    /**
     * 删除菜单按钮记录
     *
     * @param id 身份证件
     * @return {@link Boolean}
     */
    @Override
    public Boolean delete(String id) {
        //如果存在菜单按钮的关联关系，则无法删除。
        List<RoleDetailButton> roleDetailButtons = roleDetailButtonBiz.queryList(RoleDetailButtonQueryDto.builder().eqMenuButtonId(id).build());
        if (CollUtil.isNotEmpty(roleDetailButtons)) {
            throw new CheckedException("当前页面的按钮存在关联关系，请先删除对应关系在进行删除按钮的操作");
        }

        return menuButtonBiz.delete(id);
    }

    /**
     * 分页查询菜单按钮记录
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link MenuButtonViewDto}>
     */
    @Override
    public PageInfo<MenuButtonViewDto> queryPage(MenuButtonQueryDto queryDto) {

        PageInfo<MenuButtonViewDto> pageInfo = menuButtonBiz.queryMenuButtonPage(queryDto);
        if (pageInfo == null) {
            return null;
        }
        initListResult(pageInfo.getList());
        return pageInfo;
    }

    /**
     * 导入excel
     *
     * @param file 文件
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer importExcel(MultipartFile file) {
        List<EasyPoiMenuButtonVo> importList = getEasyPoiMenuButtonVos(file);
        int successCount = 0;
        for (int i = 0; i < importList.size(); i++) {
            EasyPoiMenuButtonVo easyPoiMenuButtonVo = importList.get(i);
            if (StrUtil.isBlank(easyPoiMenuButtonVo.getClientId())) {
                easyPoiMenuButtonVo.setClientId(Client.PC.getCode());
            }
            if (StrUtil.isBlank(easyPoiMenuButtonVo.getTargetId())) {
                throw new CheckedException("第" + (i + 1) + "行，targetId不能为空");
            }
            if (StrUtil.isBlank(easyPoiMenuButtonVo.getButtonCode()) || StrUtil.isBlank(easyPoiMenuButtonVo.getButtonName())) {
                throw new CheckedException("第" + (i + 1) + "行，按钮代码和按钮名称不能为空");
            }
            // 从Menu表获取targetId和clientId
            List<Menu> menuList = menuBiz.queryList(AccountMenuQueryDto.builder()
                    .clientId(easyPoiMenuButtonVo.getClientId())
                    .targetId(easyPoiMenuButtonVo.getTargetId())
                    .build());
            if (CollUtil.isEmpty(menuList)) {
                throw new CheckedException("第" + (i + 1) + "行，菜单不存在,targetId:" + easyPoiMenuButtonVo.getTargetId() + ",clientId:" + easyPoiMenuButtonVo.getClientId());
            }
            long menuButtonCount = menuButtonBiz.count(new LambdaQueryWrapper<MenuButton>()
                    .eq(MenuButton::getTargetId, easyPoiMenuButtonVo.getTargetId())
                    .eq(MenuButton::getClientId, easyPoiMenuButtonVo.getClientId())
                    .eq(MenuButton::getButtonCode, easyPoiMenuButtonVo.getButtonCode()));
            if (menuButtonCount > 0) {
                break;
            }
            MenuButton menuButton = MenuButtonMapper.INSTANCE.PoiDto2entity(easyPoiMenuButtonVo);
            menuButtonBiz.save(menuButton);
            successCount++;

            if (easyPoiMenuButtonVo.getInitRoleButten()) {
                //只能初始化当前租户的角色与按钮的关联关系
                for (Menu menu : menuList) {
                    //查询菜单与角色的信息
                    List<RoleDetail> roleDetails = roleDetailBiz.queryList(AccountRoleDetailQueryDto
                            .builder()
                            .eqMenuId(menu.getId())
                            .build());
                    List<RoleDetailButtonAddDto> saveButtonRoleList = new ArrayList<>();
                    if (CollUtil.isNotEmpty(roleDetails)) {
                        List<String> roleIdList = roleDetails.stream().map(RoleDetail::getRoleId).toList();
                        for (String tmpRoleId : roleIdList) {
                            RoleDetailButtonAddDto tmpAdd = new RoleDetailButtonAddDto();
                            tmpAdd.setRoleId(tmpRoleId);
                            tmpAdd.setMenuButtonId(menuButton.getId());
                            saveButtonRoleList.add(tmpAdd);
                        }
                    }
                    if (CollUtil.isNotEmpty(saveButtonRoleList)) {
                        roleDetailButtonBiz.batchAdd(saveButtonRoleList);
                    }
                }


            }
        }
        return successCount;
    }

    private static List<EasyPoiMenuButtonVo> getEasyPoiMenuButtonVos(MultipartFile file) {
        InputStream fileStream;
        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new CheckedException("文件损坏，无法导入");
        }
        ImportParams params = new ImportParams();
        List<EasyPoiMenuButtonVo> importList;
        try {
            importList = ExcelImportUtil.importExcel(fileStream, EasyPoiMenuButtonVo.class, params);
        } catch (Exception e) {
            throw new CheckedException("导入excel出错");
        }
        if (CollUtil.isEmpty(importList)) {
            throw new CheckedException("excel为空，无法导入");
        }
        //检查重复数据
        Map<String, Long> countMap = importList.stream()
                .collect(Collectors.groupingBy(s -> s.getButtonCode() + "-" + s.getTargetId() + "-" + s.getClientId()
                        , Collectors.counting()));
        for (Map.Entry<String, Long> entry : countMap.entrySet()) {
            if (entry.getValue() > 1) {
                throw new CheckedException("导入数据存在重复的按钮名称：" + entry.getKey());
            }
        }
        return importList;
    }


    /**
     * 初始化列表查询结果
     *
     * @param resultList 结果列表
     */
    private void initListResult(List<MenuButtonViewDto> resultList) {
        if (CollUtil.isNotEmpty(resultList)) {
            for (MenuButtonViewDto menuButtonViewDto : resultList) {
                menuButtonViewDto.setButtonTypeName(CommonButtonType.getNameByCode(menuButtonViewDto.getButtonType()));
            }
        }
    }
}
