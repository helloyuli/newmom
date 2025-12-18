package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.InstructSettingCropMergeAddDto;
import com.cnatii.mom.common.product.dto.modify.InstructSettingCropMergeModifyDto;
import com.cnatii.mom.common.product.dto.query.InstructSettingCropMergeQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructSettingCropMergeViewDto;
import com.cnatii.mom.product.biz.InstructSettingCropMergeBiz;
import com.cnatii.mom.product.dao.InstructSettingCropMergeDao;
import com.cnatii.mom.product.entity.InstructSettingCropMerge;
import com.cnatii.mom.product.mapper.InstructSettingCropMergeMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 工作指令单裁剪信息合并表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2025-06-05
 */
@Service
public class InstructSettingCropMergeBizImpl extends ServiceImpl<InstructSettingCropMergeDao, InstructSettingCropMerge> implements InstructSettingCropMergeBiz {

    private final InstructSettingCropMergeDao dao;

    @Autowired(required = false)
    public InstructSettingCropMergeBizImpl(InstructSettingCropMergeDao dao) {
        this.dao = dao;
    }


    /**
     * 新增工作指令单裁剪信息合并表信息
     *
     * @param addInstructSettingCropMergeDto 新增工作指令单裁剪信息合并表信息
     * @return 新增工作指令单裁剪信息合并表信息
     */
    @Override
    public Boolean add(InstructSettingCropMergeAddDto addInstructSettingCropMergeDto) {
        InstructSettingCropMerge info = InstructSettingCropMergeMapper.INSTANCE.addDto2Entity(addInstructSettingCropMergeDto);
        if (addInstructSettingCropMergeDto.getIsAutoFillSpecial() != null && addInstructSettingCropMergeDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addInstructSettingCropMergeDto.getIsAutoFill() != null && addInstructSettingCropMergeDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setColouNmeasures(StringUtils.defaultString(info.getColouNmeasures()));
        info.setColour(StringUtils.defaultString(info.getColour()));
        info.setCropNum(info.getCropNum());
        info.setInstructFormCropInfoId(StringUtils.defaultString(info.getInstructFormCropInfoId()));
        info.setInstructFormId(StringUtils.defaultString(info.getInstructFormId()));
        info.setInstructSettingSortId(StringUtils.defaultString(info.getInstructSettingSortId()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增工作指令单裁剪信息合并表信息
     *
     * @param addInstructSettingCropMergeDtoList 批量新增工作指令单裁剪信息合并表信息
     * @return 批量新增工作指令单裁剪信息合并表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<InstructSettingCropMergeAddDto> addInstructSettingCropMergeDtoList) {
        List<InstructSettingCropMerge> infoList = InstructSettingCropMergeMapper.INSTANCE.addDtoList2Entity(addInstructSettingCropMergeDtoList);
        if (addInstructSettingCropMergeDtoList.get(0).getIsAutoFill() != null && addInstructSettingCropMergeDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addInstructSettingCropMergeDtoList.get(0).getIsAutoFillSpecial() != null && addInstructSettingCropMergeDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (InstructSettingCropMerge info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setColouNmeasures(StringUtils.defaultString(info.getColouNmeasures()));
            info.setColour(StringUtils.defaultString(info.getColour()));
            info.setCropNum(info.getCropNum());
            info.setInstructFormCropInfoId(StringUtils.defaultString(info.getInstructFormCropInfoId()));
            info.setInstructFormId(StringUtils.defaultString(info.getInstructFormId()));
            info.setInstructSettingSortId(StringUtils.defaultString(info.getInstructSettingSortId()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新工作指令单裁剪信息合并表信息
     *
     * @param modifyInstructSettingCropMergeDto 更新工作指令单裁剪信息合并表信息
     * @return 更新工作指令单裁剪信息合并表信息
     */
    @Override
    public Boolean update(InstructSettingCropMergeModifyDto modifyInstructSettingCropMergeDto) {
        InstructSettingCropMerge info = InstructSettingCropMergeMapper.INSTANCE.modifyDto2Entity(modifyInstructSettingCropMergeDto);
        if (modifyInstructSettingCropMergeDto.getIsAutoFillSpecial() != null && modifyInstructSettingCropMergeDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyInstructSettingCropMergeDto.getIsAutoFill() != null && modifyInstructSettingCropMergeDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<InstructSettingCropMerge> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(InstructSettingCropMerge::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除工作指令单裁剪信息合并表信息
     *
     * @param id 工作指令单裁剪信息合并表Id
     * @return 删除工作指令单裁剪信息合并表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<InstructSettingCropMerge> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InstructSettingCropMerge::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询工作指令单裁剪信息合并表 信息
     *
     * @param queryInstructSettingCropMergeDto 查询工作指令单裁剪信息合并表dto
     * @return 工作指令单裁剪信息合并表 信息
     */
    @Override
    public InstructSettingCropMerge queryByModel(InstructSettingCropMergeQueryDto queryInstructSettingCropMergeDto) {
        QueryWrapper<InstructSettingCropMerge> queryWrapper = buildQueryWrapper(queryInstructSettingCropMergeDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据工作指令单裁剪信息合并表ID查询工作指令单裁剪信息合并表信息
     *
     * @param id 工作指令单裁剪信息合并表ID
     * @return 根据工作指令单裁剪信息合并表ID查询工作指令单裁剪信息合并表信息
     */
    @Override
    public InstructSettingCropMerge queryById(String id) {
        QueryWrapper<InstructSettingCropMerge> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InstructSettingCropMerge::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询工作指令单裁剪信息合并表列表（不分页）
     *
     * @param queryInstructSettingCropMergeDto 查询工作指令单裁剪信息合并表dto
     * @return 工作指令单裁剪信息合并表列表
     */
    @Override
    public List<InstructSettingCropMerge> queryList(InstructSettingCropMergeQueryDto queryInstructSettingCropMergeDto) {

        // 1、查询工作指令单裁剪信息合并表列表信息
        return dao.selectList(buildQueryWrapper(queryInstructSettingCropMergeDto));
    }


    /**
     * 分页查询工作指令单裁剪信息合并表列表
     *
     * @param queryInstructSettingCropMergeDto 查询工作指令单裁剪信息合并表dto
     * @return 工作指令单裁剪信息合并表列表
     */
    @Override
    public PageInfo<InstructSettingCropMergeViewDto> queryInstructSettingCropMergePage(InstructSettingCropMergeQueryDto queryInstructSettingCropMergeDto) {
        if (queryInstructSettingCropMergeDto.getIndex() != null && queryInstructSettingCropMergeDto.getSize() != null) {
            PageHelper.startPage(queryInstructSettingCropMergeDto.getIndex(), queryInstructSettingCropMergeDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询工作指令单裁剪信息合并表列表信息
        List<InstructSettingCropMerge> infoList = dao.selectList(buildQueryWrapper(queryInstructSettingCropMergeDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<InstructSettingCropMerge> srcPageInfo = new PageInfo<>(infoList);

        return InstructSettingCropMergeMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询工作指令单裁剪信息合并表条件信息
     *
     * @param queryInstructSettingCropMergeDto 查询工作指令单裁剪信息合并表dto
     * @return 查询工作指令单裁剪信息合并表条件
     */
    private QueryWrapper<InstructSettingCropMerge> buildQueryWrapper(InstructSettingCropMergeQueryDto queryInstructSettingCropMergeDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryInstructSettingCropMergeDto);
    }
}
