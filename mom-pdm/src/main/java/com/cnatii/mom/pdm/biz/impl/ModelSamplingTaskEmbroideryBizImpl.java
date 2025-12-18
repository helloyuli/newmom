package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskEmbroideryAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskEmbroideryModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskEmbroideryQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskEmbroideryViewDto;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskEmbroideryBiz;
import com.cnatii.mom.pdm.dao.ModelSamplingTaskEmbroideryDao;
import com.cnatii.mom.pdm.entity.ModelSamplingTaskEmbroidery;
import com.cnatii.mom.pdm.event.ModelEmbroideryTaskCompleteEvent;
import com.cnatii.mom.pdm.mapper.ModelSamplingTaskEmbroideryMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 开发订单印绣花任务表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-06-10
 */
@Service
public class ModelSamplingTaskEmbroideryBizImpl extends ServiceImpl<ModelSamplingTaskEmbroideryDao, ModelSamplingTaskEmbroidery> implements ModelSamplingTaskEmbroideryBiz {

    private final ModelSamplingTaskEmbroideryDao dao;

    private final ApplicationEventPublisher eventPublisher;

    @Autowired(required = false)
    public ModelSamplingTaskEmbroideryBizImpl(ModelSamplingTaskEmbroideryDao dao, ApplicationEventPublisher eventPublisher) {
        this.dao = dao;
        this.eventPublisher = eventPublisher;
    }


    /**
     * 新增开发订单印绣花任务表信息
     *
     * @param addModelSamplingTaskEmbroideryDto 新增开发订单印绣花任务表信息
     * @return 新增开发订单印绣花任务表信息
     */
    @Override
    public Boolean add(ModelSamplingTaskEmbroideryAddDto addModelSamplingTaskEmbroideryDto) {
        ModelSamplingTaskEmbroidery info = ModelSamplingTaskEmbroideryMapper.INSTANCE.addDto2Entity(addModelSamplingTaskEmbroideryDto);
        if (addModelSamplingTaskEmbroideryDto.getIsAutoFillSpecial() != null && addModelSamplingTaskEmbroideryDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addModelSamplingTaskEmbroideryDto.getIsAutoFill() != null && addModelSamplingTaskEmbroideryDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setSampleingTaskId(StringUtils.defaultString(info.getSampleingTaskId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setColorGroupId(StringUtils.defaultString(info.getColorGroupId()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setColorName(StringUtils.defaultString(info.getColorName()));
        info.setMaterialId(StringUtils.defaultString(info.getMaterialId()));
        info.setMaterialCode(StringUtils.defaultString(info.getMaterialCode()));
        info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
        info.setItemColor(StringUtils.defaultString(info.getItemColor()));
        info.setBigCategoryCode(StringUtils.defaultString(info.getBigCategoryCode()));
        info.setBigCategoryName(StringUtils.defaultString(info.getBigCategoryName()));
        info.setPrintEmbroideryType(StringUtils.defaultString(info.getPrintEmbroideryType()));
        info.setPrintEmbroideryNo(StringUtils.defaultString(info.getPrintEmbroideryNo()));
        info.setPrintEmbroiderySpecification(StringUtils.defaultString(info.getPrintEmbroiderySpecification()));
        info.setPrintEmbroiderySize(StringUtils.defaultString(info.getPrintEmbroiderySize()));
        info.setUsePart(StringUtils.defaultString(info.getUsePart()));
        info.setPartCode(StringUtils.defaultString(info.getPartCode()));
        info.setUnit(StringUtils.defaultString(info.getUnit()));
        info.setCustomerName(StringUtils.defaultString(info.getCustomerName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增开发订单印绣花任务表信息
     *
     * @param addModelSamplingTaskEmbroideryDtoList 批量新增开发订单印绣花任务表信息
     * @return 批量新增开发订单印绣花任务表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelSamplingTaskEmbroideryAddDto> addModelSamplingTaskEmbroideryDtoList) {
        List<ModelSamplingTaskEmbroidery> infoList = ModelSamplingTaskEmbroideryMapper.INSTANCE.addDtoList2Entity(addModelSamplingTaskEmbroideryDtoList);
        if (addModelSamplingTaskEmbroideryDtoList.get(0).getIsAutoFill() != null && addModelSamplingTaskEmbroideryDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addModelSamplingTaskEmbroideryDtoList.get(0).getIsAutoFillSpecial() != null && addModelSamplingTaskEmbroideryDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (ModelSamplingTaskEmbroidery info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setSampleingTaskId(StringUtils.defaultString(info.getSampleingTaskId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setColorGroupId(StringUtils.defaultString(info.getColorGroupId()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setColorName(StringUtils.defaultString(info.getColorName()));
            info.setMaterialId(StringUtils.defaultString(info.getMaterialId()));
            info.setMaterialCode(StringUtils.defaultString(info.getMaterialCode()));
            info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
            info.setItemColor(StringUtils.defaultString(info.getItemColor()));
            info.setBigCategoryCode(StringUtils.defaultString(info.getBigCategoryCode()));
            info.setBigCategoryName(StringUtils.defaultString(info.getBigCategoryName()));
            info.setPrintEmbroideryType(StringUtils.defaultString(info.getPrintEmbroideryType()));
            info.setPrintEmbroideryNo(StringUtils.defaultString(info.getPrintEmbroideryNo()));
            info.setPrintEmbroiderySpecification(StringUtils.defaultString(info.getPrintEmbroiderySpecification()));
            info.setPrintEmbroiderySize(StringUtils.defaultString(info.getPrintEmbroiderySize()));
            info.setUsePart(StringUtils.defaultString(info.getUsePart()));
            info.setPartCode(StringUtils.defaultString(info.getPartCode()));
            info.setUnit(StringUtils.defaultString(info.getUnit()));
            info.setCustomerName(StringUtils.defaultString(info.getCustomerName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新开发订单印绣花任务表信息
     *
     * @param modifyModelSamplingTaskEmbroideryDto 更新开发订单印绣花任务表信息
     * @return 更新开发订单印绣花任务表信息
     */
    @Override
    public Boolean update(ModelSamplingTaskEmbroideryModifyDto modifyModelSamplingTaskEmbroideryDto) {
        ModelSamplingTaskEmbroidery info = ModelSamplingTaskEmbroideryMapper.INSTANCE.modifyDto2Entity(modifyModelSamplingTaskEmbroideryDto);
        if (modifyModelSamplingTaskEmbroideryDto.getIsAutoFillSpecial() != null && modifyModelSamplingTaskEmbroideryDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyModelSamplingTaskEmbroideryDto.getIsAutoFill() != null && modifyModelSamplingTaskEmbroideryDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }
        boolean result;
        List<String> modelSamplingTaskEmbroideryIds = new ArrayList<>();
        if (CollectionUtil.isNotEmpty(modifyModelSamplingTaskEmbroideryDto.getIdList())) {
            List<ModelSamplingTaskEmbroidery> updateList = modifyModelSamplingTaskEmbroideryDto.getIdList().stream().map(id -> {
                ModelSamplingTaskEmbroidery modelSamplingTaskEmbroidery = new ModelSamplingTaskEmbroidery();
                modelSamplingTaskEmbroidery.setId(id);
                modelSamplingTaskEmbroidery.setActualRecycleTime(info.getActualRecycleTime());
                modelSamplingTaskEmbroidery.setExpectRecycleTime(info.getExpectRecycleTime());
                modelSamplingTaskEmbroidery.setSendOutTime(info.getSendOutTime());
                modelSamplingTaskEmbroidery.setMemo(info.getMemo());
                if (modifyModelSamplingTaskEmbroideryDto.getIsAutoFill() != null && modifyModelSamplingTaskEmbroideryDto.getIsAutoFill()) {
                    VOUtil.fillUpdate(modelSamplingTaskEmbroidery);
                }
                return modelSamplingTaskEmbroidery;
            }).collect(Collectors.toList());

            for (ModelSamplingTaskEmbroidery updateItem : updateList) {
                UpdateWrapper<ModelSamplingTaskEmbroidery> updateWrapper = new UpdateWrapper<>();
                updateWrapper.lambda()
                        .eq(ModelSamplingTaskEmbroidery::getId, updateItem.getId())
                        .set(ModelSamplingTaskEmbroidery::getActualRecycleTime, updateItem.getActualRecycleTime())
                        .set(ModelSamplingTaskEmbroidery::getExpectRecycleTime, updateItem.getExpectRecycleTime())
                        .set(ModelSamplingTaskEmbroidery::getSendOutTime, updateItem.getSendOutTime())
                        .set(ModelSamplingTaskEmbroidery::getMemo, updateItem.getMemo());
                dao.update(updateItem, updateWrapper);
            }
            result = true;
            if (result) {
                modelSamplingTaskEmbroideryIds.addAll(modifyModelSamplingTaskEmbroideryDto.getIdList());
            }
        }else {
            if (ObjUtil.isNull(info.getId())) {
                throw new ServiceException("主键不能为空");
            }
            UpdateWrapper<ModelSamplingTaskEmbroidery> updateWrapper = new UpdateWrapper<>();
            updateWrapper.lambda().eq(ModelSamplingTaskEmbroidery::getId, info.getId());
            result = dao.update(info, updateWrapper) > 0;
            if (result) {
                modelSamplingTaskEmbroideryIds.add(info.getId());
            }
        }

        // 判断actualRecycleTime是否有变更
        if (CollectionUtil.isNotEmpty(modelSamplingTaskEmbroideryIds) && info.getActualRecycleTime() != null) {
            List<String> modelIds = this.listByIds(modelSamplingTaskEmbroideryIds).stream().map(m -> m.getModelId()).distinct().toList();
            eventPublisher.publishEvent(new ModelEmbroideryTaskCompleteEvent(this, modelIds));
        }
        return result;
    }

    /**
     * 删除开发订单印绣花任务表信息
     *
     * @param id 开发订单印绣花任务表Id
     * @return 删除开发订单印绣花任务表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelSamplingTaskEmbroidery> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelSamplingTaskEmbroidery::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询开发订单印绣花任务表 信息
     *
     * @param queryModelSamplingTaskEmbroideryDto 查询开发订单印绣花任务表dto
     * @return 开发订单印绣花任务表 信息
     */
    @Override
    public ModelSamplingTaskEmbroidery queryByModel(ModelSamplingTaskEmbroideryQueryDto queryModelSamplingTaskEmbroideryDto) {
        QueryWrapper<ModelSamplingTaskEmbroidery> queryWrapper = buildQueryWrapper(queryModelSamplingTaskEmbroideryDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据开发订单印绣花任务表ID查询开发订单印绣花任务表信息
     *
     * @param id 开发订单印绣花任务表ID
     * @return 根据开发订单印绣花任务表ID查询开发订单印绣花任务表信息
     */
    @Override
    public ModelSamplingTaskEmbroidery queryById(String id) {
        QueryWrapper<ModelSamplingTaskEmbroidery> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelSamplingTaskEmbroidery::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询开发订单印绣花任务表列表（不分页）
     *
     * @param queryModelSamplingTaskEmbroideryDto 查询开发订单印绣花任务表dto
     * @return 开发订单印绣花任务表列表
     */
    @Override
    public List<ModelSamplingTaskEmbroidery> queryList(ModelSamplingTaskEmbroideryQueryDto queryModelSamplingTaskEmbroideryDto) {

        // 1、查询开发订单印绣花任务表列表信息
        return dao.selectList(buildQueryWrapper(queryModelSamplingTaskEmbroideryDto));
    }


    /**
     * 分页查询开发订单印绣花任务表列表
     *
     * @param queryModelSamplingTaskEmbroideryDto 查询开发订单印绣花任务表dto
     * @return 开发订单印绣花任务表列表
     */
    @Override
    public PageInfo<ModelSamplingTaskEmbroideryViewDto> queryModelSamplingTaskEmbroideryPage(ModelSamplingTaskEmbroideryQueryDto queryModelSamplingTaskEmbroideryDto) {
        if (queryModelSamplingTaskEmbroideryDto.getIndex() != null && queryModelSamplingTaskEmbroideryDto.getSize() != null) {
            PageHelper.startPage(queryModelSamplingTaskEmbroideryDto.getIndex(), queryModelSamplingTaskEmbroideryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询开发订单印绣花任务表列表信息
        List<ModelSamplingTaskEmbroidery> infoList = dao.selectList(buildQueryWrapper(queryModelSamplingTaskEmbroideryDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelSamplingTaskEmbroidery> srcPageInfo = new PageInfo<>(infoList);

        return ModelSamplingTaskEmbroideryMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询开发订单印绣花任务表条件信息
     *
     * @param queryModelSamplingTaskEmbroideryDto 查询开发订单印绣花任务表dto
     * @return 查询开发订单印绣花任务表条件
     */
    private QueryWrapper<ModelSamplingTaskEmbroidery> buildQueryWrapper(ModelSamplingTaskEmbroideryQueryDto queryModelSamplingTaskEmbroideryDto) {
        QueryWrapper<ModelSamplingTaskEmbroidery> queryWrapper = QueryWrapperUtil.buildQueryWrapper(queryModelSamplingTaskEmbroideryDto);

        // 根据 recycleCode 构建查询条件
        Integer recycleCode = queryModelSamplingTaskEmbroideryDto.getRecycleCode();
        LocalDate now = LocalDate.now();

        if (recycleCode != null) {
            if (recycleCode == 0) { // 已回收
                queryWrapper.and(wrapper -> wrapper.le("actual_recycle_time", now).isNotNull("actual_recycle_time"));
            } else if (recycleCode == 1) { // 待回收
                queryWrapper.and(wrapper -> wrapper.isNull("actual_recycle_time").or().gt("actual_recycle_time", now));
            }
        }

        return queryWrapper;
    }
}
