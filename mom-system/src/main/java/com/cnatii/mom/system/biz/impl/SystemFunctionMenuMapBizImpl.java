package com.cnatii.mom.system.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.system.dto.add.SystemFunctionMenuMapAddDto;
import com.cnatii.mom.common.system.dto.modify.SystemFunctionMenuMapModifyDto;
import com.cnatii.mom.common.system.dto.query.SystemFunctionMenuMapQueryDto;
import com.cnatii.mom.common.system.dto.view.SystemFunctionMenuMapViewDto;
import com.cnatii.mom.system.biz.SystemFunctionMenuMapBiz;
import com.cnatii.mom.system.dao.SystemFunctionMenuMapDao;
import com.cnatii.mom.system.entity.SystemFunctionMenuMap;
import com.cnatii.mom.system.mapper.SystemFunctionMenuMapMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 功能菜单映射 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-12-26
 */
@Service
public class SystemFunctionMenuMapBizImpl extends ServiceImpl<SystemFunctionMenuMapDao, SystemFunctionMenuMap> implements SystemFunctionMenuMapBiz {

    private final SystemFunctionMenuMapDao dao;

    @Autowired(required = false)
    public SystemFunctionMenuMapBizImpl(SystemFunctionMenuMapDao dao) {
        this.dao = dao;
    }


    /**
     * 新增功能菜单映射信息
     *
     * @param addSystemFunctionMenuMapDto 新增功能菜单映射信息
     * @return 新增功能菜单映射信息
     */
    @Override
    public Boolean add(SystemFunctionMenuMapAddDto addSystemFunctionMenuMapDto) {
        SystemFunctionMenuMap info = SystemFunctionMenuMapMapper.INSTANCE.addDto2Entity(addSystemFunctionMenuMapDto);
        if (addSystemFunctionMenuMapDto.getIsAutoFillSpecial() != null && addSystemFunctionMenuMapDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addSystemFunctionMenuMapDto.getIsAutoFill() != null && addSystemFunctionMenuMapDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setFunctionId(StringUtils.defaultString(info.getFunctionId()));
        info.setFunctionPath(StringUtils.defaultString(info.getFunctionPath()));
        info.setMenuCode(StringUtils.defaultString(info.getMenuCode()));
        info.setMenuName(StringUtils.defaultString(info.getMenuName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增功能菜单映射信息
     *
     * @param addSystemFunctionMenuMapDtoList 批量新增功能菜单映射信息
     * @return 批量新增功能菜单映射信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<SystemFunctionMenuMapAddDto> addSystemFunctionMenuMapDtoList) {
        List<SystemFunctionMenuMap> infoList = SystemFunctionMenuMapMapper.INSTANCE.addDtoList2Entity(addSystemFunctionMenuMapDtoList);
        if (addSystemFunctionMenuMapDtoList.get(0).getIsAutoFill() != null && addSystemFunctionMenuMapDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addSystemFunctionMenuMapDtoList.get(0).getIsAutoFillSpecial() != null && addSystemFunctionMenuMapDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (SystemFunctionMenuMap info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setFunctionId(StringUtils.defaultString(info.getFunctionId()));
            info.setFunctionPath(StringUtils.defaultString(info.getFunctionPath()));
            info.setMenuCode(StringUtils.defaultString(info.getMenuCode()));
            info.setMenuName(StringUtils.defaultString(info.getMenuName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新功能菜单映射信息
     *
     * @param modifySystemFunctionMenuMapDto 更新功能菜单映射信息
     * @return 更新功能菜单映射信息
     */
    @Override
    public Boolean update(SystemFunctionMenuMapModifyDto modifySystemFunctionMenuMapDto) {
        SystemFunctionMenuMap info = SystemFunctionMenuMapMapper.INSTANCE.modifyDto2Entity(modifySystemFunctionMenuMapDto);
        if (modifySystemFunctionMenuMapDto.getIsAutoFillSpecial() != null && modifySystemFunctionMenuMapDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifySystemFunctionMenuMapDto.getIsAutoFill() != null && modifySystemFunctionMenuMapDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<SystemFunctionMenuMap> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(SystemFunctionMenuMap::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除功能菜单映射信息
     *
     * @param id 功能菜单映射Id
     * @return 删除功能菜单映射信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<SystemFunctionMenuMap> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SystemFunctionMenuMap::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询功能菜单映射 信息
     *
     * @param querySystemFunctionMenuMapDto 查询功能菜单映射dto
     * @return 功能菜单映射 信息
     */
    @Override
    public SystemFunctionMenuMap queryByModel(SystemFunctionMenuMapQueryDto querySystemFunctionMenuMapDto) {
        QueryWrapper<SystemFunctionMenuMap> queryWrapper = buildQueryWrapper(querySystemFunctionMenuMapDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据功能菜单映射ID查询功能菜单映射信息
     *
     * @param id 功能菜单映射ID
     * @return 根据功能菜单映射ID查询功能菜单映射信息
     */
    @Override
    public SystemFunctionMenuMap queryById(String id) {
        QueryWrapper<SystemFunctionMenuMap> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SystemFunctionMenuMap::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询功能菜单映射列表（不分页）
     *
     * @param querySystemFunctionMenuMapDto 查询功能菜单映射dto
     * @return 功能菜单映射列表
     */
    @Override
    public List<SystemFunctionMenuMap> queryList(SystemFunctionMenuMapQueryDto querySystemFunctionMenuMapDto) {

        // 1、查询功能菜单映射列表信息
        return dao.selectList(buildQueryWrapper(querySystemFunctionMenuMapDto));
    }


    /**
     * 分页查询功能菜单映射列表
     *
     * @param querySystemFunctionMenuMapDto 查询功能菜单映射dto
     * @return 功能菜单映射列表
     */
    @Override
    public PageInfo<SystemFunctionMenuMapViewDto> querySystemFunctionMenuMapPage(SystemFunctionMenuMapQueryDto querySystemFunctionMenuMapDto) {
        if (querySystemFunctionMenuMapDto.getIndex() != null && querySystemFunctionMenuMapDto.getSize() != null) {
            PageHelper.startPage(querySystemFunctionMenuMapDto.getIndex(), querySystemFunctionMenuMapDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询功能菜单映射列表信息
        List<SystemFunctionMenuMap> infoList = dao.selectList(buildQueryWrapper(querySystemFunctionMenuMapDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<SystemFunctionMenuMap> srcPageInfo = new PageInfo<>(infoList);

        return SystemFunctionMenuMapMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询功能菜单映射条件信息
     *
     * @param querySystemFunctionMenuMapDto 查询功能菜单映射dto
     * @return 查询功能菜单映射条件
     */
    private QueryWrapper<SystemFunctionMenuMap> buildQueryWrapper(SystemFunctionMenuMapQueryDto querySystemFunctionMenuMapDto) {
//        QueryWrapper<SystemFunctionMenuMap> queryWrapper = new QueryWrapper<>();

        QueryWrapper<SystemFunctionMenuMap> queryWrapper = QueryWrapperUtil.buildQueryWrapper(querySystemFunctionMenuMapDto);
        return queryWrapper;

    }
}
