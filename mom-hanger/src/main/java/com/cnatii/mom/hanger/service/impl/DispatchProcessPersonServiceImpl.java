package com.cnatii.mom.hanger.service.impl;


import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.utils.LocalDateTimeUtil;
import com.cnatii.mom.common.enums.crop.InspectTypeEnum;
import com.cnatii.mom.common.enums.hanger.LineType;
import com.cnatii.mom.common.hanger.dto.add.DispatchProcessPersonAddDto;
import com.cnatii.mom.common.hanger.dto.modify.DispatchProcessPersonModifyDto;
import com.cnatii.mom.common.hanger.dto.query.DispatchProcessPersonQueryDto;
import com.cnatii.mom.common.hanger.dto.query.ReportRecordFlowQueryDto;
import com.cnatii.mom.common.hanger.dto.view.DispatchProcessPersonViewDto;
import com.cnatii.mom.common.product.client.ReportRecordClient;
import com.cnatii.mom.common.product.dto.query.ReportRecordQueryDto;
import com.cnatii.mom.common.product.dto.view.ReportRecordViewDto;
import com.cnatii.mom.hanger.biz.DispatchBiz;
import com.cnatii.mom.hanger.biz.DispatchProcessPersonBiz;
import com.cnatii.mom.hanger.biz.RankProcessFlowBiz;
import com.cnatii.mom.hanger.biz.ReportRecordFlowBiz;
import com.cnatii.mom.hanger.entity.Dispatch;
import com.cnatii.mom.hanger.entity.DispatchProcessPerson;
import com.cnatii.mom.hanger.entity.RankProcessFlow;
import com.cnatii.mom.hanger.entity.ReportRecordFlow;
import com.cnatii.mom.hanger.mapper.DispatchProcessPersonMapper;
import com.cnatii.mom.hanger.service.DispatchLogService;
import com.cnatii.mom.hanger.service.DispatchProcessPersonService;
import com.cnatii.mom.hanger.vo.output.DispatchProcessPersonGetVo;
import com.cnatii.mom.hanger.vo.output.PersonReportVo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * <p>
 * 派工工序员工表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2025-03-13
 */
@Service
public class DispatchProcessPersonServiceImpl implements DispatchProcessPersonService {

    @Resource
    private DispatchProcessPersonBiz biz;

    @Resource
    private DispatchLogService logService;

    @Resource
    private AccountUserClient userClient;

    @Resource
    private RankProcessFlowBiz rankProcessFlowBiz;

    @Resource
    private DispatchBiz dispatchBiz;

    @Resource
    private ReportRecordClient reportRecordClient;
    
    @Resource
    private ReportRecordFlowBiz reportRecordFlowBiz;

    @Resource
    private CommonLogic commonLogic;

    /**
     * 创建
     *
     * @param addDto 添加dto
     */
    @Override
    public void create(DispatchProcessPersonAddDto addDto) {
        //获取工序数据
        RankProcessFlow dispatchProcess = rankProcessFlowBiz.queryById(addDto.getDispatchProcessId());
        addDto.setDispatchId(dispatchProcess.getRankId());
        //获取员工信息
        AccountUserViewDto user = userClient.getUserById(addDto.getUserId());
        if (user == null) {
            throw new CheckedException("获取不到对应的员工信息");
        }
        List<DispatchProcessPersonViewDto> personList = biz.queryProcessExistsPersonList(DispatchProcessPersonQueryDto.builder()
                .userId(user.getId()).importantProcessFlag(BooleanEnum.YES.getIntCode()).build());
        if (CollUtil.isNotEmpty(personList)) {
            throw new CheckedException("该操作工已存在其他关键工序，不可重复分配！");
        }
        addDto.setUserName(user.getName());
        addDto.setUserWorkNo(user.getWorkNo());
        addDto.setDeptId(user.getDeptId());
        addDto.setDeptName(user.getDepartmentName());
        addDto.setOpenFlag(BooleanEnum.YES.getIntCode());
        addDto.setAllocationRatio(new BigDecimal(1));
        biz.add(addDto);
        //修改状态
        commonLogic.updateDispatchStatus(dispatchProcess.getRankId());
        //记录Log
        logService.saveLog(addDto.getDispatchId(), "工序:" + dispatchProcess.getProcessName() + "(" + dispatchProcess.getProcessCode() + ")新增人员:" + addDto.getDeptName() + "(" + addDto.getUserName() + "-" + addDto.getUserWorkNo() + ")");
    }

    /**
     * 更新
     *
     * @param modifyDto 修改数据
     */
    @Override
    public void update(DispatchProcessPersonModifyDto modifyDto) {
        //获取人员信息
        DispatchProcessPerson person = biz.queryById(modifyDto.getId());
        //获取工序信息
        RankProcessFlow dispatchProcess = rankProcessFlowBiz.queryById(person.getDispatchProcessId());
        List<String> logInfoList = new ArrayList<>();
        if (modifyDto.getOpenFlag() != null && !Objects.equals(person.getOpenFlag(), modifyDto.getOpenFlag())) {
            logInfoList.add("启用状态修改为 : " + BooleanEnum.getNameByIntCode(modifyDto.getOpenFlag()));
        }
        if (modifyDto.getAllocationRatio() != null && !Objects.equals(person.getAllocationRatio(), modifyDto.getAllocationRatio())) {
            logInfoList.add("分配比例由(" + person.getAllocationRatio() + ")修改为(" + modifyDto.getAllocationRatio() + ")");
        }
        if (CollUtil.isNotEmpty(logInfoList)) {
            logService.saveLog(person.getDispatchId(), "工序:" + dispatchProcess.getProcessName() + "(" + dispatchProcess.getProcessCode() + ")人员:" + person.getUserName() + "(" + person.getUserWorkNo() + ")数据变更:" + String.join(",", logInfoList));
        }
        //修改状态
        commonLogic.updateDispatchStatus(dispatchProcess.getRankId());

        biz.update(modifyDto);
    }

    /**
     * 删除
     *
     * @param id 本我
     */
    @Override
    public void delete(String id) {
        //获取人员
        DispatchProcessPerson person = biz.queryById(id);
        //获取工序
        RankProcessFlow dispatchProcess = rankProcessFlowBiz.queryById(person.getDispatchProcessId());
        biz.delete(id);
        //修改状态
        commonLogic.updateDispatchStatus(dispatchProcess.getRankId());
        //记录日志
        logService.saveLog(person.getDispatchId(), "工序:" + dispatchProcess.getProcessName() + "(" + dispatchProcess.getProcessCode() + ")删除人员:" + person.getUserName() + "(" + person.getUserWorkNo() + ")");
    }

    /**
     * 查询员工报工情况
     *
     * @param id 本我
     * @return {@link DispatchProcessPersonViewDto }
     */
    @Override
    public DispatchProcessPersonGetVo queryPersonReport(String id) {
        //查询本道工序报工人
        DispatchProcessPerson person = biz.queryById(id);
        //查询本道工序
        RankProcessFlow dispatchProcess = rankProcessFlowBiz.queryById(person.getDispatchProcessId());
        //查询本次派工记录
        Dispatch dispatch = dispatchBiz.queryById(person.getDispatchId());
        //如果工序为包流则查包流的记录，如果工序为单件流，则查单件流的记录
        List<PersonReportVo> resultList = new ArrayList<>();
        if (LineType.OUT_LINE.getByteCode().equals(dispatchProcess.getLineType())) {
            List<ReportRecordViewDto> reportList = reportRecordClient.queryList(ReportRecordQueryDto.builder()
                    .reportType(InspectTypeEnum.HANGER_LINE_OUT.getCode())
                    .reportDate(LocalDateTimeUtil.formatTime(LocalDate.now()))
                    .userId(person.getUserId()).modelId(dispatch.getModelId())
                    .articleNo(dispatch.getArticleNo()).processLibCode(dispatchProcess.getProcessCode())
                    .build());
            if (CollUtil.isNotEmpty(reportList)) {
                for (ReportRecordViewDto viewDto : reportList) {
                    PersonReportVo personReportVo = new PersonReportVo();
                    personReportVo.setId(viewDto.getId());
                    personReportVo.setReportTime(viewDto.getCreateTime());
                    personReportVo.setReportNum(viewDto.getReportCount());
                    personReportVo.setPrintNextId(viewDto.getPrintNextId());
                    personReportVo.setMeasure(viewDto.getMeasures());
                    resultList.add(personReportVo);
                }
            }
        } else {
            List<ReportRecordFlow> reportRecordFlows = reportRecordFlowBiz.queryList(ReportRecordFlowQueryDto.builder()
                    .reportDate(LocalDate.now()).reportPersonId(person.getUserId()).modelId(dispatch.getModelId())
                    .articleNo(dispatch.getArticleNo()).processCode(dispatchProcess.getProcessCode()).build());
            if (CollUtil.isNotEmpty(reportRecordFlows)) {
                for (ReportRecordFlow reportRecordFlow : reportRecordFlows) {
                    PersonReportVo personReportVo = new PersonReportVo();
                    personReportVo.setId(reportRecordFlow.getId());
                    personReportVo.setReportTime(reportRecordFlow.getCreateTime());
                    personReportVo.setReportNum(reportRecordFlow.getReportNum());
                    resultList.add(personReportVo);
                }
            }
        }
        DispatchProcessPersonGetVo getVo = DispatchProcessPersonMapper.INSTANCE.entity2Vo(person);
        getVo.setArticleNo(dispatch.getArticleNo());
        getVo.setProcessName(dispatchProcess.getProcessName());
        getVo.setProcessCode(dispatchProcess.getProcessCode());
        getVo.setReportDate(LocalDate.now());
        getVo.setReportList(resultList);
        return getVo;
    }
}
