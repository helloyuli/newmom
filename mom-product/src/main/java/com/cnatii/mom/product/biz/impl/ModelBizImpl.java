package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.product.dto.add.ModelAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.product.biz.ModelBiz;
import com.cnatii.mom.product.dao.ModelDao;
import com.cnatii.mom.product.entity.Model;
import com.cnatii.mom.product.mapper.ModelMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 款式基础信息 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@Service
public class ModelBizImpl extends ServiceImpl<ModelDao, Model> implements ModelBiz {

    private final ModelDao dao;

    @Autowired(required = false)
    public ModelBizImpl(ModelDao dao) {
        this.dao = dao;
    }


    /**
     * 新增款式基础信息信息
     *
     * @param addModelDto 新增款式基础信息信息
     * @return 新增款式基础信息信息
     */
    @Override
    public Boolean add(ModelAddDto addModelDto) {
        Model info = ModelMapper.INSTANCE.addDto2Entity(addModelDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setSourceType(StringUtils.defaultString(info.getSourceType()));
        info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
        info.setBrandId(StringUtils.defaultString(info.getBrandId()));
        info.setQuarterDictionaryDetailName(StringUtils.defaultString(info.getQuarterDictionaryDetailName()));
        info.setQuarterDictionaryDetailCode(StringUtils.defaultString(info.getQuarterDictionaryDetailCode()));
        info.setStageDictionaryDetailName(StringUtils.defaultString(info.getStageDictionaryDetailName()));
        info.setStageDictionaryDetailCode(StringUtils.defaultString(info.getStageDictionaryDetailCode()));
        info.setSexDictionaryDetailCode(StringUtils.defaultString(info.getSexDictionaryDetailCode()));
        info.setSexDictionaryDetailName(StringUtils.defaultString(info.getSexDictionaryDetailName()));
        info.setUdClothingDictionaryDetailName(StringUtils.defaultString(info.getUdClothingDictionaryDetailName()));
        info.setUdClothingDictionaryDetailCode(StringUtils.defaultString(info.getUdClothingDictionaryDetailCode()));
        info.setKnitWovenDictionaryDetailName(StringUtils.defaultString(info.getKnitWovenDictionaryDetailName()));
        info.setKnitWovenDictionaryDetailCode(StringUtils.defaultString(info.getKnitWovenDictionaryDetailCode()));
        info.setTopicId(StringUtils.defaultString(info.getTopicId()));
        info.setSeriesId(StringUtils.defaultString(info.getSeriesId()));
        info.setBusinessPieceId(StringUtils.defaultString(info.getBusinessPieceId()));
        info.setStoryPack(StringUtils.defaultString(info.getStoryPack()));
        info.setCrossBoundary(StringUtils.defaultString(info.getCrossBoundary()));
        info.setDesigner(StringUtils.defaultString(info.getDesigner()));


        return dao.insert(info) > 0;
    }


    /**
     * 批量新增款式基础信息信息
     *
     * @param addModelDtoList 批量新增款式基础信息信息
     * @return 批量新增款式基础信息信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelAddDto> addModelDtoList) {
        List<Model> infoList = ModelMapper.INSTANCE.addDtoList2Entity(addModelDtoList);

        int size = infoList.size();
        int count = 0;
        for (Model info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setSourceType(StringUtils.defaultString(info.getSourceType()));
            info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
            info.setBrandId(StringUtils.defaultString(info.getBrandId()));
            info.setQuarterDictionaryDetailName(StringUtils.defaultString(info.getQuarterDictionaryDetailName()));
            info.setQuarterDictionaryDetailCode(StringUtils.defaultString(info.getQuarterDictionaryDetailCode()));
            info.setStageDictionaryDetailName(StringUtils.defaultString(info.getStageDictionaryDetailName()));
            info.setStageDictionaryDetailCode(StringUtils.defaultString(info.getStageDictionaryDetailCode()));
            info.setSexDictionaryDetailName(StringUtils.defaultString(info.getSexDictionaryDetailName()));
            info.setSexDictionaryDetailCode(StringUtils.defaultString(info.getSexDictionaryDetailCode()));
            info.setUdClothingDictionaryDetailName(StringUtils.defaultString(info.getUdClothingDictionaryDetailName()));
            info.setUdClothingDictionaryDetailCode(StringUtils.defaultString(info.getUdClothingDictionaryDetailCode()));
            info.setKnitWovenDictionaryDetailName(StringUtils.defaultString(info.getKnitWovenDictionaryDetailName()));
            info.setKnitWovenDictionaryDetailCode(StringUtils.defaultString(info.getKnitWovenDictionaryDetailCode()));
            info.setTopicId(StringUtils.defaultString(info.getTopicId()));
            info.setSeriesId(StringUtils.defaultString(info.getSeriesId()));
            info.setBusinessPieceId(StringUtils.defaultString(info.getBusinessPieceId()));
            info.setStoryPack(StringUtils.defaultString(info.getStoryPack()));
            info.setCrossBoundary(StringUtils.defaultString(info.getCrossBoundary()));
            info.setDesigner(StringUtils.defaultString(info.getDesigner()));


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新款式基础信息信息
     *
     * @param modifyModelDto 更新款式基础信息信息
     * @return 更新款式基础信息信息
     */
    @Override
    public Boolean update(ModelModifyDto modifyModelDto) {
        Model info = ModelMapper.INSTANCE.modifyDto2Entity(modifyModelDto);


        UpdateWrapper<Model> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(Model::getId, info.getId())
                .set(Model::getMerchandiserName, info.getMerchandiserName())
                .set(Model::getPatternMakerName, info.getPatternMakerName())
                .set(Model::getMerchandiser, info.getMerchandiser())
                .set(Model::getPatternMaker, info.getPatternMaker())
                .set(Model::getCommodityMemo, info.getCommodityMemo())
                .set(Model::getQualityManagementMemo, info.getQualityManagementMemo())
                .set(Model::getTechnologyTransferMemo, info.getTechnologyTransferMemo());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除款式基础信息信息
     *
     * @param id 款式基础信息Id
     * @return 删除款式基础信息信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<Model> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Model::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询款式基础信息 信息
     *
     * @param queryModelDto 查询款式基础信息dto
     * @return 款式基础信息 信息
     */
    @Override
    public Model queryByModel(ModelQueryDto queryModelDto) {
        QueryWrapper<Model> queryWrapper = buildQueryWrapper(queryModelDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据款式基础信息ID查询款式基础信息信息
     *
     * @param id 款式基础信息ID
     * @return 根据款式基础信息ID查询款式基础信息信息
     */
    @Override
    public Model queryById(String id) {
        QueryWrapper<Model> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Model::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询款式基础信息列表（不分页）
     *
     * @param queryModelDto 查询款式基础信息dto
     * @return 款式基础信息列表
     */
    @Override
    public List<Model> queryList(ModelQueryDto queryModelDto) {

        // 1、查询款式基础信息列表信息
        return dao.selectList(buildQueryWrapper(queryModelDto));
    }

    @Override
    public List<String> queryIdList(ModelQueryDto queryModelDto) {
        QueryWrapper<Model> modelQueryWrapper = buildQueryWrapper(queryModelDto);
        modelQueryWrapper.select("id");
        List<Model> models = dao.selectList(modelQueryWrapper);
        if (CollUtil.isNotEmpty(models)) {
            return models.stream().map(Model::getId).toList();
        }
        return List.of();
    }

    /**
     * 批量查询款式基础信息列表
     *
     * @param ids 批量查询款式基础信息列表
     * @return 批量查询款式基础信息列表
     */
    @Override
    public List<Model> queryBatchList(List<String> ids) {
        return dao.selectBatchIds(ids);
    }


    /**
     * 分页查询款式基础信息列表
     *
     * @param queryModelDto 查询款式基础信息dto
     * @return 款式基础信息列表
     */
    @Override
    public PageInfo<ModelViewDto> queryModelPage(ModelQueryDto queryModelDto) {
        if (queryModelDto.getIndex() != null && queryModelDto.getSize() != null) {
            PageHelper.startPage(queryModelDto.getIndex(), queryModelDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款式基础信息列表信息
        List<Model> infoList = dao.selectList(buildQueryWrapper(queryModelDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<Model> srcPageInfo = new PageInfo<>(infoList);

        return ModelMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 分页查询订单统计信息
     *
     * @param queryModelDto 查询条件对象，包含分页参数和查询条件
     * @return 分页结果对象，包含订单统计信息列表和分页信息
     */
    @Override
    public PageInfo<ModelViewDto> queryOrderStatisticPage(ModelQueryDto queryModelDto) {
        if (queryModelDto.getIndex() != null && queryModelDto.getSize() != null) {
            PageHelper.startPage(queryModelDto.getIndex(), queryModelDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        List<ModelViewDto> infoList = dao.selectOrderStatisticList(this.prefixBuildQueryWrapper(queryModelDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelViewDto> srcPageInfo = new PageInfo<>(infoList);
        return srcPageInfo;
    }

    /**
     * 配套统计分页
     *
     * @param queryDto
     * @return
     */
    @Override
    public PageInfo<ModelViewDto> statisticsPage(ModelQueryDto queryDto) {

        if (queryDto.getIndex() != null && queryDto.getSize() != null) {
            PageHelper.startPage(queryDto.getIndex(), queryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }


        QueryWrapper<Model> queryWrapper = new QueryWrapper<>();
        // 款号或品名搜索条件
        if (StrUtil.isNotBlank(queryDto.getModelCode())) {
            queryWrapper.eq("a.model_code", queryDto.getModelCode());
        }
        if (StrUtil.isNotBlank(queryDto.getBrandId())) {
            queryWrapper.eq("a.brand_id", queryDto.getBrandId());
        }

        if (StrUtil.isNotBlank(queryDto.getQuarterDictionaryDetailCode())) {
            queryWrapper.eq("a.quarter_dictionary_detail_code", queryDto.getQuarterDictionaryDetailCode());
        }

        if (CollUtil.isNotEmpty(queryDto.getIdList())) {
            queryWrapper.in("a.id", queryDto.getIdList());
        }

        queryWrapper.eq("a.del_flag", 0);
        queryWrapper.eq("a.del_flag", 0);

        queryWrapper.isNotNull("b.id");
//        queryWrapper.groupBy("a.id, c.suit");


        List<ModelViewDto> infoList = dao.statisticsPage(queryWrapper);
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelViewDto> srcPageInfo = new PageInfo<>(infoList);

        return srcPageInfo;

    }

    /**
     * 组装查询款式基础信息条件信息
     *
     * @param queryModelDto 查询款式基础信息dto
     * @return 查询款式基础信息条件
     */
    private QueryWrapper<Model> buildQueryWrapper(ModelQueryDto queryModelDto) {
        QueryWrapper<Model> queryWrapper = QueryWrapperUtil.buildQueryWrapper(queryModelDto);
        if (StringUtils.isBlank(queryModelDto.getSortColumn())) {
            queryWrapper.orderByDesc("create_time");
        } else {
            List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryModelDto.getSortColumn());
            if (CollUtil.isNotEmpty(commonSortDtoList)) {
                for (CommonSortDto sortDto : commonSortDtoList) {
                    queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                }
            }
        }
        // ne阶段
        if (CollUtil.isNotEmpty(queryModelDto.getNotStageDictionaryDetailCodeList())) {
            queryWrapper.notIn("stage_dictionary_detail_code", queryModelDto.getNotStageDictionaryDetailCodeList());
        }
        // 是否复版
        if (queryModelDto.getReplicaStatus() != null) {
            if (queryModelDto.getReplicaStatus()) {
                queryWrapper.isNotNull("reproduce_times");
            } else {
                queryWrapper.isNull("reproduce_times");
            }
        }
        // 是否复版
        if (queryModelDto.getReproduceFlag() != null) {
            if (queryModelDto.getReproduceFlag() == 1) {
                queryWrapper.isNotNull("reproduce_times");
            } else if (queryModelDto.getReproduceFlag() == 0) {
                queryWrapper.isNull("reproduce_times");
            }
        }

        return queryWrapper;
    }

    /**
     * 组装查询明细条件信息
     *
     * @param queryDto
     * @return
     */
    private QueryWrapper<Model> prefixBuildQueryWrapper(ModelQueryDto queryDto) {
        QueryWrapper<Model> queryWrapper = QueryWrapperUtil.buildQueryWrapper(queryDto);
        // 款号或品名搜索条件
        if (StrUtil.isNotBlank(queryDto.getSearchCriteria())) {
            queryWrapper.like("model_code", queryDto.getSearchCriteria()).or().like("style_classify_name", queryDto.getSearchCriteria());
        }

        if (CollUtil.isNotEmpty(queryDto.getLikeLeftModelCodeList())) {
            for (String s : queryDto.getLikeLeftModelCodeList()) {
                queryWrapper.or().likeLeft("model_code", s);
            }
        }

        if (queryDto.getReplicaStatus() != null) {
            if (queryDto.getReplicaStatus()) {
                queryWrapper.isNotNull("reproduce_times");
            } else {
                queryWrapper.isNull("reproduce_times");
            }
        }

        if (Boolean.FALSE.equals(queryDto.getIsReproduceTimes())) {
            queryWrapper.isNull("reproduce_times");
        }

        if (queryDto.getReproduceFlag() != null) {
            if (queryDto.getReproduceFlag() == 0) {
                queryWrapper.isNull("reproduce_times");
            }
            if (queryDto.getReproduceFlag() == 1) {
                queryWrapper.isNotNull("reproduce_times");
            }
        }
        return queryWrapper;
    }
//
//    private QueryWrapper<Model> prefixBuildQueryWrapper(ModelQueryDto queryModelDto) {
//
//        QueryWrapper<Model> queryWrapper = new QueryWrapper<>();
//        // 款号或品名搜索条件
////        if (StrUtil.isNotBlank(queryModelDto.getSearchCriteria())) {
////            queryWrapper.like("model_code", queryModelDto.getSearchCriteria()).or().like("style_classify_name", queryModelDto.getSearchCriteria());
////        }
//        if (StrUtil.isNotBlank(queryModelDto.getId())) {
//            queryWrapper.eq("id", queryModelDto.getId());
//        }
//        if (StrUtil.isNotBlank(queryModelDto.getNeModelId())) {
//            queryWrapper.ne("id", queryModelDto.getNeModelId());
//        }
//
//        if (CollUtil.isNotEmpty(queryModelDto.getIdList())) {
//            queryWrapper.in("id", queryModelDto.getIdList());
//        }
//
//        if (StrUtil.isNotBlank(queryModelDto.getNeModelId())) {
//            queryWrapper.ne("id", queryModelDto.getNeModelId());
//        }
//
//        if (StrUtil.isNotBlank(queryModelDto.getTenantId())) {
//            queryWrapper.eq("tenant_id", queryModelDto.getTenantId());
//        }
//        if (StrUtil.isNotBlank(queryModelDto.getEqTenantId())) {
//            queryWrapper.eq("tenant_id", queryModelDto.getEqTenantId());
//        }
//
//        if (StrUtil.isNotBlank(queryModelDto.getModelCode())) {
//            queryWrapper.like("model_code", queryModelDto.getModelCode());
//        }
//        if (StrUtil.isNotBlank(queryModelDto.getEqModelCode())) {
//            queryWrapper.eq("model_code", queryModelDto.getEqModelCode());
//        }
//        if (CollUtil.isNotEmpty(queryModelDto.getModelCodeList())) {
//            queryWrapper.in("model_code", queryModelDto.getModelCodeList());
//        }
//        if (StrUtil.isNotBlank(queryModelDto.getLikeModelCode())) {
//            queryWrapper.like("model_code", queryModelDto.getLikeModelCode());
//        }
////
////        if (CollUtil.isNotEmpty(queryModelDto.getLikeLeftModelCodeList())) {
////            for (String s : queryModelDto.getLikeLeftModelCodeList()) {
////                queryWrapper.or().likeLeft("model_code", s);
////            }
////        }
//
//        if (queryModelDto.getEliminateStatus() != null) {
//            queryWrapper.eq("eliminate_status", queryModelDto.getEliminateStatus());
//        }
////        if (queryModelDto.getReplicaStatus() != null) {
////            if (queryModelDto.getReplicaStatus()) {
////                queryWrapper.isNotNull("reproduce_times");
////            } else {
////                queryWrapper.isNull("reproduce_times");
////            }
////        }
//
//        if (StrUtil.isNotBlank(queryModelDto.getSourceType())) {
//            queryWrapper.like("source_type", queryModelDto.getSourceType());
//        }
//        if (StrUtil.isNotBlank(queryModelDto.getEqSourceType())) {
//            queryWrapper.eq("source_type", queryModelDto.getEqSourceType());
//        }
//        if (queryModelDto.getSyncFlag() != null) {
//            queryWrapper.eq("sync_flag", queryModelDto.getSyncFlag());
//        }
//
//        if (StrUtil.isNotBlank(queryModelDto.getStyleClassifyId())) {
//            queryWrapper.eq("style_classify_id", queryModelDto.getStyleClassifyId());
//        }
//        if (StrUtil.isNotBlank(queryModelDto.getEqStyleClassifyId())) {
//            queryWrapper.eq("style_classify_id", queryModelDto.getEqStyleClassifyId());
//        }
//
//        if (StrUtil.isNotBlank(queryModelDto.getStyleClassifyName())) {
//            queryWrapper.likeRight("style_classify_name", queryModelDto.getStyleClassifyName());
//        }
//
//        if (StrUtil.isNotBlank(queryModelDto.getEqStyleClassifyName())) {
//            queryWrapper.eq("style_classify_name", queryModelDto.getEqStyleClassifyName());
//        }
//
//        if (StrUtil.isNotBlank(queryModelDto.getBrandId())) {
//            queryWrapper.eq("brand_id", queryModelDto.getBrandId());
//        }
//        if (StrUtil.isNotBlank(queryModelDto.getEqBrandId())) {
//            queryWrapper.eq("brand_id", queryModelDto.getEqBrandId());
//        }
//        if (StrUtil.isNotBlank(queryModelDto.getEqBrandName())) {
//            queryWrapper.eq("brand_name", queryModelDto.getEqBrandName());
//        }
//        if (CollUtil.isNotEmpty(queryModelDto.getBrandIdList())) {
//            queryWrapper.in("brand_id", queryModelDto.getBrandIdList());
//        }
//
//        if (StrUtil.isNotBlank(queryModelDto.getQuarterDictionaryDetailCode())) {
//            queryWrapper.eq("quarter_dictionary_detail_code", queryModelDto.getQuarterDictionaryDetailCode());
//        }
//        if (StrUtil.isNotBlank(queryModelDto.getEqQuarterDictionaryDetailCode())) {
//            queryWrapper.eq("quarter_dictionary_detail_code", queryModelDto.getEqQuarterDictionaryDetailCode());
//        }
//
//        if (CollUtil.isNotEmpty(queryModelDto.getQuarterDictionaryDetailCodeList())) {
//            queryWrapper.in("quarter_dictionary_detail_code", queryModelDto.getQuarterDictionaryDetailCodeList());
//        }
//
//
//        if (StrUtil.isNotBlank(queryModelDto.getStageDictionaryDetailCode())) {
//            queryWrapper.eq("stage_dictionary_detail_code", queryModelDto.getStageDictionaryDetailCode());
//        }
//        if (StrUtil.isNotBlank(queryModelDto.getEqStageDictionaryDetailCode())) {
//            queryWrapper.eq("stage_dictionary_detail_code", queryModelDto.getEqStageDictionaryDetailCode());
//        }
//        if (CollUtil.isNotEmpty(queryModelDto.getStageDictionaryDetailCodeList())) {
//            queryWrapper.in("stage_dictionary_detail_code", queryModelDto.getStageDictionaryDetailCodeList());
//        }
//        if (CollUtil.isNotEmpty(queryModelDto.getNotStageDictionaryDetailCodeList())) {
//            queryWrapper.notIn("stage_dictionary_detail_code", queryModelDto.getNotStageDictionaryDetailCodeList());
//        }
//
//        if (StrUtil.isNotBlank(queryModelDto.getSexDictionaryDetailCode())) {
//            queryWrapper.eq("sex_dictionary_detail_code", queryModelDto.getSexDictionaryDetailCode());
//        }
//        if (StrUtil.isNotBlank(queryModelDto.getEqSexDictionaryDetailCode())) {
//            queryWrapper.eq("sex_dictionary_detail_code", queryModelDto.getEqSexDictionaryDetailCode());
//        }
//
//        if (StrUtil.isNotBlank(queryModelDto.getUdClothingDictionaryDetailCode())) {
//            queryWrapper.eq("ud_clothing_dictionary_detail_code", queryModelDto.getUdClothingDictionaryDetailCode());
//        }
//        if (StrUtil.isNotBlank(queryModelDto.getEqUdClothingDictionaryDetailCode())) {
//            queryWrapper.eq("ud_clothing_dictionary_detail_code", queryModelDto.getEqUdClothingDictionaryDetailCode());
//        }
//
//        if (StrUtil.isNotBlank(queryModelDto.getKnitWovenDictionaryDetailCode())) {
//            queryWrapper.eq("knit_woven_dictionary_detail_code", queryModelDto.getKnitWovenDictionaryDetailCode());
//        }
//        if (StrUtil.isNotBlank(queryModelDto.getEqKnitWovenDictionaryDetailCode())) {
//            queryWrapper.eq("knit_woven_dictionary_detail_code", queryModelDto.getEqKnitWovenDictionaryDetailCode());
//        }
//
//
//        if (StrUtil.isNotBlank(queryModelDto.getTopicId())) {
//            queryWrapper.eq("topic_id", queryModelDto.getTopicId());
//        }
//        if (StrUtil.isNotBlank(queryModelDto.getEqTopicId())) {
//            queryWrapper.eq("topic_id", queryModelDto.getEqTopicId());
//        }
//
//
//        if (StrUtil.isNotBlank(queryModelDto.getSeriesId())) {
//            queryWrapper.eq("series_id", queryModelDto.getSeriesId());
//        }
//        if (StrUtil.isNotBlank(queryModelDto.getEqSeriesId())) {
//            queryWrapper.eq("series_id", queryModelDto.getEqSeriesId());
//        }
//
////        if (Boolean.FALSE.equals(queryModelDto.getIsReproduceTimes())) {
////            queryWrapper.isNull("reproduce_times");
////        }
//
//
//        if (StrUtil.isNotBlank(queryModelDto.getBusinessPieceId())) {
//            queryWrapper.eq("business_piece_id", queryModelDto.getBusinessPieceId());
//        }
//        if (StrUtil.isNotBlank(queryModelDto.getEqBusinessPieceId())) {
//            queryWrapper.eq("business_piece_id", queryModelDto.getEqBusinessPieceId());
//        }
//        if (StrUtil.isNotBlank(queryModelDto.getBusinessPieceName())) {
//            queryWrapper.eq("business_piece_name", queryModelDto.getBusinessPieceName());
//        }
//        if (StrUtil.isNotBlank(queryModelDto.getLikeBusinessPieceName())) {
//            queryWrapper.like("business_piece_name", queryModelDto.getLikeBusinessPieceName());
//        }
//
//        if (StrUtil.isNotBlank(queryModelDto.getPatternMakerName())) {
//            queryWrapper.like("pattern_maker_name", queryModelDto.getPatternMakerName());
//        }
//        if (StrUtil.isNotBlank(queryModelDto.getMerchandiserName())) {
//            queryWrapper.like("merchandiser_name", queryModelDto.getMerchandiserName());
//        }
//
//        if (StrUtil.isNotBlank(queryModelDto.getPatternMaker())) {
//            queryWrapper.eq("pattern_maker", queryModelDto.getPatternMaker());
//        }
//        if (CollUtil.isNotEmpty(queryModelDto.getPatternMakerList())) {
//            queryWrapper.in("pattern_maker", queryModelDto.getPatternMakerList());
//        }
//        if (StrUtil.isNotBlank(queryModelDto.getMerchandiser())) {
//            queryWrapper.eq("merchandiser", queryModelDto.getMerchandiser());
//        }
//        if (CollUtil.isNotEmpty(queryModelDto.getMerchandiserList())) {
//            queryWrapper.in("merchandiser", queryModelDto.getMerchandiserList());
//        }
//
//
//        // 交期查询区间
//        if (queryModelDto.getStartDeliveryDate() != null) {
//            queryWrapper.ge("delivery_date", queryModelDto.getStartDeliveryDate());
//        }
//        if (queryModelDto.getEndDeliveryDate() != null) {
//            queryWrapper.le("delivery_date", queryModelDto.getEndDeliveryDate());
//        }
//
//
//        if (StrUtil.isNotBlank(queryModelDto.getStoryPack())) {
//            queryWrapper.like("story_pack", queryModelDto.getStoryPack());
//        }
//        if (StrUtil.isNotBlank(queryModelDto.getEqStoryPack())) {
//            queryWrapper.eq("story_pack", queryModelDto.getEqStoryPack());
//        }
//
//
//        if (StrUtil.isNotBlank(queryModelDto.getCrossBoundary())) {
//            queryWrapper.like("cross_boundary", queryModelDto.getCrossBoundary());
//        }
//        if (StrUtil.isNotBlank(queryModelDto.getEqCrossBoundary())) {
//            queryWrapper.eq("cross_boundary", queryModelDto.getEqCrossBoundary());
//        }
//
//
//        if (queryModelDto.getListTime() != null) {
//            queryWrapper.eq("list_time", queryModelDto.getListTime());
//        }
//        // 创建时间条件
//        if (queryModelDto.getStartListTime() != null) {
//            queryWrapper.ge("list_time", queryModelDto.getStartListTime());
//        }
//        if (queryModelDto.getEndListTime() != null) {
//            queryWrapper.le("list_time", queryModelDto.getEndListTime());
//        }
//
//        if (StrUtil.isNotBlank(queryModelDto.getDesigner())) {
//            queryWrapper.like("designer", queryModelDto.getDesigner());
//        }
//        if (StrUtil.isNotBlank(queryModelDto.getEqDesigner())) {
//            queryWrapper.eq("designer", queryModelDto.getEqDesigner());
//        }
//        if (StrUtil.isNotBlank(queryModelDto.getCustomer())) {
//            //业务提的需要模糊查询
//            queryWrapper.like("customer", queryModelDto.getCustomer());
//        }
//
//        if (queryModelDto.getModelStatus() != null) {
//            queryWrapper.eq("model_status", queryModelDto.getModelStatus());
//        }
//        if (queryModelDto.getUrgentFlag() != null) {
//            queryWrapper.eq("urgent_flag", queryModelDto.getUrgentFlag());
//        }
//        if (StrUtil.isNotBlank(queryModelDto.getMainFabricId())) {
//            queryWrapper.eq("main_fabric_id", queryModelDto.getMainFabricId());
//        }
//
//        if (StrUtil.isNotBlank(queryModelDto.getCreator())) {
//            queryWrapper.like("creator", queryModelDto.getCreator());
//        }
//        if (StrUtil.isNotBlank(queryModelDto.getEqCreator())) {
//            queryWrapper.eq("creator", queryModelDto.getEqCreator());
//        }
//
//
//        if (StrUtil.isNotBlank(queryModelDto.getCreateName())) {
//            queryWrapper.like("create_name", queryModelDto.getCreateName());
//        }
//        if (StrUtil.isNotBlank(queryModelDto.getEqCreateName())) {
//            queryWrapper.eq("create_name", queryModelDto.getEqCreateName());
//        }
//
//
//        if (StrUtil.isNotBlank(queryModelDto.getUpdater())) {
//            queryWrapper.like("updater", queryModelDto.getUpdater());
//        }
//        if (StrUtil.isNotBlank(queryModelDto.getEqUpdater())) {
//            queryWrapper.eq("updater", queryModelDto.getEqUpdater());
//        }
//
//        if (StrUtil.isNotBlank(queryModelDto.getUpdateName())) {
//            queryWrapper.like("update_name", queryModelDto.getUpdateName());
//        }
//        if (StrUtil.isNotBlank(queryModelDto.getEqUpdateName())) {
//            queryWrapper.eq("update_name", queryModelDto.getEqUpdateName());
//        }
//
//
//        if (queryModelDto.getUpdateTime() != null) {
//            queryWrapper.eq("update_time", queryModelDto.getUpdateTime());
//        }
//
//
//        if (queryModelDto.getDelFlag() != null) {
//            queryWrapper.eq("del_flag", queryModelDto.getDelFlag());
//        }
//
//        // 创建时间条件
//        if (queryModelDto.getStartCreateTime() != null) {
//            queryWrapper.ge("create_time", queryModelDto.getStartCreateTime());
//        }
//        if (queryModelDto.getEndCreateTime() != null) {
//            queryWrapper.le("create_time", queryModelDto.getEndCreateTime());
//        }
////        if (queryModelDto.getReproduceFlag() != null) {
////            if (queryModelDto.getReproduceFlag() == 0) {
////                queryWrapper.isNull("reproduce_times");
////            }
////            if (queryModelDto.getReproduceFlag() == 1) {
////                queryWrapper.isNotNull("reproduce_times");
////            }
////        }
//        return queryWrapper;
//    }
}
