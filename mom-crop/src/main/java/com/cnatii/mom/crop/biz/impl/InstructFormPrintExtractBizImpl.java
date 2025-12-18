package com.cnatii.mom.crop.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.crop.dto.add.InstructFormPrintExtractAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFormPrintExtractModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormPrintExtractQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormPrintExtractViewDto;
import com.cnatii.mom.crop.biz.InstructFormPrintExtractBiz;
import com.cnatii.mom.crop.dao.InstructFormPrintExtractDao;
import com.cnatii.mom.crop.entity.InstructFormPrintExtract;
import com.cnatii.mom.crop.mapper.InstructFormPrintExtractMapper;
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
 * 裁片抽包记录 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-08-13
 */
@Service
public class InstructFormPrintExtractBizImpl extends ServiceImpl<InstructFormPrintExtractDao, InstructFormPrintExtract> implements InstructFormPrintExtractBiz {

    private final InstructFormPrintExtractDao dao;

    @Autowired(required = false)
    public InstructFormPrintExtractBizImpl(InstructFormPrintExtractDao dao) {
        this.dao = dao;
    }


    /**
     * 新增裁片抽包记录信息
     *
     * @param addInstructFormPrintExtractDto 新增裁片抽包记录信息
     * @return 新增裁片抽包记录信息
     */
    @Override
    public Boolean add(InstructFormPrintExtractAddDto addInstructFormPrintExtractDto) {
        InstructFormPrintExtract info = InstructFormPrintExtractMapper.INSTANCE.addDto2Entity(addInstructFormPrintExtractDto);
        if (addInstructFormPrintExtractDto.getIsAutoFillSpecial() != null && addInstructFormPrintExtractDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setMeasures(StringUtils.defaultString(info.getMeasures()));
        info.setMeasuresSort(StringUtils.defaultString(info.getMeasuresSort()));
        info.setColor(StringUtils.defaultString(info.getColor()));
        info.setPartCode(StringUtils.defaultString(info.getPartCode()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
        info.setCountryId(StringUtils.defaultString(info.getCountryId()));
        info.setCountryCode(StringUtils.defaultString(info.getCountryCode()));
        info.setCountryName(StringUtils.defaultString(info.getCountryName()));
        info.setInstructFormPrintId(StringUtils.defaultString(info.getInstructFormPrintId()));
        info.setCode(StringUtils.defaultString(info.getCode()));
        info.setPgNumber(StringUtils.defaultString(info.getPgNumber()));
        info.setExtractCode(StringUtils.defaultString(info.getExtractCode()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增裁片抽包记录信息
     *
     * @param addInstructFormPrintExtractDtoList 批量新增裁片抽包记录信息
     * @return 批量新增裁片抽包记录信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<InstructFormPrintExtractAddDto> addInstructFormPrintExtractDtoList) {
        List<InstructFormPrintExtract> infoList = InstructFormPrintExtractMapper.INSTANCE.addDtoList2Entity(addInstructFormPrintExtractDtoList);
        if (addInstructFormPrintExtractDtoList.get(0).getIsAutoFillSpecial() != null && addInstructFormPrintExtractDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (InstructFormPrintExtract info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setMeasures(StringUtils.defaultString(info.getMeasures()));
            info.setMeasuresSort(StringUtils.defaultString(info.getMeasuresSort()));
            info.setColor(StringUtils.defaultString(info.getColor()));
            info.setPartCode(StringUtils.defaultString(info.getPartCode()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
            info.setCountryId(StringUtils.defaultString(info.getCountryId()));
            info.setCountryCode(StringUtils.defaultString(info.getCountryCode()));
            info.setCountryName(StringUtils.defaultString(info.getCountryName()));
            info.setInstructFormPrintId(StringUtils.defaultString(info.getInstructFormPrintId()));
            info.setCode(StringUtils.defaultString(info.getCode()));
            info.setPgNumber(StringUtils.defaultString(info.getPgNumber()));
            info.setExtractCode(StringUtils.defaultString(info.getExtractCode()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新裁片抽包记录信息
     *
     * @param modifyInstructFormPrintExtractDto 更新裁片抽包记录信息
     * @return 更新裁片抽包记录信息
     */
    @Override
    public Boolean update(InstructFormPrintExtractModifyDto modifyInstructFormPrintExtractDto) {
        InstructFormPrintExtract info = InstructFormPrintExtractMapper.INSTANCE.modifyDto2Entity(modifyInstructFormPrintExtractDto);
        if (modifyInstructFormPrintExtractDto.getIsAutoFillSpecial() != null && modifyInstructFormPrintExtractDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<InstructFormPrintExtract> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(InstructFormPrintExtract::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除裁片抽包记录信息
     *
     * @param id 裁片抽包记录Id
     * @return 删除裁片抽包记录信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<InstructFormPrintExtract> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InstructFormPrintExtract::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询裁片抽包记录 信息
     *
     * @param queryInstructFormPrintExtractDto 查询裁片抽包记录dto
     * @return 裁片抽包记录 信息
     */
    @Override
    public InstructFormPrintExtract queryByModel(InstructFormPrintExtractQueryDto queryInstructFormPrintExtractDto) {
        QueryWrapper<InstructFormPrintExtract> queryWrapper = buildQueryWrapper(queryInstructFormPrintExtractDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据裁片抽包记录ID查询裁片抽包记录信息
     *
     * @param id 裁片抽包记录ID
     * @return 根据裁片抽包记录ID查询裁片抽包记录信息
     */
    @Override
    public InstructFormPrintExtract queryById(String id) {
        QueryWrapper<InstructFormPrintExtract> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InstructFormPrintExtract::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询裁片抽包记录列表（不分页）
     *
     * @param queryInstructFormPrintExtractDto 查询裁片抽包记录dto
     * @return 裁片抽包记录列表
     */
    @Override
    public List<InstructFormPrintExtract> queryList(InstructFormPrintExtractQueryDto queryInstructFormPrintExtractDto) {

        // 1、查询裁片抽包记录列表信息
        return dao.selectList(buildQueryWrapper(queryInstructFormPrintExtractDto));
    }


    /**
     * 分页查询裁片抽包记录列表
     *
     * @param queryInstructFormPrintExtractDto 查询裁片抽包记录dto
     * @return 裁片抽包记录列表
     */
    @Override
    public PageInfo<InstructFormPrintExtractViewDto> queryInstructFormPrintExtractPage(InstructFormPrintExtractQueryDto queryInstructFormPrintExtractDto) {
        if (queryInstructFormPrintExtractDto.getIndex() != null && queryInstructFormPrintExtractDto.getSize() != null) {
            PageHelper.startPage(queryInstructFormPrintExtractDto.getIndex(), queryInstructFormPrintExtractDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询裁片抽包记录列表信息
        List<InstructFormPrintExtract> infoList = dao.selectList(buildQueryWrapper(queryInstructFormPrintExtractDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<InstructFormPrintExtract> srcPageInfo = new PageInfo<>(infoList);

        return InstructFormPrintExtractMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询裁片抽包记录条件信息
     *
     * @param queryInstructFormPrintExtractDto 查询裁片抽包记录dto
     * @return 查询裁片抽包记录条件
     */
    private QueryWrapper<InstructFormPrintExtract> buildQueryWrapper(InstructFormPrintExtractQueryDto queryInstructFormPrintExtractDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryInstructFormPrintExtractDto);
    }
}