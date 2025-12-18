package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.LineUsageSummaryAddDto;
import com.cnatii.mom.common.product.dto.modify.LineUsageSummaryModifyDto;
import com.cnatii.mom.common.product.dto.query.LineUsageSummaryQueryDto;
import com.cnatii.mom.common.product.dto.view.LineUsageSummaryViewDto;
import com.cnatii.mom.product.biz.LineUsageSummaryBiz;
import com.cnatii.mom.product.dao.LineUsageSummaryDao;
import com.cnatii.mom.product.entity.LineUsageSummary;
import com.cnatii.mom.product.mapper.LineUsageSummaryMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 线用量核算 服务实现类
 * </p>
 *
 * @author hucj
 * @since 2025-11-05
 */
@Service
public class LineUsageSummaryBizImpl extends ServiceImpl<LineUsageSummaryDao, LineUsageSummary> implements LineUsageSummaryBiz {

    private final LineUsageSummaryDao dao;

    @Autowired(required = false)
    public LineUsageSummaryBizImpl(LineUsageSummaryDao dao) {
        this.dao = dao;
    }


    /**
     * 新增线用量核算信息
     *
     * @param addLineUsageSummaryDto 新增线用量核算信息
     * @return 新增线用量核算信息
     */
    @Override
    public Boolean add(LineUsageSummaryAddDto addLineUsageSummaryDto) {
        LineUsageSummary info = LineUsageSummaryMapper.INSTANCE.addDto2Entity(addLineUsageSummaryDto);
        if (addLineUsageSummaryDto.getIsAutoFillSpecial() != null && addLineUsageSummaryDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
        info.setBrandId(StringUtils.defaultString(info.getBrandId()));
        info.setBrandName(StringUtils.defaultString(info.getBrandName()));
        info.setQuarterDictionaryDetailName(StringUtils.defaultString(info.getQuarterDictionaryDetailName()));
        info.setQuarterDictionaryDetailCode(StringUtils.defaultString(info.getQuarterDictionaryDetailCode()));
        info.setStageDictionaryDetailName(StringUtils.defaultString(info.getStageDictionaryDetailName()));
        info.setStageDictionaryDetailCode(StringUtils.defaultString(info.getStageDictionaryDetailCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setColour(StringUtils.defaultString(info.getColour()));
        info.setLineName(StringUtils.defaultString(info.getLineName()));
        info.setLineColour(StringUtils.defaultString(info.getLineColour()));
        info.setAuditStatus(info.getAuditStatus() != null ? info.getAuditStatus() : 1);
        info.setAuditTime(info.getAuditTime());

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增线用量核算信息
     *
     * @param addLineUsageSummaryDtoList 批量新增线用量核算信息
     * @return 批量新增线用量核算信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<LineUsageSummaryAddDto> addLineUsageSummaryDtoList) {
        List<LineUsageSummary> infoList = LineUsageSummaryMapper.INSTANCE.addDtoList2Entity(addLineUsageSummaryDtoList);
        if (addLineUsageSummaryDtoList.get(0).getIsAutoFillSpecial() != null && addLineUsageSummaryDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (LineUsageSummary info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
            info.setBrandId(StringUtils.defaultString(info.getBrandId()));
            info.setBrandName(StringUtils.defaultString(info.getBrandName()));
            info.setQuarterDictionaryDetailName(StringUtils.defaultString(info.getQuarterDictionaryDetailName()));
            info.setQuarterDictionaryDetailCode(StringUtils.defaultString(info.getQuarterDictionaryDetailCode()));
            info.setStageDictionaryDetailName(StringUtils.defaultString(info.getStageDictionaryDetailName()));
            info.setStageDictionaryDetailCode(StringUtils.defaultString(info.getStageDictionaryDetailCode()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setColour(StringUtils.defaultString(info.getColour()));
            info.setLineName(StringUtils.defaultString(info.getLineName()));
            info.setLineColour(StringUtils.defaultString(info.getLineColour()));
            info.setAuditStatus(info.getAuditStatus() != null ? info.getAuditStatus() : 1);
            info.setAuditTime(info.getAuditTime());

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新线用量核算信息
     *
     * @param modifyLineUsageSummaryDto 更新线用量核算信息
     * @return 更新线用量核算信息
     */
    @Override
    public Boolean update(LineUsageSummaryModifyDto modifyLineUsageSummaryDto) {
        LineUsageSummary info = LineUsageSummaryMapper.INSTANCE.modifyDto2Entity(modifyLineUsageSummaryDto);
        if (modifyLineUsageSummaryDto.getIsAutoFillSpecial() != null && modifyLineUsageSummaryDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<LineUsageSummary> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(LineUsageSummary::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除线用量核算信息
     *
     * @param id 线用量核算Id
     * @return 删除线用量核算信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<LineUsageSummary> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(LineUsageSummary::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询线用量核算 信息
     *
     * @param queryLineUsageSummaryDto 查询线用量核算dto
     * @return 线用量核算 信息
     */
    @Override
    public LineUsageSummary queryByModel(LineUsageSummaryQueryDto queryLineUsageSummaryDto) {
        QueryWrapper<LineUsageSummary> queryWrapper = buildQueryWrapper(queryLineUsageSummaryDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据线用量核算ID查询线用量核算信息
     *
     * @param id 线用量核算ID
     * @return 根据线用量核算ID查询线用量核算信息
     */
    @Override
    public LineUsageSummary queryById(String id) {
        QueryWrapper<LineUsageSummary> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(LineUsageSummary::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询线用量核算列表（不分页）
     *
     * @param queryLineUsageSummaryDto 查询线用量核算dto
     * @return 线用量核算列表
     */
    @Override
    public List<LineUsageSummary> queryList(LineUsageSummaryQueryDto queryLineUsageSummaryDto) {

        // 1、查询线用量核算列表信息
        return dao.selectList(buildQueryWrapper(queryLineUsageSummaryDto));
    }


    /**
     * 分页查询线用量核算列表
     *
     * @param queryLineUsageSummaryDto 查询线用量核算dto
     * @return 线用量核算列表
     */
    @Override
    public PageInfo<LineUsageSummaryViewDto> queryLineUsageSummaryPage(LineUsageSummaryQueryDto queryLineUsageSummaryDto) {
        if (queryLineUsageSummaryDto.getIndex() != null && queryLineUsageSummaryDto.getSize() != null) {
            PageHelper.startPage(queryLineUsageSummaryDto.getIndex(), queryLineUsageSummaryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询线用量核算列表信息
        List<LineUsageSummary> infoList = dao.selectList(buildQueryWrapper(queryLineUsageSummaryDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<LineUsageSummary> srcPageInfo = new PageInfo<>(infoList);
        PageInfo<LineUsageSummaryViewDto> res = LineUsageSummaryMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
        res.getList().forEach(lineUsage -> lineUsage.setAuditStatusName(ObjectUtil.equal(1, lineUsage.getAuditStatus()) ? "待审核" : "已审核"));
        return res;
    }
    

    /**
     * 组装查询线用量核算条件信息
     *
     * @param queryLineUsageSummaryDto 查询线用量核算dto
     * @return 查询线用量核算条件
     */
    private QueryWrapper<LineUsageSummary> buildQueryWrapper(LineUsageSummaryQueryDto queryLineUsageSummaryDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryLineUsageSummaryDto);
    }
}
