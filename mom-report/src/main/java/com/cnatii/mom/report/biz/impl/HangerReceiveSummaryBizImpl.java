package com.cnatii.mom.report.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.report.dto.query.HangerReceiveSummaryQueryDto;
import com.cnatii.mom.common.report.dto.view.HangerReceiveSummaryViewDto;
import com.cnatii.mom.report.biz.HangerReceiveSummaryBiz;
import com.cnatii.mom.report.dao.HangerReceiveSummaryDao;
import com.cnatii.mom.report.entity.HangerReceiveSummary;
import com.cnatii.mom.report.mapper.HangerReceiveSummaryMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 领裁日志 服务实现类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-29
 */
@Service
public class HangerReceiveSummaryBizImpl extends ServiceImpl<HangerReceiveSummaryDao, HangerReceiveSummary> implements HangerReceiveSummaryBiz {

    @Resource
    private HangerReceiveSummaryDao dao;

    @Override
    public PageInfo<HangerReceiveSummaryViewDto> queryPage(HangerReceiveSummaryQueryDto queryDto) {
        if (queryDto.getIndex() != null && queryDto.getSize() != null) {
            PageHelper.startPage(queryDto.getIndex(), queryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }
        // 1、查询列表信息
        List<HangerReceiveSummary> infoList = dao.selectList(buildQueryWrapper(queryDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }
        PageInfo<HangerReceiveSummary> srcPageInfo = new PageInfo<>(infoList);

        return HangerReceiveSummaryMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public List<HangerReceiveSummaryViewDto> queryList(HangerReceiveSummaryQueryDto queryDto) {

        List<HangerReceiveSummary> infoList = dao.selectList(buildQueryWrapper(queryDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }
        return HangerReceiveSummaryMapper.INSTANCE.entityPage2View(infoList);
    }

    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<HangerReceiveSummary> buildQueryWrapper(HangerReceiveSummaryQueryDto queryDto) {
        QueryWrapper<HangerReceiveSummary> queryWrapper = new QueryWrapper<>();

        if (StrUtil.isNotBlank(queryDto.getArticleNo())) {
            queryWrapper.like("article_no", queryDto.getArticleNo());
        }
        if (StrUtil.isNotBlank(queryDto.getLineId())) {
            queryWrapper.eq("line_id", queryDto.getLineId());
        }
        if (CollUtil.isNotEmpty(queryDto.getArticleNoList())) {
            queryWrapper.in("article_no", queryDto.getArticleNoList());
        }
        queryWrapper.orderByDesc("update_time");
        return queryWrapper;
    }
}
