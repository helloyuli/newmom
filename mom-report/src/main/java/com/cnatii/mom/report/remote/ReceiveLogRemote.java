package com.cnatii.mom.report.remote;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.hanger.client.HangerLineClient;
import com.cnatii.mom.common.hanger.client.ReceiveLogClient;
import com.cnatii.mom.common.hanger.dto.query.HangerLineQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerLineViewDto;
import com.cnatii.mom.common.hanger.dto.view.LineDeptViewDto;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.report.dto.modify.ReceiveLogSyncProductionDate;
import com.cnatii.mom.common.report.dto.query.ReceiveLogQueryDto;
import com.cnatii.mom.common.report.dto.view.ReceiveLogViewDto;
import com.cnatii.mom.report.biz.ReceiveLogBiz;
import com.cnatii.mom.report.entity.ReceiveLog;
import com.cnatii.mom.report.mapper.ReceiveLogMapper;
import com.cnatii.mom.report.service.HangerReceiveSummaryService;
import com.cnatii.mom.report.service.ReceiveLogService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 领裁日志
 *
 * @author zhuangwj
 * @date 2023/12/23
 */
@RestController
@Slf4j
@RequestMapping("/remote/report_receive_log")
public class ReceiveLogRemote {
    @Resource
    private ReceiveLogBiz receiveLogBiz;
    @Resource
    private ReceiveLogClient receiveLogClient;
    @Resource
    private ReceiveLogService receiveLogService;
    @Resource
    private HangerLineClient lineClient;
    @Resource
    private HangerReceiveSummaryService hangerReceiveSummaryService;

    @PostMapping("/queryList")
    List<ReceiveLogViewDto> queryList(@RequestBody ReceiveLogQueryDto queryDto) {
        List<ReceiveLog> receiveLogs = receiveLogBiz.queryList(queryDto);
        if (CollUtil.isEmpty(receiveLogs)) {
            return null;
        }
        return ReceiveLogMapper.INSTANCE.entityList2ViewList(receiveLogs);
    }

    /**
     * 同步生产时间
     *
     * @param vo
     * @return
     */
    @PostMapping("/syncProductionDate")
    void syncProductionDate(@RequestBody ReceiveLogSyncProductionDate vo) {
        List<com.cnatii.mom.common.hanger.dto.view.ReceiveLogViewDto> list = receiveLogClient.getList(com.cnatii.mom.common.hanger.dto.query.ReceiveLogQueryDto.builder()
                .tenantId(vo.getTenantId())
                .startCreateTime(vo.getProductionDate().atStartOfDay())
                .endCreateTime(vo.getProductionDate().plusDays(1).atStartOfDay())
                .build());
        if (CollUtil.isEmpty(list)) {
            return;
        }
        List<HangerLineViewDto> lineList = lineClient.queryList(new HangerLineQueryDto());
        List<LineDeptViewDto> deptList = new ArrayList<>();
        //合并产线班组数据
        for (HangerLineViewDto hangerLineViewDto : lineList) {
            deptList.addAll(hangerLineViewDto.getLineDeptList());
        }

        List<ReceiveLog> addList = new ArrayList<>();
        List<ReceiveLog> updateList = new ArrayList<>();
        //避免一个顺序号有多条
        Map<String, List<com.cnatii.mom.common.hanger.dto.view.ReceiveLogViewDto>> collect = list.stream().collect(Collectors.groupingBy(s -> s.getArticleNo() + "-" + s.getNextId()));
        collect.forEach((k, v) -> {
            com.cnatii.mom.common.hanger.dto.view.ReceiveLogViewDto receiveLogViewDto = v.get(0);
            List<ReceiveLog> dataList = receiveLogBiz.queryList(ReceiveLogQueryDto.builder()
                    .modelId(receiveLogViewDto.getModelId())
                    .serialNumber(receiveLogViewDto.getNextId())
                    .articleNo(receiveLogViewDto.getArticleNo()).build());
            if (CollUtil.isNotEmpty(dataList)) {
                for (ReceiveLog receiveLog : dataList) {
                    receiveLog.setIsProduction(true);
                    receiveLog.setIsSkipAutoFill(true);
                    receiveLog.setProductionDate(vo.getProductionDate());
                    updateList.add(receiveLog);
                }
            } else {
                LineDeptViewDto dept = deptList.stream().filter(s -> s.getHangerLineId().equals(receiveLogViewDto.getLineId()))
                        .findFirst().orElse(new LineDeptViewDto());
                //还没导入领裁就先提前创建一条记录
                ReceiveLog build = ReceiveLog.builder()
                        .modelId(receiveLogViewDto.getModelId())
                        .articleNo(receiveLogViewDto.getArticleNo())
                        .lineId(receiveLogViewDto.getLineId())
                        .lineCode(receiveLogViewDto.getLineCode())
                        .lineName(receiveLogViewDto.getLineName())
                        .deptId(dept.getDeptId())
                        .deptName(dept.getDeptName())
                        .deptCode(dept.getDeptCode())
                        .serialNumber(receiveLogViewDto.getNextId())
                        .isProduction(true)
                        .productionDate(vo.getProductionDate())
                        .num(receiveLogViewDto.getNum())
                        .build();
                build.setTenantId(receiveLogViewDto.getTenantId());
                addList.add(build);
            }
        });

        if (CollUtil.isNotEmpty(updateList)) {
            receiveLogBiz.updateBatchById(updateList);
        }
        if (CollUtil.isNotEmpty(addList)) {
            VOUtil.fillCreateListSpecial(addList);
            receiveLogBiz.saveBatch(addList);

            //更新领裁汇总数据
            //按照产线+货号分组
            Map<String, List<ReceiveLog>> groupMap = addList.stream().collect(Collectors.groupingBy(s -> s.getLineId() + "-" + s.getArticleNo()));
            for (String key : groupMap.keySet()) {
                List<ReceiveLog> dataList = groupMap.get(key);
                if (CollUtil.isNotEmpty(dataList)) {
                    ReceiveLog data = dataList.get(0);
                    hangerReceiveSummaryService.updateReceiveCount(data.getLineId(), data.getLineCode(), data.getLineName(), data.getArticleNo());
                }
            }
        }
    }

    /**
     * 配送任务新增
     *
     * @param list
     * @return
     */
    @PostMapping("/addList")
    void addList(@RequestBody List<ReceiveLogViewDto> list) {
        for (ReceiveLogViewDto data : list) {
            ReceiveLog oldData = receiveLogBiz.getOne(new LambdaQueryWrapper<ReceiveLog>()
                    .eq(ReceiveLog::getModelId, data.getModelId())
                    .eq(ReceiveLog::getArticleNo, data.getArticleNo())
                    .eq(ReceiveLog::getSerialNumber, data.getSerialNumber()));
            //更新班组信息
            if (oldData != null) {
                oldData.setModelId(data.getModelId());
                oldData.setQuarterDictionaryDetailName(data.getQuarterDictionaryDetailName());
                oldData.setStageDictionaryDetailName(data.getStageDictionaryDetailName());

                oldData.setDeptId(data.getDeptId());
                oldData.setDeptCode(data.getDeptCode());
                oldData.setDeptName(data.getDeptName());
                receiveLogBiz.updateById(oldData);
                continue;
            }
            receiveLogService.add(data);
        }
    }
}
