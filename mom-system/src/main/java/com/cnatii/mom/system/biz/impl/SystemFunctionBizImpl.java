package com.cnatii.mom.system.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.system.dto.add.SystemFunctionAddDto;
import com.cnatii.mom.common.system.dto.modify.SystemFunctionModifyDto;
import com.cnatii.mom.common.system.dto.query.SystemFunctionQueryDto;
import com.cnatii.mom.common.system.dto.view.SystemFunctionViewDto;
import com.cnatii.mom.system.biz.SystemFunctionBiz;
import com.cnatii.mom.system.dao.SystemFunctionDao;
import com.cnatii.mom.system.entity.SystemFunction;
import com.cnatii.mom.system.mapper.SystemFunctionMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author zhuangwj
 * @since 2024-12-16
 */
@Service
public class SystemFunctionBizImpl extends ServiceImpl<SystemFunctionDao, SystemFunction> implements SystemFunctionBiz {

    private final SystemFunctionDao dao;

    @Autowired(required = false)
    public SystemFunctionBizImpl(SystemFunctionDao dao) {
        this.dao = dao;
    }


    /**
     * 新增信息
     *
     * @param addSystemFunctionDto 新增信息
     * @return 新增信息
     */
    @Override
    public Boolean add(SystemFunctionAddDto addSystemFunctionDto) {
        SystemFunction info = SystemFunctionMapper.INSTANCE.addDto2Entity(addSystemFunctionDto);
        if (addSystemFunctionDto.getIsAutoFillSpecial() != null && addSystemFunctionDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addSystemFunctionDto.getIsAutoFill() != null && addSystemFunctionDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setFunctionPath(StringUtils.defaultString(info.getFunctionPath()));
        info.setFunctionName(StringUtils.defaultString(info.getFunctionName()));
        info.setModuleType(StringUtils.defaultString(info.getModuleType()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增信息
     *
     * @param addSystemFunctionDtoList 批量新增信息
     * @return 批量新增信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<SystemFunctionAddDto> addSystemFunctionDtoList) {
        List<SystemFunction> infoList = SystemFunctionMapper.INSTANCE.addDtoList2Entity(addSystemFunctionDtoList);
        if (addSystemFunctionDtoList.get(0).getIsAutoFill() != null && addSystemFunctionDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addSystemFunctionDtoList.get(0).getIsAutoFillSpecial() != null && addSystemFunctionDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (SystemFunction info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setFunctionPath(StringUtils.defaultString(info.getFunctionPath()));
            info.setFunctionName(StringUtils.defaultString(info.getFunctionName()));
            info.setModuleType(StringUtils.defaultString(info.getModuleType()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新信息
     *
     * @param modifySystemFunctionDto 更新信息
     * @return 更新信息
     */
    @Override
    public Boolean update(SystemFunctionModifyDto modifySystemFunctionDto) {
        SystemFunction info = SystemFunctionMapper.INSTANCE.modifyDto2Entity(modifySystemFunctionDto);
        if (modifySystemFunctionDto.getIsAutoFillSpecial() != null && modifySystemFunctionDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifySystemFunctionDto.getIsAutoFill() != null && modifySystemFunctionDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<SystemFunction> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(SystemFunction::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除信息
     *
     * @param id Id
     * @return 删除信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<SystemFunction> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SystemFunction::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询 信息
     *
     * @param querySystemFunctionDto 查询dto
     * @return 信息
     */
    @Override
    public SystemFunction queryByModel(SystemFunctionQueryDto querySystemFunctionDto) {
        QueryWrapper<SystemFunction> queryWrapper = buildQueryWrapper(querySystemFunctionDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据ID查询信息
     *
     * @param id ID
     * @return 根据ID查询信息
     */
    @Override
    public SystemFunction queryById(String id) {
        QueryWrapper<SystemFunction> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SystemFunction::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询列表（不分页）
     *
     * @param querySystemFunctionDto 查询dto
     * @return 列表
     */
    @Override
    public List<SystemFunction> queryList(SystemFunctionQueryDto querySystemFunctionDto) {

        // 1、查询列表信息
        return dao.selectList(buildQueryWrapper(querySystemFunctionDto));
    }


    /**
     * 分页查询列表
     *
     * @param querySystemFunctionDto 查询dto
     * @return 列表
     */
    @Override
    public PageInfo<SystemFunctionViewDto> querySystemFunctionPage(SystemFunctionQueryDto querySystemFunctionDto) {
        if (querySystemFunctionDto.getIndex() != null && querySystemFunctionDto.getSize() != null) {
            PageHelper.startPage(querySystemFunctionDto.getIndex(), querySystemFunctionDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询列表信息
        List<SystemFunction> infoList = dao.selectList(buildQueryWrapper(querySystemFunctionDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<SystemFunction> srcPageInfo = new PageInfo<>(infoList);

        return SystemFunctionMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询条件信息
     *
     * @param querySystemFunctionDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<SystemFunction> buildQueryWrapper(SystemFunctionQueryDto querySystemFunctionDto) {
        return QueryWrapperUtil.buildQueryWrapper(querySystemFunctionDto);
    }
}
