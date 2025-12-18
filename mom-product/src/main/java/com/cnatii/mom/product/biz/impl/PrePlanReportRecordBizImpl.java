package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.PrePlanReportRecordAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanReportRecordModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanReportRecordQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanReportRecordViewDto;
import com.cnatii.mom.product.biz.PrePlanReportRecordBiz;
import com.cnatii.mom.product.dao.PrePlanReportRecordDao;
import com.cnatii.mom.product.entity.PrePlanReportRecord;
import com.cnatii.mom.product.mapper.PrePlanReportRecordMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 报工记录表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-10-17
 */
@Service
public class PrePlanReportRecordBizImpl extends ServiceImpl<PrePlanReportRecordDao, PrePlanReportRecord> implements PrePlanReportRecordBiz {

    private final PrePlanReportRecordDao dao;

    @Autowired(required = false)
    public PrePlanReportRecordBizImpl(PrePlanReportRecordDao dao) {
        this.dao = dao;
    }


    /**
     * 新增报工记录表信息
     *
     * @param addPrePlanReportRecordDto 新增报工记录表信息
     * @return 新增报工记录表信息
     */
    @Override
    public Boolean add(PrePlanReportRecordAddDto addPrePlanReportRecordDto) {
        PrePlanReportRecord info = PrePlanReportRecordMapper.INSTANCE.addDto2Entity(addPrePlanReportRecordDto);
        if (addPrePlanReportRecordDto.getIsAutoFillSpecial() != null && addPrePlanReportRecordDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addPrePlanReportRecordDto.getIsAutoFill() != null && addPrePlanReportRecordDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setPlanId(StringUtils.defaultString(info.getPlanId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setPlanSizeId(StringUtils.defaultString(info.getPlanSizeId()));
        info.setPlanConfId(StringUtils.defaultString(info.getPlanConfId()));
        info.setProcessCode(StringUtils.defaultString(info.getProcessCode()));
        info.setProcessName(StringUtils.defaultString(info.getProcessName()));
        info.setPlanConfPrintId(StringUtils.defaultString(info.getPlanConfPrintId()));
        info.setReportUserId(StringUtils.defaultString(info.getReportUserId()));
        info.setReportUserName(StringUtils.defaultString(info.getReportUserName()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增报工记录表信息
     *
     * @param addPrePlanReportRecordDtoList 批量新增报工记录表信息
     * @return 批量新增报工记录表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<PrePlanReportRecordAddDto> addPrePlanReportRecordDtoList) {
        List<PrePlanReportRecord> infoList = PrePlanReportRecordMapper.INSTANCE.addDtoList2Entity(addPrePlanReportRecordDtoList);
        if (addPrePlanReportRecordDtoList.get(0).getIsAutoFill() != null && addPrePlanReportRecordDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addPrePlanReportRecordDtoList.get(0).getIsAutoFillSpecial() != null && addPrePlanReportRecordDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (PrePlanReportRecord info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setPlanId(StringUtils.defaultString(info.getPlanId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setPlanSizeId(StringUtils.defaultString(info.getPlanSizeId()));
            info.setPlanConfId(StringUtils.defaultString(info.getPlanConfId()));
            info.setProcessCode(StringUtils.defaultString(info.getProcessCode()));
            info.setProcessName(StringUtils.defaultString(info.getProcessName()));
            info.setPlanConfPrintId(StringUtils.defaultString(info.getPlanConfPrintId()));
            info.setReportUserId(StringUtils.defaultString(info.getReportUserId()));
            info.setReportUserName(StringUtils.defaultString(info.getReportUserName()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新报工记录表信息
     *
     * @param modifyPrePlanReportRecordDto 更新报工记录表信息
     * @return 更新报工记录表信息
     */
    @Override
    public Boolean update(PrePlanReportRecordModifyDto modifyPrePlanReportRecordDto) {
        PrePlanReportRecord info = PrePlanReportRecordMapper.INSTANCE.modifyDto2Entity(modifyPrePlanReportRecordDto);
        if (modifyPrePlanReportRecordDto.getIsAutoFillSpecial() != null && modifyPrePlanReportRecordDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyPrePlanReportRecordDto.getIsAutoFill() != null && modifyPrePlanReportRecordDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<PrePlanReportRecord> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(PrePlanReportRecord::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除报工记录表信息
     *
     * @param id 报工记录表Id
     * @return 删除报工记录表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<PrePlanReportRecord> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PrePlanReportRecord::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询报工记录表 信息
     *
     * @param queryPrePlanReportRecordDto 查询报工记录表dto
     * @return 报工记录表 信息
     */
    @Override
    public PrePlanReportRecord queryByModel(PrePlanReportRecordQueryDto queryPrePlanReportRecordDto) {
        QueryWrapper<PrePlanReportRecord> queryWrapper = buildQueryWrapper(queryPrePlanReportRecordDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据报工记录表ID查询报工记录表信息
     *
     * @param id 报工记录表ID
     * @return 根据报工记录表ID查询报工记录表信息
     */
    @Override
    public PrePlanReportRecord queryById(String id) {
        QueryWrapper<PrePlanReportRecord> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PrePlanReportRecord::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询报工记录表列表（不分页）
     *
     * @param queryPrePlanReportRecordDto 查询报工记录表dto
     * @return 报工记录表列表
     */
    @Override
    public List<PrePlanReportRecord> queryList(PrePlanReportRecordQueryDto queryPrePlanReportRecordDto) {

        // 1、查询报工记录表列表信息
        return dao.selectList(buildQueryWrapper(queryPrePlanReportRecordDto));
    }


    /**
     * 分页查询报工记录表列表
     *
     * @param queryPrePlanReportRecordDto 查询报工记录表dto
     * @return 报工记录表列表
     */
    @Override
    public PageInfo<PrePlanReportRecordViewDto> queryPrePlanReportRecordPage(PrePlanReportRecordQueryDto queryPrePlanReportRecordDto) {
        if (queryPrePlanReportRecordDto.getIndex() != null && queryPrePlanReportRecordDto.getSize() != null) {
            PageHelper.startPage(queryPrePlanReportRecordDto.getIndex(), queryPrePlanReportRecordDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询报工记录表列表信息
        List<PrePlanReportRecord> infoList = dao.selectList(buildQueryWrapper(queryPrePlanReportRecordDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<PrePlanReportRecord> srcPageInfo = new PageInfo<>(infoList);

        return PrePlanReportRecordMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询报工记录表条件信息
     *
     * @param queryPrePlanReportRecordDto 查询报工记录表dto
     * @return 查询报工记录表条件
     */
    private QueryWrapper<PrePlanReportRecord> buildQueryWrapper(PrePlanReportRecordQueryDto queryPrePlanReportRecordDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryPrePlanReportRecordDto);
    }
}
