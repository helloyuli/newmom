package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskProocessAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskProocessModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskProocessQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskProocessViewDto;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskProocessBiz;
import com.cnatii.mom.pdm.dao.ModelSamplingTaskProocessDao;
import com.cnatii.mom.pdm.entity.ModelSamplingTaskProocess;
import com.cnatii.mom.pdm.mapper.ModelSamplingTaskProocessMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 款式打样任务流程配置表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Service
public class ModelSamplingTaskProocessBizImpl extends ServiceImpl<ModelSamplingTaskProocessDao, ModelSamplingTaskProocess> implements ModelSamplingTaskProocessBiz {

    private final ModelSamplingTaskProocessDao dao;

    @Autowired(required = false)
    public ModelSamplingTaskProocessBizImpl(ModelSamplingTaskProocessDao dao) {
        this.dao = dao;
    }


    /**
     * 新增款式打样任务流程配置表信息
     *
     * @param addModelSamplingTaskProocessDto 新增款式打样任务流程配置表信息
     * @return 新增款式打样任务流程配置表信息
     */
    @Override
    public Boolean add(ModelSamplingTaskProocessAddDto addModelSamplingTaskProocessDto) {
        ModelSamplingTaskProocess info = ModelSamplingTaskProocessMapper.INSTANCE.addDto2Entity(addModelSamplingTaskProocessDto);
        if (addModelSamplingTaskProocessDto.getIsAutoFillSpecial() != null && addModelSamplingTaskProocessDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addModelSamplingTaskProocessDto.getIsAutoFill() != null && addModelSamplingTaskProocessDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setSampleingTaskId(StringUtils.defaultString(info.getSampleingTaskId()));
        info.setProcessName(StringUtils.defaultString(info.getProcessName()));
        info.setDefaultResponsibilityPersonId(StringUtils.defaultString(info.getDefaultResponsibilityPersonId()));
        info.setDefaultResponsibilityPersonName(StringUtils.defaultString(info.getDefaultResponsibilityPersonName()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));
        info.setUploadFile(StringUtils.defaultString(info.getUploadFile()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增款式打样任务流程配置表信息
     *
     * @param addModelSamplingTaskProocessDtoList 批量新增款式打样任务流程配置表信息
     * @return 批量新增款式打样任务流程配置表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelSamplingTaskProocessAddDto> addModelSamplingTaskProocessDtoList) {
        List<ModelSamplingTaskProocess> infoList = ModelSamplingTaskProocessMapper.INSTANCE.addDtoList2Entity(addModelSamplingTaskProocessDtoList);
        if (addModelSamplingTaskProocessDtoList.get(0).getIsAutoFill() != null && addModelSamplingTaskProocessDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addModelSamplingTaskProocessDtoList.get(0).getIsAutoFillSpecial() != null && addModelSamplingTaskProocessDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (ModelSamplingTaskProocess info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setSampleingTaskId(StringUtils.defaultString(info.getSampleingTaskId()));
            info.setProcessName(StringUtils.defaultString(info.getProcessName()));
            info.setDefaultResponsibilityPersonId(StringUtils.defaultString(info.getDefaultResponsibilityPersonId()));
            info.setDefaultResponsibilityPersonName(StringUtils.defaultString(info.getDefaultResponsibilityPersonName()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));
            info.setUploadFile(StringUtils.defaultString(info.getUploadFile()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新款式打样任务流程配置表信息
     *
     * @param modifyModelSamplingTaskProocessDto 更新款式打样任务流程配置表信息
     * @return 更新款式打样任务流程配置表信息
     */
    @Override
    public Boolean update(ModelSamplingTaskProocessModifyDto modifyModelSamplingTaskProocessDto) {
        ModelSamplingTaskProocess info = ModelSamplingTaskProocessMapper.INSTANCE.modifyDto2Entity(modifyModelSamplingTaskProocessDto);
        if (modifyModelSamplingTaskProocessDto.getIsAutoFillSpecial() != null && modifyModelSamplingTaskProocessDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyModelSamplingTaskProocessDto.getIsAutoFill() != null && modifyModelSamplingTaskProocessDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ModelSamplingTaskProocess> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelSamplingTaskProocess::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除款式打样任务流程配置表信息
     *
     * @param id 款式打样任务流程配置表Id
     * @return 删除款式打样任务流程配置表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelSamplingTaskProocess> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelSamplingTaskProocess::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询款式打样任务流程配置表 信息
     *
     * @param queryModelSamplingTaskProocessDto 查询款式打样任务流程配置表dto
     * @return 款式打样任务流程配置表 信息
     */
    @Override
    public ModelSamplingTaskProocess queryByModel(ModelSamplingTaskProocessQueryDto queryModelSamplingTaskProocessDto) {
        QueryWrapper<ModelSamplingTaskProocess> queryWrapper = buildQueryWrapper(queryModelSamplingTaskProocessDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据款式打样任务流程配置表ID查询款式打样任务流程配置表信息
     *
     * @param id 款式打样任务流程配置表ID
     * @return 根据款式打样任务流程配置表ID查询款式打样任务流程配置表信息
     */
    @Override
    public ModelSamplingTaskProocess queryById(String id) {
        QueryWrapper<ModelSamplingTaskProocess> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelSamplingTaskProocess::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询款式打样任务流程配置表列表（不分页）
     *
     * @param queryModelSamplingTaskProocessDto 查询款式打样任务流程配置表dto
     * @return 款式打样任务流程配置表列表
     */
    @Override
    public List<ModelSamplingTaskProocess> queryList(ModelSamplingTaskProocessQueryDto queryModelSamplingTaskProocessDto) {

        // 1、查询款式打样任务流程配置表列表信息
        return dao.selectList(buildQueryWrapper(queryModelSamplingTaskProocessDto));
    }


    /**
     * 分页查询款式打样任务流程配置表列表
     *
     * @param queryModelSamplingTaskProocessDto 查询款式打样任务流程配置表dto
     * @return 款式打样任务流程配置表列表
     */
    @Override
    public PageInfo<ModelSamplingTaskProocessViewDto> queryModelSamplingTaskProocessPage(ModelSamplingTaskProocessQueryDto queryModelSamplingTaskProocessDto) {
        if (queryModelSamplingTaskProocessDto.getIndex() != null && queryModelSamplingTaskProocessDto.getSize() != null) {
            PageHelper.startPage(queryModelSamplingTaskProocessDto.getIndex(), queryModelSamplingTaskProocessDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款式打样任务流程配置表列表信息
        List<ModelSamplingTaskProocess> infoList = dao.selectList(buildQueryWrapper(queryModelSamplingTaskProocessDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelSamplingTaskProocess> srcPageInfo = new PageInfo<>(infoList);

        return ModelSamplingTaskProocessMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public PageInfo<ModelSamplingTaskProocessViewDto> queryMySamplingTaskPage(ModelSamplingTaskProocessQueryDto build) {
        if (build.getIndex() != null && build.getSize() != null) {
            PageHelper.startPage(build.getIndex(), build.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款式打样任务流程配置表列表信息
        List<ModelSamplingTaskProocess> infoList = dao.queryMySamplingTaskPage(build);
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelSamplingTaskProocess> srcPageInfo = new PageInfo<>(infoList);

        return ModelSamplingTaskProocessMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 查询款式打样任务流程配置表列表信息
     *
     * @param proocessQueryDto 查询参数
     * @return
     */
    @Override
    public PageInfo<ModelSamplingTaskProocessViewDto> queryTaskAndProocessPage(ModelSamplingTaskProocessQueryDto proocessQueryDto) {

        if (proocessQueryDto.getIndex() != null && proocessQueryDto.getSize() != null) {
            PageHelper.startPage(proocessQueryDto.getIndex(), proocessQueryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }


        QueryWrapper<ModelSamplingTaskProocess> queryWrapper = getTaskProocessQueryWrapper(proocessQueryDto);

        // 1、查询款式打样任务流程配置表列表信息
        List<ModelSamplingTaskProocess> infoList = dao.queryTaskAndProocessPage(queryWrapper);
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelSamplingTaskProocess> srcPageInfo = new PageInfo<>(infoList);

        return ModelSamplingTaskProocessMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 组装查询条件
     *
     * @param proocessQueryDto 查询dto
     * @return {@link QueryWrapper }<{@link ModelSamplingTaskProocess }>
     */
    private static QueryWrapper<ModelSamplingTaskProocess> getTaskProocessQueryWrapper(ModelSamplingTaskProocessQueryDto proocessQueryDto) {
        QueryWrapper<ModelSamplingTaskProocess> queryWrapper = new QueryWrapper<>();

        if (StrUtil.isNotBlank(proocessQueryDto.getQuarterDictionaryDetailCode())) {
            queryWrapper.eq("b.quarter_dictionary_detail_code", proocessQueryDto.getQuarterDictionaryDetailCode());
        }

        if (StrUtil.isNotBlank(proocessQueryDto.getBrandId())) {
            queryWrapper.eq("b.brand_id", proocessQueryDto.getBrandId());
        }
        if (StrUtil.isNotBlank(proocessQueryDto.getStageDictionaryDetailCode())) {
            queryWrapper.eq("b.stage_dictionary_detail_code", proocessQueryDto.getStageDictionaryDetailCode());
        }

        if (proocessQueryDto.getDevelopOrderStatus() != null) {
            queryWrapper.eq("b.develop_order_status", proocessQueryDto.getDevelopOrderStatus());
        }

        if (StrUtil.isNotBlank(proocessQueryDto.getProductLine())){
            queryWrapper.eq("b.product_line", proocessQueryDto.getProductLine());
        }
        if (StrUtil.isNotBlank(proocessQueryDto.getStyleClassifyName())) {
            queryWrapper.like("b.style_classify_name", proocessQueryDto.getStyleClassifyName());
        }
        if (StrUtil.isNotBlank(proocessQueryDto.getLikeArticleNo())) {
            queryWrapper.like("b.article_no", proocessQueryDto.getLikeArticleNo());
        }
        if (proocessQueryDto.getRepeatType() != null){
            queryWrapper.eq("b.repeat_type", proocessQueryDto.getRepeatType());
        }

        getTaskProcessQueryWrapper3(proocessQueryDto, queryWrapper);

        getTaskProocessQueryWrapper2(proocessQueryDto, queryWrapper);
        //处理查询数据拼装复杂查询条件
        buildQueryWrapperComplex(proocessQueryDto, queryWrapper);
        return queryWrapper;
    }

    private static void getTaskProcessQueryWrapper3(ModelSamplingTaskProocessQueryDto proocessQueryDto, QueryWrapper<ModelSamplingTaskProocess> queryWrapper) {
        if (CollUtil.isNotEmpty(proocessQueryDto.getStageDictionaryDetailCodeList())) {
            queryWrapper.in("b.stage_dictionary_detail_code", proocessQueryDto.getStageDictionaryDetailCodeList());
        }

        if (CollUtil.isNotEmpty(proocessQueryDto.getStyleClassifyNameList())) {
            queryWrapper.in("b.style_classify_name", proocessQueryDto.getStyleClassifyNameList());
        }

        if (CollUtil.isNotEmpty(proocessQueryDto.getBrandIdList())) {
            queryWrapper.in("b.brand_id", proocessQueryDto.getBrandIdList());
        }

        if (CollUtil.isNotEmpty(proocessQueryDto.getQuarterDictionaryDetailCodeList())) {
            queryWrapper.in("b.quarter_dictionary_detail_code", proocessQueryDto.getQuarterDictionaryDetailCodeList());
        }
    }

    /**
     * 纯粹就是为了多抽取一个方法
     * @param proocessQueryDto
     * @param queryWrapper
     */
    private static void getTaskProocessQueryWrapper2(ModelSamplingTaskProocessQueryDto proocessQueryDto, QueryWrapper<ModelSamplingTaskProocess> queryWrapper) {
        if (StrUtil.isNotBlank(proocessQueryDto.getDataProcessConfigId())) {
            queryWrapper.eq("a.data_process_config_id", proocessQueryDto.getDataProcessConfigId());
        }
        if (StrUtil.isNotBlank(proocessQueryDto.getBusinessPieceId())) {
            queryWrapper.eq("a.business_piece_id", proocessQueryDto.getBusinessPieceId());
        }
        if (StrUtil.isNotBlank(proocessQueryDto.getKnitWovenCode())) {
            queryWrapper.eq("a.knit_woven_code", proocessQueryDto.getKnitWovenCode());
        }
        if (StrUtil.isNotBlank(proocessQueryDto.getSeriesName())) {
            queryWrapper.like("a.series_name", proocessQueryDto.getSeriesName());
        }

        queryWrapper.eq("a.del_flag", 0);
        if (StrUtil.isNotBlank(proocessQueryDto.getModelCode())) {
            queryWrapper.like("a.model_code", proocessQueryDto.getModelCode());
        }

        if (proocessQueryDto.getNeModelTaskFlag() != null) {
            queryWrapper.ne("a.model_task_flag", proocessQueryDto.getNeModelTaskFlag());
        }
        if (proocessQueryDto.getModelTaskFlag() != null) {
            queryWrapper.eq("a.model_task_flag", proocessQueryDto.getModelTaskFlag());
        }
        if (CollectionUtil.isNotEmpty(proocessQueryDto.getModelTaskFlagList())) {
            queryWrapper.in("a.model_task_flag", proocessQueryDto.getModelTaskFlagList());
        }
        if (CollUtil.isNotEmpty(proocessQueryDto.getDataProcessConfigIdList())) {
            queryWrapper.in("a.data_process_config_id", proocessQueryDto.getDataProcessConfigIdList());
        }

        if (proocessQueryDto.getStartUpdateTime() != null){
            queryWrapper.ge("a.update_time", proocessQueryDto.getStartUpdateTime());
        }
        if (StrUtil.isNotBlank(proocessQueryDto.getDefaultResponsibilityPersonName())) {
            queryWrapper.like("a.default_responsibility_person_name", proocessQueryDto.getDefaultResponsibilityPersonName());
        }

        //时间查询
        dateTimeQuery(proocessQueryDto, queryWrapper);
    }

    private static void dateTimeQuery(ModelSamplingTaskProocessQueryDto proocessQueryDto, QueryWrapper<ModelSamplingTaskProocess> queryWrapper) {
        if (proocessQueryDto.getStartCreateTime() != null) {
            queryWrapper.ge("a.create_time", proocessQueryDto.getStartCreateTime());
        }
        if (proocessQueryDto.getEndCreateTime() != null) {
            queryWrapper.le("a.create_time", proocessQueryDto.getEndCreateTime());
        }

        if (proocessQueryDto.getStartUpdateTime() != null){
            queryWrapper.ge("a.create_time", proocessQueryDto.getStartUpdateTime());
        }

        if (proocessQueryDto.getEndUpdateTime() != null){
            queryWrapper.le("a.update_time", proocessQueryDto.getEndUpdateTime());
        }

        if (proocessQueryDto.getStartActualFinishTime() != null){
            queryWrapper.ge("a.actual_finish_time", proocessQueryDto.getStartActualFinishTime());
        }

        if (proocessQueryDto.getEndActualFinishTime() != null){
            queryWrapper.le("a.actual_finish_time", proocessQueryDto.getEndActualFinishTime());
        }
    }

    /**
     * 组装复杂查询条件
     *
     * @param proocessQueryDto 查询参数
     * @param queryWrapper     查询条件
     */
    private static void buildQueryWrapperComplex(ModelSamplingTaskProocessQueryDto proocessQueryDto, QueryWrapper<ModelSamplingTaskProocess> queryWrapper) {
        if (StrUtil.isNotBlank(proocessQueryDto.getDefaultResponsibilityPersonId())) {
            queryWrapper.eq("a.default_responsibility_person_id", proocessQueryDto.getDefaultResponsibilityPersonId());
        }

        if (StrUtil.isNotBlank(proocessQueryDto.getLikeDefaultResponsibilityPersonId())) {
            queryWrapper.like("a.default_responsibility_person_id", proocessQueryDto.getLikeDefaultResponsibilityPersonId());
        }

        if (proocessQueryDto.getIsBankDefaultResponsibilityPersonId() != null && proocessQueryDto.getIsBankDefaultResponsibilityPersonId()) {
            queryWrapper.eq("a.default_responsibility_person_id", "");
        } else if (proocessQueryDto.getIsBankDefaultResponsibilityPersonId() != null) {
            queryWrapper.ne("a.default_responsibility_person_id", "");
        }

        if (StrUtil.isNotBlank(proocessQueryDto.getProcessCode())) {
            queryWrapper.eq("a.process_code", proocessQueryDto.getProcessCode());
        }

        if (StrUtil.isNotBlank(proocessQueryDto.getProcessName())) {
            queryWrapper.eq("a.process_name", proocessQueryDto.getProcessName());
        }

        if (StringUtils.isBlank(proocessQueryDto.getSortColumn())) {
            queryWrapper.orderByDesc("b.create_time");
        } else {
            List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(proocessQueryDto.getSortColumn());
            if (CollUtil.isNotEmpty(commonSortDtoList)) {
                for (CommonSortDto sortDto : commonSortDtoList) {
                    queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                }
            }
        }
    }

    /**
     * 查询按照其他条件，多表联查（不分页）
     *
     * @param proocessQueryDto 查询dto
     * @return {@link List }<{@link ModelSamplingTaskProocessViewDto }>
     */
    @Override
    public List<ModelSamplingTaskProocessViewDto> queryTaskAndProocessList(ModelSamplingTaskProocessQueryDto proocessQueryDto) {
        QueryWrapper<ModelSamplingTaskProocess> queryWrapper = getTaskProocessQueryWrapper(proocessQueryDto);

        // 1、查询款式打样任务流程配置表列表信息
        List<ModelSamplingTaskProocess> infoList = dao.queryTaskAndProocessPage(queryWrapper);
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        return ModelSamplingTaskProocessMapper.INSTANCE.entityList2ViewDtoList(infoList);
    }

    @Override
    public List<ModelSamplingTaskProocessViewDto> queryTaskleftProocessList(ModelSamplingTaskProocessQueryDto processQueryDto) {
        QueryWrapper<ModelSamplingTaskProocess> queryWrapper = getTaskProocessQueryWrapper(processQueryDto);

        // 1、查询款式打样任务流程配置表列表信息
        return dao.queryTaskLeftProcessList(queryWrapper);
    }

    /**
     *  查询按照其他条件，多表联查（分页）
     *
     * @param proocessQueryDto 查询参数
     * @return {@link PageInfo }<{@link ModelSamplingTaskProocessViewDto }>
     */
    @Override
    public PageInfo<ModelSamplingTaskProocessViewDto> queryTaskAndOrderGroupPage(ModelSamplingTaskProocessQueryDto proocessQueryDto) {
        if (proocessQueryDto.getIndex() != null && proocessQueryDto.getSize() != null) {
            PageHelper.startPage(proocessQueryDto.getIndex(), proocessQueryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }
        QueryWrapper<ModelSamplingTaskProocess> queryWrapper = new QueryWrapper<>();
        developOrderGroup(proocessQueryDto, queryWrapper);
        getTaskProocessQueryWrapper2(proocessQueryDto, queryWrapper);
        //处理查询数据拼装复杂查询条件
        buildQueryWrapperComplex(proocessQueryDto, queryWrapper);

        List<ModelSamplingTaskProocessViewDto> infoList = dao.queryTaskAndOrderGroupPage(queryWrapper);

        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        return new PageInfo<>(infoList);
    }

    /**
     *  查询按款号查询任务流程配置表列表信息
     *
     * @param processQueryDto 查询参数
     * @return {@link PageInfo }<{@link ModelSamplingTaskProocessViewDto }>
     */
    @Override
    public PageInfo<ModelSamplingTaskProocessViewDto> queryArticleNoTaskAndProcessPage(ModelSamplingTaskProocessQueryDto processQueryDto) {
        if (processQueryDto.getIndex() != null && processQueryDto.getSize() != null) {
            PageHelper.startPage(processQueryDto.getIndex(), processQueryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        QueryWrapper<ModelSamplingTaskProocess> queryWrapper = getTaskProocessQueryWrapper(processQueryDto);

        developOrderGroup(processQueryDto, queryWrapper);
        // 1、查询款式打样任务流程配置表列表信息
        List<ModelSamplingTaskProocessViewDto> infoList = dao.queryArticleNoTaskAndProcessPage(queryWrapper);
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        return new PageInfo<>(infoList);
    }

    /**
     *  开发按款号查询任务流程配置表条件信息
     *
     * @param processQueryDto 查询参数
     * @param queryWrapper 查询条件
     */
    private static void developOrderGroup(ModelSamplingTaskProocessQueryDto processQueryDto, QueryWrapper<ModelSamplingTaskProocess> queryWrapper) {
        queryWrapper.eq("c.del_flag", 0);
        queryWrapper.eq("c.confirm_status", 1);
        if (processQueryDto.getKittingStatus() != null) {
            queryWrapper.eq("c.kitting_status", processQueryDto.getKittingStatus());
        }

        if (StrUtil.isNotBlank(processQueryDto.getLikeArticleNo())) {
            queryWrapper.like("c.article_no", processQueryDto.getLikeArticleNo());
        }
    }


    /**
     * 组装查询款式打样任务流程配置表条件信息
     *
     * @param queryModelSamplingTaskProocessDto 查询款式打样任务流程配置表dto
     * @return 查询款式打样任务流程配置表条件
     */
    private QueryWrapper<ModelSamplingTaskProocess> buildQueryWrapper(ModelSamplingTaskProocessQueryDto queryModelSamplingTaskProocessDto) {
        QueryWrapper<ModelSamplingTaskProocess> queryWrapper = QueryWrapperUtil.buildQueryWrapper(queryModelSamplingTaskProocessDto);
        if (queryModelSamplingTaskProocessDto.getIsBankDefaultResponsibilityPersonId() != null && queryModelSamplingTaskProocessDto.getIsBankDefaultResponsibilityPersonId()) {
            queryWrapper.eq("default_responsibility_person_id", "");
        } else if (queryModelSamplingTaskProocessDto.getIsBankDefaultResponsibilityPersonId() != null) {
            queryWrapper.ne("default_responsibility_person_id", "");
        }

        if (StringUtils.isBlank(queryModelSamplingTaskProocessDto.getSortColumn())) {
            queryWrapper.orderByDesc("create_time");
        } else {
            List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryModelSamplingTaskProocessDto.getSortColumn());
            if (CollUtil.isNotEmpty(commonSortDtoList)) {
                for (CommonSortDto sortDto : commonSortDtoList) {
                    queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                }
            }
        }

        return queryWrapper;
    }
}
