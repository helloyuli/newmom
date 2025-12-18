package com.cnatii.mom.account.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.account.biz.MenuBiz;
import com.cnatii.mom.account.dao.MenuDao;
import com.cnatii.mom.account.entity.Menu;
import com.cnatii.mom.account.mapper.MenuMapper;
import com.cnatii.mom.common.account.dto.add.AccountMenuAddDto;
import com.cnatii.mom.common.account.dto.modify.AccountMenuModifyDto;
import com.cnatii.mom.common.account.dto.query.AccountMenuQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountMenuViewDto;
import com.cnatii.mom.common.core.enums.BooleanEnum;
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
 * 菜单表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-11
 */
@Service
public class MenuBizImpl extends ServiceImpl<MenuDao, Menu> implements MenuBiz {

    private final MenuDao dao;

    @Autowired(required = false)
    public MenuBizImpl(MenuDao dao) {
        this.dao = dao;
    }


    /**
     * 新增菜单表信息
     *
     * @param addAccountMenuDto 新增菜单表信息
     * @return 新增菜单表信息
     */
    @Override
    public Boolean add(AccountMenuAddDto addAccountMenuDto) {
        Menu info = MenuMapper.INSTANCE.addDto2Entity(addAccountMenuDto);
        handleData(info);
        return dao.insert(info) > 0;
    }


    /**
     * 批量新增菜单表信息
     *
     * @param addAccountMenuDtoList 批量新增菜单表信息
     * @return 批量新增菜单表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<AccountMenuAddDto> addAccountMenuDtoList) {
        List<Menu> infoList = MenuMapper.INSTANCE.addDtoList2Entity(addAccountMenuDtoList);
        for (Menu info : infoList) {
            handleData(info);
        }
        VOUtil.fillCreateList(infoList);
        saveBatch(infoList);
        return true;
    }

    private static void handleData(Menu info) {
        info.setId(StringUtils.defaultString(info.getId()));
        info.setParentId(StringUtils.defaultString(info.getParentId()));
        info.setTitle(StringUtils.defaultString(info.getTitle()));
        info.setWholeCode(StringUtils.defaultString(info.getWholeCode()));
        info.setIcon(StringUtils.defaultString(info.getIcon()));
        info.setPageId(StringUtils.defaultString(info.getPageId()));
    }


    /**
     * 更新菜单表信息
     *
     * @param modifyAccountMenuDto 更新菜单表信息
     * @return 更新菜单表信息
     */
    @Override
    public Boolean update(AccountMenuModifyDto modifyAccountMenuDto) {
        Menu info = MenuMapper.INSTANCE.modifyDto2Entity(modifyAccountMenuDto);

        UpdateWrapper<Menu> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(Menu::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除菜单表信息
     *
     * @param id 菜单表Id
     * @return 删除菜单表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<Menu> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Menu::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询菜单表 信息
     *
     * @param queryAccountMenuDto 查询菜单表dto
     * @return 菜单表 信息
     */
    @Override
    public Menu queryByModel(AccountMenuQueryDto queryAccountMenuDto) {
        QueryWrapper<Menu> queryWrapper = buildQueryWrapper(queryAccountMenuDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据菜单表ID查询菜单表信息
     *
     * @param id 菜单表ID
     * @return 根据菜单表ID查询菜单表信息
     */
    @Override
    public Menu queryById(String id) {
        QueryWrapper<Menu> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Menu::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询菜单表列表（不分页）
     *
     * @param queryAccountMenuDto 查询菜单表dto
     * @return 菜单表列表
     */
    @Override
    public List<Menu> queryList(AccountMenuQueryDto queryAccountMenuDto) {

        // 1、查询菜单表列表信息
        return dao.selectList(buildQueryWrapper(queryAccountMenuDto));
    }

    /**
     * 查询删除列表
     *
     * @param queryAccountMenuDto 查询帐户菜单dto
     * @return {@link List }<{@link Menu }>
     */
    @Override
    public List<Menu> queryDeleteList(AccountMenuQueryDto queryAccountMenuDto) {
        QueryWrapper<Menu> menuQueryWrapper = buildQueryWrapper(queryAccountMenuDto);
        menuQueryWrapper.lambda().eq(Menu::getDelFlag, BooleanEnum.YES.getIntCode());
        return dao.queryDeleteList(menuQueryWrapper);
    }


    /**
     * 分页查询菜单表列表
     *
     * @param queryAccountMenuDto 查询菜单表dto
     * @return 菜单表列表
     */
    @Override
    public PageInfo<AccountMenuViewDto> queryAccountMenuPage(AccountMenuQueryDto queryAccountMenuDto) {
        if (queryAccountMenuDto.getIndex() != null && queryAccountMenuDto.getSize() != null) {
            PageHelper.startPage(queryAccountMenuDto.getIndex(), queryAccountMenuDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询菜单表列表信息
        List<Menu> infoList = dao.selectList(buildQueryWrapper(queryAccountMenuDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<Menu> srcPageInfo = new PageInfo<>(infoList);

        return MenuMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 根据菜单ID获取菜单URL
     *
     * @param userId
     * @return
     */
    @Override
    public long getMenuUrlByMenuId(String userId,Integer minRoleUploadFlag) {
        return dao.getMenuUrlByMenuId(userId,minRoleUploadFlag);
    }


    /**
     * 组装查询菜单表条件信息
     *
     * @param queryAccountMenuDto 查询菜单表dto
     * @return 查询菜单表条件
     */
    private QueryWrapper<Menu> buildQueryWrapper(AccountMenuQueryDto queryAccountMenuDto) {
        QueryWrapper<Menu> queryWrapper = QueryWrapperUtil.buildQueryWrapper(queryAccountMenuDto);
        if (StrUtil.isNotBlank(queryAccountMenuDto.getRightLikeWholeCode())) {
            queryWrapper.likeRight("whole_code", queryAccountMenuDto.getRightLikeWholeCode());
        }
        return queryWrapper;
    }
}
