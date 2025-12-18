package com.cnatii.mom.report.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.report.dto.query.ReceiveLogQueryDto;
import com.cnatii.mom.common.report.dto.view.ReceiveLogViewDto;
import com.cnatii.mom.common.system.dto.query.SystemAppWhiteQueryDto;
import com.cnatii.mom.report.biz.ReceiveLogBiz;
import com.cnatii.mom.report.dao.ReceiveLogDao;
import com.cnatii.mom.report.entity.ReceiveLog;
import com.cnatii.mom.report.mapper.ReceiveLogMapper;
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
public class ReceiveLogBizImpl extends ServiceImpl<ReceiveLogDao, ReceiveLog> implements ReceiveLogBiz {

    @Resource
    private ReceiveLogDao dao;

    @Override
    public List<ReceiveLog> queryList(ReceiveLogQueryDto queryDto) {
        return dao.selectList(buildQueryWrapper(queryDto));
    }

    @Override
    public PageInfo<ReceiveLogViewDto> queryPage(ReceiveLogQueryDto queryDto) {
        if (queryDto.getIndex() != null && queryDto.getSize() != null) {
            PageHelper.startPage(queryDto.getIndex(), queryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }
        // 1、查询列表信息
        List<ReceiveLog> infoList = dao.selectList(buildQueryWrapper(queryDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }
        PageInfo<ReceiveLog> srcPageInfo = new PageInfo<>(infoList);

        return ReceiveLogMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public Integer queryReceiveCount(ReceiveLogQueryDto queryDto) {
        QueryWrapper<ReceiveLog> receiveLogQueryWrapper = buildQueryWrapper(queryDto);
        receiveLogQueryWrapper = receiveLogQueryWrapper.select("num");
        List<ReceiveLog> list = dao.selectList(receiveLogQueryWrapper);
        if (CollUtil.isEmpty(list)) {
            return 0;
        }
        return list.stream().mapToInt(ReceiveLog::getNum).sum();
    }

    /**
     * 通过货号查询领裁数量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ReceiveLogViewDto }>
     */
    @Override
    public List<ReceiveLogViewDto> queryReceiveCountByArticleNo(ReceiveLogQueryDto queryDto) {
        QueryWrapper<ReceiveLog> receiveLogQueryWrapper = new QueryWrapper<>();
        receiveLogQueryWrapper.select("article_no", "SUM(num) as num");
        if (queryDto.getReceiveDateStart() != null) {
            receiveLogQueryWrapper.ge("receive_date", queryDto.getReceiveDateStart());
        }
        if (queryDto.getReceiveDateEnd() != null) {
            receiveLogQueryWrapper.le("receive_date", queryDto.getReceiveDateEnd());
        }
        receiveLogQueryWrapper.groupBy("article_no");
        List<ReceiveLog> receiveLogs = dao.selectList(receiveLogQueryWrapper);
        return ReceiveLogMapper.INSTANCE.entityList2ViewList(receiveLogs);
    }

    /**
     * 查询没有报工的货号
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ReceiveLogViewDto }>
     */
    @Override
    public List<ReceiveLogViewDto> queryNoReportArticleNo(ReceiveLogQueryDto queryDto) {
        return dao.queryNoReportArticleNo(queryDto);
    }

    @Override
    public List<ReceiveLog> querySumByDay(ReceiveLogQueryDto queryDto) {
        QueryWrapper<ReceiveLog> queryWrapper = new QueryWrapper<>();
        queryWrapper.select(" receive_date , sum(num) as sum ");
        if (queryDto.getReceiveDateStart() != null) {
            queryWrapper.ge("receive_date", queryDto.getReceiveDateStart());
        }
        if (queryDto.getReceiveDateEnd() != null) {
            queryWrapper.le("receive_date", queryDto.getReceiveDateEnd());
        }
        queryWrapper.groupBy("receive_date");
        return dao.selectList(queryWrapper);
    }

    /**
     * 通过尺码查询对应总和
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ReceiveLog }>
     */
    @Override
    public List<ReceiveLog> querySumBySize(ReceiveLogQueryDto queryDto) {
        QueryWrapper<ReceiveLog> queryWrapper = new QueryWrapper<>();
        queryWrapper.select("article_no ,size, sum(num) as num");
        if (CollUtil.isNotEmpty(queryDto.getArticleNoList())) {
            queryWrapper.in("article_no", queryDto.getArticleNoList());
        }
        queryWrapper.groupBy("article_no ,size");
        return dao.selectList(queryWrapper);
    }

    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<ReceiveLog> buildQueryWrapper(ReceiveLogQueryDto queryDto) {
        QueryWrapper<ReceiveLog> queryWrapper = QueryWrapperUtil.buildQueryWrapperNoSort(queryDto);

        // 接收日期范围
        if (queryDto.getReceiveDateStart() != null) {
            queryWrapper.ge("receive_date", queryDto.getReceiveDateStart());
        }
        if (queryDto.getReceiveDateEnd() != null) {
            queryWrapper.le("receive_date", queryDto.getReceiveDateEnd());
        }
        queryWrapper.orderByDesc("update_time");

        return queryWrapper;
    }

}
