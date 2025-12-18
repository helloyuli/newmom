package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.ModelSizeAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelSizeModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelBomItemQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelSizeQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelSizeViewDto;
import com.cnatii.mom.product.biz.ModelSizeBiz;
import com.cnatii.mom.product.dao.ModelSizeDao;
import com.cnatii.mom.product.entity.ModelBomItem;
import com.cnatii.mom.product.entity.ModelSize;
import com.cnatii.mom.product.mapper.ModelSizeMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 款式基础信息-关联尺码 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2023-09-26
 */
@Service
public class ModelSizeBizImpl extends ServiceImpl<ModelSizeDao, ModelSize> implements ModelSizeBiz {

    private final ModelSizeDao dao;

    @Autowired(required = false)
    public ModelSizeBizImpl(ModelSizeDao dao) {
        this.dao = dao;
    }


    /**
     * 新增款式基础信息-关联尺码信息
     *
     * @param addModelSizeDto 新增款式基础信息-关联尺码信息
     * @return 新增款式基础信息-关联尺码信息
     */
    @Override
    public Boolean add(ModelSizeAddDto addModelSizeDto) {
        ModelSize info = ModelSizeMapper.INSTANCE.addDto2Entity(addModelSizeDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setSizeDictionaryDetailName(StringUtils.defaultString(info.getSizeDictionaryDetailName()));
        info.setSizeDictionaryDetailCode(StringUtils.defaultString(info.getSizeDictionaryDetailCode()));
        info.setDataSizeId(StringUtils.defaultString(info.getDataSizeId()));
        info.setDataSizeName(StringUtils.defaultString(info.getDataSizeName()));


        return dao.insert(info) > 0;
    }


    /**
     * 批量新增款式基础信息-关联尺码信息
     *
     * @param addModelSizeDtoList 批量新增款式基础信息-关联尺码信息
     * @return 批量新增款式基础信息-关联尺码信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelSizeAddDto> addModelSizeDtoList) {
        List<ModelSize> infoList = ModelSizeMapper.INSTANCE.addDtoList2Entity(addModelSizeDtoList);

        for (ModelSize info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setSizeDictionaryDetailName(StringUtils.defaultString(info.getSizeDictionaryDetailName()));
            info.setSizeDictionaryDetailCode(StringUtils.defaultString(info.getSizeDictionaryDetailCode()));
            info.setDataSizeId(StringUtils.defaultString(info.getDataSizeId()));
            info.setDataSizeName(StringUtils.defaultString(info.getDataSizeName()));
        }
        VOUtil.fillCreateList(infoList);
        this.saveBatch(infoList);
        return true;
    }


    /**
     * 更新款式基础信息-关联尺码信息
     *
     * @param modifyModelSizeDto 更新款式基础信息-关联尺码信息
     * @return 更新款式基础信息-关联尺码信息
     */
    @Override
    public Boolean update(ModelSizeModifyDto modifyModelSizeDto) {
        ModelSize info = ModelSizeMapper.INSTANCE.modifyDto2Entity(modifyModelSizeDto);


        UpdateWrapper<ModelSize> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelSize::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除款式基础信息-关联尺码信息
     *
     * @param id 款式基础信息-关联尺码Id
     * @return 删除款式基础信息-关联尺码信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelSize> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelSize::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 删除款式基础信息-关联尺码信息
     *
     * @param idList 款式基础信息-关联尺码Id
     * @return 删除款式基础信息-关联尺码信息
     */
    @Override
    public Boolean batchDelete(List<String> idList) {
        QueryWrapper<ModelSize> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().in(ModelSize::getId, idList);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询款式基础信息-关联尺码 信息
     *
     * @param queryModelSizeDto 查询款式基础信息-关联尺码dto
     * @return 款式基础信息-关联尺码 信息
     */
    @Override
    public ModelSize queryByModel(ModelSizeQueryDto queryModelSizeDto) {
        QueryWrapper<ModelSize> queryWrapper = buildQueryWrapper(queryModelSizeDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据款式基础信息-关联尺码ID查询款式基础信息-关联尺码信息
     *
     * @param id 款式基础信息-关联尺码ID
     * @return 根据款式基础信息-关联尺码ID查询款式基础信息-关联尺码信息
     */
    @Override
    public ModelSize queryById(String id) {
        QueryWrapper<ModelSize> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelSize::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询款式基础信息-关联尺码列表（不分页）
     *
     * @param queryModelSizeDto 查询款式基础信息-关联尺码dto
     * @return 款式基础信息-关联尺码列表
     */
    @Override
    public List<ModelSize> queryList(ModelSizeQueryDto queryModelSizeDto) {

        // 1、查询款式基础信息-关联尺码列表信息
        return dao.selectList(buildQueryWrapper(queryModelSizeDto));
    }


    /**
     * 分页查询款式基础信息-关联尺码列表
     *
     * @param queryModelSizeDto 查询款式基础信息-关联尺码dto
     * @return 款式基础信息-关联尺码列表
     */
    @Override
    public PageInfo<ModelSizeViewDto> queryModelSizePage(ModelSizeQueryDto queryModelSizeDto) {
        if (queryModelSizeDto.getIndex() != null && queryModelSizeDto.getSize() != null) {
            PageHelper.startPage(queryModelSizeDto.getIndex(), queryModelSizeDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款式基础信息-关联尺码列表信息
        List<ModelSize> infoList = dao.selectList(buildQueryWrapper(queryModelSizeDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelSize> srcPageInfo = new PageInfo<>(infoList);

        return ModelSizeMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public Boolean batchUpdate(List<ModelSizeModifyDto> modifySizeDtoLsit) {
        List<ModelSize> infoList = ModelSizeMapper.INSTANCE.modifyDto2EntityList(modifySizeDtoLsit);

        return this.updateBatchById(infoList);

    }




    /**
     * 组装查询明细条件信息
     * @param queryDto
     * @return
     */
    private QueryWrapper<ModelSize> buildQueryWrapper(ModelSizeQueryDto queryDto) {
        QueryWrapper<ModelSize> queryWrapper = QueryWrapperUtil.buildQueryWrapper(queryDto);
        queryWrapper.orderByAsc("sort");

        return queryWrapper;
    }
//
//
//    /**
//     * 组装查询款式基础信息-关联尺码条件信息
//     *
//     * @param queryModelSizeDto 查询款式基础信息-关联尺码dto
//     * @return 查询款式基础信息-关联尺码条件
//     */
//    private QueryWrapper<ModelSize> buildQueryWrapper(ModelSizeQueryDto queryModelSizeDto) {
//        QueryWrapper<ModelSize> queryWrapper = new QueryWrapper<>();
//
//
//        if (StrUtil.isNotBlank(queryModelSizeDto.getId())) {
//            queryWrapper.eq("id", queryModelSizeDto.getId());
//        }
//
//        if (CollUtil.isNotEmpty(queryModelSizeDto.getIdList())) {
//            queryWrapper.in("id", queryModelSizeDto.getIdList());
//        }
//
//
//        if (StrUtil.isNotBlank(queryModelSizeDto.getTenantId())) {
//            queryWrapper.eq("tenant_id", queryModelSizeDto.getTenantId());
//        }
//        if (StrUtil.isNotBlank(queryModelSizeDto.getEqTenantId())) {
//            queryWrapper.eq("tenant_id", queryModelSizeDto.getEqTenantId());
//        }
//
//
//        if (StrUtil.isNotBlank(queryModelSizeDto.getModelId())) {
//            queryWrapper.eq("model_id", queryModelSizeDto.getModelId());
//        }
//        if (StrUtil.isNotBlank(queryModelSizeDto.getEqModelId())) {
//            queryWrapper.eq("model_id", queryModelSizeDto.getEqModelId());
//        }
//        if (CollUtil.isNotEmpty(queryModelSizeDto.getModelIdList())) {
//            queryWrapper.in("model_id", queryModelSizeDto.getModelIdList());
//        }
//
//
//        if (StrUtil.isNotBlank(queryModelSizeDto.getSizeDictionaryDetailName())) {
//            queryWrapper.like("size_dictionary_detail_name", queryModelSizeDto.getSizeDictionaryDetailName());
//        }
//        if (StrUtil.isNotBlank(queryModelSizeDto.getEqSizeDictionaryDetailName())) {
//            queryWrapper.eq("size_dictionary_detail_name", queryModelSizeDto.getEqSizeDictionaryDetailName());
//        }
//
//
//        if (StrUtil.isNotBlank(queryModelSizeDto.getSizeDictionaryDetailCode())) {
//            queryWrapper.like("size_dictionary_detail_code", queryModelSizeDto.getSizeDictionaryDetailCode());
//        }
//        if (StrUtil.isNotBlank(queryModelSizeDto.getEqSizeDictionaryDetailCode())) {
//            queryWrapper.eq("size_dictionary_detail_code", queryModelSizeDto.getEqSizeDictionaryDetailCode());
//        }
//
//
//        if (StrUtil.isNotBlank(queryModelSizeDto.getDataSizeId())) {
//            queryWrapper.like("data_size_id", queryModelSizeDto.getDataSizeId());
//        }
//        if (StrUtil.isNotBlank(queryModelSizeDto.getEqDataSizeId())) {
//            queryWrapper.eq("data_size_id", queryModelSizeDto.getEqDataSizeId());
//        }
//
//
//        if (StrUtil.isNotBlank(queryModelSizeDto.getDataSizeName())) {
//            queryWrapper.eq("data_size_name", queryModelSizeDto.getDataSizeName());
//        }
//        if (StrUtil.isNotBlank(queryModelSizeDto.getEqDataSizeName())) {
//            queryWrapper.eq("data_size_name", queryModelSizeDto.getEqDataSizeName());
//        }
//
//
//        if (CollUtil.isNotEmpty(queryModelSizeDto.getDataSizeNameList())) {
//            queryWrapper.in("data_size_name", queryModelSizeDto.getDataSizeNameList());
//        }
//        if (queryModelSizeDto.getSort() != null) {
//            queryWrapper.eq("sort", queryModelSizeDto.getSort());
//        }
//
//
//        if (StrUtil.isNotBlank(queryModelSizeDto.getCreator())) {
//            queryWrapper.like("creator", queryModelSizeDto.getCreator());
//        }
//        if (StrUtil.isNotBlank(queryModelSizeDto.getEqCreator())) {
//            queryWrapper.eq("creator", queryModelSizeDto.getEqCreator());
//        }
//
//
//        if (StrUtil.isNotBlank(queryModelSizeDto.getCreateName())) {
//            queryWrapper.like("create_name", queryModelSizeDto.getCreateName());
//        }
//        if (StrUtil.isNotBlank(queryModelSizeDto.getEqCreateName())) {
//            queryWrapper.eq("create_name", queryModelSizeDto.getEqCreateName());
//        }
//
//
//        if (StrUtil.isNotBlank(queryModelSizeDto.getUpdater())) {
//            queryWrapper.like("updater", queryModelSizeDto.getUpdater());
//        }
//        if (StrUtil.isNotBlank(queryModelSizeDto.getEqUpdater())) {
//            queryWrapper.eq("updater", queryModelSizeDto.getEqUpdater());
//        }
//
//
//        if (StrUtil.isNotBlank(queryModelSizeDto.getUpdateName())) {
//            queryWrapper.like("update_name", queryModelSizeDto.getUpdateName());
//        }
//        if (StrUtil.isNotBlank(queryModelSizeDto.getEqUpdateName())) {
//            queryWrapper.eq("update_name", queryModelSizeDto.getEqUpdateName());
//        }
//
//
//        if (queryModelSizeDto.getUpdateTime() != null) {
//            queryWrapper.eq("update_time", queryModelSizeDto.getUpdateTime());
//        }
//
//
//        if (queryModelSizeDto.getDelFlag() != null) {
//            queryWrapper.eq("del_flag", queryModelSizeDto.getDelFlag());
//        }
//
//        // 创建时间条件
//        if (queryModelSizeDto.getStartCreateTime() != null) {
//            queryWrapper.ge("create_time", queryModelSizeDto.getStartCreateTime());
//        }
//        if (queryModelSizeDto.getEndCreateTime() != null) {
//            queryWrapper.le("create_time", queryModelSizeDto.getEndCreateTime());
//        }
//
//        queryWrapper.orderByAsc("sort");
//        if (StrUtil.isBlank(queryModelSizeDto.getSortColumn())) {
//            queryWrapper.orderByDesc("create_time");
//            queryWrapper.orderByDesc("id");
//        } else {
//            List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryModelSizeDto.getSortColumn());
//            if (CollUtil.isNotEmpty(commonSortDtoList)) {
//                for (CommonSortDto sortDto : commonSortDtoList) {
//                    queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
//                }
//            }
//        }
//        return queryWrapper;
//    }
}
