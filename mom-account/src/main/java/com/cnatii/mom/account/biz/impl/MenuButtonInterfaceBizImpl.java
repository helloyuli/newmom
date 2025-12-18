package com.cnatii.mom.account.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.account.biz.MenuBiz;
import com.cnatii.mom.account.biz.MenuButtonInterfaceBiz;
import com.cnatii.mom.account.dao.MenuButtonInterfaceDao;
import com.cnatii.mom.account.entity.Menu;
import com.cnatii.mom.account.entity.MenuButtonInterface;
import com.cnatii.mom.account.mapper.MenuButtonInterfaceMapper;
import com.cnatii.mom.common.account.dto.add.MenuButtonInterfaceAddDto;
import com.cnatii.mom.common.account.dto.modify.MenuButtonInterfaceModifyDto;
import com.cnatii.mom.common.account.dto.query.MenuButtonInterfaceQueryDto;
import com.cnatii.mom.common.account.dto.view.MenuButtonInterfaceViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 菜单按钮接口表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-03-07
 */
@Service
public class MenuButtonInterfaceBizImpl extends ServiceImpl<MenuButtonInterfaceDao, MenuButtonInterface> implements MenuButtonInterfaceBiz {

    @Resource
    private MenuBiz menuBiz;
    private final MenuButtonInterfaceDao dao;

    @Autowired(required = false)
    public MenuButtonInterfaceBizImpl(MenuButtonInterfaceDao dao) {
        this.dao = dao;
    }


    /**
     * 新增菜单按钮接口表信息
     *
     * @param addMenuButtonInterfaceDto 新增菜单按钮接口表信息
     * @return 新增菜单按钮接口表信息
     */
    @Override
    public Boolean add(MenuButtonInterfaceAddDto addMenuButtonInterfaceDto) {
        MenuButtonInterface info = MenuButtonInterfaceMapper.INSTANCE.addDto2Entity(addMenuButtonInterfaceDto);
        if (addMenuButtonInterfaceDto.getIsAutoFillSpecial() != null && addMenuButtonInterfaceDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addMenuButtonInterfaceDto.getIsAutoFill() != null && addMenuButtonInterfaceDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setMenuButtonId(StringUtils.defaultString(info.getMenuButtonId()));
        info.setInterfaceName(StringUtils.defaultString(info.getInterfaceName()));
        info.setInterfacePath(StringUtils.defaultString(info.getInterfacePath()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增菜单按钮接口表信息
     *
     * @param addMenuButtonInterfaceDtoList 批量新增菜单按钮接口表信息
     * @return 批量新增菜单按钮接口表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<MenuButtonInterfaceAddDto> addMenuButtonInterfaceDtoList) {
        List<MenuButtonInterface> infoList = MenuButtonInterfaceMapper.INSTANCE.addDtoList2Entity(addMenuButtonInterfaceDtoList);
        if (addMenuButtonInterfaceDtoList.get(0).getIsAutoFill() != null && addMenuButtonInterfaceDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addMenuButtonInterfaceDtoList.get(0).getIsAutoFillSpecial() != null && addMenuButtonInterfaceDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (MenuButtonInterface info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setMenuButtonId(StringUtils.defaultString(info.getMenuButtonId()));
            info.setInterfaceName(StringUtils.defaultString(info.getInterfaceName()));
            info.setInterfacePath(StringUtils.defaultString(info.getInterfacePath()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新菜单按钮接口表信息
     *
     * @param modifyMenuButtonInterfaceDto 更新菜单按钮接口表信息
     * @return 更新菜单按钮接口表信息
     */
    @Override
    public Boolean update(MenuButtonInterfaceModifyDto modifyMenuButtonInterfaceDto) {
        MenuButtonInterface info = MenuButtonInterfaceMapper.INSTANCE.modifyDto2Entity(modifyMenuButtonInterfaceDto);
        if (modifyMenuButtonInterfaceDto.getIsAutoFillSpecial() != null && modifyMenuButtonInterfaceDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyMenuButtonInterfaceDto.getIsAutoFill() != null && modifyMenuButtonInterfaceDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<MenuButtonInterface> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(MenuButtonInterface::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除菜单按钮接口表信息
     *
     * @param id 菜单按钮接口表Id
     * @return 删除菜单按钮接口表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<MenuButtonInterface> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MenuButtonInterface::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询菜单按钮接口表 信息
     *
     * @param queryMenuButtonInterfaceDto 查询菜单按钮接口表dto
     * @return 菜单按钮接口表 信息
     */
    @Override
    public MenuButtonInterface queryByModel(MenuButtonInterfaceQueryDto queryMenuButtonInterfaceDto) {
        QueryWrapper<MenuButtonInterface> queryWrapper = buildQueryWrapper(queryMenuButtonInterfaceDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据菜单按钮接口表ID查询菜单按钮接口表信息
     *
     * @param id 菜单按钮接口表ID
     * @return 根据菜单按钮接口表ID查询菜单按钮接口表信息
     */
    @Override
    public MenuButtonInterface queryById(String id) {
        QueryWrapper<MenuButtonInterface> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MenuButtonInterface::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询菜单按钮接口表列表（不分页）
     *
     * @param queryMenuButtonInterfaceDto 查询菜单按钮接口表dto
     * @return 菜单按钮接口表列表
     */
    @Override
    public List<MenuButtonInterface> queryList(MenuButtonInterfaceQueryDto queryMenuButtonInterfaceDto) {

        // 1、查询菜单按钮接口表列表信息
        return dao.selectList(buildQueryWrapper(queryMenuButtonInterfaceDto));
    }

    /**
     * 通过用户ID查按钮的列表
     *
     * @param userId 用户id
     * @return {@link List}<{@link MenuButtonInterface}>
     */
    @Override
    public List<MenuButtonInterface> queryListByUserId(String userId) {
        return dao.queryInterfaceListByUserId(userId);
    }


    /**
     * 分页查询菜单按钮接口表列表
     *
     * @param queryMenuButtonInterfaceDto 查询菜单按钮接口表dto
     * @return 菜单按钮接口表列表
     */
    @Override
    public PageInfo<MenuButtonInterfaceViewDto> queryMenuButtonInterfacePage(MenuButtonInterfaceQueryDto queryMenuButtonInterfaceDto) {
        if (queryMenuButtonInterfaceDto.getIndex() != null && queryMenuButtonInterfaceDto.getSize() != null) {
            PageHelper.startPage(queryMenuButtonInterfaceDto.getIndex(), queryMenuButtonInterfaceDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询菜单按钮接口表列表信息
        List<MenuButtonInterface> infoList = dao.selectList(buildQueryWrapper(queryMenuButtonInterfaceDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<MenuButtonInterface> srcPageInfo = new PageInfo<>(infoList);

        return MenuButtonInterfaceMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 根据菜单id和用户id查询菜单按钮接口表列表
     *
     * @param userId
     * @return
     */
    @Override
    public List<String> getOpenMenuUrlByMenuIdUserId(String userId) {
        return dao.getOpenMenuUrlByMenuIdUserId(userId);
    }


    /**
     * 组装查询菜单按钮接口表条件信息
     *
     * @param queryMenuButtonInterfaceDto 查询菜单按钮接口表dto
     * @return 查询菜单按钮接口表条件
     */
    private QueryWrapper<MenuButtonInterface> buildQueryWrapper(MenuButtonInterfaceQueryDto queryMenuButtonInterfaceDto) {
        if (StringUtils.isNotBlank(queryMenuButtonInterfaceDto.getMenuId())) {
            Menu menu = menuBiz.queryById(queryMenuButtonInterfaceDto.getMenuId());
            if (menu != null) {
                queryMenuButtonInterfaceDto.setTargetId(menu.getTargetId());
                queryMenuButtonInterfaceDto.setClientId(menu.getClientId());
            }
        }

        return QueryWrapperUtil.buildQueryWrapper(queryMenuButtonInterfaceDto);
    }
}
