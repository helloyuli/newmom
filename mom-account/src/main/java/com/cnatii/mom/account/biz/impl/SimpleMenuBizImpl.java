package com.cnatii.mom.account.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.account.biz.SimpleMenuBiz;
import com.cnatii.mom.account.dao.SimpleMenuDao;
import com.cnatii.mom.account.entity.SimpleMenu;
import com.cnatii.mom.account.mapper.SimpleMenuMapper;
import com.cnatii.mom.common.account.dto.add.SimpleMenuAddDto;
import com.cnatii.mom.common.account.dto.modify.SimpleMenuModifyDto;
import com.cnatii.mom.common.account.dto.query.SimpleMenuQueryDto;
import com.cnatii.mom.common.account.dto.view.SimpleMenuViewDto;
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
 * 快捷菜单表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-09-09
 */
@Service
public class SimpleMenuBizImpl extends ServiceImpl<SimpleMenuDao, SimpleMenu> implements SimpleMenuBiz {

    private final SimpleMenuDao dao;

    @Autowired(required = false)
    public SimpleMenuBizImpl(SimpleMenuDao dao) {
        this.dao = dao;
    }


    /**
     * 新增快捷菜单表信息
     *
     * @param addSimpleMenuDto 新增快捷菜单表信息
     * @return 新增快捷菜单表信息
     */
    @Override
    public Boolean add(SimpleMenuAddDto addSimpleMenuDto) {
        SimpleMenu info = SimpleMenuMapper.INSTANCE.addDto2Entity(addSimpleMenuDto);
        if (addSimpleMenuDto.getIsAutoFillSpecial() != null && addSimpleMenuDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addSimpleMenuDto.getIsAutoFill() != null && addSimpleMenuDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setUserId(StringUtils.defaultString(info.getUserId()));
        info.setMenuId(StringUtils.defaultString(info.getMenuId()));
        info.setTargetId(StringUtils.defaultString(info.getTargetId()));
        info.setTitle(StringUtils.defaultString(info.getTitle()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增快捷菜单表信息
     *
     * @param addSimpleMenuDtoList 批量新增快捷菜单表信息
     * @return 批量新增快捷菜单表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<SimpleMenuAddDto> addSimpleMenuDtoList) {
        List<SimpleMenu> infoList = SimpleMenuMapper.INSTANCE.addDtoList2Entity(addSimpleMenuDtoList);
        if (addSimpleMenuDtoList.get(0).getIsAutoFill() != null && addSimpleMenuDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addSimpleMenuDtoList.get(0).getIsAutoFillSpecial() != null && addSimpleMenuDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (SimpleMenu info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setUserId(StringUtils.defaultString(info.getUserId()));
            info.setMenuId(StringUtils.defaultString(info.getMenuId()));
            info.setTargetId(StringUtils.defaultString(info.getTargetId()));
            info.setTitle(StringUtils.defaultString(info.getTitle()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新快捷菜单表信息
     *
     * @param modifySimpleMenuDto 更新快捷菜单表信息
     * @return 更新快捷菜单表信息
     */
    @Override
    public Boolean update(SimpleMenuModifyDto modifySimpleMenuDto) {
        SimpleMenu info = SimpleMenuMapper.INSTANCE.modifyDto2Entity(modifySimpleMenuDto);
        if (modifySimpleMenuDto.getIsAutoFillSpecial() != null && modifySimpleMenuDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifySimpleMenuDto.getIsAutoFill() != null && modifySimpleMenuDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<SimpleMenu> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(SimpleMenu::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除快捷菜单表信息
     *
     * @param id 快捷菜单表Id
     * @return 删除快捷菜单表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<SimpleMenu> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SimpleMenu::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询快捷菜单表 信息
     *
     * @param querySimpleMenuDto 查询快捷菜单表dto
     * @return 快捷菜单表 信息
     */
    @Override
    public SimpleMenu queryByModel(SimpleMenuQueryDto querySimpleMenuDto) {
        QueryWrapper<SimpleMenu> queryWrapper = buildQueryWrapper(querySimpleMenuDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据快捷菜单表ID查询快捷菜单表信息
     *
     * @param id 快捷菜单表ID
     * @return 根据快捷菜单表ID查询快捷菜单表信息
     */
    @Override
    public SimpleMenu queryById(String id) {
        QueryWrapper<SimpleMenu> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SimpleMenu::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询快捷菜单表列表（不分页）
     *
     * @param querySimpleMenuDto 查询快捷菜单表dto
     * @return 快捷菜单表列表
     */
    @Override
    public List<SimpleMenu> queryList(SimpleMenuQueryDto querySimpleMenuDto) {

        // 1、查询快捷菜单表列表信息
        return dao.selectList(buildQueryWrapper(querySimpleMenuDto));
    }


    /**
     * 分页查询快捷菜单表列表
     *
     * @param querySimpleMenuDto 查询快捷菜单表dto
     * @return 快捷菜单表列表
     */
    @Override
    public PageInfo<SimpleMenuViewDto> querySimpleMenuPage(SimpleMenuQueryDto querySimpleMenuDto) {
        if (querySimpleMenuDto.getIndex() != null && querySimpleMenuDto.getSize() != null) {
            PageHelper.startPage(querySimpleMenuDto.getIndex(), querySimpleMenuDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询快捷菜单表列表信息
        List<SimpleMenu> infoList = dao.selectList(buildQueryWrapper(querySimpleMenuDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<SimpleMenu> srcPageInfo = new PageInfo<>(infoList);

        return SimpleMenuMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询快捷菜单表条件信息
     *
     * @param querySimpleMenuDto 查询快捷菜单表dto
     * @return 查询快捷菜单表条件
     */
    private QueryWrapper<SimpleMenu> buildQueryWrapper(SimpleMenuQueryDto querySimpleMenuDto) {


        return QueryWrapperUtil.buildQueryWrapper(querySimpleMenuDto);
    }
}
