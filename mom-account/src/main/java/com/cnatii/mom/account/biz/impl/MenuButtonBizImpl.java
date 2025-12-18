package com.cnatii.mom.account.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.account.biz.MenuBiz;
import com.cnatii.mom.account.biz.MenuButtonBiz;
import com.cnatii.mom.account.dao.MenuButtonDao;
import com.cnatii.mom.account.entity.Menu;
import com.cnatii.mom.account.entity.MenuButton;
import com.cnatii.mom.account.mapper.MenuButtonMapper;
import com.cnatii.mom.common.account.dto.add.MenuButtonAddDto;
import com.cnatii.mom.common.account.dto.modify.MenuButtonModifyDto;
import com.cnatii.mom.common.account.dto.query.MenuButtonQueryDto;
import com.cnatii.mom.common.account.dto.view.MenuButtonViewDto;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 菜单按钮表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-03-07
 */
@Service
public class MenuButtonBizImpl extends ServiceImpl<MenuButtonDao, MenuButton> implements MenuButtonBiz {

    private final MenuButtonDao dao;
    @Resource
    private MenuBiz menuBiz;

    @Autowired(required = false)
    public MenuButtonBizImpl(MenuButtonDao dao) {
        this.dao = dao;
    }


    /**
     * 新增菜单按钮表信息
     *
     * @param addMenuButtonDto 新增菜单按钮表信息
     * @return 新增菜单按钮表信息
     */
    @Override
    public Boolean add(MenuButtonAddDto addMenuButtonDto) {
        MenuButton info = MenuButtonMapper.INSTANCE.addDto2Entity(addMenuButtonDto);
        if (addMenuButtonDto.getIsAutoFillSpecial() != null && addMenuButtonDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addMenuButtonDto.getIsAutoFill() != null && addMenuButtonDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setButtonCode(StringUtils.defaultString(info.getButtonCode()));
        info.setButtonName(StringUtils.defaultString(info.getButtonName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增菜单按钮表信息
     *
     * @param addMenuButtonDtoList 批量新增菜单按钮表信息
     * @return 批量新增菜单按钮表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<MenuButton> batchAdd(List<MenuButtonAddDto> addMenuButtonDtoList) {
        List<MenuButton> infoList = MenuButtonMapper.INSTANCE.addDtoList2Entity(addMenuButtonDtoList);
        if (addMenuButtonDtoList.get(0).getIsAutoFill() != null && addMenuButtonDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addMenuButtonDtoList.get(0).getIsAutoFillSpecial() != null && addMenuButtonDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (MenuButton info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setButtonCode(StringUtils.defaultString(info.getButtonCode()));
            info.setButtonName(StringUtils.defaultString(info.getButtonName()));

        }

        if (this.saveBatch(infoList)) {
            return infoList;
        }

        return new ArrayList<>();
    }


    /**
     * 更新菜单按钮表信息
     *
     * @param modifyMenuButtonDto 更新菜单按钮表信息
     * @return 更新菜单按钮表信息
     */
    @Override
    public Boolean update(MenuButtonModifyDto modifyMenuButtonDto) {
        MenuButton info = MenuButtonMapper.INSTANCE.modifyDto2Entity(modifyMenuButtonDto);
        if (modifyMenuButtonDto.getIsAutoFillSpecial() != null && modifyMenuButtonDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyMenuButtonDto.getIsAutoFill() != null && modifyMenuButtonDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<MenuButton> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(MenuButton::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除菜单按钮表信息
     *
     * @param id 菜单按钮表Id
     * @return 删除菜单按钮表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<MenuButton> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MenuButton::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询菜单按钮表 信息
     *
     * @param queryMenuButtonDto 查询菜单按钮表dto
     * @return 菜单按钮表 信息
     */
    @Override
    public MenuButton queryByModel(MenuButtonQueryDto queryMenuButtonDto) {
        QueryWrapper<MenuButton> queryWrapper = buildQueryWrapper(queryMenuButtonDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据菜单按钮表ID查询菜单按钮表信息
     *
     * @param id 菜单按钮表ID
     * @return 根据菜单按钮表ID查询菜单按钮表信息
     */
    @Override
    public MenuButton queryById(String id) {
        QueryWrapper<MenuButton> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MenuButton::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询菜单按钮表列表（不分页）
     *
     * @param queryMenuButtonDto 查询菜单按钮表dto
     * @return 菜单按钮表列表
     */
    @Override
    public List<MenuButton> queryList(MenuButtonQueryDto queryMenuButtonDto) {

        // 1、查询菜单按钮表列表信息
        return dao.selectList(buildQueryWrapper(queryMenuButtonDto));
    }

    /**
     * 查询菜单按钮删除列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link MenuButton }>
     */
    @Override
    public List<MenuButton> queryDeleteList(MenuButtonQueryDto queryDto) {
        QueryWrapper<MenuButton> menuButtonQueryWrapper = buildQueryWrapper(queryDto);
        menuButtonQueryWrapper.lambda().eq(MenuButton::getDelFlag, BooleanEnum.YES.getCode());
        return dao.queryDeleteList(menuButtonQueryWrapper);
    }


    /**
     * 分页查询菜单按钮表列表
     *
     * @param queryMenuButtonDto 查询菜单按钮表dto
     * @return 菜单按钮表列表
     */
    @Override
    public PageInfo<MenuButtonViewDto> queryMenuButtonPage(MenuButtonQueryDto queryMenuButtonDto) {
        if (queryMenuButtonDto.getIndex() != null && queryMenuButtonDto.getSize() != null) {
            PageHelper.startPage(queryMenuButtonDto.getIndex(), queryMenuButtonDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询菜单按钮表列表信息
        List<MenuButton> infoList = dao.selectList(buildQueryWrapper(queryMenuButtonDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<MenuButton> srcPageInfo = new PageInfo<>(infoList);

        return MenuButtonMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询菜单按钮表条件信息
     *
     * @param queryMenuButtonDto 查询菜单按钮表dto
     * @return 查询菜单按钮表条件
     */
    private QueryWrapper<MenuButton> buildQueryWrapper(MenuButtonQueryDto queryMenuButtonDto) {
        if (StringUtils.isNotBlank(queryMenuButtonDto.getMenuId())) {
            Menu menu = menuBiz.queryById(queryMenuButtonDto.getMenuId());
            if (menu != null) {
                queryMenuButtonDto.setTargetId(menu.getTargetId());
                queryMenuButtonDto.setClientId(menu.getClientId());
            }
        }
        return QueryWrapperUtil.buildQueryWrapper(queryMenuButtonDto);
    }
}
