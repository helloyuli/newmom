package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.enums.product.AnalysisArticleStatus;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.product.biz.ModelAnalysisBiz;
import com.cnatii.mom.product.dao.ModelAnalysisDao;
import com.cnatii.mom.product.entity.ModelAnalysis;
import com.cnatii.mom.product.mapper.ModelAnalysisMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 款式工序法分析表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-12-05
 */
@Service
public class ModelAnalysisBizImpl extends ServiceImpl<ModelAnalysisDao, ModelAnalysis> implements ModelAnalysisBiz {

    private final ModelAnalysisDao dao;

    @Autowired(required = false)
    public ModelAnalysisBizImpl(ModelAnalysisDao dao) {
        this.dao = dao;
    }


    /**
     * 新增款式工序法分析表信息
     *
     * @param addModelAnalysisDto 新增款式工序法分析表信息
     * @return 新增款式工序法分析表信息
     */
    @Override
    public ModelAnalysis add(ModelAnalysisAddDto addModelAnalysisDto) {
        ModelAnalysis info = ModelAnalysisMapper.INSTANCE.addDto2Entity(addModelAnalysisDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));

        if (dao.insert(info) > 0) {
            return info;
        }
        return null;
    }


    /**
     * 批量新增款式工序法分析表信息
     *
     * @param addModelAnalysisDtoList 批量新增款式工序法分析表信息
     * @return 批量新增款式工序法分析表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelAnalysisAddDto> addModelAnalysisDtoList) {
        List<ModelAnalysis> infoList = ModelAnalysisMapper.INSTANCE.addDtoList2Entity(addModelAnalysisDtoList);

        int size = infoList.size();
        int count = 0;
        for (ModelAnalysis info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新款式工序法分析表信息
     *
     * @param modifyModelAnalysisDto 更新款式工序法分析表信息
     * @return 更新款式工序法分析表信息
     */
    @Override
    public Boolean update(ModelAnalysisModifyDto modifyModelAnalysisDto) {
        ModelAnalysis info = ModelAnalysisMapper.INSTANCE.modifyDto2Entity(modifyModelAnalysisDto);

        UpdateWrapper<ModelAnalysis> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelAnalysis::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除款式工序法分析表信息
     *
     * @param id 款式工序法分析表Id
     * @return 删除款式工序法分析表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelAnalysis> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelAnalysis::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询款式工序法分析表 信息
     *
     * @param queryModelAnalysisDto 查询款式工序法分析表dto
     * @return 款式工序法分析表 信息
     */
    @Override
    public ModelAnalysis queryByModel(ModelAnalysisQueryDto queryModelAnalysisDto) {
        QueryWrapper<ModelAnalysis> queryWrapper = buildQueryWrapper(queryModelAnalysisDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据款式工序法分析表ID查询款式工序法分析表信息
     *
     * @param id 款式工序法分析表ID
     * @return 根据款式工序法分析表ID查询款式工序法分析表信息
     */
    @Override
    public ModelAnalysis queryById(String id) {
        QueryWrapper<ModelAnalysis> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelAnalysis::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询款式工序法分析表列表（不分页）
     *
     * @param queryModelAnalysisDto 查询款式工序法分析表dto
     * @return 款式工序法分析表列表
     */
    @Override
    public List<ModelAnalysis> queryList(ModelAnalysisQueryDto queryModelAnalysisDto) {

        // 1、查询款式工序法分析表列表信息
        return dao.selectList(buildQueryWrapper(queryModelAnalysisDto));
    }


    /**
     * 分页查询款式工序法分析表列表
     *
     * @param queryModelAnalysisDto 查询款式工序法分析表dto
     * @return 款式工序法分析表列表
     */
    @Override
    public PageInfo<ModelAnalysisViewDto> queryModelAnalysisPage(ModelAnalysisQueryDto queryModelAnalysisDto) {
        if (queryModelAnalysisDto.getIndex() != null && queryModelAnalysisDto.getSize() != null) {
            PageHelper.startPage(queryModelAnalysisDto.getIndex(), queryModelAnalysisDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款式工序法分析表列表信息
        List<ModelAnalysis> infoList = dao.selectList(buildQueryWrapper(queryModelAnalysisDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelAnalysis> srcPageInfo = new PageInfo<>(infoList);

        return ModelAnalysisMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 查询货号维度的款式工序分析数据
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link ModelAnalysisViewDto}>
     */
    @Override
    public PageInfo<ModelAnalysisViewDto> queryArticleList(ModelAnalysisQueryDto queryDto) {
        if (queryDto.getIndex() != null && queryDto.getSize() != null) {
            PageHelper.startPage(queryDto.getIndex(), queryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }
        // 1、查询款式工序法分析表列表信息
        List<ModelAnalysisViewDto> viewDtoList = dao.queryArticleList(buildConnectQueryWrapper(queryDto));
        if (CollUtil.isEmpty(viewDtoList)) {
            return null;
        }

        return new PageInfo<>(viewDtoList);
    }

    /**
     * 工价创建分页查询
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link ModelAnalysisViewDto }>
     */
    @Override
    public PageInfo<ModelAnalysisViewDto> queryPriceCreatePage(ModelAnalysisQueryDto queryDto) {
        if (queryDto.getIndex() != null && queryDto.getSize() != null) {
            PageHelper.startPage(queryDto.getIndex(), queryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }
        // 1、查询款式工序法分析表列表信息
        List<ModelAnalysisViewDto> viewDtoList = dao.queryPriceCreatePage(buildPriceCreateQueryWrapper(queryDto));
        if (CollUtil.isEmpty(viewDtoList)) {
            return null;
        }

        return new PageInfo<>(viewDtoList);
    }

    /**
     * 获取货号维度的款式工序分析数据
     *
     * @param queryModelAnalysisDto 获取货号维度的款式工序分析数据dto
     * @return {@link List}<{@link ModelAnalysisViewDto}>
     */
    @Override
    public PageInfo<ModelAnalysisViewDto> queryCropPriceCreatePage(ModelAnalysisQueryDto queryModelAnalysisDto) {
        if (queryModelAnalysisDto.getIndex() != null && queryModelAnalysisDto.getSize() != null) {
            PageHelper.startPage(queryModelAnalysisDto.getIndex(), queryModelAnalysisDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }
        // 1、查询款式工序法分析表列表信息
        List<ModelAnalysisViewDto> viewDtoList = dao.queryCropPriceCreatePage(buildPriceCreateQueryWrapper(queryModelAnalysisDto));
        if (CollUtil.isEmpty(viewDtoList)) {
            return null;
        }

        return new PageInfo<>(viewDtoList);
    }

    /**
     * 查询版本货号维度的款式工序分析数据
     *
     * @param queryDto 查询参数
     * @return {@link PageInfo }<{@link ModelAnalysisViewDto }>
     */
    @Override
    public PageInfo<ModelAnalysisViewDto> queryVersionArticleList(ModelAnalysisQueryDto queryDto) {
        if (queryDto.getIndex() != null && queryDto.getSize() != null) {
            PageHelper.startPage(queryDto.getIndex(), queryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }
        // 1、查询款式工序法分析表列表信息
        List<ModelAnalysisViewDto> viewDtoList = dao.queryVersionArticleList(buildVersionQueryWrapper(queryDto));
        if (CollUtil.isEmpty(viewDtoList)) {
            return null;
        }

        return new PageInfo<>(viewDtoList);
    }

    /**
     * 查询版本货号维度的款式工序分析数据
     *
     * @param queryDto 查询dto
     * @return {@link Wrapper }<{@link ModelAnalysis }>
     */
    private Wrapper<ModelAnalysis> buildVersionQueryWrapper(ModelAnalysisQueryDto queryDto) {
        QueryWrapper<ModelAnalysis> queryWrapper = new QueryWrapper<>();
        //货号
        if (StrUtil.isNotBlank(queryDto.getLikeArticleNo())) {
            queryWrapper.like("b.article_no", queryDto.getLikeArticleNo());
        }

        if (StrUtil.isNotBlank(queryDto.getProduceArticleNo())) {
            queryWrapper.ne("b.produce_article_no", queryDto.getProduceArticleNo());
        }

        initQuery(queryDto, queryWrapper);

        return queryWrapper;
    }

    /**
     * 构建查询包装器
     *
     * @param queryDto     查询dto
     * @param queryWrapper 查询包装器
     */
    private void initQuery(ModelAnalysisQueryDto queryDto, QueryWrapper<ModelAnalysis> queryWrapper) {
        //款号
        queryWrapper.eq("a.del_flag", BooleanEnum.NO.getCode().intValue());
        if (StrUtil.isNotBlank(queryDto.getModelCode())) {
            queryWrapper.eq("c.model_code", queryDto.getModelCode());
        }
        if (StrUtil.isNotBlank(queryDto.getLikeModelCode())) {
            queryWrapper.like("c.model_code", queryDto.getLikeModelCode());
        }

        //款式类型
        if (StrUtil.isNotBlank(queryDto.getStyleClassifyName())) {
            queryWrapper.like("c.style_classify_name", queryDto.getStyleClassifyName());
        }
        //品牌名称
        if (StrUtil.isNotBlank(queryDto.getBrandName())) {
            queryWrapper.like("c.brand_name", queryDto.getBrandName());
        }
        //品牌主键
        if (StrUtil.isNotBlank(queryDto.getBrandId())) {
            queryWrapper.eq("c.brand_id", queryDto.getBrandId());
        }
        //季节
        if (StrUtil.isNotBlank(queryDto.getQuarterDictionaryDetailCode())) {
            queryWrapper.eq("c.quarter_dictionary_detail_code", queryDto.getQuarterDictionaryDetailCode());
        }
        //款式主键
        if (StrUtil.isNotBlank(queryDto.getModelId())) {
            queryWrapper.eq("a.model_id", queryDto.getModelId());
        }
        //不等于的款式主键
        if (StrUtil.isNotBlank(queryDto.getNeModelId())) {
            queryWrapper.ne("a.model_id", queryDto.getNeModelId());
        }

        //阶段筛选条件
        if (queryDto.getStage() != null) {
            queryWrapper.eq("a.stage", queryDto.getStage());
        }
        // 创建时间条件
        if (queryDto.getStartCreateTime() != null) {
            queryWrapper.ge("a.create_time", queryDto.getStartCreateTime());
        }
        if (queryDto.getEndCreateTime() != null) {
            queryWrapper.le("a.create_time", queryDto.getEndCreateTime());
        }
        if (StrUtil.isBlank(queryDto.getSortColumn())) {
            queryWrapper.orderByDesc("create_time");
        } else {
            List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryDto.getSortColumn());
            if (CollUtil.isNotEmpty(commonSortDtoList)) {
                for (CommonSortDto sortDto : commonSortDtoList) {
                    queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                }
            }
        }
    }


    private QueryWrapper<ModelAnalysis> buildPriceCreateQueryWrapper(ModelAnalysisQueryDto queryModelAnalysisDto) {
        {
            QueryWrapper<ModelAnalysis> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("a.del_flag", BooleanEnum.NO.getCode().intValue());
            filterArticleWorkshopStatus(queryModelAnalysisDto, queryWrapper);
            filterProductModel(queryModelAnalysisDto, queryWrapper);
            if (StrUtil.isBlank(queryModelAnalysisDto.getSortColumn())) {
                queryWrapper.orderByDesc("b.create_time");
            }
            return queryWrapper;
        }
    }

    private static void filterProductModel(ModelAnalysisQueryDto queryModelAnalysisDto, QueryWrapper<ModelAnalysis> queryWrapper) {
        //货号
        if (StrUtil.isNotBlank(queryModelAnalysisDto.getModelCode())) {
            queryWrapper.like("c.model_code", queryModelAnalysisDto.getModelCode());
        }
        //季节
        if (StrUtil.isNotBlank(queryModelAnalysisDto.getQuarterDictionaryDetailCode())) {
            queryWrapper.eq("c.quarter_dictionary_detail_code", queryModelAnalysisDto.getQuarterDictionaryDetailCode());
        }
        //阶段
        if (StrUtil.isNotBlank(queryModelAnalysisDto.getStageDictionaryDetailCode())) {
            queryWrapper.eq("c.stage_dictionary_detail_code", queryModelAnalysisDto.getStageDictionaryDetailCode());
        }
        //品牌
        if (StrUtil.isNotBlank(queryModelAnalysisDto.getBrandId())) {
            queryWrapper.eq("c.brand_id", queryModelAnalysisDto.getBrandId());
        }
        if (StrUtil.isNotBlank(queryModelAnalysisDto.getStyleClassifyId())) {
            queryWrapper.eq("c.style_classify_id", queryModelAnalysisDto.getStyleClassifyId());
        }
    }

    private static void filterArticleWorkshopStatus(ModelAnalysisQueryDto queryModelAnalysisDto, QueryWrapper<ModelAnalysis> queryWrapper) {
        //货号
        if (StrUtil.isNotBlank(queryModelAnalysisDto.getArticleNo())) {
            queryWrapper.like("b.article_no", queryModelAnalysisDto.getArticleNo());
        }
        //货号状态
        if (queryModelAnalysisDto.getArticleStatus() != null) {
            queryWrapper.eq("b.status", queryModelAnalysisDto.getArticleStatus());
        }
        //提交状态
        if (queryModelAnalysisDto.getAuditSubmitFlag() != null) {
            queryWrapper.eq("b.audit_submit_flag", queryModelAnalysisDto.getAuditSubmitFlag());
        }
        if (queryModelAnalysisDto.getPriceCreateFlag() != null) {
//                queryWrapper.in("b.status", CollUtil.toList(AnalysisArticleStatus.NO_CREATED.getCode(),
//                        AnalysisArticleStatus.CREATED_UPLOADED.getCode()));
            queryWrapper.eq("b.status", AnalysisArticleStatus.NO_CREATED.getCode());
        }
        if (queryModelAnalysisDto.getPriceConfirmFlag() != null) {
            queryWrapper.eq("b.status", AnalysisArticleStatus.CREATED_NO_UPLOAD.getCode());
            queryWrapper.like("b.confirm_person", LoginHelper.getUserId());
        }
        if (queryModelAnalysisDto.getSyncPriceFlag() != null) {
            queryWrapper.in("b.status", CollUtil.toList(AnalysisArticleStatus.CREATED_UPLOADED.getCode(), AnalysisArticleStatus.BACK.getCode()));
        }

        if (queryModelAnalysisDto.getPriceCreateTag() != null) {
            queryWrapper.in("b.status", AnalysisArticleStatus.NO_CREATED.getCode(), AnalysisArticleStatus.CREATED_NO_UPLOAD.getCode(), AnalysisArticleStatus.BACK.getCode());
        }
        if (queryModelAnalysisDto.getAuditStatus() != null) {
            queryWrapper.eq("b.audit_status", queryModelAnalysisDto.getAuditStatus());
        }
        if (queryModelAnalysisDto.getAuditFlag() != null) {
            queryWrapper.like("b.audit_person", LoginHelper.getUserId());
        }
        //工段(仅给配套工价列表查询条件使用)
        if (StrUtil.isNotBlank(queryModelAnalysisDto.getWorkshop())) {
            queryWrapper.eq("b.workshop", queryModelAnalysisDto.getWorkshop());
        }
    }

    /**
     * 关联表查询条件构造器
     *
     * @param queryModelAnalysisDto 查询模型分析dto
     * @return {@link QueryWrapper}<{@link ModelAnalysis}>
     */
    private QueryWrapper<ModelAnalysis> buildConnectQueryWrapper(ModelAnalysisQueryDto queryModelAnalysisDto) {
        {
            QueryWrapper<ModelAnalysis> queryWrapper = new QueryWrapper<>();
            //有模糊匹配货号 说明是复制其他款式 不需要区分货号
            if (StrUtil.isNotBlank(queryModelAnalysisDto.getLikeArticleNo())) {
                queryWrapper.like("b.colour_article_no", queryModelAnalysisDto.getLikeArticleNo());
            } else {
                // 无则复制当前款号 需要区分不同货号
                if (StrUtil.isNotBlank(queryModelAnalysisDto.getArticleNo())) {
                    queryWrapper.ne("b.colour_article_no", queryModelAnalysisDto.getArticleNo());
                }
            }

            initQuery(queryModelAnalysisDto, queryWrapper);
            return queryWrapper;
        }
    }


    /**
     * 组装查询款式工序法分析表条件信息
     *
     * @param queryModelAnalysisDto 查询款式工序法分析表dto
     * @return 查询款式工序法分析表条件
     */
    private QueryWrapper<ModelAnalysis> buildQueryWrapper(ModelAnalysisQueryDto queryModelAnalysisDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryModelAnalysisDto);
    }
}
