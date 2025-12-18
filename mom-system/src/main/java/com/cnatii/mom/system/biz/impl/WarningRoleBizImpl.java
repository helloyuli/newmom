package com.cnatii.mom.system.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.system.dto.add.WarningRoleAddDto;
import com.cnatii.mom.common.system.dto.modify.WarningRoleModifyDto;
import com.cnatii.mom.common.system.dto.query.WarningRoleQueryDto;
import com.cnatii.mom.common.system.dto.view.WarningRoleViewDto;
import com.cnatii.mom.system.biz.WarningRoleBiz;
import com.cnatii.mom.system.dao.WarningRoleDao;
import com.cnatii.mom.system.entity.WarningRole;
import com.cnatii.mom.system.mapper.WarningRoleMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import cn.hutool.core.collection.CollUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 消息预警规则表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-08-05
 */
@Service
public class WarningRoleBizImpl extends ServiceImpl<WarningRoleDao, WarningRole> implements WarningRoleBiz {

    private final WarningRoleDao dao;

    @Autowired(required = false)
    public WarningRoleBizImpl(WarningRoleDao dao) {
        this.dao = dao;
    }


    /**
     * 新增消息预警规则表信息
     *
     * @param addWarningRoleDto 新增消息预警规则表信息
     * @return 新增消息预警规则表信息
     */
    @Override
    public Boolean add(WarningRoleAddDto addWarningRoleDto) {
        WarningRole info = WarningRoleMapper.INSTANCE.addDto2Entity(addWarningRoleDto);
        if (addWarningRoleDto.getIsAutoFillSpecial() != null && addWarningRoleDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addWarningRoleDto.getIsAutoFill() != null && addWarningRoleDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setRoleCode(StringUtils.defaultString(info.getRoleCode()));
        info.setRoleName(StringUtils.defaultString(info.getRoleName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增消息预警规则表信息
     *
     * @param addWarningRoleDtoList 批量新增消息预警规则表信息
     * @return 批量新增消息预警规则表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<WarningRoleAddDto> addWarningRoleDtoList) {
        List<WarningRole> infoList = WarningRoleMapper.INSTANCE.addDtoList2Entity(addWarningRoleDtoList);
        if (addWarningRoleDtoList.get(0).getIsAutoFill() != null && addWarningRoleDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addWarningRoleDtoList.get(0).getIsAutoFillSpecial() != null && addWarningRoleDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (WarningRole info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setRoleCode(StringUtils.defaultString(info.getRoleCode()));
            info.setRoleName(StringUtils.defaultString(info.getRoleName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新消息预警规则表信息
     *
     * @param modifyWarningRoleDto 更新消息预警规则表信息
     * @return 更新消息预警规则表信息
     */
    @Override
    public Boolean update(WarningRoleModifyDto modifyWarningRoleDto) {
        WarningRole info = WarningRoleMapper.INSTANCE.modifyDto2Entity(modifyWarningRoleDto);
        if (modifyWarningRoleDto.getIsAutoFillSpecial() != null && modifyWarningRoleDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyWarningRoleDto.getIsAutoFill() != null && modifyWarningRoleDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<WarningRole> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(WarningRole::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除消息预警规则表信息
     *
     * @param id 消息预警规则表Id
     * @return 删除消息预警规则表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<WarningRole> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(WarningRole::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询消息预警规则表 信息
     *
     * @param queryWarningRoleDto 查询消息预警规则表dto
     * @return 消息预警规则表 信息
     */
    @Override
    public WarningRole queryByModel(WarningRoleQueryDto queryWarningRoleDto) {
        QueryWrapper<WarningRole> queryWrapper = buildQueryWrapper(queryWarningRoleDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据消息预警规则表ID查询消息预警规则表信息
     *
     * @param id 消息预警规则表ID
     * @return 根据消息预警规则表ID查询消息预警规则表信息
     */
    @Override
    public WarningRole queryById(String id) {
        QueryWrapper<WarningRole> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(WarningRole::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询消息预警规则表列表（不分页）
     *
     * @param queryWarningRoleDto 查询消息预警规则表dto
     * @return 消息预警规则表列表
     */
    @Override
    public List<WarningRole> queryList(WarningRoleQueryDto queryWarningRoleDto) {

        // 1、查询消息预警规则表列表信息
        return dao.selectList(buildQueryWrapper(queryWarningRoleDto));
    }


    /**
     * 分页查询消息预警规则表列表
     *
     * @param queryWarningRoleDto 查询消息预警规则表dto
     * @return 消息预警规则表列表
     */
    @Override
    public PageInfo<WarningRoleViewDto> queryWarningRolePage(WarningRoleQueryDto queryWarningRoleDto) {
        if (queryWarningRoleDto.getIndex() != null && queryWarningRoleDto.getSize() != null) {
            PageHelper.startPage(queryWarningRoleDto.getIndex(), queryWarningRoleDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询消息预警规则表列表信息
        List<WarningRole> infoList = dao.selectList(buildQueryWrapper(queryWarningRoleDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<WarningRole> srcPageInfo = new PageInfo<>(infoList);

        return WarningRoleMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<WarningRole> buildQueryWrapper(WarningRoleQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
