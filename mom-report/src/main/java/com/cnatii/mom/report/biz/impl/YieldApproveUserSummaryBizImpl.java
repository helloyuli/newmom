package com.cnatii.mom.report.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.report.dto.query.YieldApproveUserSummaryQueryDto;
import com.cnatii.mom.common.report.dto.view.YieldApproveUserSummaryViewDto;
import com.cnatii.mom.common.system.dto.query.SystemAppWhiteQueryDto;
import com.cnatii.mom.report.biz.YieldApproveUserSummaryBiz;
import com.cnatii.mom.report.dao.YieldApproveUserSummaryDao;
import com.cnatii.mom.report.entity.YieldApproveUserSummary;
import com.cnatii.mom.report.mapper.YieldApproveUserSummaryMapper;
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
public class YieldApproveUserSummaryBizImpl extends ServiceImpl<YieldApproveUserSummaryDao, YieldApproveUserSummary> implements YieldApproveUserSummaryBiz {

    private final YieldApproveUserSummaryDao dao;

    @Autowired(required = false)
    public YieldApproveUserSummaryBizImpl(YieldApproveUserSummaryDao dao) {
        this.dao = dao;
    }


    /**
     * 查询吊挂产量上报汇总表列表（不分页）
     *
     * @param queryYieldApproveUserSummaryDto 查询吊挂产量上报汇总表dto
     * @return 吊挂产量上报汇总表列表
     */
    @Override
    public List<YieldApproveUserSummary> queryList(YieldApproveUserSummaryQueryDto queryYieldApproveUserSummaryDto) {

        // 1、查询吊挂产量上报汇总表列表信息
        return dao.selectList(buildQueryWrapper(queryYieldApproveUserSummaryDto));
    }


    /**
     * 分页查询吊挂产量上报汇总表列表
     *
     * @param queryYieldApproveUserSummaryDto 查询吊挂产量上报汇总表dto
     * @return 吊挂产量上报汇总表列表
     */
    @Override
    public PageInfo<YieldApproveUserSummaryViewDto> queryYieldApproveUserSummaryPage(YieldApproveUserSummaryQueryDto queryYieldApproveUserSummaryDto) {
        if (queryYieldApproveUserSummaryDto.getIndex() != null && queryYieldApproveUserSummaryDto.getSize() != null) {
            PageHelper.startPage(queryYieldApproveUserSummaryDto.getIndex(), queryYieldApproveUserSummaryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询吊挂产量上报汇总表列表信息
        List<YieldApproveUserSummary> infoList = dao.selectList(buildQueryWrapper(queryYieldApproveUserSummaryDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<YieldApproveUserSummary> srcPageInfo = new PageInfo<>(infoList);

        return YieldApproveUserSummaryMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<YieldApproveUserSummary> buildQueryWrapper(YieldApproveUserSummaryQueryDto queryDto) {
        QueryWrapper<YieldApproveUserSummary> queryWrapper = QueryWrapperUtil.buildQueryWrapperNoSort(queryDto);
        if (StrUtil.isNotBlank(queryDto.getLikeProcessLibCode())){
            queryWrapper.like("process_lib_code", queryDto.getLikeProcessLibCode());
        }
        if (StrUtil.isNotBlank(queryDto.getLikeProcessLibName())){
            queryWrapper.like("process_lib_name", queryDto.getLikeProcessLibName());
        }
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
        return queryWrapper;
    }

}
