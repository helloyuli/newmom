package com.cnatii.mom.product.service.impl;


import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisWagesArticleNoQueryDto;
import com.cnatii.mom.common.product.dto.view.ReportRecordCropUnSyncViewDto;
import com.cnatii.mom.product.biz.ModelAnalysisWagesArticleNoBiz;
import com.cnatii.mom.product.dao.ReportRecordCropDao;
import com.cnatii.mom.product.entity.ModelAnalysisWagesArticleNo;
import com.cnatii.mom.product.service.ModelAnalysisWagesArticleNoService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 工序工价提交货号记录表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-06-19
 */
@Service
@Slf4j
public class ModelAnalysisWagesArticleNoServiceImpl implements ModelAnalysisWagesArticleNoService {
    @Resource
    private ModelAnalysisWagesArticleNoBiz biz;
    @Resource
    private ReportRecordCropDao reportRecordCropDao;

    @Override
    public List<ReportRecordCropUnSyncViewDto> queryReportRecordCropUnSync() {
        List<ReportRecordCropUnSyncViewDto> list = reportRecordCropDao.queryReportRecordCropUnSync();
        for (ReportRecordCropUnSyncViewDto reportRecordCropUnSyncViewDto : list) {
            List<ModelAnalysisWagesArticleNo> wageList = biz.queryList(ModelAnalysisWagesArticleNoQueryDto.builder()
                    .tenantId(reportRecordCropUnSyncViewDto.getTenantId())
                    .modelId(reportRecordCropUnSyncViewDto.getModelId())
                    .workshop(reportRecordCropUnSyncViewDto.getWorkshopId())
                    .build());
            if (CollUtil.isEmpty(wageList)) {
                reportRecordCropUnSyncViewDto.setPushWagePrice(false);
            } else {
                switch (wageList.get(0).getPushType()) {
                    case 1 -> {
                        //不拆分
                        fillWageInfo(reportRecordCropUnSyncViewDto, wageList);
                    }
                    case 2 -> {
                        //拆分
                        wageList.stream().filter(s -> s.getArticleNo().equals(reportRecordCropUnSyncViewDto.getArticleNo()))
                                .findFirst()
                                .ifPresent(modelAnalysisWagesArticleNo -> fillWageInfo(reportRecordCropUnSyncViewDto, List.of(modelAnalysisWagesArticleNo)));
                    }
                    case 3 -> {
                        //套装不拆分
                        //截取货号最后两位
                        String t = reportRecordCropUnSyncViewDto.getArticleNo().substring(reportRecordCropUnSyncViewDto.getArticleNo().length() - 2);
                        List<ModelAnalysisWagesArticleNo> t2 = wageList.stream().filter(s -> s.getSuit().equals(t)).toList();
                        fillWageInfo(reportRecordCropUnSyncViewDto, t2);
                    }
                    case 4 -> {
                        //套装拆分
                        wageList.stream().filter(s -> s.getArticleNo().equals(reportRecordCropUnSyncViewDto.getArticleNo()))
                                .findFirst()
                                .ifPresent(modelAnalysisWagesArticleNo -> fillWageInfo(reportRecordCropUnSyncViewDto, List.of(modelAnalysisWagesArticleNo)));
                    }
                    default ->
                            throw new ServiceException("配套工价推送类型出现未知类型" + wageList.get(0).getPushType()); // 未知状态
                }
            }
        }

        return list;
    }

    private static void fillWageInfo(ReportRecordCropUnSyncViewDto reportRecordCropUnSyncViewDto, List<ModelAnalysisWagesArticleNo> wageList) {
        if (CollUtil.isEmpty(wageList)) {
            reportRecordCropUnSyncViewDto.setPushWagePrice(false);
            return;
        }
        reportRecordCropUnSyncViewDto.setProduceArticleNo(wageList.get(0).getProduceArticleNo());
        reportRecordCropUnSyncViewDto.setPushWagePrice(true); // 未推送
        reportRecordCropUnSyncViewDto.setWageDeptNm(wageList.get(0).getWageDeptNm());
        reportRecordCropUnSyncViewDto.setWageDeptNo(wageList.get(0).getWageDeptNo());
        reportRecordCropUnSyncViewDto.setWageRouteType(wageList.get(0).getWageRouteType());
        reportRecordCropUnSyncViewDto.setWageRouteTypeNm(wageList.get(0).getWageRouteTypeNm());
    }
}
