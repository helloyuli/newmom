package com.cnatii.mom.account.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.account.biz.RoleDetailButtonBiz;
import com.cnatii.mom.account.dao.RoleDetailButtonDao;
import com.cnatii.mom.account.entity.RoleDetailButton;
import com.cnatii.mom.account.mapper.RoleDetailButtonMapper;
import com.cnatii.mom.common.account.dto.add.RoleDetailButtonAddDto;
import com.cnatii.mom.common.account.dto.modify.RoleDetailButtonModifyDto;
import com.cnatii.mom.common.account.dto.query.RoleDetailButtonQueryDto;
import com.cnatii.mom.common.account.dto.view.RoleDetailButtonViewDto;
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
 * 权限详情按钮表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-03-08
 */
@Service
public class RoleDetailButtonBizImpl extends ServiceImpl<RoleDetailButtonDao, RoleDetailButton> implements RoleDetailButtonBiz {

    private final RoleDetailButtonDao dao;

    @Autowired(required = false)
    public RoleDetailButtonBizImpl(RoleDetailButtonDao dao) {
        this.dao = dao;
    }


    /**
     * 新增权限详情按钮表信息
     *
     * @param addRoleDetailButtonDto 新增权限详情按钮表信息
     * @return 新增权限详情按钮表信息
     */
    @Override
    public Boolean add(RoleDetailButtonAddDto addRoleDetailButtonDto) {
        RoleDetailButton info = RoleDetailButtonMapper.INSTANCE.addDto2Entity(addRoleDetailButtonDto);
        if (addRoleDetailButtonDto.getIsAutoFillSpecial() != null && addRoleDetailButtonDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addRoleDetailButtonDto.getIsAutoFill() != null && addRoleDetailButtonDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setRoleId(StringUtils.defaultString(info.getRoleId()));
        info.setMenuButtonId(StringUtils.defaultString(info.getMenuButtonId()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增权限详情按钮表信息
     *
     * @param addRoleDetailButtonDtoList 批量新增权限详情按钮表信息
     * @return 批量新增权限详情按钮表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<RoleDetailButtonAddDto> addRoleDetailButtonDtoList) {
        List<RoleDetailButton> infoList = RoleDetailButtonMapper.INSTANCE.addDtoList2Entity(addRoleDetailButtonDtoList);
        if (addRoleDetailButtonDtoList.get(0).getIsAutoFill() != null && addRoleDetailButtonDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addRoleDetailButtonDtoList.get(0).getIsAutoFillSpecial() != null && addRoleDetailButtonDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (RoleDetailButton info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setRoleId(StringUtils.defaultString(info.getRoleId()));
            info.setMenuButtonId(StringUtils.defaultString(info.getMenuButtonId()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新权限详情按钮表信息
     *
     * @param modifyRoleDetailButtonDto 更新权限详情按钮表信息
     * @return 更新权限详情按钮表信息
     */
    @Override
    public Boolean update(RoleDetailButtonModifyDto modifyRoleDetailButtonDto) {
        RoleDetailButton info = RoleDetailButtonMapper.INSTANCE.modifyDto2Entity(modifyRoleDetailButtonDto);
        if (modifyRoleDetailButtonDto.getIsAutoFillSpecial() != null && modifyRoleDetailButtonDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyRoleDetailButtonDto.getIsAutoFill() != null && modifyRoleDetailButtonDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<RoleDetailButton> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(RoleDetailButton::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除权限详情按钮表信息
     *
     * @param id 权限详情按钮表Id
     * @return 删除权限详情按钮表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<RoleDetailButton> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(RoleDetailButton::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询权限详情按钮表 信息
     *
     * @param queryRoleDetailButtonDto 查询权限详情按钮表dto
     * @return 权限详情按钮表 信息
     */
    @Override
    public RoleDetailButton queryByModel(RoleDetailButtonQueryDto queryRoleDetailButtonDto) {
        QueryWrapper<RoleDetailButton> queryWrapper = buildQueryWrapper(queryRoleDetailButtonDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据权限详情按钮表ID查询权限详情按钮表信息
     *
     * @param id 权限详情按钮表ID
     * @return 根据权限详情按钮表ID查询权限详情按钮表信息
     */
    @Override
    public RoleDetailButton queryById(String id) {
        QueryWrapper<RoleDetailButton> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(RoleDetailButton::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询权限详情按钮表列表（不分页）
     *
     * @param queryRoleDetailButtonDto 查询权限详情按钮表dto
     * @return 权限详情按钮表列表
     */
    @Override
    public List<RoleDetailButton> queryList(RoleDetailButtonQueryDto queryRoleDetailButtonDto) {

        // 1、查询权限详情按钮表列表信息
        return dao.selectList(buildQueryWrapper(queryRoleDetailButtonDto));
    }


    /**
     * 分页查询权限详情按钮表列表
     *
     * @param queryRoleDetailButtonDto 查询权限详情按钮表dto
     * @return 权限详情按钮表列表
     */
    @Override
    public PageInfo<RoleDetailButtonViewDto> queryRoleDetailButtonPage(RoleDetailButtonQueryDto queryRoleDetailButtonDto) {
        if (queryRoleDetailButtonDto.getIndex() != null && queryRoleDetailButtonDto.getSize() != null) {
            PageHelper.startPage(queryRoleDetailButtonDto.getIndex(), queryRoleDetailButtonDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询权限详情按钮表列表信息
        List<RoleDetailButton> infoList = dao.selectList(buildQueryWrapper(queryRoleDetailButtonDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<RoleDetailButton> srcPageInfo = new PageInfo<>(infoList);

        return RoleDetailButtonMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询权限详情按钮表条件信息
     *
     * @param queryRoleDetailButtonDto 查询权限详情按钮表dto
     * @return 查询权限详情按钮表条件
     */
    private QueryWrapper<RoleDetailButton> buildQueryWrapper(RoleDetailButtonQueryDto queryRoleDetailButtonDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryRoleDetailButtonDto);
    }
}
