package com.cnatii.mom.report.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.report.dto.add.CostAnalysisSummaryAddDto;
import com.cnatii.mom.common.report.dto.modify.CostAnalysisSummaryModifyDto;
import com.cnatii.mom.common.report.dto.query.CostAnalysisSummaryQueryDto;
import com.cnatii.mom.common.report.dto.view.CostAnalysisSummaryViewDto;
import com.cnatii.mom.common.system.dto.query.SystemAppWhiteQueryDto;
import com.cnatii.mom.report.biz.CostAnalysisSummaryBiz;
import com.cnatii.mom.report.dao.CostAnalysisSummaryDao;
import com.cnatii.mom.report.entity.CostAnalysisSummary;
import com.cnatii.mom.report.mapper.CostAnalysisSummaryMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 成本分析汇总表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-11-06
 */
@Service
public class CostAnalysisSummaryBizImpl extends ServiceImpl<CostAnalysisSummaryDao, CostAnalysisSummary> implements CostAnalysisSummaryBiz {

    private final CostAnalysisSummaryDao dao;

    @Autowired(required = false)
    public CostAnalysisSummaryBizImpl(CostAnalysisSummaryDao dao) {
        this.dao = dao;
    }


    /**
     * 新增成本分析汇总表信息
     *
     * @param addCostAnalysisSummaryDto 新增成本分析汇总表信息
     * @return 新增成本分析汇总表信息
     */
    @Override
    public Boolean add(CostAnalysisSummaryAddDto addCostAnalysisSummaryDto) {
        CostAnalysisSummary info = CostAnalysisSummaryMapper.INSTANCE.addDto2Entity(addCostAnalysisSummaryDto);
        if (addCostAnalysisSummaryDto.getIsAutoFillSpecial() != null && addCostAnalysisSummaryDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addCostAnalysisSummaryDto.getIsAutoFill() != null && addCostAnalysisSummaryDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增成本分析汇总表信息
     *
     * @param addCostAnalysisSummaryDtoList 批量新增成本分析汇总表信息
     * @return 批量新增成本分析汇总表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<CostAnalysisSummaryAddDto> addCostAnalysisSummaryDtoList) {
        List<CostAnalysisSummary> infoList = CostAnalysisSummaryMapper.INSTANCE.addDtoList2Entity(addCostAnalysisSummaryDtoList);
        if (addCostAnalysisSummaryDtoList.get(0).getIsAutoFill() != null && addCostAnalysisSummaryDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addCostAnalysisSummaryDtoList.get(0).getIsAutoFillSpecial() != null && addCostAnalysisSummaryDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (CostAnalysisSummary info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新成本分析汇总表信息
     *
     * @param modifyCostAnalysisSummaryDto 更新成本分析汇总表信息
     * @return 更新成本分析汇总表信息
     */
    @Override
    public Boolean update(CostAnalysisSummaryModifyDto modifyCostAnalysisSummaryDto) {
        CostAnalysisSummary info = CostAnalysisSummaryMapper.INSTANCE.modifyDto2Entity(modifyCostAnalysisSummaryDto);
        if (modifyCostAnalysisSummaryDto.getIsAutoFillSpecial() != null && modifyCostAnalysisSummaryDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyCostAnalysisSummaryDto.getIsAutoFill() != null && modifyCostAnalysisSummaryDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<CostAnalysisSummary> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(CostAnalysisSummary::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除成本分析汇总表信息
     *
     * @param id 成本分析汇总表Id
     * @return 删除成本分析汇总表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<CostAnalysisSummary> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CostAnalysisSummary::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询成本分析汇总表 信息
     *
     * @param queryCostAnalysisSummaryDto 查询成本分析汇总表dto
     * @return 成本分析汇总表 信息
     */
    @Override
    public CostAnalysisSummary queryByModel(CostAnalysisSummaryQueryDto queryCostAnalysisSummaryDto) {
        QueryWrapper<CostAnalysisSummary> queryWrapper = buildQueryWrapper(queryCostAnalysisSummaryDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据成本分析汇总表ID查询成本分析汇总表信息
     *
     * @param id 成本分析汇总表ID
     * @return 根据成本分析汇总表ID查询成本分析汇总表信息
     */
    @Override
    public CostAnalysisSummary queryById(String id) {
        QueryWrapper<CostAnalysisSummary> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CostAnalysisSummary::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询成本分析汇总表列表（不分页）
     *
     * @param queryCostAnalysisSummaryDto 查询成本分析汇总表dto
     * @return 成本分析汇总表列表
     */
    @Override
    public List<CostAnalysisSummary> queryList(CostAnalysisSummaryQueryDto queryCostAnalysisSummaryDto) {

        // 1、查询成本分析汇总表列表信息
        return dao.selectList(buildQueryWrapper(queryCostAnalysisSummaryDto));
    }


    /**
     * 分页查询成本分析汇总表列表
     *
     * @param queryCostAnalysisSummaryDto 查询成本分析汇总表dto
     * @return 成本分析汇总表列表
     */
    @Override
    public PageInfo<CostAnalysisSummaryViewDto> queryCostAnalysisSummaryPage(CostAnalysisSummaryQueryDto queryCostAnalysisSummaryDto) {
        if (queryCostAnalysisSummaryDto.getIndex() != null && queryCostAnalysisSummaryDto.getSize() != null) {
            PageHelper.startPage(queryCostAnalysisSummaryDto.getIndex(), queryCostAnalysisSummaryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询成本分析汇总表列表信息
        List<CostAnalysisSummary> infoList = dao.selectList(buildQueryWrapper(queryCostAnalysisSummaryDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<CostAnalysisSummary> srcPageInfo = new PageInfo<>(infoList);

        return CostAnalysisSummaryMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<CostAnalysisSummary> buildQueryWrapper(CostAnalysisSummaryQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
