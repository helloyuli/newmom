package com.cnatii.mom.report.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.hanger.client.ReceiveLogClient;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.report.dto.query.HangerReceiveSummaryQueryDto;
import com.cnatii.mom.common.report.dto.query.ReceiveLogQueryDto;
import com.cnatii.mom.common.report.dto.view.HangerReceiveSummaryViewDto;
import com.cnatii.mom.report.biz.HangerReceiveSummaryBiz;
import com.cnatii.mom.report.biz.ReceiveLogBiz;
import com.cnatii.mom.report.dao.ReceiveLogDao;
import com.cnatii.mom.report.entity.HangerReceiveSummary;
import com.cnatii.mom.report.service.HangerReceiveSummaryService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 吊挂产量上报汇总表 服务实现类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-30
 */
@Service
public class HangerReceiveSummaryServiceImpl implements HangerReceiveSummaryService {
    @Resource
    private HangerReceiveSummaryBiz hangerReceiveSummaryBiz;
    @Resource
    private ReceiveLogClient receiveLogClient;
    @Resource
    private ReceiveLogBiz receiveLogBiz;

    @Override
    public HangerReceiveSummary syncReceiveSummary(String id) {
        HangerReceiveSummary data = hangerReceiveSummaryBiz.getById(id);
        if (data == null) {
            throw new CheckedException("数据不存在,检查参数ID");
        }
        fillData(data);
        VOUtil.fillUpdateSpecial(data);
        hangerReceiveSummaryBiz.updateById(data);
        return data;
    }

    @Override
    public void fillData(HangerReceiveSummary data) {
        //吊挂扫描数量
        Integer summaryQuantity = receiveLogClient.querySum(data.getLineId(), data.getArticleNo());
        data.setSummaryQuantity(summaryQuantity);
        //领裁数量
        Integer receiveQuantity = receiveLogBiz.queryReceiveCount(ReceiveLogQueryDto.builder()
                .articleNo(data.getArticleNo())
                .lineId(data.getLineId())
                .build());
        data.setReceiveQuantity(receiveQuantity);
        data.setNum(receiveQuantity);
        data.setIsCorrection(true);
    }

    @Override
    public void updateReceiveCount(String lineId, String lineCode, String lineName, String articleNo) {
        Integer receiveQuantity = receiveLogBiz.queryReceiveCount(ReceiveLogQueryDto.builder()
                .articleNo(articleNo)
                .lineId(lineId)
                .build());

        HangerReceiveSummary data = hangerReceiveSummaryBiz.getOne(new LambdaQueryWrapper<HangerReceiveSummary>()
                .eq(HangerReceiveSummary::getLineId, lineId)
                .eq(HangerReceiveSummary::getArticleNo, articleNo), false);
        if (data == null) {
            data = new HangerReceiveSummary();
            data.setLineId(lineId);
            data.setLineCode(lineCode);
            data.setLineName(lineName);
            data.setArticleNo(articleNo);
            data.setReceiveQuantity(receiveQuantity);
            data.setNum(receiveQuantity);
            data.setIsCorrection(true);
            VOUtil.fillCreate(data);
            hangerReceiveSummaryBiz.save(data);
            return;
        }
        data.setReceiveQuantity(receiveQuantity);
        data.setNum(receiveQuantity);
        data.setIsCorrection(true);
        VOUtil.fillUpdate(data);
        hangerReceiveSummaryBiz.updateById(data);
    }

    @Override
    public Boolean modify(HangerReceiveSummaryViewDto vo) {
        HangerReceiveSummary data = hangerReceiveSummaryBiz.getById(vo.getId());
        if (data == null) {
            throw new CheckedException("数据不存在,检查参数ID");
        }
        if (data.getReceiveQuantity() != null && data.getReceiveQuantity() != 0) {
            throw new CheckedException("领裁日志已录入，更新领裁数请找陈丽敏");
        }
        VOUtil.fillUpdate(data);
        data.setIsCorrection(vo.getIsCorrection());

        if (vo.getIsCorrection()) {
            data.setNum(vo.getNum());
            data.setIsCorrection(true);
            data.setCorrectionTime(data.getUpdateTime());
            data.setCorrectionUserId(data.getUpdater());
            data.setCorrectionUserName(data.getUpdateName());
        } else {
            //没校正就直接修改数量
            data.setNum(vo.getNum());
        }
        hangerReceiveSummaryBiz.updateById(data);
        return true;
    }

    @Override
    public PageInfo<HangerReceiveSummaryViewDto> queryHangerReceiveSummaryPage(HangerReceiveSummaryQueryDto queryDto) {
        PageInfo<HangerReceiveSummaryViewDto> pageInfo = hangerReceiveSummaryBiz.queryPage(queryDto);
        return pageInfo;
    }
}
