package com.cnatii.mom.wms.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.wms.dto.query.FinishedTransferRecordQueryDto;
import com.cnatii.mom.wms.biz.FinishedTransferRecordBiz;
import com.cnatii.mom.wms.entity.FinishedTransferRecord;
import com.cnatii.mom.wms.entity.PackingArea;
import com.cnatii.mom.wms.service.FinishedTransferRecordService;
import com.cnatii.mom.wms.vo.output.PackingAreaReportBHGetVo;
import com.cnatii.mom.wms.vo.output.PackingAreaReportGetVo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <p>
 * 成品仓调拨记录表 服务实现类
 * </p>
 *
 * @author zyj
 * @since 2025-09-12
 */
@Service
public class FinishedTransferRecordServiceImpl implements FinishedTransferRecordService {
    @Resource
    private FinishedTransferRecordBiz biz;


    /**
     * 查询成品仓调拨记录表列表
     *
     * @param queryDto 查询参数
     * @return {@link List }<{@link PackingAreaReportBHGetVo }>
     */
    @Override
    public List<PackingAreaReportBHGetVo> queryRecordList(FinishedTransferRecordQueryDto queryDto) {
        initDate(queryDto);
        List<FinishedTransferRecord> transferRecords = biz.queryList(queryDto);
        if (CollUtil.isEmpty(transferRecords)) {
            return null;
        }

        // 分组
        Map<String, List<FinishedTransferRecord>> reportGroup = transferRecords.stream().collect(Collectors
                .groupingBy(getVo -> getVo.getModelId() + "-" + getVo.getArticleNo()));
        List<PackingAreaReportBHGetVo> packingAreaReportBHGetVoList = new ArrayList<>();
        for (Map.Entry<String, List<FinishedTransferRecord>> packListEntry : reportGroup.entrySet()) {
            List<FinishedTransferRecord> packList = packListEntry.getValue();

            FinishedTransferRecord firstItem = packList.get(0);
            PackingAreaReportBHGetVo reportBHGetVo = PackingAreaReportBHGetVo.builder()
                    .modelId(firstItem.getModelId())
                    .modelCode(firstItem.getModelCode())
                    .articleNo(firstItem.getArticleNo())
                    .build();
            int total = 0;
            List<PackingAreaReportGetVo> areaReportGetVoList = new ArrayList<>();
            for (FinishedTransferRecord pack : packList) {
                PackingAreaReportGetVo reportGetVo = PackingAreaReportGetVo.builder()
                        .modelId(pack.getModelId())
                        .modelCode(pack.getModelCode())
                        .articleNo(pack.getArticleNo())
                        .poNum(pack.getPoNum())
                        .rowNo(pack.getRowNo())
                        .measures(pack.getMeasures())
                        .caseNo(pack.getCaseNo())
                        .packingQuantity(pack.getQuantity())
                        .transferDate(pack.getTransferDate())
                        .build();
                areaReportGetVoList.add(reportGetVo);
                total++;
            }
            reportBHGetVo.setTotalCount(total);
            reportBHGetVo.setReportGetVoList(areaReportGetVoList);
            packingAreaReportBHGetVoList.add(reportBHGetVo);
        }

        return packingAreaReportBHGetVoList;
    }

    /**
     *  初始化参数
     *
     * @param queryDto 查询参数
     */
    private void initDate(FinishedTransferRecordQueryDto queryDto) {
        if (StrUtil.isBlank(queryDto.getLikeArticleNo()) && CollUtil.isEmpty(queryDto.getTransferDateList())) {
            queryDto.setTransferDate(LocalDate.now());
        }
    }
}
