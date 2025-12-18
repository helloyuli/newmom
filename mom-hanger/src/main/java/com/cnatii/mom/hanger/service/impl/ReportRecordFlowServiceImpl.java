package com.cnatii.mom.hanger.service.impl;


import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.hanger.dto.modify.OutlineSumModifyDto;
import com.cnatii.mom.common.hanger.dto.query.OutlineSumQueryDto;
import com.cnatii.mom.common.hanger.dto.query.ReportRecordFlowQueryDto;
import com.cnatii.mom.common.hanger.dto.view.ReportRecordFlowViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.hanger.biz.OutlineSumBiz;
import com.cnatii.mom.hanger.biz.ReportRecordFlowBiz;
import com.cnatii.mom.hanger.entity.OutlineSum;
import com.cnatii.mom.hanger.entity.ReportRecordFlow;
import com.cnatii.mom.hanger.mapper.OutlineSumMapper;
import com.cnatii.mom.hanger.mapper.ReportRecordFlowMapper;
import com.cnatii.mom.hanger.service.ReportRecordFlowService;
import com.cnatii.mom.hanger.vo.output.ReportRecordFlowGetVo;
import com.cnatii.mom.hanger.vo.output.ReportRecordFlowOneLevelGetVo;
import com.cnatii.mom.hanger.vo.output.ReportRecordQueryGetVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static cn.dev33.satoken.SaManager.log;

/**
 * <p>
 * 线外单件流报工表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2025-03-19
 */
@Service
public class ReportRecordFlowServiceImpl implements ReportRecordFlowService {


    private final ReportRecordFlowBiz biz;

    @Resource
    private OutlineSumBiz outlineSumBiz;

    @Autowired
    public ReportRecordFlowServiceImpl(ReportRecordFlowBiz biz) {
        this.biz = biz;
    }


    @Override
    public PageInfo<ReportRecordFlowOneLevelGetVo> reportPage(ReportRecordFlowQueryDto reportRecordFlowQueryDto) {
        String userId = LoginHelper.getUserId();
        reportRecordFlowQueryDto.setReportPersonId(userId);
        //查询对应日期的报工数据
        PageInfo<ReportRecordFlowViewDto> info = biz.queryRecordFlowPageGroup(reportRecordFlowQueryDto);
        PageInfo<ReportRecordFlowOneLevelGetVo> result = new PageInfo<>();
        if (CollUtil.isEmpty(info.getList())) {
            return result;
        }
        BeanUtils.copyProperties(info, result);
        List<ReportRecordFlowViewDto> list = info.getList();
        List<ReportRecordFlowOneLevelGetVo> voList = new ArrayList<>();
        list.forEach(i -> {
            ReportRecordFlowQueryDto queryDto = ReportRecordFlowQueryDto.builder().modelId(i.getModelId())
                    .reportDate(i.getReportDate())
                    .articleNo(i.getArticleNo())
                    .reportPersonId(userId)
                    .processCode(reportRecordFlowQueryDto.getProcessCode()).build();
            //查询对应货号对应的报工数据
            List<ReportRecordFlowViewDto> recordViewDtoList = biz.queryRecordFlowList(queryDto);

//            recordViewDtoList.forEach(j -> j.setColourDetails(j.getItemColour()));
            ReportRecordFlowOneLevelGetVo vo = ReportRecordFlowOneLevelGetVo.builder().color(i.getColor()).articleNo(i.getArticleNo()).modelId(i.getModelId()).modelCode(i.getModelCode())
                    .reportNum(i.getReportNum()).reportRecordFlowList(ReportRecordFlowMapper.INSTANCE.viewDtoList2Vo(recordViewDtoList))
                    .build();
            voList.add(vo);
        });
        result.setList(voList);
        return result;
    }

    @Override
    public List<ReportRecordQueryGetVo> queryTodayOutLineReportRecord(ReportRecordFlowQueryDto queryDto) {
        // 获取当前用户ID
        String userId = LoginHelper.getUserId();
        // 查询符合条件的报工记录
        List<ReportRecordFlow> recordFlows = biz.queryList(ReportRecordFlowQueryDto.builder()
                .processName(queryDto.getProcessName()) // 使用传入的工序名称
                .reportPersonId(userId)
                .articleNo(queryDto.getArticleNo())
                .processName(queryDto.getProcessName())
                .reportDate(LocalDate.now())
                .build());

        if (CollUtil.isEmpty(recordFlows)) {
            return null;
        }
        // 按货号分组
        Map<String, List<ReportRecordFlow>> groupedByArticleNo = recordFlows.stream()
                .collect(Collectors.groupingBy(ReportRecordFlow::getArticleNo));

        List<ReportRecordQueryGetVo> result = new ArrayList<>();

        // 构建 VO：每个货号只出现一次
        for (Map.Entry<String, List<ReportRecordFlow>> entry : groupedByArticleNo.entrySet()) {
            String articleNo = entry.getKey();
            List<ReportRecordFlow> records = entry.getValue();

            int totalReportNum = records.stream().mapToInt(ReportRecordFlow::getReportNum).sum();

            ReportRecordQueryGetVo vo = new ReportRecordQueryGetVo();
            vo.setArticleNo(articleNo);
            vo.setTotalReportNum(totalReportNum);

            // 构造二级数据：直接使用现成的 List<ReportRecordFlowGetVo>
            List<ReportRecordFlowGetVo> children = ReportRecordFlowMapper.INSTANCE.entityDtoList2Vo(records);

            vo.setReportRecordGetVoList(children); // 设置二级数据
            result.add(vo);
            }
        return result;
    }

    @Override
    public boolean deleteByArticleNo(String id) {
        ReportRecordFlow RecordFlow = biz.queryById(id);
        if (RecordFlow == null) {
            throw new ServiceException("报工记录不存在");
        }

        // 修改老厂数据
        List<OutlineSum> outlineSumList = outlineSumBiz.queryList(OutlineSumQueryDto.builder()
                .modelId(RecordFlow.getModelId())
                .articleNo(RecordFlow.getArticleNo())
                .reportDate(RecordFlow.getReportDate())
                .reportPersonId(RecordFlow.getReportPersonId())
                .processCode(RecordFlow.getProcessCode())
                .build());

        // 修改老厂的报工数据
        if (CollUtil.isNotEmpty(outlineSumList)) {

            OutlineSum outlineSum = outlineSumList.get(0);
            log.info("更新老厂数据前: {}, {}", outlineSum.getId(), outlineSum.getReportNum());
            outlineSum.setReportNum(outlineSum.getReportNum() - RecordFlow.getReportNum());
            log.info("更新老厂数据后: {}, {}", outlineSum.getId(), outlineSum.getReportNum());

            OutlineSumModifyDto ModifyDto = OutlineSumMapper.INSTANCE.entity2ModifyDto(outlineSum);

            outlineSumBiz.update(ModifyDto);
        }
        // 删除报工行数据
        return biz.removeById(id);
    }
}
