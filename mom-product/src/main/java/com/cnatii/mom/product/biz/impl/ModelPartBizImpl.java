package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.product.dto.add.ModelPartAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelPartModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelPartQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelPartViewDto;
import com.cnatii.mom.product.biz.ModelPartBiz;
import com.cnatii.mom.product.dao.ModelPartDao;
import com.cnatii.mom.product.entity.ModelPart;
import com.cnatii.mom.product.mapper.ModelPartMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 款式基础信息-部位表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@Service
public class ModelPartBizImpl extends ServiceImpl<ModelPartDao, ModelPart> implements ModelPartBiz {

    private final ModelPartDao dao;

    @Autowired(required = false)
    public ModelPartBizImpl(ModelPartDao dao) {
        this.dao = dao;
    }


    /**
     * 新增款式基础信息-部位表信息
     *
     * @param addModelPartDto 新增款式基础信息-部位表信息
     * @return 新增款式基础信息-部位表信息
     */
    @Override
    public String add(ModelPartAddDto addModelPartDto) {
        ModelPart info = ModelPartMapper.INSTANCE.addDto2Entity(addModelPartDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setPartCode(StringUtils.defaultString(info.getPartCode()));
        info.setPartName(StringUtils.defaultString(info.getPartName()));
        info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
        info.setMaterialId(StringUtils.defaultString(info.getMaterialId()));
        info.setMidCategory(StringUtils.defaultString(info.getMidCategory()));
        info.setCraftDictionaryDetailName(StringUtils.defaultString(info.getCraftDictionaryDetailName()));
        info.setCraftDictionaryDetailCode(StringUtils.defaultString(info.getCraftDictionaryDetailCode()));
        info.setCustomerId(StringUtils.defaultString(info.getCustomerId()));

        if (info.getItemNumber() == null || info.getItemNumber() == 0) {
            info.setItemNumber(400);
        }
        dao.insert(info);
        return info.getId();
    }


    /**
     * 批量新增款式基础信息-部位表信息
     *
     * @param addModelPartDtoList 批量新增款式基础信息-部位表信息
     * @return 批量新增款式基础信息-部位表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelPartAddDto> addModelPartDtoList) {
        List<ModelPart> infoList = ModelPartMapper.INSTANCE.addDtoList2Entity(addModelPartDtoList);

        int size = infoList.size();
        int count = 0;
        for (ModelPart info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setPartCode(StringUtils.defaultString(info.getPartCode()));
            info.setPartName(StringUtils.defaultString(info.getPartName()));
            info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
            info.setMaterialId(StringUtils.defaultString(info.getMaterialId()));
            info.setMidCategory(StringUtils.defaultString(info.getMidCategory()));
            info.setCraftDictionaryDetailName(info.getCraftDictionaryDetailName());
            info.setCraftDictionaryDetailCode(info.getCraftDictionaryDetailCode());
            info.setCustomerId(StringUtils.defaultString(info.getCustomerId()));
            if (info.getItemNumber() == null || info.getItemNumber() == 0) {
                info.setItemNumber(400);
            }

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新款式基础信息-部位表信息
     *
     * @param modifyModelPartDto 更新款式基础信息-部位表信息
     * @return 更新款式基础信息-部位表信息
     */
    @Override
    public Boolean update(ModelPartModifyDto modifyModelPartDto) {
        ModelPart info = ModelPartMapper.INSTANCE.modifyDto2Entity(modifyModelPartDto);
        if (info.getItemNumber() == null || info.getItemNumber() == 0) {
            info.setItemNumber(400);
        }
        UpdateWrapper<ModelPart> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelPart::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除款式基础信息-部位表信息
     *
     * @param id 款式基础信息-部位表Id
     * @return 删除款式基础信息-部位表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelPart> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelPart::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询款式基础信息-部位表 信息
     *
     * @param queryModelPartDto 查询款式基础信息-部位表dto
     * @return 款式基础信息-部位表 信息
     */
    @Override
    public ModelPart queryByModel(ModelPartQueryDto queryModelPartDto) {
        QueryWrapper<ModelPart> queryWrapper = buildQueryWrapper(queryModelPartDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据款式基础信息-部位表ID查询款式基础信息-部位表信息
     *
     * @param id 款式基础信息-部位表ID
     * @return 根据款式基础信息-部位表ID查询款式基础信息-部位表信息
     */
    @Override
    public ModelPart queryById(String id) {
        QueryWrapper<ModelPart> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelPart::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询款式基础信息-部位表列表（不分页）
     *
     * @param queryModelPartDto 查询款式基础信息-部位表dto
     * @return 款式基础信息-部位表列表
     */
    @Override
    public List<ModelPart> queryList(ModelPartQueryDto queryModelPartDto) {

        // 1、查询款式基础信息-部位表列表信息
        return dao.selectList(buildQueryWrapper(queryModelPartDto));
    }


    /**
     * 分页查询款式基础信息-部位表列表
     *
     * @param queryModelPartDto 查询款式基础信息-部位表dto
     * @return 款式基础信息-部位表列表
     */
    @Override
    public PageInfo<ModelPartViewDto> queryModelPartPage(ModelPartQueryDto queryModelPartDto) {
        if (queryModelPartDto.getIndex() != null && queryModelPartDto.getSize() != null) {
            PageHelper.startPage(queryModelPartDto.getIndex(), queryModelPartDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款式基础信息-部位表列表信息
        List<ModelPart> infoList = dao.selectList(buildQueryWrapper(queryModelPartDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelPart> srcPageInfo = new PageInfo<>(infoList);

        return ModelPartMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 组装查询明细条件信息
     *
     * @param queryDto
     * @return
     */
    private QueryWrapper<ModelPart> buildQueryWrapper(ModelPartQueryDto queryDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

//
//    /**
//     * 组装查询款式基础信息-部位表条件信息
//     *
//     * @param queryModelPartDto 查询款式基础信息-部位表dto
//     * @return 查询款式基础信息-部位表条件
//     */
//    private QueryWrapper<ModelPart> buildQueryWrapper(ModelPartQueryDto queryModelPartDto) {
//        QueryWrapper<ModelPart> queryWrapper = new QueryWrapper<>();
//
//
//        if (StrUtil.isNotBlank(queryModelPartDto.getId())) {
//            queryWrapper.eq("id", queryModelPartDto.getId());
//        }
//
//        if (CollUtil.isNotEmpty(queryModelPartDto.getIdList())) {
//            queryWrapper.in("id", queryModelPartDto.getIdList());
//        }
//
//
//        if (StrUtil.isNotBlank(queryModelPartDto.getTenantId())) {
//            queryWrapper.eq("tenant_id", queryModelPartDto.getTenantId());
//        }
//        if (StrUtil.isNotBlank(queryModelPartDto.getEqTenantId())) {
//            queryWrapper.eq("tenant_id", queryModelPartDto.getEqTenantId());
//        }
//
//
//        if (StrUtil.isNotBlank(queryModelPartDto.getModelId())) {
//            queryWrapper.eq("model_id", queryModelPartDto.getModelId());
//        }
//        if (CollUtil.isNotEmpty(queryModelPartDto.getModelIdList())) {
//            queryWrapper.in("model_id", queryModelPartDto.getModelIdList());
//        }
//
//        if (StrUtil.isNotBlank(queryModelPartDto.getPartCode())) {
//            //裁片布种搜索--去掉模糊查询 --> 支持兼容前面使用的数据
//            queryWrapper.eq("part_code", queryModelPartDto.getPartCode());
//        }
//        if (CollUtil.isNotEmpty(queryModelPartDto.getPartCodeList())) {
//            queryWrapper.in("part_code", queryModelPartDto.getPartCodeList());
//
//        }
//        if (StrUtil.isNotBlank(queryModelPartDto.getEqPartCode())) {
//            queryWrapper.eq("part_code", queryModelPartDto.getEqPartCode());
//        }
//
//
//        if (StrUtil.isNotBlank(queryModelPartDto.getPartName())) {
//            queryWrapper.like("part_name", queryModelPartDto.getPartName());
//        }
//        if (StrUtil.isNotBlank(queryModelPartDto.getEqPartName())) {
//            queryWrapper.eq("part_name", queryModelPartDto.getEqPartName());
//        }
//
//
//        if (StrUtil.isNotBlank(queryModelPartDto.getMaterialName())) {
//            queryWrapper.like("material_name", queryModelPartDto.getMaterialName());
//        }
//        if (StrUtil.isNotBlank(queryModelPartDto.getEqMaterialName())) {
//            queryWrapper.eq("material_name", queryModelPartDto.getEqMaterialName());
//        }
//
//
//        if (StrUtil.isNotBlank(queryModelPartDto.getMaterialId())) {
//            queryWrapper.eq("material_id", queryModelPartDto.getMaterialId());
//        }
//        if (StrUtil.isNotBlank(queryModelPartDto.getEqMaterialId())) {
//            queryWrapper.eq("material_id", queryModelPartDto.getEqMaterialId());
//        }
//
//
//        if (StrUtil.isNotBlank(queryModelPartDto.getMidCategory())) {
//            queryWrapper.like("mid_category", queryModelPartDto.getMidCategory());
//        }
//        if (StrUtil.isNotBlank(queryModelPartDto.getEqMidCategory())) {
//            queryWrapper.eq("mid_category", queryModelPartDto.getEqMidCategory());
//        }
//
//        if (StrUtil.isNotBlank(queryModelPartDto.getCustomerId())) {
//            queryWrapper.like("customer_id", queryModelPartDto.getCustomerId());
//        }
//        if (StrUtil.isNotBlank(queryModelPartDto.getEqCustomerId())) {
//            queryWrapper.eq("customer_id", queryModelPartDto.getEqCustomerId());
//        }
//
//        if (StrUtil.isNotBlank(queryModelPartDto.getSuit())) {
//            queryWrapper.eq("suit", queryModelPartDto.getSuit());
//        }
//
//        if (Boolean.TRUE.equals(queryModelPartDto.getGeneratePrintStatus())){
//            queryWrapper.eq("generate_print_status", queryModelPartDto.getGeneratePrintStatus());
//        }
//
//        if (StrUtil.isNotBlank(queryModelPartDto.getCreator())) {
//            queryWrapper.like("creator", queryModelPartDto.getCreator());
//        }
//        if (StrUtil.isNotBlank(queryModelPartDto.getEqCreator())) {
//            queryWrapper.eq("creator", queryModelPartDto.getEqCreator());
//        }
//
//
//        if (StrUtil.isNotBlank(queryModelPartDto.getCreateName())) {
//            queryWrapper.like("create_name", queryModelPartDto.getCreateName());
//        }
//        if (StrUtil.isNotBlank(queryModelPartDto.getEqCreateName())) {
//            queryWrapper.eq("create_name", queryModelPartDto.getEqCreateName());
//        }
//
//
//        if (StrUtil.isNotBlank(queryModelPartDto.getUpdater())) {
//            queryWrapper.like("updater", queryModelPartDto.getUpdater());
//        }
//        if (StrUtil.isNotBlank(queryModelPartDto.getEqUpdater())) {
//            queryWrapper.eq("updater", queryModelPartDto.getEqUpdater());
//        }
//
//
//        if (StrUtil.isNotBlank(queryModelPartDto.getUpdateName())) {
//            queryWrapper.like("update_name", queryModelPartDto.getUpdateName());
//        }
//        if (StrUtil.isNotBlank(queryModelPartDto.getEqUpdateName())) {
//            queryWrapper.eq("update_name", queryModelPartDto.getEqUpdateName());
//        }
//
//
//        if (queryModelPartDto.getUpdateTime() != null) {
//            queryWrapper.eq("update_time", queryModelPartDto.getUpdateTime());
//        }
//
//
//        if (queryModelPartDto.getDelFlag() != null) {
//            queryWrapper.eq("del_flag", queryModelPartDto.getDelFlag());
//        }
//
//        // 创建时间条件
//        if (queryModelPartDto.getStartCreateTime() != null) {
//            queryWrapper.ge("create_time", queryModelPartDto.getStartCreateTime());
//        }
//        if (queryModelPartDto.getEndCreateTime() != null) {
//            queryWrapper.le("create_time", queryModelPartDto.getEndCreateTime());
//        }
//        if (StrUtil.isBlank(queryModelPartDto.getSortColumn())) {
//            queryWrapper.orderByAsc("create_time");
//            queryWrapper.orderByAsc("id");
//        } else {
//            List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryModelPartDto.getSortColumn());
//            if (CollUtil.isNotEmpty(commonSortDtoList)) {
//                for (CommonSortDto sortDto : commonSortDtoList) {
//                    queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
//                }
//            }
//        }
//        return queryWrapper;
//    }
}
