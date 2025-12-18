package com.cnatii.mom.report.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.report.dto.query.YieldApproveSummaryQueryDto;
import com.cnatii.mom.common.report.dto.view.YieldApproveSummaryViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.report.biz.HangerReceiveSummaryBiz;
import com.cnatii.mom.report.biz.YieldApproveSummaryBiz;
import com.cnatii.mom.report.dao.YieldApproveDao;
import com.cnatii.mom.report.dao.YieldApproveSummaryDao;
import com.cnatii.mom.report.entity.HangerReceiveSummary;
import com.cnatii.mom.report.entity.YieldApproveSummary;
import com.cnatii.mom.report.service.HangerReceiveSummaryService;
import com.cnatii.mom.report.service.YieldApproveSummaryService;
import com.cnatii.mom.report.vo.output.YieldApproveUndoneVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 吊挂产量上报汇总表 服务实现类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-30
 */
@Service
public class YieldApproveSummaryServiceImpl implements YieldApproveSummaryService {
    @Resource
    private YieldApproveSummaryDao yieldApproveSummaryDao;
    @Resource
    private YieldApproveSummaryBiz biz;
    @Resource
    private YieldApproveDao yieldApproveDao;
    @Resource
    private HangerReceiveSummaryService hangerReceiveSummaryService;
    @Resource
    private HangerReceiveSummaryBiz hangerReceiveSummaryBiz;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void initSummary(String articleNo) {
        yieldApproveSummaryDao.delete(new LambdaQueryWrapper<YieldApproveSummary>().eq(YieldApproveSummary::getArticleNo, articleNo));
        List<YieldApproveSummary> list = yieldApproveSummaryDao.getInitYieldApproveSummary(articleNo);
        VOUtil.fillCreateListSpecial(list);
        biz.saveBatch(list);

        //更新领收汇总表
        list.stream().collect(Collectors.groupingBy(s -> s.getLineId() + s.getArticleNo())).forEach((k, v) -> {
            YieldApproveSummary data = v.get(0);
            hangerReceiveSummaryService.updateReceiveCount(data.getLineId(), data.getLineCode(), data.getLineName(), data.getArticleNo());
        });
    }

    @Override
    public PageInfo<YieldApproveSummaryViewDto> queryYieldApproveSummaryPage(YieldApproveSummaryQueryDto queryYieldApproveSummaryDto) {
        PageInfo<YieldApproveSummaryViewDto> pageInfo = biz.queryYieldApproveSummaryPage(queryYieldApproveSummaryDto);
        if (pageInfo != null) {
            HangerReceiveSummary receiveSummary = hangerReceiveSummaryBiz.getOne(new LambdaQueryWrapper<HangerReceiveSummary>()
                    .eq(HangerReceiveSummary::getArticleNo, queryYieldApproveSummaryDto.getArticleNo())
                    .eq(HangerReceiveSummary::getLineId, queryYieldApproveSummaryDto.getLineId())
                    .select(HangerReceiveSummary::getNum), false);

            List<YieldApproveUndoneVo> undoneList = yieldApproveDao.getUndoneListGroupByProcessCode(LoginHelper.getLoginUser().getTenantId(), queryYieldApproveSummaryDto.getLineId(), queryYieldApproveSummaryDto.getArticleNo());
            if (receiveSummary != null) {
                pageInfo.getList().forEach(item -> {
                    Integer undoneNum = undoneList.stream().filter(s -> s.getProcessLibCode().equals(item.getProcessLibCode()))
                            .map(YieldApproveUndoneVo::getNum)
                            .findFirst()
                            .orElse(0);
                    item.setUndoneNum(undoneNum);
                    item.setLineTotalNum(receiveSummary.getNum());
                    item.setDifferenceNum(item.getLineTotalNum() - undoneNum - item.getSummaryNum());
                });
            }
        }
        return pageInfo;
    }
}
