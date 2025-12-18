package com.cnatii.mom.account.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.account.biz.MenuColumnBiz;
import com.cnatii.mom.account.dao.MenuColumnDao;
import com.cnatii.mom.account.entity.MenuColumn;
import com.cnatii.mom.account.mapper.MenuColumnMapper;
import com.cnatii.mom.common.account.dto.add.MenuColumnAddDto;
import com.cnatii.mom.common.account.dto.modify.MenuColumnModifyDto;
import com.cnatii.mom.common.account.dto.query.MenuColumnQueryDto;
import com.cnatii.mom.common.account.dto.view.MenuColumnViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 菜单显示列表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-03-07
 */
@Service
public class MenuColumnBizImpl extends ServiceImpl<MenuColumnDao, MenuColumn> implements MenuColumnBiz {

    private final MenuColumnDao dao;

    @Autowired(required = false)
    public MenuColumnBizImpl(MenuColumnDao dao) {
        this.dao = dao;
    }


    /**
     * 新增菜单显示列表信息
     *
     * @param addMenuColumnDto 新增菜单显示列表信息
     * @return 新增菜单显示列表信息
     */
    @Override
    public MenuColumn add(MenuColumnAddDto addMenuColumnDto) {
        MenuColumn info = MenuColumnMapper.INSTANCE.addDto2Entity(addMenuColumnDto);
        if (addMenuColumnDto.getIsAutoFillSpecial() != null && addMenuColumnDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addMenuColumnDto.getIsAutoFill() != null && addMenuColumnDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setMenuId(StringUtils.defaultString(info.getMenuId()));
        info.setColumnName(StringUtils.defaultString(info.getColumnName()));
        info.setColumnCode(StringUtils.defaultString(info.getColumnCode()));

        if (dao.insert(info) > 0) {
            return info;
        }
        return null;
    }


    /**
     * 批量新增菜单显示列表信息
     *
     * @param addMenuColumnDtoList 批量新增菜单显示列表信息
     * @return 批量新增菜单显示列表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<MenuColumnAddDto> addMenuColumnDtoList) {
        List<MenuColumn> infoList = MenuColumnMapper.INSTANCE.addDtoList2Entity(addMenuColumnDtoList);
        if (addMenuColumnDtoList.get(0).getIsAutoFill() != null && addMenuColumnDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addMenuColumnDtoList.get(0).getIsAutoFillSpecial() != null && addMenuColumnDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (MenuColumn info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setMenuId(StringUtils.defaultString(info.getMenuId()));
            info.setColumnName(StringUtils.defaultString(info.getColumnName()));
            info.setColumnCode(StringUtils.defaultString(info.getColumnCode()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新菜单显示列表信息
     *
     * @param modifyMenuColumnDto 更新菜单显示列表信息
     * @return 更新菜单显示列表信息
     */
    @Override
    public Boolean update(MenuColumnModifyDto modifyMenuColumnDto) {
        MenuColumn info = MenuColumnMapper.INSTANCE.modifyDto2Entity(modifyMenuColumnDto);
        if (modifyMenuColumnDto.getIsAutoFillSpecial() != null && modifyMenuColumnDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyMenuColumnDto.getIsAutoFill() != null && modifyMenuColumnDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<MenuColumn> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(MenuColumn::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除菜单显示列表信息
     *
     * @param id 菜单显示列表Id
     * @return 删除菜单显示列表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<MenuColumn> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MenuColumn::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询菜单显示列表 信息
     *
     * @param queryMenuColumnDto 查询菜单显示列表dto
     * @return 菜单显示列表 信息
     */
    @Override
    public MenuColumn queryByModel(MenuColumnQueryDto queryMenuColumnDto) {
        QueryWrapper<MenuColumn> queryWrapper = buildQueryWrapper(queryMenuColumnDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据菜单显示列表ID查询菜单显示列表信息
     *
     * @param id 菜单显示列表ID
     * @return 根据菜单显示列表ID查询菜单显示列表信息
     */
    @Override
    public MenuColumn queryById(String id) {
        QueryWrapper<MenuColumn> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MenuColumn::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询菜单显示列表列表（不分页）
     *
     * @param queryMenuColumnDto 查询菜单显示列表dto
     * @return 菜单显示列表列表
     */
    @Override
    public List<MenuColumn> queryList(MenuColumnQueryDto queryMenuColumnDto) {

        // 1、查询菜单显示列表列表信息
        return dao.selectList(buildQueryWrapper(queryMenuColumnDto));
    }

    /**
     * 获取删除记录
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link MenuColumn }>
     */
    @Override
    public List<MenuColumn> queryDeleteList(MenuColumnQueryDto queryDto) {
        return null;
    }


    /**
     * 分页查询菜单显示列表列表
     *
     * @param queryMenuColumnDto 查询菜单显示列表dto
     * @return 菜单显示列表列表
     */
    @Override
    public PageInfo<MenuColumnViewDto> queryMenuColumnPage(MenuColumnQueryDto queryMenuColumnDto) {
        if (queryMenuColumnDto.getIndex() != null && queryMenuColumnDto.getSize() != null) {
            PageHelper.startPage(queryMenuColumnDto.getIndex(), queryMenuColumnDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询菜单显示列表列表信息
        List<MenuColumn> infoList = dao.selectList(buildQueryWrapper(queryMenuColumnDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<MenuColumn> srcPageInfo = new PageInfo<>(infoList);

        return MenuColumnMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询菜单显示列表条件信息
     *
     * @param queryMenuColumnDto 查询菜单显示列表dto
     * @return 查询菜单显示列表条件
     */
    private QueryWrapper<MenuColumn> buildQueryWrapper(MenuColumnQueryDto queryMenuColumnDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryMenuColumnDto);
    }
}
