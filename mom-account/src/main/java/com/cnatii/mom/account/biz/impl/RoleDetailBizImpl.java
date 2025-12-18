package com.cnatii.mom.account.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.account.biz.RoleDetailBiz;
import com.cnatii.mom.account.dao.RoleDetailDao;
import com.cnatii.mom.account.entity.RoleDetail;
import com.cnatii.mom.account.mapper.RoleDetailMapper;
import com.cnatii.mom.common.account.dto.add.AccountRoleDetailAddDto;
import com.cnatii.mom.common.account.dto.modify.AccountRoleDetailModifyDto;
import com.cnatii.mom.common.account.dto.query.AccountRoleDetailQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountRoleDetailViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 角色权限明细表 服务实现类
 * </p>
 *
 * @author liyang
 * @since 2023-09-16
 */
@Service
public class RoleDetailBizImpl extends ServiceImpl<RoleDetailDao, RoleDetail> implements RoleDetailBiz {

    private final RoleDetailDao dao;

    @Autowired(required = false)
    public RoleDetailBizImpl(RoleDetailDao dao) {
        this.dao = dao;
    }


    /**
     * 新增角色权限明细表信息
     *
     * @param addAccountRoleDetailDto 新增角色权限明细表信息
     * @return 新增角色权限明细表信息
     */
    @Override
    public Boolean add(AccountRoleDetailAddDto addAccountRoleDetailDto) {
        RoleDetail info = RoleDetailMapper.INSTANCE.addDto2Entity(addAccountRoleDetailDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setRoleId(StringUtils.defaultString(info.getRoleId()));
        info.setMenuId(StringUtils.defaultString(info.getMenuId()));
        info.setActionId(StringUtils.defaultString(info.getActionId()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增角色权限明细表信息
     *
     * @param addAccountRoleDetailDtoList 批量新增角色权限明细表信息
     * @return 批量新增角色权限明细表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<AccountRoleDetailAddDto> addAccountRoleDetailDtoList) {
        List<RoleDetail> infoList = RoleDetailMapper.INSTANCE.addDtoList2Entity(addAccountRoleDetailDtoList);

        int size = infoList.size();
        int count = 0;
        for (RoleDetail info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setRoleId(StringUtils.defaultString(info.getRoleId()));
            info.setMenuId(StringUtils.defaultString(info.getMenuId()));
            info.setActionId(StringUtils.defaultString(info.getActionId()));

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新角色权限明细表信息
     *
     * @param modifyAccountRoleDetailDto 更新角色权限明细表信息
     * @return 更新角色权限明细表信息
     */
    @Override
    public Boolean update(AccountRoleDetailModifyDto modifyAccountRoleDetailDto) {
        RoleDetail info = RoleDetailMapper.INSTANCE.modifyDto2Entity(modifyAccountRoleDetailDto);

        UpdateWrapper<RoleDetail> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(RoleDetail::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除角色权限明细表信息
     *
     * @param id 角色权限明细表Id
     * @return 删除角色权限明细表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<RoleDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(RoleDetail::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询角色权限明细表 信息
     *
     * @param queryAccountRoleDetailDto 查询角色权限明细表dto
     * @return 角色权限明细表 信息
     */
    @Override
    public RoleDetail queryByModel(AccountRoleDetailQueryDto queryAccountRoleDetailDto) {
        QueryWrapper<RoleDetail> queryWrapper = buildQueryWrapper(queryAccountRoleDetailDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据角色权限明细表ID查询角色权限明细表信息
     *
     * @param id 角色权限明细表ID
     * @return 根据角色权限明细表ID查询角色权限明细表信息
     */
    @Override
    public RoleDetail queryById(String id) {
        QueryWrapper<RoleDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(RoleDetail::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询角色权限明细表列表（不分页）
     *
     * @param queryAccountRoleDetailDto 查询角色权限明细表dto
     * @return 角色权限明细表列表
     */
    @Override
    public List<RoleDetail> queryList(AccountRoleDetailQueryDto queryAccountRoleDetailDto) {

        // 1、查询角色权限明细表列表信息
        return dao.selectList(buildQueryWrapper(queryAccountRoleDetailDto));
    }



    /**
     * 分页查询角色权限明细表列表
     *
     * @param queryAccountRoleDetailDto 查询角色权限明细表dto
     * @return 角色权限明细表列表
     */
    @Override
    public PageInfo<AccountRoleDetailViewDto> queryAccountRoleDetailPage(AccountRoleDetailQueryDto queryAccountRoleDetailDto) {
        if (queryAccountRoleDetailDto.getIndex() != null && queryAccountRoleDetailDto.getSize() != null) {
            PageHelper.startPage(queryAccountRoleDetailDto.getIndex(), queryAccountRoleDetailDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询角色权限明细表列表信息
        List<RoleDetail> infoList = dao.selectList(buildQueryWrapper(queryAccountRoleDetailDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<RoleDetail> srcPageInfo = new PageInfo<>(infoList);

        return RoleDetailMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询角色权限明细表条件信息
     *
     * @param queryAccountRoleDetailDto 查询角色权限明细表dto
     * @return 查询角色权限明细表条件
     */
    private QueryWrapper<RoleDetail> buildQueryWrapper(AccountRoleDetailQueryDto queryAccountRoleDetailDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryAccountRoleDetailDto);
    }
}
