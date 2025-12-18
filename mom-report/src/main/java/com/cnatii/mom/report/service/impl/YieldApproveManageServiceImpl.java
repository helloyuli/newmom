package com.cnatii.mom.report.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.domain.model.LoginUser;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.data.client.DataProcessLibClient;
import com.cnatii.mom.common.data.dto.query.DataProcessLibQueryDto;
import com.cnatii.mom.common.data.dto.view.DataProcessLibViewDto;
import com.cnatii.mom.common.enums.account.UserStatusEnum;
import com.cnatii.mom.common.enums.hanger.YieldApproveReportType;
import com.cnatii.mom.common.enums.hanger.YieldApproveStatus;
import com.cnatii.mom.common.enums.product.DisableFlag;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.client.ModelAnalysisProcessClient;
import com.cnatii.mom.common.product.client.ModelAnalysisWagesArticleNoClient;
import com.cnatii.mom.common.product.client.OrderDetailsClient;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisProcessSimpleQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisWagesArticleNoQueryDto;
import com.cnatii.mom.common.product.dto.query.OrderDetailsQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisProcessViewDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisWagesArticleNoViewDto;
import com.cnatii.mom.common.product.dto.view.OrderDetailsViewDto;
import com.cnatii.mom.common.report.dto.query.YieldApproveProcessSummaryQueryDto;
import com.cnatii.mom.common.report.dto.query.YieldApproveQueryDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.common.third.client.ThirdWageClient;
import com.cnatii.mom.common.third.dto.wage.ThirdWageApproveViewDto;
import com.cnatii.mom.report.biz.ReceiveLogBiz;
import com.cnatii.mom.report.biz.YieldApproveBiz;
import com.cnatii.mom.report.biz.YieldApproveSummaryBiz;
import com.cnatii.mom.report.dao.YieldApproveDao;
import com.cnatii.mom.report.entity.ReceiveLog;
import com.cnatii.mom.report.entity.YieldApprove;
import com.cnatii.mom.report.entity.YieldApproveSummary;
import com.cnatii.mom.report.mapper.YieldApproveMapper;
import com.cnatii.mom.report.service.BasicInfoConfigService;
import com.cnatii.mom.report.service.YieldApproveManageService;
import com.cnatii.mom.report.service.YieldApproveSummaryService;
import com.cnatii.mom.report.service.YieldApproveUserSummaryService;
import com.cnatii.mom.report.vo.input.YieldApproveAddVo;
import com.cnatii.mom.report.vo.input.YieldApproveModifyArticleNoVo;
import com.cnatii.mom.report.vo.input.YieldApproveModifyBillDateVo;
import com.cnatii.mom.report.vo.input.YieldApproveModifyStateVo;
import com.cnatii.mom.report.vo.output.YieldApproveUndoneVo;
import com.cnatii.mom.report.vo.query.YieldApproveDisableProcessQueryVo;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * <p>
 * 吊挂产量上报表 服务实现类
 * </p>
 *
 * @author csy
 * @since 2023-12-22
 */
@Service
@Slf4j
@Transactional(rollbackFor = Exception.class)
public class YieldApproveManageServiceImpl implements YieldApproveManageService {
    @Resource
    private YieldApproveBiz yieldApproveBiz;
    @Resource
    private YieldApproveDao yieldApproveDao;
    @Resource
    private AccountUserClient userClient;
    @Resource
    private YieldApproveSummaryService yieldApproveSummaryService;
    @Resource
    private YieldApproveSummaryBiz yieldApproveSummaryBiz;
    @Resource
    private YieldApproveUserSummaryService yieldApproveUserSummaryService;
    @Resource
    private DataProcessLibClient dataProcessLibClient;
    @Resource
    private ModelAnalysisProcessClient modelAnalysisProcessClient;
    @Resource
    private ModelAnalysisWagesArticleNoClient modelAnalysisWagesArticleNoClient;
    @Resource
    private OrderDetailsClient orderDetailsClient;
    @Resource
    private BasicInfoConfigService basicInfoConfigService;
    @Resource
    private ReceiveLogBiz receiveLogBiz;
    @Resource
    private ThirdWageClient thirdWageClient;

    @Override
    public Integer syncWageYield() {
        List<YieldApprove> dataList = yieldApproveBiz.queryList(YieldApproveQueryDto.builder()
                .approveStatus(YieldApproveStatus.APPROVE.getCode())
                .build());
        if (CollUtil.isEmpty(dataList)) {
            return 0;
        }
        List<ThirdWageApproveViewDto> yieldApproveViewDtos = YieldApproveMapper.INSTANCE.entityList2WageDtoList(dataList);
        thirdWageClient.pushWageDailyOutputPush(yieldApproveViewDtos);
        return dataList.size();
    }

    @Override
    public void clearDisableProcessData(YieldApproveUndoneVo vo) {
        List<ModelAnalysisProcessViewDto> processList = modelAnalysisProcessClient.querySimpleList(ModelAnalysisProcessSimpleQueryDto.builder()
                .articleNo(vo.getArticleNo())
                .processCode(vo.getProcessLibCode())
                .stage(3)
                .build());
        //取配套的工序
        if (CollUtil.isEmpty(processList)) {
            List<ModelAnalysisWagesArticleNoViewDto> articleNoViewDtos = modelAnalysisWagesArticleNoClient.queryList(ModelAnalysisWagesArticleNoQueryDto.builder()
                    .produceArticleNo(vo.getArticleNo())
                    .build());
            if (CollUtil.isNotEmpty(articleNoViewDtos)) {
                ModelAnalysisWagesArticleNoViewDto articleNoViewDto = articleNoViewDtos.get(0);
                processList = modelAnalysisProcessClient.querySimpleList(ModelAnalysisProcessSimpleQueryDto.builder()
                        .analysisId(articleNoViewDto.getAnalysisId())
                        .processCode(vo.getProcessLibCode())
                        .articleNo(articleNoViewDto.getArticleNo())
                        .workShopIdList(Collections.singletonList(articleNoViewDto.getWorkshop()))
                        .build());
            }
        }
        if (CollUtil.isEmpty(processList)) {
            throw new CheckedException("找不到工序：" + vo.getProcessLibCode());
        }
        if (!processList.get(0).getDisableFlag().equals(1)) {
            throw new CheckedException(vo.getProcessLibCode() + "不是禁用工序无法清空报工:状态为：" + processList.get(0).getDisableFlag());
        }

        LoginUser loginUser = LoginHelper.getLoginUser();
        assert loginUser != null;
        //已上报的要重新修改成已审核
        yieldApproveBiz.update(new LambdaUpdateWrapper<YieldApprove>()
                .eq(YieldApprove::getArticleNo, vo.getArticleNo())
                .eq(YieldApprove::getProcessLibCode, vo.getProcessLibCode())
                .eq(YieldApprove::getApproveStatus, YieldApproveStatus.END.getCode())
                .ne(YieldApprove::getPresentNum, 0)
                .set(YieldApprove::getApproveStatus, YieldApproveStatus.APPROVE.getCode())
                .set(YieldApprove::getPresentNum, 0)
                .set(YieldApprove::getRemark, "禁用工序清除报工")
                .set(YieldApprove::getUpdater, loginUser.getUserId())
                .set(YieldApprove::getUpdateTime, LocalDateTime.now())
                .set(YieldApprove::getUpdateName, loginUser.getNickname()));
        //清空未上报的报工
        yieldApproveBiz.update(new LambdaUpdateWrapper<YieldApprove>()
                .eq(YieldApprove::getArticleNo, vo.getArticleNo())
                .eq(YieldApprove::getProcessLibCode, vo.getProcessLibCode())
                .ne(YieldApprove::getApproveStatus, YieldApproveStatus.END.getCode())
                .ne(YieldApprove::getPresentNum, 0)
                .set(YieldApprove::getPresentNum, 0)
                .set(YieldApprove::getRemark, "禁用工序清除报工")
                .set(YieldApprove::getUpdater, loginUser.getUserId())
                .set(YieldApprove::getUpdateTime, LocalDateTime.now())
                .set(YieldApprove::getUpdateName, loginUser.getNickname()));
    }

    @Override
    public List<YieldApproveUndoneVo> queryDisableProcess(YieldApproveDisableProcessQueryVo queryVo) {
        if (StringUtils.isBlank(queryVo.getArticleNo())) {
            throw new CheckedException("请输入要查询的货号");
        }
        List<ModelAnalysisProcessViewDto> processList = modelAnalysisProcessClient.querySimpleList(ModelAnalysisProcessSimpleQueryDto.builder()
                .articleNo(queryVo.getArticleNo())
                .stage(3)
                .build());
        //取配套的工序
        if (CollUtil.isEmpty(processList)) {
            List<ModelAnalysisWagesArticleNoViewDto> articleNoViewDtos = modelAnalysisWagesArticleNoClient.queryList(ModelAnalysisWagesArticleNoQueryDto.builder()
                    .produceArticleNo(queryVo.getArticleNo())
                    .build());
            if (CollUtil.isNotEmpty(articleNoViewDtos)) {
                ModelAnalysisWagesArticleNoViewDto articleNoViewDto = articleNoViewDtos.get(0);
                processList = modelAnalysisProcessClient.querySimpleList(ModelAnalysisProcessSimpleQueryDto.builder()
                        .analysisId(articleNoViewDto.getAnalysisId())
                        .articleNo(articleNoViewDto.getArticleNo())
                        .workShopIdList(Collections.singletonList(articleNoViewDto.getWorkshop()))
                        .build());
            }
        }
        if (CollUtil.isEmpty(processList)) {
            throw new CheckedException("查询条件没有找到到禁用工序报工数据");
        }
        List<YieldApproveUndoneVo> list = yieldApproveDao.getProcessCodeGroup(YieldApproveProcessSummaryQueryDto.builder()
                .articleNo(queryVo.getArticleNo())
                .build());
        for (YieldApproveUndoneVo undoneVo : list) {
            ModelAnalysisProcessViewDto first = processList.stream()
                    .filter(s -> s.getProcessCode().equals(undoneVo.getProcessLibCode()))
                    .findFirst()
                    .orElse(null);
            if (first != null) {
                undoneVo.setDisableFlag(first.getDisableFlag());
                undoneVo.setDisableFlagName(DisableFlag.getNameByCode(first.getDisableFlag()));
            } else {
                undoneVo.setDisableFlag(-1);
                undoneVo.setDisableFlagName("不存在工序");
            }
        }
        list = list.stream().filter(s -> !s.getDisableFlag().equals(0)).toList();
        if (CollUtil.isEmpty(list)) {
            throw new CheckedException("查询条件没有找到到禁用工序报工数据");
        }
        return list;
    }

    @Override
    public Boolean manageYieldApprove(YieldApproveAddVo addVo) {
        YieldApprove modelData = yieldApproveBiz.getOne(new LambdaQueryWrapper<YieldApprove>()
                .eq(YieldApprove::getLineId, addVo.getLineId())
                .eq(YieldApprove::getArticleNo, addVo.getArticleNo())
                .last("limit 1"), false);
        if (modelData == null) {
            throw new CheckedException("小组不存在该货号报工：" + addVo.getArticleNo());
        }
        List<AccountUserViewDto> accountUserViewDtos = userClient.queryList(AccountUserQueryDto.builder().id(addVo.getUserId()).build());
        if (CollUtil.isEmpty(accountUserViewDtos)) {
            throw new CheckedException("所选用户不存在，用户ID：" + addVo.getUserId());
        }
        AccountUserViewDto userData = accountUserViewDtos.get(0);
        if (UserStatusEnum.FORBID.getCode().equals(userData.getStatus()) && userData.getLeavingDate().isBefore(LocalDate.now().minusMonths(1))) {
            throw new CheckedException("所选用户离职超过1个月，不可报工");
        }
        DataProcessLibViewDto dataProcessLibViewDto = dataProcessLibClient.queryModel(DataProcessLibQueryDto.builder().eqProcessCode(addVo.getProcessLibCode()).build());
        if (dataProcessLibViewDto == null) {
            throw new CheckedException("工序代码不存在：" + addVo.getProcessLibCode());
        }

        checkNum(addVo, modelData, dataProcessLibViewDto);
        LoginUser user = LoginHelper.getLoginUser();
        assert user != null;
        YieldApprove data = YieldApprove.builder()
                .modelCode(modelData.getModelCode())
                .modelId(modelData.getModelId())
                .color(modelData.getColor())
                .articleNo(addVo.getArticleNo())
                .processLibId(dataProcessLibViewDto.getId())
                .processLibCode(dataProcessLibViewDto.getProcessCode())
                .processLibName(dataProcessLibViewDto.getProcessName())
                .userId(userData.getId())
                .userName(userData.getName())
                .userWorkCode(userData.getWorkNo())
                .presentNum(addVo.getPresentNum())
                .lineId(modelData.getLineId())
                .lineCode(modelData.getLineCode())
                .lineName(modelData.getLineName())
                .presentDate(addVo.getPresentDate())
                .billDate(addVo.getPresentDate())
                .approveStatus(YieldApproveStatus.APPROVE.getCode())
                .reportType(YieldApproveReportType.OFF_LINE.getCode())
                .renderTime(LocalDateTime.now())
                .renderUserId(user.getUserId())
                .renderUserName(user.getNickname())
                .dayNum(0)
                .deptId(modelData.getDeptId())
                .deptCode(modelData.getDeptCode())
                .deptName(modelData.getDeptName())
                .remark("管理报工录入")
                .build();
        data.setTenantId(modelData.getTenantId());
        VOUtil.fillCreate(data);
        yieldApproveBiz.save(data);

        yieldApproveSummaryService.initSummary(addVo.getArticleNo());
        yieldApproveUserSummaryService.initSummary(addVo.getArticleNo());
        return true;
    }

    private void checkNum(YieldApproveAddVo addVo, YieldApprove modelData, DataProcessLibViewDto dataProcessLibViewDto) {
        List<OrderDetailsViewDto> orderDetailsViewDtos = orderDetailsClient.querySumCountByModelIdAndArticleNo(OrderDetailsQueryDto.builder()
                .articleNo(basicInfoConfigService.getRealArticleNo(addVo.getArticleNo()))
                .modelCode(modelData.getModelCode())
                .build());
        if (CollUtil.isEmpty(orderDetailsViewDtos)) {
            throw new CheckedException("没有生产订单，请先联系管理员：货号：" + addVo.getArticleNo() + ";款号：" + modelData.getModelCode());
        }
        long orderNum = orderDetailsViewDtos.stream().mapToLong(OrderDetailsViewDto::getNumber).sum();
        int summary = 0;
        List<YieldApproveSummary> summaryList = yieldApproveSummaryBiz.list(new LambdaQueryWrapper<YieldApproveSummary>()
                .eq(YieldApproveSummary::getArticleNo, addVo.getArticleNo())
                .eq(YieldApproveSummary::getProcessLibCode, dataProcessLibViewDto.getProcessCode()));
        if (CollUtil.isNotEmpty(summaryList)) {
            summary = summaryList.stream().mapToInt(YieldApproveSummary::getSummaryNum).sum();
        }
        long num = summary + addVo.getPresentNum() - orderNum;
        if (num > 0) {
            //拼接小组名称
            String lineName = StrUtil.join(",", summaryList.stream().map(YieldApproveSummary::getLineName).toList());
            throw new CheckedException("已上报数量：" + summary
                    + "，已报工小组：" + lineName
                    + "组;订单数量：" + orderNum
                    + ";超过数量" + num);
        }
    }

    @Override
    public void antiReview(YieldApproveModifyStateVo vo) {
        if (CommonStringUtils.isBlank(vo.getLineId()) || vo.getPresentDate() == null) {
            throw new CheckedException("时间和产线是必选");
        }
        List<YieldApprove> list = yieldApproveBiz.list(new LambdaQueryWrapper<YieldApprove>()
                .eq(YieldApprove::getLineId, vo.getLineId())
                .eq(YieldApprove::getPresentDate, vo.getPresentDate()));
        if (CollUtil.isEmpty(list)) {
            throw new ServiceException("找不到该小组产量数据，无需处理！");
        }
        if (list.get(0).getApproveStatus() < YieldApproveStatus.APPROVE.getCode()) {
            throw new CheckedException("还未提交，无需反审核！");
        }
        LoginUser loginUser = LoginHelper.getLoginUser();
        yieldApproveBiz.update(new LambdaUpdateWrapper<YieldApprove>()
                .set(YieldApprove::getApproveStatus, YieldApproveStatus.INIT.getCode())
                .set(YieldApprove::getUpdateName, loginUser.getNickname())
                .set(YieldApprove::getUpdateTime, LocalDateTime.now())
                .set(YieldApprove::getUpdater, loginUser.getUserId())
                .eq(YieldApprove::getLineId, vo.getLineId())
                .eq(YieldApprove::getPresentDate, vo.getPresentDate()));
        //重算汇总表
        Set<String> articleNoList = list.stream().collect(Collectors.groupingBy(s -> s.getArticleNo())).keySet();
        for (String articleNo : articleNoList) {
            yieldApproveSummaryService.initSummary(articleNo);
            yieldApproveUserSummaryService.initSummary(articleNo);
        }
    }

    @Override
    public void modifyBillDate(YieldApproveModifyBillDateVo vo) {
        if (CollUtil.isEmpty(vo.getIdList())) {
            throw new CheckedException("请选择要变更的数据");
        }
        if (vo.getBillDate() == null) {
            throw new CheckedException("请选择要变更的账单日期");
        }
        // 2.获取当前操作人信息
        LoginUser loginUser = LoginHelper.getLoginUser();
        //先修改账单日期
        yieldApproveBiz.update(new LambdaUpdateWrapper<YieldApprove>()
                .set(YieldApprove::getBillDate, vo.getBillDate())
                .set(YieldApprove::getUpdateName, loginUser.getNickname())
                .set(YieldApprove::getUpdateTime, LocalDateTime.now())
                .set(YieldApprove::getUpdater, loginUser.getUserId())
                .in(YieldApprove::getId, vo.getIdList()));
        //上传工资系统的需要变更
        yieldApproveBiz.update(new LambdaUpdateWrapper<YieldApprove>()
                .set(YieldApprove::getApproveStatus, YieldApproveStatus.APPROVE.getCode())
                .in(YieldApprove::getId, vo.getIdList())
                .eq(YieldApprove::getApproveStatus, YieldApproveStatus.END.getCode()));
    }

    @Override
    public void modifyArticleNo(YieldApproveModifyArticleNoVo vo) {
        if (vo.getBillDate() == null || CommonStringUtils.isBlank(vo.getArticleNo())
                || CommonStringUtils.isBlank(vo.getNewArticleNo())) {
            throw new CheckedException("账单日期和货号,新货号必填");
        }
        //获取上个月的1号
        LocalDate firstDayOfMonth = LocalDate.now().withDayOfMonth(1).minusMonths(1);
        if (vo.getBillDate().isBefore(firstDayOfMonth)) {
            throw new CheckedException("账单日期不能小于:" + firstDayOfMonth);
        }
        // 2.获取当前操作人信息
        LoginUser loginUser = LoginHelper.getLoginUser();
        //先修改货号
        yieldApproveBiz.update(new LambdaUpdateWrapper<YieldApprove>()
                .set(YieldApprove::getArticleNo, vo.getNewArticleNo())
                .set(YieldApprove::getUpdateName, loginUser.getNickname())
                .set(YieldApprove::getUpdateTime, LocalDateTime.now())
                .set(YieldApprove::getUpdater, loginUser.getUserId())
                .eq(YieldApprove::getArticleNo, vo.getArticleNo())
                .ge(YieldApprove::getBillDate, vo.getBillDate()));
        //上传工资系统的需要变更
        yieldApproveBiz.update(new LambdaUpdateWrapper<YieldApprove>()
                .set(YieldApprove::getApproveStatus, YieldApproveStatus.APPROVE.getCode())
                .eq(YieldApprove::getArticleNo, vo.getNewArticleNo())
                .eq(YieldApprove::getApproveStatus, YieldApproveStatus.END.getCode()));
        //修复领裁货号
        receiveLogBiz.update(new LambdaUpdateWrapper<ReceiveLog>()
                .set(ReceiveLog::getArticleNo, vo.getNewArticleNo())
                .set(ReceiveLog::getUpdateName, loginUser.getNickname())
                .set(ReceiveLog::getUpdateTime, LocalDateTime.now())
                .set(ReceiveLog::getUpdater, loginUser.getUserId())
                .eq(ReceiveLog::getArticleNo, vo.getArticleNo())
                .ge(ReceiveLog::getCreateTime, vo.getBillDate()));


        //重算汇总表
        yieldApproveSummaryService.initSummary(vo.getNewArticleNo());
        yieldApproveUserSummaryService.initSummary(vo.getNewArticleNo());
        yieldApproveSummaryService.initSummary(vo.getArticleNo());
        yieldApproveUserSummaryService.initSummary(vo.getArticleNo());

    }

}
