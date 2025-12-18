package com.cnatii.mom.account.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.account.biz.RoleDetailColumnBiz;
import com.cnatii.mom.account.dao.RoleDetailColumnDao;
import com.cnatii.mom.account.entity.RoleDetailColumn;
import com.cnatii.mom.account.mapper.RoleDetailColumnMapper;
import com.cnatii.mom.common.account.dto.add.RoleDetailColumnAddDto;
import com.cnatii.mom.common.account.dto.modify.RoleDetailColumnModifyDto;
import com.cnatii.mom.common.account.dto.query.RoleDetailColumnQueryDto;
import com.cnatii.mom.common.account.dto.view.RoleDetailColumnViewDto;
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
 * 权限详情显示列表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-03-08
 */
@Service
public class RoleDetailColumnBizImpl extends ServiceImpl<RoleDetailColumnDao, RoleDetailColumn> implements RoleDetailColumnBiz {

    private final RoleDetailColumnDao dao;

    @Autowired(required = false)
    public RoleDetailColumnBizImpl(RoleDetailColumnDao dao) {
        this.dao = dao;
    }


    /**
     * 新增权限详情显示列表信息
     *
     * @param addRoleDetailColumnDto 新增权限详情显示列表信息
     * @return 新增权限详情显示列表信息
     */
    @Override
    public Boolean add(RoleDetailColumnAddDto addRoleDetailColumnDto) {
        RoleDetailColumn info = RoleDetailColumnMapper.INSTANCE.addDto2Entity(addRoleDetailColumnDto);
        if (addRoleDetailColumnDto.getIsAutoFillSpecial() != null && addRoleDetailColumnDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addRoleDetailColumnDto.getIsAutoFill() != null && addRoleDetailColumnDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setRoleId(StringUtils.defaultString(info.getRoleId()));
        info.setMenuColumnId(StringUtils.defaultString(info.getMenuColumnId()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增权限详情显示列表信息
     *
     * @param addRoleDetailColumnDtoList 批量新增权限详情显示列表信息
     * @return 批量新增权限详情显示列表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<RoleDetailColumnAddDto> addRoleDetailColumnDtoList) {
        List<RoleDetailColumn> infoList = RoleDetailColumnMapper.INSTANCE.addDtoList2Entity(addRoleDetailColumnDtoList);
        if (addRoleDetailColumnDtoList.get(0).getIsAutoFill() != null && addRoleDetailColumnDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addRoleDetailColumnDtoList.get(0).getIsAutoFillSpecial() != null && addRoleDetailColumnDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (RoleDetailColumn info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setRoleId(StringUtils.defaultString(info.getRoleId()));
            info.setMenuColumnId(StringUtils.defaultString(info.getMenuColumnId()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新权限详情显示列表信息
     *
     * @param modifyRoleDetailColumnDto 更新权限详情显示列表信息
     * @return 更新权限详情显示列表信息
     */
    @Override
    public Boolean update(RoleDetailColumnModifyDto modifyRoleDetailColumnDto) {
        RoleDetailColumn info = RoleDetailColumnMapper.INSTANCE.modifyDto2Entity(modifyRoleDetailColumnDto);
        if (modifyRoleDetailColumnDto.getIsAutoFillSpecial() != null && modifyRoleDetailColumnDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyRoleDetailColumnDto.getIsAutoFill() != null && modifyRoleDetailColumnDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<RoleDetailColumn> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(RoleDetailColumn::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除权限详情显示列表信息
     *
     * @param id 权限详情显示列表Id
     * @return 删除权限详情显示列表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<RoleDetailColumn> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(RoleDetailColumn::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询权限详情显示列表 信息
     *
     * @param queryRoleDetailColumnDto 查询权限详情显示列表dto
     * @return 权限详情显示列表 信息
     */
    @Override
    public RoleDetailColumn queryByModel(RoleDetailColumnQueryDto queryRoleDetailColumnDto) {
        QueryWrapper<RoleDetailColumn> queryWrapper = buildQueryWrapper(queryRoleDetailColumnDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据权限详情显示列表ID查询权限详情显示列表信息
     *
     * @param id 权限详情显示列表ID
     * @return 根据权限详情显示列表ID查询权限详情显示列表信息
     */
    @Override
    public RoleDetailColumn queryById(String id) {
        QueryWrapper<RoleDetailColumn> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(RoleDetailColumn::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询权限详情显示列表列表（不分页）
     *
     * @param queryRoleDetailColumnDto 查询权限详情显示列表dto
     * @return 权限详情显示列表列表
     */
    @Override
    public List<RoleDetailColumn> queryList(RoleDetailColumnQueryDto queryRoleDetailColumnDto) {

        // 1、查询权限详情显示列表列表信息
        return dao.selectList(buildQueryWrapper(queryRoleDetailColumnDto));
    }


    /**
     * 分页查询权限详情显示列表列表
     *
     * @param queryRoleDetailColumnDto 查询权限详情显示列表dto
     * @return 权限详情显示列表列表
     */
    @Override
    public PageInfo<RoleDetailColumnViewDto> queryRoleDetailColumnPage(RoleDetailColumnQueryDto queryRoleDetailColumnDto) {
        if (queryRoleDetailColumnDto.getIndex() != null && queryRoleDetailColumnDto.getSize() != null) {
            PageHelper.startPage(queryRoleDetailColumnDto.getIndex(), queryRoleDetailColumnDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询权限详情显示列表列表信息
        List<RoleDetailColumn> infoList = dao.selectList(buildQueryWrapper(queryRoleDetailColumnDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<RoleDetailColumn> srcPageInfo = new PageInfo<>(infoList);

        return RoleDetailColumnMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询权限详情显示列表条件信息
     *
     * @param queryRoleDetailColumnDto 查询权限详情显示列表dto
     * @return 查询权限详情显示列表条件
     */
    private QueryWrapper<RoleDetailColumn> buildQueryWrapper(RoleDetailColumnQueryDto queryRoleDetailColumnDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryRoleDetailColumnDto);
    }
}
