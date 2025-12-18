package com.cnatii.mom.data.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.data.dto.add.JumpYardSizeAddDto;
import com.cnatii.mom.common.data.dto.modify.JumpYardSizeModifyDto;
import com.cnatii.mom.common.data.dto.query.DataJumpYardSizeQueryDto;
import com.cnatii.mom.common.data.dto.view.DataJumpYardSizeViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.data.biz.JumpYardSizeBiz;
import com.cnatii.mom.data.dao.JumpYardSizeDao;
import com.cnatii.mom.data.entity.JumpYardSize;
import com.cnatii.mom.data.mapper.JumpYardSizeMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 跳码配置基础码表 服务实现类
 * </p>
 *
 * @author hucj
 * @since 2025-08-05
 */
@Service
public class JumpYardSizeBizImpl extends ServiceImpl<JumpYardSizeDao, JumpYardSize> implements JumpYardSizeBiz {

    private final JumpYardSizeDao dao;

    @Autowired(required = false)
    public JumpYardSizeBizImpl(JumpYardSizeDao dao) {
        this.dao = dao;
    }


    /**
     * 新增跳码配置基础码表信息
     *
     * @param addJumpYardSizeDto 新增跳码配置基础码表信息
     * @return 新增跳码配置基础码表信息
     */
    @Override
    public Boolean add(JumpYardSizeAddDto addJumpYardSizeDto) {
        JumpYardSize info = JumpYardSizeMapper.INSTANCE.addDto2Entity(addJumpYardSizeDto);
        if (addJumpYardSizeDto.getIsAutoFillSpecial() != null && addJumpYardSizeDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setJumpYardId(StringUtils.defaultString(info.getJumpYardId()));
        info.setMeasurementMethhod(StringUtils.defaultString(info.getMeasurementMethhod()));
        info.setPartCode(StringUtils.defaultString(info.getPartCode()));
        info.setPartCodeMemo(StringUtils.defaultString(info.getPartCodeMemo()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增跳码配置基础码表信息
     *
     * @param addJumpYardSizeDtoList 批量新增跳码配置基础码表信息
     * @return 批量新增跳码配置基础码表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<JumpYardSizeAddDto> addJumpYardSizeDtoList) {
        List<JumpYardSize> infoList = JumpYardSizeMapper.INSTANCE.addDtoList2Entity(addJumpYardSizeDtoList);
        if (addJumpYardSizeDtoList.get(0).getIsAutoFillSpecial() != null && addJumpYardSizeDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (JumpYardSize info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setJumpYardId(StringUtils.defaultString(info.getJumpYardId()));
            info.setMeasurementMethhod(StringUtils.defaultString(info.getMeasurementMethhod()));
            info.setPartCode(StringUtils.defaultString(info.getPartCode()));
            info.setPartCodeMemo(StringUtils.defaultString(info.getPartCodeMemo()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新跳码配置基础码表信息
     *
     * @param modifyJumpYardSizeDto 更新跳码配置基础码表信息
     * @return 更新跳码配置基础码表信息
     */
    @Override
    public Boolean update(JumpYardSizeModifyDto modifyJumpYardSizeDto) {
        JumpYardSize info = JumpYardSizeMapper.INSTANCE.modifyDto2Entity(modifyJumpYardSizeDto);
        if (modifyJumpYardSizeDto.getIsAutoFillSpecial() != null && modifyJumpYardSizeDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<JumpYardSize> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(JumpYardSize::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除跳码配置基础码表信息
     *
     * @param id 跳码配置基础码表Id
     * @return 删除跳码配置基础码表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<JumpYardSize> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(JumpYardSize::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询跳码配置基础码表 信息
     *
     * @param queryJumpYardSizeDto 查询跳码配置基础码表dto
     * @return 跳码配置基础码表 信息
     */
    @Override
    public JumpYardSize queryByModel(DataJumpYardSizeQueryDto queryJumpYardSizeDto) {
        QueryWrapper<JumpYardSize> queryWrapper = buildQueryWrapper(queryJumpYardSizeDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据跳码配置基础码表ID查询跳码配置基础码表信息
     *
     * @param id 跳码配置基础码表ID
     * @return 根据跳码配置基础码表ID查询跳码配置基础码表信息
     */
    @Override
    public JumpYardSize queryById(String id) {
        QueryWrapper<JumpYardSize> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(JumpYardSize::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询跳码配置基础码表列表（不分页）
     *
     * @param queryJumpYardSizeDto 查询跳码配置基础码表dto
     * @return 跳码配置基础码表列表
     */
    @Override
    public List<JumpYardSize> queryList(DataJumpYardSizeQueryDto queryJumpYardSizeDto) {

        // 1、查询跳码配置基础码表列表信息
        return dao.selectList(buildQueryWrapper(queryJumpYardSizeDto));
    }


    /**
     * 分页查询跳码配置基础码表列表
     *
     * @param queryJumpYardSizeDto 查询跳码配置基础码表dto
     * @return 跳码配置基础码表列表
     */
    @Override
    public PageInfo<DataJumpYardSizeViewDto> queryJumpYardSizePage(DataJumpYardSizeQueryDto queryJumpYardSizeDto) {
        if (queryJumpYardSizeDto.getIndex() != null && queryJumpYardSizeDto.getSize() != null) {
            PageHelper.startPage(queryJumpYardSizeDto.getIndex(), queryJumpYardSizeDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询跳码配置基础码表列表信息
        List<JumpYardSize> infoList = dao.selectList(buildQueryWrapper(queryJumpYardSizeDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<JumpYardSize> srcPageInfo = new PageInfo<>(infoList);

        return JumpYardSizeMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询跳码配置基础码表条件信息
     *
     * @param queryJumpYardSizeDto 查询跳码配置基础码表dto
     * @return 查询跳码配置基础码表条件
     */
    private QueryWrapper<JumpYardSize> buildQueryWrapper(DataJumpYardSizeQueryDto queryJumpYardSizeDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryJumpYardSizeDto);
    }
}