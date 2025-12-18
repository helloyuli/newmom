package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.ModelTemplateDetailAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelTemplateDetailModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelTemplateDetailQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelTemplateDetailViewDto;
import com.cnatii.mom.product.biz.ModelTemplateDetailBiz;
import com.cnatii.mom.product.dao.ModelTemplateDetailDao;
import com.cnatii.mom.product.entity.ModelTemplateDetail;
import com.cnatii.mom.product.mapper.ModelTemplateDetailMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 模板管理明细表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-08-27
 */
@Service
public class ModelTemplateDetailBizImpl extends ServiceImpl<ModelTemplateDetailDao, ModelTemplateDetail> implements ModelTemplateDetailBiz {

    private final ModelTemplateDetailDao dao;

    @Autowired(required = false)
    public ModelTemplateDetailBizImpl(ModelTemplateDetailDao dao) {
        this.dao = dao;
    }


    /**
     * 新增模板管理明细表信息
     *
     * @param addModelTemplateDetailDto 新增模板管理明细表信息
     * @return 新增模板管理明细表信息
     */
    @Override
    public Boolean add(ModelTemplateDetailAddDto addModelTemplateDetailDto) {
        ModelTemplateDetail info = ModelTemplateDetailMapper.INSTANCE.addDto2Entity(addModelTemplateDetailDto);
        if (addModelTemplateDetailDto.getIsAutoFillSpecial() != null && addModelTemplateDetailDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addModelTemplateDetailDto.getIsAutoFill() != null && addModelTemplateDetailDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setTemplateId(StringUtils.defaultString(info.getTemplateId()));
        info.setReceiveType(StringUtils.defaultString(info.getReceiveType()));
        info.setPartCode(StringUtils.defaultString(info.getPartCode()));
        info.setPartName(StringUtils.defaultString(info.getPartName()));
        info.setMeasure(StringUtils.defaultString(info.getMeasure()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增模板管理明细表信息
     *
     * @param addModelTemplateDetailDtoList 批量新增模板管理明细表信息
     * @return 批量新增模板管理明细表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelTemplateDetailAddDto> addModelTemplateDetailDtoList) {
        List<ModelTemplateDetail> infoList = ModelTemplateDetailMapper.INSTANCE.addDtoList2Entity(addModelTemplateDetailDtoList);
        if (addModelTemplateDetailDtoList.get(0).getIsAutoFill() != null && addModelTemplateDetailDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addModelTemplateDetailDtoList.get(0).getIsAutoFillSpecial() != null && addModelTemplateDetailDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (ModelTemplateDetail info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setTemplateId(StringUtils.defaultString(info.getTemplateId()));
            info.setReceiveType(StringUtils.defaultString(info.getReceiveType()));
            info.setPartCode(StringUtils.defaultString(info.getPartCode()));
            info.setPartName(StringUtils.defaultString(info.getPartName()));
            info.setMeasure(StringUtils.defaultString(info.getMeasure()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新模板管理明细表信息
     *
     * @param modifyModelTemplateDetailDto 更新模板管理明细表信息
     * @return 更新模板管理明细表信息
     */
    @Override
    public Boolean update(ModelTemplateDetailModifyDto modifyModelTemplateDetailDto) {
        ModelTemplateDetail info = ModelTemplateDetailMapper.INSTANCE.modifyDto2Entity(modifyModelTemplateDetailDto);
        if (modifyModelTemplateDetailDto.getIsAutoFillSpecial() != null && modifyModelTemplateDetailDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyModelTemplateDetailDto.getIsAutoFill() != null && modifyModelTemplateDetailDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ModelTemplateDetail> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelTemplateDetail::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除模板管理明细表信息
     *
     * @param id 模板管理明细表Id
     * @return 删除模板管理明细表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelTemplateDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelTemplateDetail::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询模板管理明细表 信息
     *
     * @param queryModelTemplateDetailDto 查询模板管理明细表dto
     * @return 模板管理明细表 信息
     */
    @Override
    public ModelTemplateDetail queryByModel(ModelTemplateDetailQueryDto queryModelTemplateDetailDto) {
        QueryWrapper<ModelTemplateDetail> queryWrapper = buildQueryWrapper(queryModelTemplateDetailDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据模板管理明细表ID查询模板管理明细表信息
     *
     * @param id 模板管理明细表ID
     * @return 根据模板管理明细表ID查询模板管理明细表信息
     */
    @Override
    public ModelTemplateDetail queryById(String id) {
        QueryWrapper<ModelTemplateDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelTemplateDetail::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询模板管理明细表列表（不分页）
     *
     * @param queryModelTemplateDetailDto 查询模板管理明细表dto
     * @return 模板管理明细表列表
     */
    @Override
    public List<ModelTemplateDetail> queryList(ModelTemplateDetailQueryDto queryModelTemplateDetailDto) {

        // 1、查询模板管理明细表列表信息
        return dao.selectList(buildQueryWrapper(queryModelTemplateDetailDto));
    }


    /**
     * 分页查询模板管理明细表列表
     *
     * @param queryModelTemplateDetailDto 查询模板管理明细表dto
     * @return 模板管理明细表列表
     */
    @Override
    public PageInfo<ModelTemplateDetailViewDto> queryModelTemplateDetailPage(ModelTemplateDetailQueryDto queryModelTemplateDetailDto) {
        if (queryModelTemplateDetailDto.getIndex() != null && queryModelTemplateDetailDto.getSize() != null) {
            PageHelper.startPage(queryModelTemplateDetailDto.getIndex(), queryModelTemplateDetailDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询模板管理明细表列表信息
        List<ModelTemplateDetail> infoList = dao.selectList(buildQueryWrapper(queryModelTemplateDetailDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelTemplateDetail> srcPageInfo = new PageInfo<>(infoList);

        return ModelTemplateDetailMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 报表查询方法
     *
     * @param queryModelTemplateDetailDto 查询模板管理明细表dto
     * @return 模板管理明细表列表
     */
    @Override
    public PageInfo<ModelTemplateDetailViewDto> queryReportPage(ModelTemplateDetailQueryDto queryModelTemplateDetailDto) {
        if (queryModelTemplateDetailDto.getIndex() != null && queryModelTemplateDetailDto.getSize() != null) {
            PageHelper.startPage(queryModelTemplateDetailDto.getIndex(), queryModelTemplateDetailDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }
        QueryWrapper<ModelTemplateDetail> queryWrapper = initReportWrapper(queryModelTemplateDetailDto);

        // 1、查询模板管理明细表列表信息
        List<ModelTemplateDetailViewDto> infoList = dao.queryReportPage(queryWrapper);
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        return new PageInfo<>(infoList);
    }

    /**
     * 初始化报表查询器
     *
     * @param queryModelTemplateDetailDto 查询模型模板详细信息dto
     * @return {@link QueryWrapper }<{@link ModelTemplateDetail }>
     */
    private static QueryWrapper<ModelTemplateDetail> initReportWrapper(ModelTemplateDetailQueryDto queryModelTemplateDetailDto) {
        QueryWrapper<ModelTemplateDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("a.del_flag", 0);

        if (queryModelTemplateDetailDto.getPlanFinishDateStart() != null) {
            queryWrapper.ge("b.plan_finish_date", queryModelTemplateDetailDto.getPlanFinishDateStart());
        }
        if (queryModelTemplateDetailDto.getPlanFinishDateEnd() != null) {
            queryWrapper.le("b.plan_finish_date", queryModelTemplateDetailDto.getPlanFinishDateEnd());
        }
        if (StrUtil.isNotBlank(queryModelTemplateDetailDto.getSearchCriteria())) {
            queryWrapper.like("b.search_criteria", queryModelTemplateDetailDto.getSearchCriteria());
        }
        if (queryModelTemplateDetailDto.getApplyType() != null) {
            queryWrapper.eq("b.apply_type", queryModelTemplateDetailDto.getApplyType());
        }
        return queryWrapper;
    }

    /**
     * 查询报表列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelTemplateDetailViewDto }>
     */
    @Override
    public List<ModelTemplateDetailViewDto> queryReportList(ModelTemplateDetailQueryDto queryDto) {
        QueryWrapper<ModelTemplateDetail> queryWrapper = initReportWrapper(queryDto);
        return dao.queryReportPage(queryWrapper);
    }


    /**
     * 组装查询模板管理明细表条件信息
     *
     * @param queryModelTemplateDetailDto 查询模板管理明细表dto
     * @return 查询模板管理明细表条件
     */
    private QueryWrapper<ModelTemplateDetail> buildQueryWrapper(ModelTemplateDetailQueryDto queryModelTemplateDetailDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryModelTemplateDetailDto);
    }
}
