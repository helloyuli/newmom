package com.cnatii.mom.report.service.impl;


import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.enums.common.StatusEnum;
import com.cnatii.mom.common.enums.hanger.YieldApproveReportType;
import com.cnatii.mom.common.enums.hanger.YieldApproveStatus;
import com.cnatii.mom.report.biz.YieldApproveBiz;
import com.cnatii.mom.report.biz.YieldAutoCommitLogBiz;
import com.cnatii.mom.report.entity.YieldApprove;
import com.cnatii.mom.report.entity.YieldAutoCommitLog;
import com.cnatii.mom.report.service.YieldAutoCommitLogService;
import com.cnatii.mom.report.vo.input.YieldAutoCommitLogModifyStateVo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author zhuangwj
 * @since 2024-11-28
 */
@Service
public class YieldAutoCommitLogServiceImpl implements YieldAutoCommitLogService {
    @Resource
    private YieldAutoCommitLogBiz biz;
    @Resource
    private YieldApproveBiz yieldApproveBiz;

    @Override
    public void modifyStatus(YieldAutoCommitLogModifyStateVo vo) {
        YieldAutoCommitLog yieldAutoCommitLog = biz.queryById(vo.getId());
        if (yieldAutoCommitLog == null) {
            throw new CheckedException("记录不是冻结状态，无需处理");
        }
        if (StatusEnum.COMPLETE.equals(yieldAutoCommitLog.getLogStatus())) {
            throw new CheckedException("记录已完成，无需处理");
        }
        //线内的处理
        if (YieldApproveReportType.IN_LINE.getCode().equals(yieldAutoCommitLog.getReportType())) {
            yieldApproveBiz.update(new LambdaUpdateWrapper<YieldApprove>()
                    .eq(YieldApprove::getPresentDate, yieldAutoCommitLog.getPresentDate())
                    .eq(YieldApprove::getLineId, yieldAutoCommitLog.getLineId())
                    .eq(YieldApprove::getReportType, yieldAutoCommitLog.getReportType())
                    .eq(YieldApprove::getApproveStatus, YieldApproveStatus.FREEZE.getCode())
                    .set(YieldApprove::getApproveStatus, YieldApproveStatus.INIT.getCode()));

        } else {
            //线外的处理
            yieldApproveBiz.update(new LambdaUpdateWrapper<YieldApprove>()
                    .eq(YieldApprove::getArticleNo, yieldAutoCommitLog.getArticleNo())
                    .eq(YieldApprove::getPrintNextId, yieldAutoCommitLog.getPrintNextId())
                    .eq(YieldApprove::getReportType, yieldAutoCommitLog.getReportType())
                    .eq(YieldApprove::getApproveStatus, YieldApproveStatus.FREEZE.getCode())
                    .set(YieldApprove::getApproveStatus, YieldApproveStatus.INIT.getCode()));
        }
        yieldAutoCommitLog.setLogStatus(StatusEnum.COMPLETE.getCode());
        biz.updateById(yieldAutoCommitLog);
    }
}
