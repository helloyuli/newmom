package com.cnatii.mom.report.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.report.dto.query.YieldApproveUserSummaryQueryDto;
import com.cnatii.mom.common.report.dto.view.YieldApproveUserSummaryViewDto;
import com.cnatii.mom.report.biz.YieldApproveUserSummaryBiz;
import com.cnatii.mom.report.dao.YieldApproveUserSummaryDao;
import com.cnatii.mom.report.entity.YieldApproveUserSummary;
import com.cnatii.mom.report.mapper.YieldApproveUserSummaryMapper;
import com.cnatii.mom.report.service.YieldApproveUserSummaryService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
public class YieldApproveUserSummaryServiceImpl implements YieldApproveUserSummaryService {
    @Resource
    private YieldApproveUserSummaryBiz biz;
    @Resource
    private YieldApproveUserSummaryDao dao;

    @Override
    public void export(YieldApproveUserSummaryQueryDto param, HttpServletResponse response) {
        List<YieldApproveUserSummary> entityList = biz.queryList(param);
        if (CollUtil.isEmpty(entityList)) {
            throw new CheckedException("无数据导出");
        }
        List<YieldApproveUserSummaryViewDto> list = YieldApproveUserSummaryMapper.INSTANCE.entityList2ViewDtoList(entityList);
        //导出数据
        ExcelUtil.exportExcel(list, "用户产量上报数据", YieldApproveUserSummaryViewDto.class, response);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void initSummary(String articleNo) {
        dao.delete(new LambdaQueryWrapper<YieldApproveUserSummary>().eq(YieldApproveUserSummary::getArticleNo, articleNo));
        List<YieldApproveUserSummary> list = dao.getInitYieldApproveUserSummary(articleNo);
        VOUtil.fillCreateListSpecial(list);
        biz.saveBatch(list);
    }
}
