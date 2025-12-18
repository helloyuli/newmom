package com.cnatii.mom.report.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.report.dto.query.YieldApproveSummaryQueryDto;
import com.cnatii.mom.common.report.dto.view.YieldApproveSummaryViewDto;
import com.cnatii.mom.common.system.dto.query.SystemAppWhiteQueryDto;
import com.cnatii.mom.report.biz.YieldApproveSummaryBiz;
import com.cnatii.mom.report.dao.YieldApproveSummaryDao;
import com.cnatii.mom.report.entity.YieldApproveSummary;
import com.cnatii.mom.report.mapper.YieldApproveSummaryMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 吊挂产量上报汇总表 服务实现类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-30
 */
@Service
public class YieldApproveSummaryBizImpl extends ServiceImpl<YieldApproveSummaryDao, YieldApproveSummary> implements YieldApproveSummaryBiz {

    private final YieldApproveSummaryDao dao;

    @Autowired(required = false)
    public YieldApproveSummaryBizImpl(YieldApproveSummaryDao dao) {
        this.dao = dao;
    }


    /**
     * 根据吊挂产量上报汇总表ID查询吊挂产量上报汇总表信息
     *
     * @param id 吊挂产量上报汇总表ID
     * @return 根据吊挂产量上报汇总表ID查询吊挂产量上报汇总表信息
     */
    @Override
    public YieldApproveSummary queryById(String id) {
        QueryWrapper<YieldApproveSummary> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(YieldApproveSummary::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询吊挂产量上报汇总表列表（不分页）
     *
     * @param queryYieldApproveSummaryDto 查询吊挂产量上报汇总表dto
     * @return 吊挂产量上报汇总表列表
     */
    @Override
    public List<YieldApproveSummary> queryList(YieldApproveSummaryQueryDto queryYieldApproveSummaryDto) {

        // 1、查询吊挂产量上报汇总表列表信息
        return dao.selectList(buildQueryWrapper(queryYieldApproveSummaryDto));
    }


    /**
     * 分页查询吊挂产量上报汇总表列表
     *
     * @param queryYieldApproveSummaryDto 查询吊挂产量上报汇总表dto
     * @return 吊挂产量上报汇总表列表
     */
    @Override
    public PageInfo<YieldApproveSummaryViewDto> queryYieldApproveSummaryPage(YieldApproveSummaryQueryDto queryYieldApproveSummaryDto) {
        if (queryYieldApproveSummaryDto.getIndex() != null && queryYieldApproveSummaryDto.getSize() != null) {
            PageHelper.startPage(queryYieldApproveSummaryDto.getIndex(), queryYieldApproveSummaryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询吊挂产量上报汇总表列表信息
        List<YieldApproveSummary> infoList = dao.selectList(buildQueryWrapper(queryYieldApproveSummaryDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<YieldApproveSummary> srcPageInfo = new PageInfo<>(infoList);

        return YieldApproveSummaryMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<YieldApproveSummary> buildQueryWrapper(YieldApproveSummaryQueryDto queryDto) {


        QueryWrapper<YieldApproveSummary> queryWrapper = QueryWrapperUtil.buildQueryWrapperNoSort(queryDto);

        //查询指定字段
        if (CollUtil.isNotEmpty(queryDto.getSelectColumns())){
            queryWrapper.select(queryDto.getSelectColumns());
        }
        if (queryDto.getSortStatus() == null || queryDto.getSortStatus()) {
            if (StrUtil.isBlank(queryDto.getSortColumn())) {
                queryWrapper.orderByAsc("process_lib_code");
            } else {
                List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryDto.getSortColumn());
                if (CollUtil.isNotEmpty(commonSortDtoList)) {
                    for (CommonSortDto sortDto : commonSortDtoList) {
                        queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                    }
                }
            }
        }

        //分组
        if (CollUtil.isNotEmpty(queryDto.getGroupByColumns())){
            queryWrapper.groupBy(queryDto.getGroupByColumns());
        }
        return queryWrapper;
    }

}
