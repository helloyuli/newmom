package com.cnatii.mom.crop.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.crop.dto.add.InspectAddDto;
import com.cnatii.mom.common.crop.dto.modify.InspectModifyDto;
import com.cnatii.mom.common.crop.dto.query.InspectQueryDto;
import com.cnatii.mom.common.crop.dto.view.InspectViewDto;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.crop.biz.InspectBiz;
import com.cnatii.mom.crop.dao.InspectDao;
import com.cnatii.mom.crop.entity.Inspect;
import com.cnatii.mom.crop.mapper.InspectMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 裁剪检验 服务实现类
 * </p>
 *
 * @author liyang
 * @since 2023-10-28
 */
@Service
public class InspectBizImpl extends ServiceImpl<InspectDao, Inspect> implements InspectBiz {

    private final InspectDao dao;

    @Autowired(required = false)
    public InspectBizImpl(InspectDao dao) {
        this.dao = dao;
    }


    /**
     * 新增裁剪检验信息
     *
     * @param addInspectDto 新增裁剪检验信息
     * @return 新增裁剪检验信息
     */
    @Override
    public String add(InspectAddDto addInspectDto) {
        Inspect info = InspectMapper.INSTANCE.addDto2Entity(addInspectDto);

        info.setId(StringUtils.defaultString(info.getId()));

        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setModelColourGroupId(StringUtils.defaultString(info.getModelColourGroupId()));
        info.setColourDetails(StringUtils.defaultString(info.getColourDetails()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setInstructFormPrintId(StringUtils.defaultString(info.getInstructFormPrintId()));
        info.setInspectSn(StringUtils.defaultString(info.getInspectSn()));
        if (dao.insert(info) > 0) {
            return info.getId();
        }
        return null;
    }


    /**
     * 批量新增裁剪检验信息
     *
     * @param addInspectDtoList 批量新增裁剪检验信息
     * @return 批量新增裁剪检验信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<InspectAddDto> addInspectDtoList) {
        List<Inspect> infoList = InspectMapper.INSTANCE.addDtoList2Entity(addInspectDtoList);

        int size = infoList.size();
        int count = 0;
        for (Inspect info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));

            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setModelColourGroupId(StringUtils.defaultString(info.getModelColourGroupId()));
            info.setColourDetails(StringUtils.defaultString(info.getColourDetails()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setInstructFormPrintId(StringUtils.defaultString(info.getInstructFormPrintId()));
            info.setInspectSn(StringUtils.defaultString(info.getInspectSn()));
            info.setCreator(StringUtils.defaultString(info.getCreator()));
            info.setCreateName(StringUtils.defaultString(info.getCreateName()));
            info.setUpdater(StringUtils.defaultString(info.getUpdater()));
            info.setUpdateName(StringUtils.defaultString(info.getUpdateName()));


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新裁剪检验信息
     *
     * @param modifyInspectDto 更新裁剪检验信息
     * @return 更新裁剪检验信息
     */
    @Override
    public Boolean update(InspectModifyDto modifyInspectDto) {
        Inspect info = InspectMapper.INSTANCE.modifyDto2Entity(modifyInspectDto);

        UpdateWrapper<Inspect> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(Inspect::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除裁剪检验信息
     *
     * @param id 裁剪检验Id
     * @return 删除裁剪检验信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<Inspect> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Inspect::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询裁剪检验 信息
     *
     * @param queryInspectDto 查询裁剪检验dto
     * @return 裁剪检验 信息
     */
    @Override
    public Inspect queryByModel(InspectQueryDto queryInspectDto) {
        QueryWrapper<Inspect> queryWrapper = buildQueryWrapper(queryInspectDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据裁剪检验ID查询裁剪检验信息
     *
     * @param id 裁剪检验ID
     * @return 根据裁剪检验ID查询裁剪检验信息
     */
    @Override
    public Inspect queryById(String id) {
        QueryWrapper<Inspect> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Inspect::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询裁剪检验列表（不分页）
     *
     * @param queryInspectDto 查询裁剪检验dto
     * @return 裁剪检验列表
     */
    @Override
    public List<Inspect> queryList(InspectQueryDto queryInspectDto) {

        // 1、查询裁剪检验列表信息
        return dao.selectList(buildQueryWrapper(queryInspectDto));
    }


    /**
     * 分页查询裁剪检验列表
     *
     * @param queryInspectDto 查询裁剪检验dto
     * @return 裁剪检验列表
     */
    @Override
    public PageInfo<InspectViewDto> queryInspectPage(InspectQueryDto queryInspectDto) {
        if (queryInspectDto.getIndex() != null && queryInspectDto.getSize() != null) {
            PageHelper.startPage(queryInspectDto.getIndex(), queryInspectDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询裁剪检验列表信息
        List<Inspect> infoList = dao.selectList(buildQueryWrapper(queryInspectDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<Inspect> srcPageInfo = new PageInfo<>(infoList);

        return InspectMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public Boolean updateStatus(List<String> idList, Byte code) {
        UpdateWrapper<Inspect> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().in(Inspect::getId, idList).set(Inspect::getStatus, code).set(Inspect::getUpdateTime, LocalDateTime.now());
        return dao.update(null, updateWrapper) > 0;
    }


    /**
     * 组装查询裁剪检验条件信息
     *
     * @param queryInspectDto 查询裁剪检验dto
     * @return 查询裁剪检验条件
     */
    private QueryWrapper<Inspect> buildQueryWrapper(InspectQueryDto queryInspectDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryInspectDto);
    }
}
