package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.ReportRecordCropWorkshopAuditAddDto;
import com.cnatii.mom.common.product.dto.modify.ReportRecordCropWorkshopAuditModifyDto;
import com.cnatii.mom.common.product.dto.query.ReportRecordCropWorkshopAuditQueryDto;
import com.cnatii.mom.common.product.dto.view.ReportRecordCropWorkshopAuditViewDto;
import com.cnatii.mom.product.biz.ReportRecordCropWorkshopAuditBiz;
import com.cnatii.mom.product.dao.ReportRecordCropWorkshopAuditDao;
import com.cnatii.mom.product.entity.ReportRecordCropWorkshopAudit;
import com.cnatii.mom.product.mapper.ReportRecordCropWorkshopAuditMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 配套报工审核表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-05-27
 */
@Service
public class ReportRecordCropWorkshopAuditBizImpl extends ServiceImpl<ReportRecordCropWorkshopAuditDao, ReportRecordCropWorkshopAudit> implements ReportRecordCropWorkshopAuditBiz {

    private final ReportRecordCropWorkshopAuditDao dao;

    @Autowired(required = false)
    public ReportRecordCropWorkshopAuditBizImpl(ReportRecordCropWorkshopAuditDao dao) {
        this.dao = dao;
    }


    /**
     * 新增配套报工审核表信息
     *
     * @param addReportRecordCropWorkshopAuditDto 新增配套报工审核表信息
     * @return 新增配套报工审核表信息
     */
    @Override
    public Boolean add(ReportRecordCropWorkshopAuditAddDto addReportRecordCropWorkshopAuditDto) {
        ReportRecordCropWorkshopAudit info = ReportRecordCropWorkshopAuditMapper.INSTANCE.addDto2Entity(addReportRecordCropWorkshopAuditDto);
        if (addReportRecordCropWorkshopAuditDto.getIsAutoFillSpecial() != null && addReportRecordCropWorkshopAuditDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addReportRecordCropWorkshopAuditDto.getIsAutoFill() != null && addReportRecordCropWorkshopAuditDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setProductBiweeklyPlanItemId(StringUtils.defaultString(info.getProductBiweeklyPlanItemId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setColour(StringUtils.defaultString(info.getColour()));
        info.setMeasures(StringUtils.defaultString(info.getMeasures()));
        info.setWorkshopCode(StringUtils.defaultString(info.getWorkshopCode()));
        info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增配套报工审核表信息
     *
     * @param addReportRecordCropWorkshopAuditDtoList 批量新增配套报工审核表信息
     * @return 批量新增配套报工审核表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ReportRecordCropWorkshopAuditAddDto> addReportRecordCropWorkshopAuditDtoList) {
        List<ReportRecordCropWorkshopAudit> infoList = ReportRecordCropWorkshopAuditMapper.INSTANCE.addDtoList2Entity(addReportRecordCropWorkshopAuditDtoList);
        if (addReportRecordCropWorkshopAuditDtoList.get(0).getIsAutoFill() != null && addReportRecordCropWorkshopAuditDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addReportRecordCropWorkshopAuditDtoList.get(0).getIsAutoFillSpecial() != null && addReportRecordCropWorkshopAuditDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (ReportRecordCropWorkshopAudit info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setProductBiweeklyPlanItemId(StringUtils.defaultString(info.getProductBiweeklyPlanItemId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setColour(StringUtils.defaultString(info.getColour()));
            info.setMeasures(StringUtils.defaultString(info.getMeasures()));
            info.setWorkshopCode(StringUtils.defaultString(info.getWorkshopCode()));
            info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新配套报工审核表信息
     *
     * @param modifyReportRecordCropWorkshopAuditDto 更新配套报工审核表信息
     * @return 更新配套报工审核表信息
     */
    @Override
    public Boolean update(ReportRecordCropWorkshopAuditModifyDto modifyReportRecordCropWorkshopAuditDto) {
        ReportRecordCropWorkshopAudit info = ReportRecordCropWorkshopAuditMapper.INSTANCE.modifyDto2Entity(modifyReportRecordCropWorkshopAuditDto);
        if (modifyReportRecordCropWorkshopAuditDto.getIsAutoFillSpecial() != null && modifyReportRecordCropWorkshopAuditDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyReportRecordCropWorkshopAuditDto.getIsAutoFill() != null && modifyReportRecordCropWorkshopAuditDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ReportRecordCropWorkshopAudit> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ReportRecordCropWorkshopAudit::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除配套报工审核表信息
     *
     * @param id 配套报工审核表Id
     * @return 删除配套报工审核表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ReportRecordCropWorkshopAudit> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ReportRecordCropWorkshopAudit::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询配套报工审核表 信息
     *
     * @param queryReportRecordCropWorkshopAuditDto 查询配套报工审核表dto
     * @return 配套报工审核表 信息
     */
    @Override
    public ReportRecordCropWorkshopAudit queryByModel(ReportRecordCropWorkshopAuditQueryDto queryReportRecordCropWorkshopAuditDto) {
        QueryWrapper<ReportRecordCropWorkshopAudit> queryWrapper = buildQueryWrapper(queryReportRecordCropWorkshopAuditDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据配套报工审核表ID查询配套报工审核表信息
     *
     * @param id 配套报工审核表ID
     * @return 根据配套报工审核表ID查询配套报工审核表信息
     */
    @Override
    public ReportRecordCropWorkshopAudit queryById(String id) {
        QueryWrapper<ReportRecordCropWorkshopAudit> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ReportRecordCropWorkshopAudit::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询配套报工审核表列表（不分页）
     *
     * @param queryReportRecordCropWorkshopAuditDto 查询配套报工审核表dto
     * @return 配套报工审核表列表
     */
    @Override
    public List<ReportRecordCropWorkshopAudit> queryList(ReportRecordCropWorkshopAuditQueryDto queryReportRecordCropWorkshopAuditDto) {

        // 1、查询配套报工审核表列表信息
        return dao.selectList(buildQueryWrapper(queryReportRecordCropWorkshopAuditDto));
    }


    /**
     * 分页查询配套报工审核表列表
     *
     * @param queryReportRecordCropWorkshopAuditDto 查询配套报工审核表dto
     * @return 配套报工审核表列表
     */
    @Override
    public PageInfo<ReportRecordCropWorkshopAuditViewDto> queryReportRecordCropWorkshopAuditPage(ReportRecordCropWorkshopAuditQueryDto queryReportRecordCropWorkshopAuditDto) {
        if (queryReportRecordCropWorkshopAuditDto.getIndex() != null && queryReportRecordCropWorkshopAuditDto.getSize() != null) {
            PageHelper.startPage(queryReportRecordCropWorkshopAuditDto.getIndex(), queryReportRecordCropWorkshopAuditDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询配套报工审核表列表信息
        List<ReportRecordCropWorkshopAudit> infoList = dao.selectList(buildQueryWrapper(queryReportRecordCropWorkshopAuditDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ReportRecordCropWorkshopAudit> srcPageInfo = new PageInfo<>(infoList);

        return ReportRecordCropWorkshopAuditMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询配套报工审核表条件信息
     *
     * @param queryReportRecordCropWorkshopAuditDto 查询配套报工审核表dto
     * @return 查询配套报工审核表条件
     */
    private QueryWrapper<ReportRecordCropWorkshopAudit> buildQueryWrapper(ReportRecordCropWorkshopAuditQueryDto queryReportRecordCropWorkshopAuditDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryReportRecordCropWorkshopAuditDto);
    }
}
