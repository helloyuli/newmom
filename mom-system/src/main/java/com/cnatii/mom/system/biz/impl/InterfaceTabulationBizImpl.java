package com.cnatii.mom.system.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.system.dto.add.InterfaceTabulationAddDto;
import com.cnatii.mom.common.system.dto.modify.InterfaceTabulationModifyDto;
import com.cnatii.mom.common.system.dto.query.InterfaceTabulationQueryDto;
import com.cnatii.mom.common.system.dto.view.InterfaceTabulationViewDto;
import com.cnatii.mom.system.biz.InterfaceTabulationBiz;
import com.cnatii.mom.system.dao.InterfaceTabulationDao;
import com.cnatii.mom.system.entity.InterfaceTabulation;
import com.cnatii.mom.system.mapper.InterfaceTabulationMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import cn.hutool.core.collection.CollUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 接口列表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-09-24
 */
@Service
public class InterfaceTabulationBizImpl extends ServiceImpl<InterfaceTabulationDao, InterfaceTabulation> implements InterfaceTabulationBiz {

    private final InterfaceTabulationDao dao;

    @Autowired(required = false)
    public InterfaceTabulationBizImpl(InterfaceTabulationDao dao) {
        this.dao = dao;
    }


    /**
     * 新增接口列表信息
     *
     * @param addInterfaceTabulationDto 新增接口列表信息
     * @return 新增接口列表信息
     */
    @Override
    public Boolean add(InterfaceTabulationAddDto addInterfaceTabulationDto) {
        InterfaceTabulation info = InterfaceTabulationMapper.INSTANCE.addDto2Entity(addInterfaceTabulationDto);
        if (addInterfaceTabulationDto.getIsAutoFillSpecial() != null && addInterfaceTabulationDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addInterfaceTabulationDto.getIsAutoFill() != null && addInterfaceTabulationDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setInterfaceName(StringUtils.defaultString(info.getInterfaceName()));
        info.setInterfaceRoute(StringUtils.defaultString(info.getInterfaceRoute()));
        info.setFunctionDescription(StringUtils.defaultString(info.getFunctionDescription()));
        info.setRemark(StringUtils.defaultString(info.getRemark()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增接口列表信息
     *
     * @param addInterfaceTabulationDtoList 批量新增接口列表信息
     * @return 批量新增接口列表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<InterfaceTabulationAddDto> addInterfaceTabulationDtoList) {
        List<InterfaceTabulation> infoList = InterfaceTabulationMapper.INSTANCE.addDtoList2Entity(addInterfaceTabulationDtoList);
        if (addInterfaceTabulationDtoList.get(0).getIsAutoFill() != null && addInterfaceTabulationDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addInterfaceTabulationDtoList.get(0).getIsAutoFillSpecial() != null && addInterfaceTabulationDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (InterfaceTabulation info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setInterfaceName(StringUtils.defaultString(info.getInterfaceName()));
            info.setInterfaceRoute(StringUtils.defaultString(info.getInterfaceRoute()));
            info.setFunctionDescription(StringUtils.defaultString(info.getFunctionDescription()));
            info.setRemark(StringUtils.defaultString(info.getRemark()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新接口列表信息
     *
     * @param modifyInterfaceTabulationDto 更新接口列表信息
     * @return 更新接口列表信息
     */
    @Override
    public Boolean update(InterfaceTabulationModifyDto modifyInterfaceTabulationDto) {
        InterfaceTabulation info = InterfaceTabulationMapper.INSTANCE.modifyDto2Entity(modifyInterfaceTabulationDto);
        if (modifyInterfaceTabulationDto.getIsAutoFillSpecial() != null && modifyInterfaceTabulationDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyInterfaceTabulationDto.getIsAutoFill() != null && modifyInterfaceTabulationDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<InterfaceTabulation> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(InterfaceTabulation::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除接口列表信息
     *
     * @param id 接口列表Id
     * @return 删除接口列表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<InterfaceTabulation> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InterfaceTabulation::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询接口列表 信息
     *
     * @param queryInterfaceTabulationDto 查询接口列表dto
     * @return 接口列表 信息
     */
    @Override
    public InterfaceTabulation queryByModel(InterfaceTabulationQueryDto queryInterfaceTabulationDto) {
        QueryWrapper<InterfaceTabulation> queryWrapper = buildQueryWrapper(queryInterfaceTabulationDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据接口列表ID查询接口列表信息
     *
     * @param id 接口列表ID
     * @return 根据接口列表ID查询接口列表信息
     */
    @Override
    public InterfaceTabulation queryById(String id) {
        QueryWrapper<InterfaceTabulation> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InterfaceTabulation::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询接口列表列表（不分页）
     *
     * @param queryInterfaceTabulationDto 查询接口列表dto
     * @return 接口列表列表
     */
    @Override
    public List<InterfaceTabulation> queryList(InterfaceTabulationQueryDto queryInterfaceTabulationDto) {

        // 1、查询接口列表列表信息
        return dao.selectList(buildQueryWrapper(queryInterfaceTabulationDto));
    }


    /**
     * 分页查询接口列表列表
     *
     * @param queryInterfaceTabulationDto 查询接口列表dto
     * @return 接口列表列表
     */
    @Override
    public PageInfo<InterfaceTabulationViewDto> queryInterfaceTabulationPage(InterfaceTabulationQueryDto queryInterfaceTabulationDto) {
        if (queryInterfaceTabulationDto.getIndex() != null && queryInterfaceTabulationDto.getSize() != null) {
            PageHelper.startPage(queryInterfaceTabulationDto.getIndex(), queryInterfaceTabulationDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询接口列表列表信息
        List<InterfaceTabulation> infoList = dao.selectList(buildQueryWrapper(queryInterfaceTabulationDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<InterfaceTabulation> srcPageInfo = new PageInfo<>(infoList);

        return InterfaceTabulationMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<InterfaceTabulation> buildQueryWrapper(InterfaceTabulationQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
