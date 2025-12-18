package com.cnatii.mom.crop.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.crop.dto.add.InstructFormMarkerPropAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFormMarkerPropModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormMarkerPropQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormMarkerPropViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.crop.biz.InstructFormMarkerPropBiz;
import com.cnatii.mom.crop.dao.InstructFormMarkerPropDao;
import com.cnatii.mom.crop.entity.InstructFormMarkerProp;
import com.cnatii.mom.crop.mapper.InstructFormMarkerPropMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 裁剪任务主表(布种) 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-06-21
 */
@Service
public class InstructFormMarkerPropBizImpl extends ServiceImpl<InstructFormMarkerPropDao, InstructFormMarkerProp> implements InstructFormMarkerPropBiz {

    private final InstructFormMarkerPropDao dao;

    @Autowired(required = false)
    public InstructFormMarkerPropBizImpl(InstructFormMarkerPropDao dao) {
        this.dao = dao;
    }


    /**
     * 新增裁剪任务主表(布种)信息
     *
     * @param addInstructFormMarkerPropDto 新增裁剪任务主表(布种)信息
     * @return 新增裁剪任务主表(布种)信息
     */
    @Override
    public Boolean add(InstructFormMarkerPropAddDto addInstructFormMarkerPropDto) {
        InstructFormMarkerProp info = InstructFormMarkerPropMapper.INSTANCE.addDto2Entity(addInstructFormMarkerPropDto);
        if (addInstructFormMarkerPropDto.getIsAutoFillSpecial() != null && addInstructFormMarkerPropDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setBrandId(StringUtils.defaultString(info.getBrandId()));
        info.setBrandName(StringUtils.defaultString(info.getBrandName()));
        info.setQuarterDictionaryDetailCode(StringUtils.defaultString(info.getQuarterDictionaryDetailCode()));
        info.setQuarterDictionaryDetailName(StringUtils.defaultString(info.getQuarterDictionaryDetailName()));
        info.setStageDictionaryDetailCode(StringUtils.defaultString(info.getStageDictionaryDetailCode()));
        info.setStageDictionaryDetailName(StringUtils.defaultString(info.getStageDictionaryDetailName()));
        info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
        info.setProductionOrderId(StringUtils.defaultString(info.getProductionOrderId()));
        info.setProductionOrderCode(StringUtils.defaultString(info.getProductionOrderCode()));
        info.setProductInstructCropId(StringUtils.defaultString(info.getProductInstructCropId()));
        info.setProductInstructCropCode(StringUtils.defaultString(info.getProductInstructCropCode()));
        info.setProductMarkerPropId(StringUtils.defaultString(info.getProductMarkerPropId()));
        info.setCropMarkerPropTaskCode(StringUtils.defaultString(info.getCropMarkerPropTaskCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setColourDetails(StringUtils.defaultString(info.getColourDetails()));
        info.setPartCode(StringUtils.defaultString(info.getPartCode()));
        info.setPartCodeMemo(StringUtils.defaultString(info.getPartCodeMemo()));
        info.setWorkshopId(StringUtils.defaultString(info.getWorkshopId()));
        info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));
        info.setSpreaderCodeJoin(StringUtils.defaultString(info.getSpreaderCodeJoin()));
        info.setSpreaderNameJoin(StringUtils.defaultString(info.getSpreaderNameJoin()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增裁剪任务主表(布种)信息
     *
     * @param addInstructFormMarkerPropDtoList 批量新增裁剪任务主表(布种)信息
     * @return 批量新增裁剪任务主表(布种)信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<InstructFormMarkerPropAddDto> addInstructFormMarkerPropDtoList) {
        List<InstructFormMarkerProp> infoList = InstructFormMarkerPropMapper.INSTANCE.addDtoList2Entity(addInstructFormMarkerPropDtoList);
        if (addInstructFormMarkerPropDtoList.get(0).getIsAutoFillSpecial() != null && addInstructFormMarkerPropDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (InstructFormMarkerProp info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setBrandId(StringUtils.defaultString(info.getBrandId()));
            info.setBrandName(StringUtils.defaultString(info.getBrandName()));
            info.setQuarterDictionaryDetailCode(StringUtils.defaultString(info.getQuarterDictionaryDetailCode()));
            info.setQuarterDictionaryDetailName(StringUtils.defaultString(info.getQuarterDictionaryDetailName()));
            info.setStageDictionaryDetailCode(StringUtils.defaultString(info.getStageDictionaryDetailCode()));
            info.setStageDictionaryDetailName(StringUtils.defaultString(info.getStageDictionaryDetailName()));
            info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
            info.setProductionOrderId(StringUtils.defaultString(info.getProductionOrderId()));
            info.setProductionOrderCode(StringUtils.defaultString(info.getProductionOrderCode()));
            info.setProductInstructCropId(StringUtils.defaultString(info.getProductInstructCropId()));
            info.setProductInstructCropCode(StringUtils.defaultString(info.getProductInstructCropCode()));
            info.setProductMarkerPropId(StringUtils.defaultString(info.getProductMarkerPropId()));
            info.setCropMarkerPropTaskCode(StringUtils.defaultString(info.getCropMarkerPropTaskCode()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setColourDetails(StringUtils.defaultString(info.getColourDetails()));
            info.setPartCode(StringUtils.defaultString(info.getPartCode()));
            info.setPartCodeMemo(StringUtils.defaultString(info.getPartCodeMemo()));
            info.setWorkshopId(StringUtils.defaultString(info.getWorkshopId()));
            info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));
            info.setSpreaderCodeJoin(StringUtils.defaultString(info.getSpreaderCodeJoin()));
            info.setSpreaderNameJoin(StringUtils.defaultString(info.getSpreaderNameJoin()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新裁剪任务主表(布种)信息
     *
     * @param modifyInstructFormMarkerPropDto 更新裁剪任务主表(布种)信息
     * @return 更新裁剪任务主表(布种)信息
     */
    @Override
    public Boolean update(InstructFormMarkerPropModifyDto modifyInstructFormMarkerPropDto) {
        InstructFormMarkerProp info = InstructFormMarkerPropMapper.INSTANCE.modifyDto2Entity(modifyInstructFormMarkerPropDto);
        if (modifyInstructFormMarkerPropDto.getIsAutoFillSpecial() != null && modifyInstructFormMarkerPropDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<InstructFormMarkerProp> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(InstructFormMarkerProp::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除裁剪任务主表(布种)信息
     *
     * @param id 裁剪任务主表(布种)Id
     * @return 删除裁剪任务主表(布种)信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<InstructFormMarkerProp> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InstructFormMarkerProp::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询裁剪任务主表(布种) 信息
     *
     * @param queryInstructFormMarkerPropDto 查询裁剪任务主表(布种)dto
     * @return 裁剪任务主表(布种) 信息
     */
    @Override
    public InstructFormMarkerProp queryByModel(InstructFormMarkerPropQueryDto queryInstructFormMarkerPropDto) {
        QueryWrapper<InstructFormMarkerProp> queryWrapper = buildQueryWrapper(queryInstructFormMarkerPropDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据裁剪任务主表(布种)ID查询裁剪任务主表(布种)信息
     *
     * @param id 裁剪任务主表(布种)ID
     * @return 根据裁剪任务主表(布种)ID查询裁剪任务主表(布种)信息
     */
    @Override
    public InstructFormMarkerProp queryById(String id) {
        QueryWrapper<InstructFormMarkerProp> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InstructFormMarkerProp::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询裁剪任务主表(布种)列表（不分页）
     *
     * @param queryInstructFormMarkerPropDto 查询裁剪任务主表(布种)dto
     * @return 裁剪任务主表(布种)列表
     */
    @Override
    public List<InstructFormMarkerProp> queryList(InstructFormMarkerPropQueryDto queryInstructFormMarkerPropDto) {

        // 1、查询裁剪任务主表(布种)列表信息
        return dao.selectList(buildQueryWrapper(queryInstructFormMarkerPropDto));
    }


    /**
     * 分页查询裁剪任务主表(布种)列表
     *
     * @param queryInstructFormMarkerPropDto 查询裁剪任务主表(布种)dto
     * @return 裁剪任务主表(布种)列表
     */
    @Override
    public PageInfo<InstructFormMarkerPropViewDto> queryInstructFormMarkerPropPage(InstructFormMarkerPropQueryDto queryInstructFormMarkerPropDto) {
        if (queryInstructFormMarkerPropDto.getIndex() != null && queryInstructFormMarkerPropDto.getSize() != null) {
            PageHelper.startPage(queryInstructFormMarkerPropDto.getIndex(), queryInstructFormMarkerPropDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询裁剪任务主表(布种)列表信息
        List<InstructFormMarkerProp> infoList = dao.selectList(buildQueryWrapper(queryInstructFormMarkerPropDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<InstructFormMarkerProp> srcPageInfo = new PageInfo<>(infoList);

        return InstructFormMarkerPropMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 查询统计数量
     * @param queryDto
     * @return
     */
    @Override
    public int countCustomize(InstructFormMarkerPropQueryDto queryDto) {

        QueryWrapper<InstructFormMarkerProp> queryWrapper = new QueryWrapper<>();


        if (StrUtil.isNotBlank(queryDto.getModelId())) {
            queryWrapper.eq("model_id", queryDto.getModelId());
        }
        if (StrUtil.isNotBlank(queryDto.getModelCode())) {
            queryWrapper.eq("model_code", queryDto.getModelCode());
        }
        // 创建时间条件
        if (queryDto.getStartCreateTime() != null) {
            queryWrapper.ge("create_time", queryDto.getStartCreateTime());
        }
        if (queryDto.getEndCreateTime() != null) {
            queryWrapper.le("create_time", queryDto.getEndCreateTime());
        }

        return dao.totalCountCustomize(queryWrapper);
    }



    /**
     * 组装查询明细条件信息
     * @param queryDto
     * @return
     */
    private QueryWrapper<InstructFormMarkerProp> buildQueryWrapper(InstructFormMarkerPropQueryDto queryDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
