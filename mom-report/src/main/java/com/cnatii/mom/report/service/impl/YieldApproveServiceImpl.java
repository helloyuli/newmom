package com.cnatii.mom.report.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.cnatii.mom.common.account.client.AccountDeptClient;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.domain.model.LoginUser;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.core.utils.LocalDateTimeUtil;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.enums.account.UserStatusEnum;
import com.cnatii.mom.common.enums.common.StatusEnum;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.hanger.ClassRoom;
import com.cnatii.mom.common.enums.hanger.LineType;
import com.cnatii.mom.common.enums.hanger.YieldApproveReportType;
import com.cnatii.mom.common.enums.hanger.YieldApproveStatus;
import com.cnatii.mom.common.enums.product.DisableFlag;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.hanger.client.*;
import com.cnatii.mom.common.hanger.dto.query.DispatchQueryDto;
import com.cnatii.mom.common.hanger.dto.query.LineDeptQueryDto;
import com.cnatii.mom.common.hanger.dto.query.RankProcessFlowQueryDto;
import com.cnatii.mom.common.hanger.dto.view.DispatchViewDto;
import com.cnatii.mom.common.hanger.dto.view.HangerLineViewDto;
import com.cnatii.mom.common.hanger.dto.view.LineDeptViewDto;
import com.cnatii.mom.common.hanger.dto.view.RankProcessFlowViewDto;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.client.ModelAnalysisProcessClient;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.client.ProductModelColourGroupClient;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisProcessQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelColourGroupQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisProcessViewDto;
import com.cnatii.mom.common.product.dto.view.ModelColourGroupViewDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.report.dto.add.YieldApproveAddDto;
import com.cnatii.mom.common.report.dto.query.ReceiveLogQueryDto;
import com.cnatii.mom.common.report.dto.query.YieldApproveProcessSummaryQueryDto;
import com.cnatii.mom.common.report.dto.query.YieldApproveQueryDto;
import com.cnatii.mom.common.report.dto.view.ReceiveLogViewDto;
import com.cnatii.mom.common.report.dto.view.YieldApproveOutLineUndoneDto;
import com.cnatii.mom.common.report.dto.view.YieldApproveSumViewDto;
import com.cnatii.mom.common.report.dto.view.YieldApproveViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.report.biz.*;
import com.cnatii.mom.report.dao.HangerReceiveSummaryDao;
import com.cnatii.mom.report.dao.YieldApproveDao;
import com.cnatii.mom.report.entity.*;
import com.cnatii.mom.report.mapper.YieldApproveMapper;
import com.cnatii.mom.report.mapper.YieldAutoCommitLogMapper;
import com.cnatii.mom.report.service.BasicInfoConfigService;
import com.cnatii.mom.report.service.YieldApproveService;
import com.cnatii.mom.report.vo.input.*;
import com.cnatii.mom.report.vo.output.*;
import com.cnatii.mom.report.vo.query.YieldApproveQueryUndoneVo;
import com.cnatii.mom.report.vo.query.YieldApproveSummaryReportQueryVo;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Function;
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
public class YieldApproveServiceImpl implements YieldApproveService {
    @Resource
    private YieldApproveBiz yieldApproveBiz;
    @Resource
    private YieldApproveDao yieldApproveDao;
    @Resource
    private AccountUserClient userClient;
    @Resource
    private YieldApproveUserSummaryBiz yieldApproveUserSummaryBiz;
    @Resource
    private YieldApproveSummaryBiz yieldApproveSummaryBiz;
    @Resource
    private HangerReceiveSummaryDao hangerReceiveSummaryDao;
    @Resource
    private RankProcessFlowClient rankProcessFlowClient;
    @Resource
    private ReceiveLogBiz receiveLogBiz;
    @Resource
    private ProductModelClient productModelClient;
    @Resource
    private ProductModelColourGroupClient productModelColourGroupClient;
    @Resource
    private ModelAnalysisProcessClient modelAnalysisProcessClient;
    @Resource
    private HangerLineClient hangerLineClient;
    @Resource
    private HangerLineDeptClient lineDeptClient;
    @Resource
    private AccountUserClient accountUserClient;
    @Resource
    private YieldAutoCommitLogBiz yieldAutoCommitLogBiz;
    @Resource
    private DataDictionaryDetailClient dictionaryDetailClient;
    @Resource
    private BasicInfoConfigService basicInfoConfigService;
    @Resource
    private AccountDeptClient accountDeptClient;
    @Resource
    private HangerLineDeptClient hangerLineDeptClient;
    @Resource
    private DispatchProcessClient dispatchProcessClient;
    @Resource
    private HangerDispatchClient hangerDispatchClient;
    @Resource
    private ModelAnalysisProcessClient analysisProcessClient;

    @Override
    public void autoCommit() {
        LocalDate time = LocalDate.now().minusDays(4);
        //线内数据
        List<YieldAutoCommitLog> yieldAutoCommitLogList = handleInLineData(time);
        //线外数据
        yieldAutoCommitLogList.addAll(handleOffLineData(time));

        VOUtil.fillCreateListSpecial(yieldAutoCommitLogList);
        yieldAutoCommitLogBiz.saveBatch(yieldAutoCommitLogList);
    }

    private List<YieldAutoCommitLog> handleOffLineData(LocalDate time) {
        List<YieldAutoCommitLog> yieldAutoCommitLogList = new ArrayList<>();
        List<YieldApproveOutLineUndoneDto> outLineUndoneList = yieldApproveDao.getOutLineUndoneList(null, null);
        outLineUndoneList = outLineUndoneList.stream().filter(s -> s.getProductionDate().isBefore(time)).toList();
        //冻结这批线外报工
        for (YieldApproveOutLineUndoneDto undoneDto : outLineUndoneList) {
            YieldAutoCommitLog log = YieldAutoCommitLog.builder()
                    .lineId(undoneDto.getLineId())
                    .articleNo(undoneDto.getArticleNo())
                    .lineCode(undoneDto.getLineCode())
                    .lineName(undoneDto.getLineName())
                    .logStatus(StatusEnum.INIT.getCode())
                    .printNextId(undoneDto.getPrintNextId())
                    .presentDate(undoneDto.getProductionDate())
                    .reportType(YieldApproveReportType.OFF_LINE.getCode())
                    .build();
            log.setApproveStatus(YieldApproveStatus.FREEZE.getCode());
            log.setTenantId(undoneDto.getTenantId());
            yieldAutoCommitLogList.add(log);
            //冻结原始数据
            yieldApproveBiz.update(new LambdaUpdateWrapper<YieldApprove>()
                    .eq(YieldApprove::getArticleNo, undoneDto.getArticleNo())
                    .eq(YieldApprove::getLineId, undoneDto.getLineId())
                    .eq(YieldApprove::getPrintNextId, undoneDto.getPrintNextId())
                    .eq(YieldApprove::getReportType, YieldApproveReportType.OFF_LINE.getCode())
                    .set(YieldApprove::getApproveStatus, YieldApproveStatus.FREEZE.getCode()));
        }
        return yieldAutoCommitLogList;
    }

    private List<YieldAutoCommitLog> handleInLineData(LocalDate localDate) {
        List<YieldApprove> list = yieldApproveDao.selectList(new LambdaQueryWrapper<YieldApprove>()
                .eq(YieldApprove::getPresentDate, localDate)
                .eq(YieldApprove::getReportType, YieldApproveReportType.IN_LINE.getCode())
                .eq(YieldApprove::getApproveStatus, YieldApproveStatus.INIT.getCode()));
        List<YieldAutoCommitLog> yieldAutoCommitLogList = new ArrayList<>();
        if (CollUtil.isEmpty(list)) {
            return yieldAutoCommitLogList;
        }
        //按照小组分组
        Map<String, List<YieldApprove>> listMap = list.stream().collect(Collectors.groupingBy(YieldApprove::getLineId));
        listMap.forEach((k, v) -> {
            YieldApproveStatus status = YieldApproveStatus.SUBMIT;
            //检查是否超报
            String message = checkSummary(v);
            if (StrUtil.isNotBlank(message)) {
                status = YieldApproveStatus.FREEZE;
            }
            LoginUser loginUser = LoginHelper.getSystemUser();
            handleSubmitData(status, v, loginUser);
            YieldAutoCommitLog log = YieldAutoCommitLogMapper.INSTANCE.approve2Entity(v.get(0));
            log.setApproveStatus(status.getCode());
            if (status == YieldApproveStatus.FREEZE) {
                log.setLogStatus(StatusEnum.INIT.getCode());
            } else {
                log.setLogStatus(StatusEnum.COMPLETE.getCode());
            }
            yieldAutoCommitLogList.add(log);
        });
        return yieldAutoCommitLogList;
    }

    @Override
    public PageInfo<YieldApproveGetUndoneVo> getUndoneList(YieldApproveQueryUndoneVo vo) {
        PageHelper.startPage(vo.getIndex(), vo.getSize());
        List<YieldApproveGetUndoneVo> undoneList = getYieldApproveGetUndoneVos(vo);
        return new PageInfo<>(undoneList);
    }

    /**
     * 未完成产量上报
     *
     * @param vo 查询参数
     * @return {@link List }<{@link YieldApproveGetUndoneVo }>
     */
    private List<YieldApproveGetUndoneVo> getYieldApproveGetUndoneVos(YieldApproveQueryUndoneVo vo) {
        List<YieldApproveGetUndoneVo> undoneList = yieldApproveDao.getUndoneList("1501", vo.getLineId());
        for (YieldApproveGetUndoneVo data : undoneList) {
            data.setApproveStatusName(YieldApproveStatus.getNameByCode(data.getApproveStatus()));
            data.setReportTypeName(YieldApproveReportType.getNameByCode(data.getReportType()));
        }
        return undoneList;
    }


    /**
     * 未完成产量上报
     *
     * @param vo       查询参数
     * @param response 响应
     */
    @Override
    public void exportUndoneList(YieldApproveQueryUndoneVo vo, HttpServletResponse response) {
        List<YieldApproveGetUndoneVo> undoneList = getYieldApproveGetUndoneVos(vo);
        if (CollUtil.isEmpty(undoneList)) {
            throw new ServiceException("未找到未完成产量上报数据");
        }
        List<YieldApproveGetUndoneExportVo> undoneExportVos = YieldApproveMapper.INSTANCE.viewDtoList2ExportVo(undoneList);

        //导出数据
        ExcelUtil.exportExcel(undoneExportVos, "产量未报工", YieldApproveGetUndoneExportVo.class, response);

    }

    @Override
    public List<YieldApproveOutLineUndoneDto> getOutLineUndoneList(YieldApproveQueryUndoneVo vo) {
        LoginUser user = LoginHelper.getLoginUser();
        return yieldApproveDao.getOutLineUndoneList(user.getTenantId(), vo.getLineId());
    }

    @Override
    public Boolean addYieldApprove(YieldApproveAddVo addVo) {
        //检查报工时间
        checkPresentDate(addVo);
        YieldApprove modelData = yieldApproveBiz.getOne(new LambdaQueryWrapper<YieldApprove>()
                .eq(YieldApprove::getLineId, addVo.getLineId())
                .eq(YieldApprove::getArticleNo, addVo.getArticleNo())
                .last("limit 1"), false);
        if (modelData == null) {
            throw new CheckedException("小组不存在该货号报工：" + addVo.getArticleNo());
        }
        List<ModelAnalysisProcessViewDto> processViewDtoList = modelAnalysisProcessClient.queryProcessList(ModelAnalysisProcessQueryDto.builder()
                .eqModelId(modelData.getModelId())
                .tenantId(modelData.getTenantId())
                .articleNo(addVo.getArticleNo())
                .processCode(addVo.getProcessLibCode())
                .disableFlag(DisableFlag.ABLE.getCode())
                .build());
        if (CollUtil.isEmpty(processViewDtoList)) {
            throw new CheckedException("款式工序不存在，或者被禁用，请检查工序编码：" + addVo.getProcessLibCode());
        }
        List<AccountUserViewDto> accountUserViewDtos = userClient.queryList(AccountUserQueryDto.builder().id(addVo.getUserId()).build());
        if (CollUtil.isEmpty(accountUserViewDtos)) {
            throw new CheckedException("所选用户不存在，用户ID：" + addVo.getUserId());
        }
        AccountUserViewDto userData = accountUserViewDtos.get(0);
        if (UserStatusEnum.FORBID.getCode().equals(userData.getStatus())
                && userData.getLeavingDate().isBefore(LocalDate.now().minusMonths(1))) {
            throw new CheckedException("所选用户离职超过1个月，不可报工");
        }
        YieldApproveSummary summary = yieldApproveSummaryBiz.getOne(new LambdaQueryWrapper<YieldApproveSummary>()
                .eq(YieldApproveSummary::getArticleNo, addVo.getArticleNo())
                .eq(YieldApproveSummary::getLineId, addVo.getLineId())
                .eq(YieldApproveSummary::getProcessLibCode, addVo.getProcessLibCode()), false);


        LoginUser user = LoginHelper.getLoginUser();
        YieldApprove data = YieldApprove.builder()
                .modelCode(modelData.getModelCode())
                .modelId(modelData.getModelId())
                .color(modelData.getColor())
                .articleNo(addVo.getArticleNo())
                .processLibId(addVo.getProcessLibId())
                .processLibCode(addVo.getProcessLibCode())
                .processLibName(addVo.getProcessLibName())
                .userId(userData.getId())
                .userName(userData.getName())
                .userWorkCode(userData.getWorkNo())
                .presentNum(addVo.getPresentNum())
                .lineId(summary.getLineId())
                .lineCode(summary.getLineCode())
                .lineName(summary.getLineName())
                .billDate(addVo.getPresentDate())
                .approveStatus(YieldApproveStatus.SUBMIT.getCode())
                .reportType(summary.getReportType())
                .renderTime(LocalDateTime.now())
                .renderUserId(user.getUserId())
                .renderUserName(user.getNickname())
                .dayNum(0)
                .deptId(modelData.getDeptId())
                .deptCode(modelData.getDeptCode())
                .deptName(modelData.getDeptName())
                .remark(addVo.getRemark())
                .build();

        data.setTenantId(user.getTenantId());
        //检查是否超报
        String message = checkSummary(Collections.singletonList(data));
        if (StrUtil.isNotBlank(message)) {
            throw new CheckedException(message);
        }
        VOUtil.fillCreate(data);

        //必需放在最后面才赋值，避免跳过当天已提交的产量统计
        data.setPresentDate(addVo.getPresentDate());
        yieldApproveBiz.save(data);
        return true;
    }

    private static void checkPresentDate(YieldApproveAddVo addVo) {
        if (addVo.getPresentDate() == null) {
            throw new ServiceException("报工日期不能为空");
        }
        //报工时间不可早于10天前
        if (addVo.getPresentDate().isBefore(LocalDate.now().minusDays(10))) {
            throw new ServiceException("报工时间不可早于10天前");
        }
        //报工时间不可晚于当前时间
        if (addVo.getPresentDate().isAfter(LocalDate.now())) {
            throw new ServiceException("报工日期不能是未来日期");
        }
    }

    @Override
    public Boolean copyYieldApprove(YieldApproveCopyVo postVo) {
        YieldApprove data = yieldApproveBiz.queryById(postVo.getCopyId());
        if (data == null) {
            throw new CheckedException("复制的对象不存在，请检查参数是否正确");

        }
        if (data.getApproveStatus() > YieldApproveStatus.SUBMIT.getCode()) {
            throw new CheckedException("已审核，无法操作");
        }
        List<AccountUserViewDto> accountUserViewDtos = userClient.queryList(AccountUserQueryDto.builder().id(postVo.getUserId()).build());
        if (CollUtil.isEmpty(accountUserViewDtos)) {
            throw new CheckedException("所选用户不存在，用户ID：" + postVo.getUserId());
        }
        if (postVo.getPresentNum() > data.getPresentNum()) {
            data.setPresentNum(0);
        } else {
            data.setPresentNum(data.getPresentNum() - postVo.getPresentNum());
        }
        AccountUserViewDto userData = accountUserViewDtos.get(0);
        if (UserStatusEnum.FORBID.getCode().equals(userData.getStatus())
                && userData.getLeavingDate().isBefore(LocalDate.now().minusMonths(1))) {
            throw new CheckedException("所选用户离职超过1个月，不可报工");
        }
        //更新原始数据
        yieldApproveDao.updateById(data);

        data.setUserId(postVo.getUserId());
        data.setUserName(userData.getName());
        data.setUserWorkCode(userData.getWorkNo());
        data.setId(null);
        data.setDayNum(0);
        data.setPresentNum(postVo.getPresentNum() != null ? postVo.getPresentNum() : 0);
        data.setRemark(postVo.getRemark());
        yieldApproveBiz.save(data);
        return true;
    }

    /**
     * 分页查询吊挂产量上报数据
     *
     * @param queryDto
     * @return
     */
    @Override
    public PageInfo<YieldApproveViewDto> queryYieldApprovePage(YieldApproveQueryDto queryDto) {
        if (queryDto.getPresentDate().equals((LocalDate.now()))) {
            throw new CheckedException("当天产量无需上报");
        }
        if (StrUtil.isBlank(queryDto.getLineId())) {
            throw new CheckedException("请输入产线");
        }
        queryDto.setProcessLibName(queryDto.getLikeProcessLibName());
        queryDto.setReportType(YieldApproveReportType.IN_LINE.getCode());
        PageInfo<YieldApproveViewDto> pageInfo = yieldApproveBiz.queryYieldApprovePage(queryDto);
        if (pageInfo == null) {
            return null;
        }
        //处理返回数据
        initListResult(pageInfo.getList());
        return pageInfo;
    }

    @Override
    public PageInfo<YieldApproveViewDto> queryReportPage(YieldApproveQueryDto queryDto) {
        if (CommonStringUtils.isBlank(queryDto.getLineId())
                && CollUtil.isEmpty(queryDto.getPresentDates())
                && CollUtil.isEmpty(queryDto.getCreateTimeList())) {
            throw new CheckedException("创建时间或报工时间或产线是必选");
        }

        // 报工时间
        if (CollUtil.isNotEmpty(queryDto.getPresentDates())) {
            String startDayDate = queryDto.getPresentDates().get(0);
            String endDayDate = queryDto.getPresentDates().get(1);
            if (StrUtil.isNotBlank(startDayDate)) {
                queryDto.setStartPresentDate(LocalDateTimeUtil.convertStringToYMD(startDayDate));
            }
            if (StrUtil.isNotBlank(endDayDate)) {
                queryDto.setEndPresentDate(LocalDateTimeUtil.convertStringToYMD(endDayDate));
            }
        }
        // 创建时间
        if (CollUtil.isNotEmpty(queryDto.getCreateTimeList())) {
            List<String> dayDates = queryDto.getCreateTimeList();
            LocalDateTime startDateTime = LocalDateTimeUtil.convertStringToYMD(dayDates.get(0)).atStartOfDay();
            LocalDateTime endDateTime = LocalDateTimeUtil.convertStringToYMD(dayDates.get(1)).atStartOfDay();
            queryDto.setStartCreateTime(LocalDateTimeUtil.getDayStart(startDateTime));
            queryDto.setEndCreateTime(LocalDateTimeUtil.getDayEnd(endDateTime));
        }
        queryDto.setProcessLibName(queryDto.getLikeProcessLibName());

        PageInfo<YieldApproveViewDto> pageInfo = yieldApproveBiz.queryYieldApprovePage(queryDto);
        if (pageInfo == null) {
            return null;
        }
        //处理返回数据
        List<YieldApproveViewDto> infoList = pageInfo.getList();

        initListResult(infoList);
        initWages(infoList);

        return pageInfo;
    }

    /**
     * 工时数据
     *
     * @param infoList 列表
     */
    private void initWages(List<YieldApproveViewDto> infoList) {
        // 提取款式主键列表
        List<String> modelIdList = infoList.stream().map(YieldApproveViewDto::getModelId).distinct().toList();
        Map<String, String> modelMap = getModelMap(modelIdList);

        // 款式工序工价
        Map<String, BigDecimal> modelProcessWages = analysisProcessClient.queryProcessWages(ModelAnalysisProcessQueryDto
                .builder().modelIdList(modelIdList).build());

        for (YieldApproveViewDto approveViewDto : infoList) {
            // 阶段
            approveViewDto.setStage(modelMap.getOrDefault(approveViewDto.getModelId(), ""));
            // 工价
            String processLibKey = approveViewDto.getModelId() + "-" + approveViewDto.getArticleNo() + "-" + approveViewDto.getProcessLibCode();
            BigDecimal wages = modelProcessWages.get(processLibKey);
            if (wages != null) {
                approveViewDto.setWages(wages.stripTrailingZeros());
                approveViewDto.setPieceCost(wages.multiply(BigDecimal.valueOf(approveViewDto.getPresentNum())).stripTrailingZeros());
            }
        }


    }

    @Override
    public List<YieldApproveSummaryReportVo> querySummaryReport(YieldApproveSummaryReportQueryVo queryDto) {
        if (CommonStringUtils.isBlank(queryDto.getLineId()) && CollUtil.isEmpty(queryDto.getPresentDates())) {
            throw new CheckedException("时间或产线是必选");
        }
        List<YieldApproveSummaryReportVo> list = yieldApproveBiz.querySummaryReport(queryDto);
        fillData(list);
        initApproveSummary(list);
        return list;
    }

    /**
     * 分页查询吊挂产量上报汇总
     *
     * @param queryParam 查询参数
     * @return {@link PageInfo }<{@link YieldApproveSummaryReportVo }>
     */
    @Override
    public PageInfo<YieldApproveSummaryReportVo> querySummaryReportPage(YieldApproveSummaryReportQueryVo queryParam) {
        if (CommonStringUtils.isBlank(queryParam.getLineId()) && CollUtil.isEmpty(queryParam.getPresentDates())) {
            throw new CheckedException("时间或产线是必选");
        }
        PageInfo<YieldApproveSummaryReportVo> pageInfo = yieldApproveBiz.querySummaryReportPage(queryParam);
        if (pageInfo == null || CollUtil.isEmpty(pageInfo.getList())) {
            return null;
        }

        List<YieldApproveSummaryReportVo> infoList = pageInfo.getList();
        fillData(infoList);
        initApproveSummary(infoList);
        return pageInfo;
    }

    /**
     * 汇总数据
     *
     * @param list 列表
     */
    private void initApproveSummary(List<YieldApproveSummaryReportVo> list) {
        // 提取款式主键
        List<String> modelIdList = list.stream().map(YieldApproveSummaryReportVo::getModelId).distinct().toList();
        Map<String, String> modelMap = getModelMap(modelIdList);

        // 查询款式工序对应工价
        Map<String, BigDecimal> stringBigDecimalMap = analysisProcessClient.
                queryProcessWages(ModelAnalysisProcessQueryDto.builder().modelIdList(modelIdList).build());

        for (YieldApproveSummaryReportVo reportVo : list) {
            // 阶段
            reportVo.setStage(modelMap.getOrDefault(reportVo.getModelId(), ""));

            String processKey = reportVo.getModelId() + "-" + reportVo.getArticleNo() + "-" + reportVo.getProcessLibCode();
            // 工价
            BigDecimal wages = stringBigDecimalMap.get(processKey);
            if (wages != null) {
                reportVo.setWages(wages.stripTrailingZeros());
                // 件资
                reportVo.setPieceCost(wages.multiply(BigDecimal.valueOf(reportVo.getPresentNum())).stripTrailingZeros());
            }

        }

    }

    /**
     * 款式信息
     *
     * @param modelIdList 款式主键列表
     * @return {@link Map }<{@link String }, {@link String }>
     */
    private Map<String, String> getModelMap(List<String> modelIdList) {
        List<ModelViewDto> modelViewDtoList = productModelClient.queryList(ModelQueryDto.builder()
                .idList(modelIdList).build());
        // 款式阶段
        Map<String, String> modelMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelViewDtoList)) {
            modelMap = modelViewDtoList.stream().collect(Collectors.toMap(ModelViewDto::getId,
                    ModelViewDto::getStageDictionaryDetailName));
        }
        return modelMap;
    }

    /**
     * 查询吊挂产量上报汇总-APP
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YieldApproveSummaryReportVo }>
     */
    @Override
    public PageInfo<YieldApproveViewDto> queryAppSummaryReport(YieldApproveQueryDto queryDto) {
        if (CollUtil.isEmpty(queryDto.getPresentDates()) && CollUtil.isEmpty(queryDto.getBillDates())) {
            throw new CheckedException("时间条件必填");
        }
        PageInfo<YieldApproveViewDto> pageInfo = yieldApproveBiz.querySumByModelId(queryDto);
        if (pageInfo == null) {
            return null;
        }
        List<YieldApproveViewDto> secondInfo = yieldApproveBiz.querySumByProcessCode(queryDto);
        Map<String, List<YieldApproveViewDto>> secondMap = null;
        if (CollUtil.isNotEmpty(secondInfo)) {
            secondMap = secondInfo.stream().collect(Collectors.groupingBy(YieldApproveViewDto::getModelCode));
        }
        for (YieldApproveViewDto yieldApproveViewDto : pageInfo.getList()) {
            if (CollUtil.isNotEmpty(secondMap) && secondMap.containsKey(yieldApproveViewDto.getModelCode())) {
                yieldApproveViewDto.setSecondList(secondMap.get(yieldApproveViewDto.getModelCode()));
            }
        }
        return pageInfo;
    }

    private void fillData(List<YieldApproveSummaryReportVo> list) {

        Map<String, List<YieldApproveSummaryReportVo>> groupList = list.stream()
                .collect(Collectors.groupingBy(s -> s.getArticleNo() + s.getLineId()));
        for (String key : groupList.keySet()) {
            YieldApproveSummaryReportVo fireData = groupList.get(key).get(0);
            //领裁数
            int totalNum;
            HangerReceiveSummary receiveSummary = hangerReceiveSummaryDao.selectOne(new LambdaQueryWrapper<>(new HangerReceiveSummary())
                    .eq(HangerReceiveSummary::getArticleNo, fireData.getArticleNo())
                    .eq(HangerReceiveSummary::getLineId, fireData.getLineId()));
            if (receiveSummary != null) {
                totalNum = receiveSummary.getNum();
            } else {
                totalNum = 0;
            }
            groupList.get(key).forEach(f -> {
                //领裁数
                f.setLineTotalNum(totalNum);
            });
        }
    }

    @Override
    public void exportSummaryReport(YieldApproveSummaryReportQueryVo param, HttpServletResponse response) {
//        if (CollUtil.isEmpty(param.getPresentDates()) || param.getPresentDates().size() != 2) {
//            throw new CheckedException("导出时间区间不能为空");
//        }
        if (StrUtil.isBlank(param.getLineId()) && CollUtil.isEmpty(param.getPresentDates())) {
            throw new CheckedException("时间或产线必须选择一个");
        }
        List<YieldApproveSummaryReportVo> list = yieldApproveBiz.querySummaryReport(param);
        if (CollUtil.isEmpty(list)) {
            throw new CheckedException("无数据导出");
        }
        fillData(list);
        initApproveSummary(list);
        //导出数据
        ExcelUtil.exportExcel(list, "产量上报", YieldApproveSummaryReportVo.class, response);
    }

    /**
     * 处理返回数据
     *
     * @param infoList
     */
    private void initListResult(List<YieldApproveViewDto> infoList) {

        Map<String, List<YieldApproveViewDto>> groupList = infoList.stream()
                .collect(Collectors.groupingBy(s -> s.getArticleNo() + s.getLineId()));
        for (String key : groupList.keySet()) {
            YieldApproveViewDto fireData = groupList.get(key).get(0);
            //上报汇总
            List<YieldApproveSummary> summaryList = yieldApproveSummaryBiz.list(new LambdaQueryWrapper<YieldApproveSummary>()
                    .eq(YieldApproveSummary::getArticleNo, fireData.getArticleNo())
                    .eq(YieldApproveSummary::getLineId, fireData.getLineId()));
            //用户上报汇总
            List<YieldApproveUserSummary> userSummaryList = yieldApproveUserSummaryBiz.list(new LambdaQueryWrapper<YieldApproveUserSummary>()
                    .eq(YieldApproveUserSummary::getArticleNo, fireData.getArticleNo())
                    .eq(YieldApproveUserSummary::getLineId, infoList.get(0).getLineId()));
            //待审核的数据
            List<YieldApproveUndoneVo> undoneList = yieldApproveDao.getProcessCodeGroup(
                    YieldApproveProcessSummaryQueryDto.builder()
                            .tenantId(infoList.get(0).getTenantId())
                            .lineId(infoList.get(0).getLineId())
                            .articleNo(fireData.getArticleNo())
                            .approveStatus(YieldApproveStatus.SUBMIT.getCode())
                            .nePresentDate(infoList.get(0).getPresentDate())
                            .build());
            if (CollUtil.isEmpty(undoneList)) {
                undoneList = new ArrayList<>();
            }
            //领裁数
            int totalNum;
            HangerReceiveSummary receiveSummary = hangerReceiveSummaryDao.selectOne(new LambdaQueryWrapper<>(new HangerReceiveSummary())
                    .eq(HangerReceiveSummary::getArticleNo, fireData.getArticleNo())
                    .eq(HangerReceiveSummary::getLineId, infoList.get(0).getLineId()));
            if (receiveSummary != null) {
                totalNum = receiveSummary.getNum();
            } else {
                totalNum = 0;
            }
            List<YieldApproveUndoneVo> finalUndoneList = undoneList;
            groupList.get(key).forEach(f -> {
                //领裁数
                f.setLineTotalNum(totalNum);
                //差异数量 (报工数量 - 当日数量)
                f.setDifferenceNum(f.getPresentNum() - f.getDayNum());
                //工序上报数量
                YieldApproveSummary summary = summaryList.stream()
                        .filter(s -> s.getProcessLibCode().equals(f.getProcessLibCode()))
                        .findFirst().orElse(YieldApproveSummary.builder().summaryNum(0).build());
                //待审核数量
                YieldApproveUndoneVo undoneVo = finalUndoneList.stream().filter(s -> s.getProcessLibCode().equals(f.getProcessLibCode()))
                        .findFirst()
                        .orElse(YieldApproveUndoneVo.builder().num(0).build());
                //工序上报数量+待审核数量
                f.setProcessLibTotalNum(summary.getSummaryNum() + undoneVo.getNum());

                //员工上报累计产量
                YieldApproveUserSummary userSummary = userSummaryList.stream()
                        .filter(s -> s.getProcessLibCode().equals(f.getProcessLibCode())
                                && s.getUserId().equals(f.getUserId()))
                        .findFirst().orElse(YieldApproveUserSummary.builder().summaryNum(0).build());
                f.setUserTotalNum(userSummary.getSummaryNum());

                //状态
                f.setApproveStatusName(YieldApproveStatus.getNameByCode(f.getApproveStatus()));
                f.setReportTypeName(YieldApproveReportType.getNameByCode(f.getReportType()));
            });
        }
    }

    /**
     * 查询吊挂产量上报数量
     *
     * @param queryDto
     * @return
     */
    @Override
    public List<YieldApproveViewDto> queryList(YieldApproveQueryDto queryDto) {
        List<YieldApprove> yieldApproves = yieldApproveBiz.queryList(queryDto);

        List<YieldApproveViewDto> viewDtoList = YieldApproveMapper.INSTANCE.entityList2ViewDtoList(yieldApproves);
        if (CollUtil.isNotEmpty(viewDtoList)) {
            for (YieldApproveViewDto dto : viewDtoList) {
                dto.setApproveStatusName(YieldApproveStatus.getNameByCode(dto.getApproveStatus()));
            }
        }
        return viewDtoList;
    }


    /**
     * 报工审核
     *
     * @param vo
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void reviewData(YieldApproveModifyStateVo vo) {
        List<YieldApprove> list = yieldApproveBiz.list(new LambdaQueryWrapper<YieldApprove>()
                .eq(YieldApprove::getLineId, vo.getLineId())
                .eq(YieldApprove::getApproveStatus, YieldApproveStatus.SUBMIT.getCode())
                .eq(YieldApprove::getPresentDate, vo.getPresentDate()));
        submit(YieldApproveStatus.APPROVE, list);
    }

    /**
     * 线内产量上报
     *
     * @param vo vo
     */
    @Override
    public void modifyInLineState(YieldApproveModifyStateVo vo) {
        List<YieldApprove> list = yieldApproveBiz.list(new LambdaQueryWrapper<YieldApprove>()
                .eq(YieldApprove::getLineId, vo.getLineId())
                .eq(YieldApprove::getApproveStatus, YieldApproveStatus.INIT.getCode())
                .eq(YieldApprove::getReportType, YieldApproveReportType.IN_LINE.getCode())
                .eq(YieldApprove::getPresentDate, vo.getPresentDate()));
        submit(YieldApproveStatus.SUBMIT, list);
    }

    /**
     * 线外产量上报
     *
     * @param vo vo
     */
    @Override
    public void modifyOutLineState(YieldApproveModifyStateVo vo) {
        int dayNum = basicInfoConfigService.billData(vo.getPresentDate());
        if (basicInfoConfigService.billData(vo.getPresentDate()) != 0) {
            throw new ServiceException("报工日期不能大于" + dayNum + "号，请重新选择日期！");
        }
        List<YieldApprove> list = yieldApproveBiz.list(new LambdaQueryWrapper<YieldApprove>()
                .eq(YieldApprove::getReportType, YieldApproveReportType.OFF_LINE.getCode())
                .eq(YieldApprove::getArticleNo, vo.getArticleNo())
                .eq(YieldApprove::getApproveStatus, YieldApproveStatus.INIT.getCode())
                .in(YieldApprove::getPrintNextId, vo.getPrintNextIdList()));
        //将报工日期修改为指定日期
        if (CollUtil.isNotEmpty(list) && vo.getPresentDate() != null) {
            for (YieldApprove yieldApprove : list) {
                yieldApprove.setPresentDate(vo.getPresentDate());
                yieldApprove.setBillDate(vo.getPresentDate());
            }
        }
        //提前校验
        if (CollUtil.isEmpty(list)) {
            throw new ServiceException("找不到该小组产量数据，无需处理！");
        }
        //获取提交数据的键值对
        Map<String, List<YieldApprove>> checkMap = list.stream().collect(Collectors.groupingBy(YieldApprove::getProcessLibCode));
        //获取领裁数
        int receiveNum = 0;
        List<Integer> serialNumberList = vo.getPrintNextIdList();
        List<ReceiveLog> receiveLogs = receiveLogBiz.queryList(ReceiveLogQueryDto.builder()
                .lineId(vo.getLineId())
                .articleNo(vo.getArticleNo())
                .serialNumberList(serialNumberList).build());
        if (CollUtil.isNotEmpty(receiveLogs)) {
            receiveNum = receiveLogs.stream().mapToInt(ReceiveLog::getNum).sum();
        }

        //获取所有的工序
        //查询货号映射表，做货号转换
        String rankArticleNo = basicInfoConfigService.getRealArticleNo(vo.getArticleNo());
        RankProcessFlowQueryDto queryParam = new RankProcessFlowQueryDto();
        queryParam.setLineType(LineType.OUT_LINE.getCode().byteValue());
        queryParam.setDisableFlag(DisableFlag.ABLE.getCode());
        // 走线上车间提交逻辑
        if (ClassRoom.getAllLineId().contains(vo.getLineId())) {
            //先获取基底数据
            queryParam.setArticleNo(rankArticleNo);
            queryParam.setDeptId(receiveLogs.get(0).getDeptId());
        } else {
            //线外报工
            // 查询线外派工数据
            List<DispatchViewDto> dispatchViewDtos = hangerDispatchClient.queryList(DispatchQueryDto.builder().deptId(receiveLogs.get(0).getDeptId()).articleNo(rankArticleNo).build());
            if (CollUtil.isEmpty(dispatchViewDtos)) {
                throw new ServiceException("获取不到线外派工数据！");
            }
            queryParam.setRankId(dispatchViewDtos.get(0).getId());
        }
        List<RankProcessFlowViewDto> flowViewDtoList = rankProcessFlowClient.queryList(queryParam);
        //做校验
        if (CollUtil.isEmpty(flowViewDtoList)) {
            throw new CheckedException("没有可以提交的工序");
        }
        //检查是否和领裁数一致
        for (RankProcessFlowViewDto viewDto : flowViewDtoList) {
            if (CollUtil.isNotEmpty(checkMap) && checkMap.containsKey(viewDto.getProcessCode())) {
                List<YieldApprove> yieldApproves = checkMap.get(viewDto.getProcessCode());
                int presentNum = yieldApproves.stream().mapToInt(YieldApprove::getPresentNum).sum();
                if (presentNum != receiveNum) {
                    throw new CheckedException("工序【" + viewDto.getProcessName() + "】报工数量【" + presentNum + "】,领料数量【" + receiveNum + "】,不一致！请核验");
                }
            } else {
                throw new CheckedException("工序【" + viewDto.getProcessName() + "】未找到对应报工数据");
            }
        }
        //按照领裁信息更新产线信息
        ReceiveLog receiveLog = receiveLogs.get(0);
        for (YieldApprove yieldApprove : list) {
            yieldApprove.setLineCode(receiveLog.getLineCode());
            yieldApprove.setLineName(receiveLog.getLineName());
            yieldApprove.setLineId(receiveLog.getLineId());

            yieldApprove.setDeptCode(receiveLog.getDeptCode());
            yieldApprove.setDeptName(receiveLog.getDeptName());
            yieldApprove.setDeptId(receiveLog.getDeptId());
        }
        submit(YieldApproveStatus.SUBMIT, list);
    }

    /**
     * 产量提交，产量上报等
     *
     * @param status 地位
     * @param list   列表
     */
    private void submit(YieldApproveStatus status, List<YieldApprove> list) {
        if (CollUtil.isEmpty(list)) {
            throw new ServiceException("找不到该小组产量数据，无需处理！");
        }
        if (list.stream().anyMatch(s -> YieldApproveStatus.FREEZE.getCode().equals(s.getApproveStatus()))) {
            throw new CheckedException("超时上报已被冻结，请找生产经理解冻！");
        }
        if (list.get(0).getApproveStatus() >= YieldApproveStatus.APPROVE.getCode()) {
            throw new CheckedException("已经审核过，无需再次审核！");
        }
        if (status.getCode().equals(YieldApproveStatus.SUBMIT.getCode())
                && !list.get(0).getApproveStatus().equals(YieldApproveStatus.INIT.getCode())) {
            throw new CheckedException("已经提交审核，无需再次提交！");
        }
        //检查是否超报
        String message = checkSummary(list);
        if (StrUtil.isNotBlank(message)) {
            throw new CheckedException(message);
        }
        LoginUser loginUser = LoginHelper.getLoginUser();
        handleSubmitData(status, list, loginUser);
    }

    private void handleSubmitData(YieldApproveStatus status, List<YieldApprove> list, LoginUser loginUser) {
        //提交流程
        if (status.getCode().equals(YieldApproveStatus.SUBMIT.getCode())) {
            //赋值提交人信息
            for (YieldApprove data : list) {
                if (CommonStringUtils.isEmpty(data.getRenderUserId())) {
                    data.setRenderTime(LocalDateTime.now());
                    data.setRenderUserId(loginUser.getUserId());
                    data.setRenderUserName(loginUser.getNickname());
                }
            }
            long count = list.stream().filter(s -> !s.getDayNum().equals(s.getPresentNum())).count();
            //没有修改，直接审核通过
            if (0 == count) {
                status = YieldApproveStatus.APPROVE;
            }
        }
        //审核流程
        if (status.getCode().equals(YieldApproveStatus.APPROVE.getCode())) {
            //赋值审核信息
            for (YieldApprove data : list) {
                data.setApproveTime(LocalDateTime.now());
                data.setApproveUserId(loginUser.getUserId());
                data.setApproveUserName(loginUser.getNickname());
            }
            //回写到汇总表
            handleUserSummary(list);
            handleSummary(list);
        }
        for (YieldApprove data : list) {
            data.setApproveStatus(status.getCode());
        }
        VOUtil.fillUpdateList(list);
        yieldApproveBiz.updateBatchById(list);
    }

    /**
     * 车缝线外产量上报分页查询
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link YieldApproveViewDto }>
     */
    @Override
    public PageInfo<YieldApproveSumViewDto> queryOutLinePage(YieldApproveQueryDto queryDto) {
        PageInfo<YieldApproveSumViewDto> resultPageInfo = getYieldApproveSumViewDtoPageInfo(queryDto);
        if (resultPageInfo == null) {
            return null;
        }

        return resultPageInfo;
    }

    private PageInfo<YieldApproveSumViewDto> getYieldApproveSumViewDtoPageInfo(YieldApproveQueryDto queryDto) {
        if (StrUtil.isBlank(queryDto.getLineId())
                || StrUtil.isBlank(queryDto.getArticleNo())
                || CollUtil.isEmpty(queryDto.getPrintNextIdList())) {
            throw new CheckedException("产线/货号/顺序号都不能为空");
        }
        //获取人机工序信息
        //查询货号映射表，做货号转换
        String rankArticleNo = basicInfoConfigService.getRealArticleNo(queryDto.getArticleNo());
        //获取领裁数
        int receiveNum = 0;
        List<ReceiveLog> receiveLogs = receiveLogBiz.queryList(ReceiveLogQueryDto.builder()
                .lineId(queryDto.getLineId())
                .articleNo(queryDto.getArticleNo())
                .serialNumberList(queryDto.getPrintNextIdList()).build());
        if (CollUtil.isEmpty(receiveLogs)) {
            throw new CheckedException("获取不到领裁数请检查查询条件");
        }
        receiveNum = receiveLogs.stream().mapToInt(ReceiveLog::getNum).sum();

        //查询老厂班组产线
        List<LineDeptViewDto> lineDeptViewDtos = hangerLineDeptClient.queryList(LineDeptQueryDto.builder().hangerLineId(queryDto.getLineId()).build());
        if (CollUtil.isEmpty(lineDeptViewDtos)) {
            throw new ServiceException("获取不到产线信息绑定的班组");
        }
        List<AccountDeptViewDto> accountDeptViewDtos = accountDeptClient.queryDeptOneList(AccountDeptQueryDto.builder().eqDeptCode("TBC").build());

        PageInfo<YieldApproveSumViewDto> resultPageInfo;
        if (CollUtil.isNotEmpty(accountDeptViewDtos) && accountDeptViewDtos.stream().anyMatch(i -> i.getId().equals(lineDeptViewDtos.get(0).getDeptId()))) {
            //老厂产线(查询派工管理)
            DispatchQueryDto dispatchQueryDto = DispatchQueryDto.builder()
                    .index(queryDto.getIndex()).size(queryDto.getSize())
                    .articleNo(rankArticleNo).deptId(lineDeptViewDtos.get(0).getDeptId())
                    .processCode(queryDto.getProcessLibCode())
                    .processName(queryDto.getLikeProcessLibName())
                    .disableFlag(queryDto.getDisableFlag())
                    .build();
            PageInfo<RankProcessFlowViewDto> viewDtoPageInfo = dispatchProcessClient.queryRankProcessFlowPage(dispatchQueryDto);
            if (viewDtoPageInfo == null) {
                log.warn("找不到老厂报工派工工序数据：参数{}", dispatchQueryDto);
                throw new CheckedException("找不到老厂报工派工工序数据:部门名称：" + lineDeptViewDtos.get(0).getDeptName());
            }
            resultPageInfo = YieldApproveMapper.INSTANCE.processPage2SumViewPage(viewDtoPageInfo);
        } else {
            //先获取基底数据
            RankProcessFlowQueryDto queryParam = RankProcessFlowQueryDto.builder()
                    .articleNo(rankArticleNo)
                    .deptId(receiveLogs.get(0).getDeptId())
                    .lineType(LineType.OUT_LINE.getCode().byteValue())
                    .index(queryDto.getIndex())
                    .size(queryDto.getSize())
                    .processCode(queryDto.getProcessLibCode())
                    .processName(queryDto.getLikeProcessLibName())
                    .disableFlag(queryDto.getDisableFlag()).build();
            queryParam.setSortColumn("+sortNum");
            PageInfo<RankProcessFlowViewDto> processFlowList = rankProcessFlowClient.queryPage(queryParam);
            if (processFlowList == null) {
                log.warn("找不到人机工序：参数{}", queryParam);
                throw new CheckedException("找不到人机工序:部门名称：" + receiveLogs.get(0).getDeptName());
            }
            resultPageInfo = YieldApproveMapper.INSTANCE.processPage2SumViewPage(processFlowList);
        }


        //获取上报数据
        Map<String, List<YieldApprove>> yieldMap = getYieldMap(queryDto);


        //返回初始化
        handleInitRestList(resultPageInfo, yieldMap, receiveNum);
        return resultPageInfo;
    }

    private static void handleInitRestList(PageInfo<YieldApproveSumViewDto> resultPageInfo, Map<String, List<YieldApprove>> yieldMap, int receiveNum) {
        if (resultPageInfo != null && CollUtil.isNotEmpty(resultPageInfo.getList())) {
            for (YieldApproveSumViewDto yieldApproveSumViewDto : resultPageInfo.getList()) {
                yieldApproveSumViewDto.setId(yieldApproveSumViewDto.getProcessCode());
                yieldApproveSumViewDto.setSumReportDayNum(0);
                yieldApproveSumViewDto.setReportDayNum("");
                yieldApproveSumViewDto.setDisableFlagName(DisableFlag.getNameByCode(yieldApproveSumViewDto.getDisableFlag()));
                //获取对应工序的上报数据
                if (CollUtil.isNotEmpty(yieldMap) && yieldMap.containsKey(yieldApproveSumViewDto.getProcessCode())) {
                    List<YieldApprove> tmpYield = yieldMap.get(yieldApproveSumViewDto.getProcessCode());
                    yieldApproveSumViewDto.setSumReportDayNum(tmpYield.stream().mapToInt(YieldApprove::getPresentNum).sum());
                    yieldApproveSumViewDto.setApproveStatusName(YieldApproveStatus.getNameByCode(tmpYield.get(0).getApproveStatus()));
                    List<String> reportDayNum = new ArrayList<>();
                    tmpYield.stream().collect(Collectors.groupingBy(YieldApprove::getUserId)).forEach((userId, tmpList) -> {
                        //用户名称
                        String userName = tmpList.get(0).getUserName();
                        //报工数量
                        int sum = tmpList.stream().mapToInt(YieldApprove::getPresentNum).sum();
                        reportDayNum.add(userName + ":" + sum + " ");
                    });
                    StringBuilder resultStr = new StringBuilder();
                    for (int i = 0; i < reportDayNum.size(); i++) {
                        if (i != 0 && i % 3 == 0) {
                            resultStr.append(reportDayNum.get(i)).append("/n");
                        } else {
                            resultStr.append(reportDayNum.get(i));
                        }
                    }
                    yieldApproveSumViewDto.setReportDayNum(resultStr.toString());
                }
                //写入领裁数
                yieldApproveSumViewDto.setSumClaimNum(receiveNum);
                yieldApproveSumViewDto.setDiffNum(receiveNum - yieldApproveSumViewDto.getSumReportDayNum());
            }
        }
    }

    private Map<String, List<YieldApprove>> getYieldMap(YieldApproveQueryDto queryDto) {
        List<YieldApprove> yieldApproves = yieldApproveBiz.queryList(YieldApproveQueryDto.builder()
                .eqArticleNo(queryDto.getArticleNo())
                .printNextIdList(queryDto.getPrintNextIdList())
                .approveStatusList(queryDto.getApproveStatusList())
                .build());
        Map<String, List<YieldApprove>> yieldMap = null;
        if (CollUtil.isNotEmpty(yieldApproves)) {
            yieldMap = yieldApproves.stream().collect(Collectors.groupingBy(YieldApprove::getProcessLibCode));
        }
        return yieldMap;
    }


    /**
     * 车缝线外产量上报导出
     *
     * @param queryDto 查询dto
     * @param response 响应
     */
    @Override
    public void exportOutLineApprove(YieldApproveQueryDto queryDto, HttpServletResponse response) {
        //导出不需要分页
        queryDto.setIndex(1);
        queryDto.setSize(10000);
        PageInfo<YieldApproveSumViewDto> resultPageInfo = getYieldApproveSumViewDtoPageInfo(queryDto);
        if (resultPageInfo == null) {
            throw new CheckedException("没有可以导出的数据");
        }
        ExcelUtil.exportExcel(resultPageInfo.getList(), LocalDate.now() + "线外工序产量上报", YieldApproveSumViewDto.class, response);
    }

    /**
     * 查询顺序号列表
     *
     * @param queryDto 查询dto
     * @return {@link JSONArray }
     */
    @Override
    public JSONArray queryPrintNextIdList(YieldApproveQueryDto queryDto) {
        if (StrUtil.isBlank(queryDto.getLineId()) || StrUtil.isBlank(queryDto.getArticleNo())) {
            throw new CheckedException("产线/货号都不能为空");
        }
        //获取领裁记录
        List<ReceiveLog> receiveLogs = receiveLogBiz.queryList(ReceiveLogQueryDto.builder().lineId(queryDto.getLineId()).articleNo(queryDto.getArticleNo()).build());
        //获取货号下尚未报工的顺序号
        List<YieldApprove> yieldApproves = yieldApproveBiz.queryNotReportNextId(queryDto);
        List<Integer> noReportPrintNextIdList = null;
        if (CollUtil.isNotEmpty(yieldApproves)) {
            noReportPrintNextIdList = yieldApproves.stream().map(i -> i.getPrintNextId()).toList();
        }
        JSONArray returnArray = new JSONArray();
        if (CollUtil.isNotEmpty(receiveLogs)) {
            //清洗数据在对数据进行排序
            for (ReceiveLog receiveLog : receiveLogs) {
                receiveLog.setSerialNumber(receiveLog.getSerialNumber());
            }
            List<Integer> finalNoReportPrintNextIdList = noReportPrintNextIdList;
            List<Integer> checkList = receiveLogs.stream().map(ReceiveLog::getSerialNumber)
                    .filter(serialNumber ->
                            (CollUtil.isNotEmpty(finalNoReportPrintNextIdList) && finalNoReportPrintNextIdList.contains(serialNumber)))
                    .sorted(Comparator.comparing(Integer::valueOf)).distinct().toList();
            for (Integer printNextId : checkList) {
                JSONObject tmpObj = new JSONObject();
                tmpObj.put("code", printNextId);
                tmpObj.put("name", printNextId);
                returnArray.add(tmpObj);
            }
        }
        return returnArray;
    }

    /**
     * 获取货号列表
     *
     * @param queryDto 查询dto
     * @return {@link JSONArray }
     */
    @Override
    public JSONArray queryArticleNoList(YieldApproveQueryDto queryDto) {
        if (StrUtil.isBlank(queryDto.getLineId())) {
            throw new CheckedException("产线都不能为空");
        }
        //获取领裁记录
        List<ReceiveLogViewDto> receiveLogs = receiveLogBiz.queryNoReportArticleNo(ReceiveLogQueryDto.builder().lineId(queryDto.getLineId()).build());
        JSONArray returnArray = new JSONArray();
        if (CollUtil.isNotEmpty(receiveLogs)) {
            List<String> checkList = receiveLogs.stream().map(ReceiveLogViewDto::getArticleNo).distinct().toList();
            for (String articleNo : checkList) {
                JSONObject tmpObj = new JSONObject();
                tmpObj.put("code", articleNo);
                tmpObj.put("name", articleNo);
                returnArray.add(tmpObj);
            }
        }
        return returnArray;
    }

    /**
     * 获取顺序号列表(已完成)
     *
     * @param queryDto 查询dto
     * @return {@link JSONArray }
     */
    @Override
    public JSONArray queryFinishPrintNextIdList(YieldApproveQueryDto queryDto) {
        if (StrUtil.isBlank(queryDto.getLineId()) || StrUtil.isBlank(queryDto.getArticleNo())) {
            throw new CheckedException("产线/货号都不能为空");
        }
        //获取领裁记录
        List<ReceiveLog> receiveLogs = receiveLogBiz.queryList(ReceiveLogQueryDto.builder().lineId(queryDto.getLineId()).articleNo(queryDto.getArticleNo()).build());
        JSONArray returnArray = new JSONArray();
        if (CollUtil.isNotEmpty(receiveLogs)) {
            //清洗数据在对数据进行排序
            for (ReceiveLog receiveLog : receiveLogs) {
                receiveLog.setSerialNumber(receiveLog.getSerialNumber());
            }
            List<Integer> checkList = receiveLogs.stream().map(ReceiveLog::getSerialNumber).sorted(Comparator.comparing(Integer::valueOf)).distinct().toList();
            for (Integer printNextId : checkList) {
                JSONObject tmpObj = new JSONObject();
                tmpObj.put("code", printNextId);
                tmpObj.put("name", printNextId);
                returnArray.add(tmpObj);
            }
        }
        return returnArray;
    }


    /**
     * 批量保存
     *
     * @param addVo 添加vo
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void batchSave(YieldApproveBatchAddVo addVo) {
        //批量保存校验
        batchSaveCheck(addVo);

        //之前的工序产量列表
        List<YieldApprove> beforeList = yieldApproveBiz.queryList(YieldApproveQueryDto.builder().articleNo(addVo.getArticleNo())
                .printNextIdList(addVo.getPrintNextIdList()).eqProcessLibCode(addVo.getProcessCode())
                .approveStatus(YieldApproveStatus.INIT.getCode()).build());

        List<YieldApproveGetVo> afterList = getCheckBeforeList(addVo.getYieldList(), beforeList);
        if (CollUtil.isEmpty(afterList)) {
            return;
        }
        List<ReceiveLog> receiveLogs = receiveLogBiz.queryList(ReceiveLogQueryDto.builder()
                .lineId(addVo.getLineId()).articleNo(addVo.getArticleNo())
                .serialNumberList(addVo.getPrintNextIdList()).build());
        //校验是否超过了领裁数
        if (CollUtil.isEmpty(receiveLogs)) {
            throw new CheckedException("领裁记录不存在");
        }

        Map<String, YieldApproveGetVo> afterMap = afterList.stream()
                .filter(i -> StrUtil.isNotBlank(i.getId()))
                .collect(Collectors.toMap(YieldApproveGetVo::getId, Function.identity()));
        List<String> afterIdList = afterList.stream().map(YieldApproveGetVo::getId).filter(Objects::nonNull).toList();

        List<YieldApprove> updateList = new ArrayList<>();
        handleUpdateAndDeleteList(beforeList, afterIdList, updateList);

        //新增对应的记录
        handleAddList(addVo, afterList, receiveLogs);

        //修改对应的记录
        if (CollUtil.isNotEmpty(updateList)) {
            List<String> userIdList = afterList.stream()
                    .map(YieldApproveGetVo::getUserId)
                    .filter(StrUtil::isNotBlank)
                    .toList();
            handleUpdateList(userIdList, updateList, afterMap);
        }
        //更新查询校验
        updateAfterQueryCheck(addVo, receiveLogs.stream().mapToInt(ReceiveLog::getNum).sum());
    }

    private void handleUpdateList(List<String> userIdList, List<YieldApprove> updateList, Map<String, YieldApproveGetVo> afterMap) {

        Map<String, AccountUserViewDto> userMap = getStringAccountUserViewDtoMap(userIdList);
        List<YieldApprove> realUpdateList = new ArrayList<>();
        for (YieldApprove tmpBefore : updateList) {
            if (CollUtil.isNotEmpty(afterMap) && afterMap.containsKey(tmpBefore.getId())) {
                YieldApproveGetVo tmpAfter = afterMap.get(tmpBefore.getId());
                if (!Objects.equals(tmpBefore.getPrintNextId(), tmpAfter.getPrintNextId()) ||
                        !Objects.equals(tmpBefore.getPresentNum(), tmpAfter.getPresentNum()) ||
                        !Objects.equals(tmpBefore.getPresentDate(), tmpAfter.getPresentDate()) ||
                        !Objects.equals(tmpBefore.getUserId(), tmpAfter.getUserId())) {
                    tmpBefore.setPrintNextId(tmpAfter.getPrintNextId());
                    tmpBefore.setDayNum(tmpAfter.getDayNum());
                    tmpBefore.setPresentNum(tmpAfter.getPresentNum());
                    tmpBefore.setPresentDate(tmpAfter.getPresentDate());
                    if (!Objects.equals(tmpBefore.getUserId(), tmpAfter.getUserId())) {
                        if (CollUtil.isNotEmpty(userMap) && userMap.containsKey(tmpAfter.getUserId())) {
                            tmpBefore.setUserId(tmpAfter.getUserId());
                            tmpBefore.setUserName(userMap.get(tmpAfter.getUserId()).getName());
                            tmpBefore.setUserWorkCode(userMap.get(tmpAfter.getUserId()).getWorkNo());
                        }
                    }
                    tmpBefore.setUpdater(LoginHelper.getUserId());
                    tmpBefore.setUpdateName(LoginHelper.getUsername());
                    tmpBefore.setUpdateTime(LocalDateTime.now());
                    realUpdateList.add(tmpBefore);
                }
            }
        }
        if (CollUtil.isNotEmpty(realUpdateList)) {
            VOUtil.fillUpdateList(realUpdateList);
            yieldApproveBiz.updateBatchById(realUpdateList);
        }
    }

    private void updateAfterQueryCheck(YieldApproveBatchAddVo addVo, int sumReceiveNum) {
        //更新完数据后，重新查询当前工序各个顺序号的报工情况，并作校验
        List<YieldApprove> checkList = yieldApproveBiz.queryList(YieldApproveQueryDto.builder().articleNo(addVo.getArticleNo())
                .lineId(addVo.getLineId()).printNextIdList(addVo.getPrintNextIdList())
                .processLibCode(addVo.getProcessCode()).approveStatus(YieldApproveStatus.INIT.getCode()).build());
        if (CollUtil.isNotEmpty(checkList)) {

            int sumReportCount = checkList.stream().mapToInt(YieldApprove::getPresentNum).sum();
            if (sumReportCount > sumReceiveNum) {
                throw new CheckedException("当前提交的记录的报工总和超过了领裁数");
            }
        }
    }

    private Map<String, AccountUserViewDto> getStringAccountUserViewDtoMap(List<String> userIdList) {
        Map<String, AccountUserViewDto> userMap = null;
        if (CollUtil.isNotEmpty(userIdList)) {
            List<AccountUserViewDto> userViewDtoList = accountUserClient.queryList(AccountUserQueryDto.builder().idList(userIdList).build());
            if (CollUtil.isNotEmpty(userViewDtoList)) {
                userMap = userViewDtoList.stream().collect(Collectors.toMap(AccountUserViewDto::getId, Function.identity()));
            }
        }
        return userMap;
    }

    private void handleAddList(YieldApproveBatchAddVo addVo, List<YieldApproveGetVo> afterList, List<ReceiveLog> receiveLogs) {
        //筛选出新增的记录
        List<YieldApproveGetVo> insertList = afterList.stream().filter(i -> StrUtil.isBlank(i.getId())).toList();
        if (CollUtil.isNotEmpty(insertList)) {
            List<YieldApproveAddDto> tmpAddList = initInsertList(insertList, receiveLogs, addVo.getArticleNo(), addVo.getLineId(), addVo.getProcessCode());
            if (CollUtil.isNotEmpty(tmpAddList)) {
                yieldApproveBiz.batchAdd(tmpAddList);
            }
        }
    }

    private void handleUpdateAndDeleteList(List<YieldApprove> beforeList, List<String> afterIdList, List<YieldApprove> updateList) {

        //筛选出删除的记录
        List<String> deleteIdList = new ArrayList<>();

        if (CollUtil.isNotEmpty(beforeList)) {
            List<YieldApprove> deleteList = beforeList.stream().filter(i -> !afterIdList.contains(i.getId())).toList();
            deleteIdList.addAll(deleteList.stream().map(YieldApprove::getId).toList());
            //筛选出更新的记录
            updateList.addAll(beforeList.stream().filter(i -> afterIdList.contains(i.getId())).toList());
        }

        //删除对应记录
        if (CollUtil.isNotEmpty(deleteIdList)) {
            yieldApproveBiz.remove(new LambdaQueryWrapper<YieldApprove>().in(YieldApprove::getId, deleteIdList));
        }
    }

    /**
     * 处理批量提交的数据
     */
    private List<YieldApproveGetVo> getCheckBeforeList(List<YieldApproveGetVo> afterList, List<YieldApprove> beforeList) {
        //处理极限情况
        //如果提交数据为空，当前数据也为空，则不做处理，直接返回
        if (CollUtil.isEmpty(afterList) && CollUtil.isEmpty(beforeList)) {
            return Collections.emptyList();
        }
        //如果提交数据为空，当前数据不为空，则删除对应记录,并返回
        if (CollUtil.isEmpty(afterList) && CollUtil.isNotEmpty(beforeList)) {
            List<String> beforeAllIdList = beforeList.stream().map(YieldApprove::getId).toList();
            yieldApproveBiz.remove(new LambdaQueryWrapper<YieldApprove>().in(YieldApprove::getId, beforeAllIdList));
            return Collections.emptyList();
        }
        //如果提交数据不为空，当前数据为空，如果提交数据的记录中有id存在的记录，则数据已被其他人操作过，需要抛出异常
        if (CollUtil.isNotEmpty(afterList) && CollUtil.isEmpty(beforeList)) {
            List<YieldApproveGetVo> checkList = afterList.stream().filter(i -> StrUtil.isNotBlank(i.getId())).toList();
            if (CollUtil.isNotEmpty(checkList)) {
                throw new CheckedException("数据已被其他用户操作，请刷新页面后重试");
            }
        }
        return afterList;
    }

    private void batchSaveCheck(YieldApproveBatchAddVo addVo) {
        if (CollUtil.isEmpty(addVo.getYieldList())) {
            throw new CheckedException("产量列表不能为空");
        }
        if (StrUtil.isBlank(addVo.getArticleNo())) {
            throw new CheckedException("货号不能为空");
        }
        if (StrUtil.isBlank(addVo.getLineId())) {
            throw new CheckedException("产线主键不能为空");
        }
        if (StrUtil.isBlank(addVo.getProcessCode())) {
            throw new CheckedException("工序代码不能为空");
        }
        if (CollUtil.isEmpty(addVo.getPrintNextIdList())) {
            throw new CheckedException("顺序号不能为空");
        }
    }

    /**
     * 初始化新增列表
     *
     * @param insertList 插入列表
     */
    private List<YieldApproveAddDto> initInsertList(List<YieldApproveGetVo> insertList,
                                                    List<ReceiveLog> receiveLogs,
                                                    String articleNo,
                                                    String lineId,
                                                    String processCode) {
        List<YieldApproveAddDto> returnList = new ArrayList<>();
        String tenantId = LoginHelper.getTenantId();
        if (CollUtil.isNotEmpty(insertList)) {
            //获取真实的货号
            String realArticleNo = basicInfoConfigService.getRealArticleNo(articleNo);

            //通过货号获取款式信息
            List<ModelColourGroupViewDto> modelColourGroupViewDto = productModelColourGroupClient.queryList(ModelColourGroupQueryDto
                    .builder().colourArticleNo(realArticleNo).build());
            if (CollUtil.isEmpty(modelColourGroupViewDto)) {
                throw new CheckedException("通过货号查询不到对应款式颜色的数据，请查验");
            }
            //取阶段
            List<String> dictCodeList = new ArrayList<>();
            List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode()).memo("1").build());
            if (CollUtil.isNotEmpty(dataDictionaryDetailViewDtos)) {
                dictCodeList = dataDictionaryDetailViewDtos.stream().map(DataDictionaryDetailViewDto::getDictCode).distinct().toList();
            }
            //款式主键列表
            List<String> modelIdList = modelColourGroupViewDto.stream().map(ModelColourGroupViewDto::getModelId).distinct().toList();
            //获取款式信息
            List<ModelViewDto> modelList = productModelClient.queryList(ModelQueryDto.builder()
                    .idList(modelIdList).notStageDictionaryDetailCodeList(dictCodeList).build());
            if (CollUtil.isEmpty(modelList)) {
                throw new CheckedException("通过款式主键查询不到对应数据，请查验对应数据的完整性");
            }
            ModelViewDto modelViewDto = modelList.get(0);

            //获取产线数据
            HangerLineViewDto lineViewDto = hangerLineClient.queryById(lineId);
            if (lineViewDto == null) {
                throw new CheckedException("通过产线主键查询不到对应数据，请查验数据的完整性");
            }
            List<LineDeptViewDto> lineDeptViewDtos = lineDeptClient.queryList(LineDeptQueryDto.builder().hangerLineId(lineId).build());

            //报表组装
            handleAddYieldApprove(insertList, receiveLogs, articleNo, lineId, processCode, lineViewDto, realArticleNo, modelViewDto, modelColourGroupViewDto, lineDeptViewDtos, tenantId, returnList);
        }
        return returnList;
    }

    private void handleAddYieldApprove(List<YieldApproveGetVo> insertList, List<ReceiveLog> receiveLogs, String articleNo, String lineId, String processCode, HangerLineViewDto lineViewDto, String realArticleNo, ModelViewDto modelViewDto, List<ModelColourGroupViewDto> modelColourGroupViewDto, List<LineDeptViewDto> lineDeptViewDtos, String tenantId, List<YieldApproveAddDto> returnList) {
        //获取工序流 这里要判断提交过来的数据是线内的还是线外的
        RankProcessFlowViewDto viewDto = getRankProcessFlowViewDto(receiveLogs, articleNo, lineId, processCode, lineViewDto, realArticleNo);

        List<String> userIdList = insertList.stream().map(YieldApproveGetVo::getUserId).distinct().toList();
        Map<String, AccountUserViewDto> userMap = getStringAccountUserViewDtoMap(userIdList);
        List<String> notExistsUserIdList = new ArrayList<>();
        for (YieldApproveGetVo yieldApproveGetVo : insertList) {
            YieldApproveAddDto tmpAdd = new YieldApproveAddDto();
            tmpAdd.setModelId(modelViewDto.getId());
            tmpAdd.setModelCode(modelViewDto.getModelCode());
            tmpAdd.setArticleNo(articleNo);
            tmpAdd.setColor(modelColourGroupViewDto.get(0).getColourDetails());
            tmpAdd.setProcessLibId(viewDto.getProcessId());
            tmpAdd.setProcessLibCode(viewDto.getProcessCode());
            tmpAdd.setProcessLibName(viewDto.getProcessName());
            tmpAdd.setLineId(lineViewDto.getId());
            tmpAdd.setLineCode(lineViewDto.getLineCode());
            tmpAdd.setLineName(lineViewDto.getLineName());
            if (CollUtil.isNotEmpty(userMap) && userMap.containsKey(yieldApproveGetVo.getUserId())) {
                AccountUserViewDto accountUserViewDto = userMap.get(yieldApproveGetVo.getUserId());
                tmpAdd.setUserId(accountUserViewDto.getId());
                tmpAdd.setUserName(accountUserViewDto.getName());
                tmpAdd.setUserWorkCode(accountUserViewDto.getWorkNo());
            } else {
                notExistsUserIdList.add(yieldApproveGetVo.getUserId());
            }
            if (CollUtil.isNotEmpty(lineDeptViewDtos)) {
                LineDeptViewDto lineDeptViewDto = lineDeptViewDtos.get(0);
                tmpAdd.setDeptId(lineDeptViewDto.getDeptId());
                tmpAdd.setDeptCode(lineDeptViewDto.getDeptCode());
                tmpAdd.setDeptName(lineDeptViewDto.getDeptName());
            }
            tmpAdd.setDayNum(yieldApproveGetVo.getDayNum());
            tmpAdd.setPresentNum(yieldApproveGetVo.getPresentNum());
            tmpAdd.setPresentDate(yieldApproveGetVo.getPresentDate());
            tmpAdd.setPrintNextId(yieldApproveGetVo.getPrintNextId());
            tmpAdd.setApproveStatus(YieldApproveStatus.INIT.getCode());
            tmpAdd.setReportType(YieldApproveReportType.OFF_LINE.getCode());
            tmpAdd.setTenantId(tenantId);
            returnList.add(tmpAdd);
        }
        if (CollUtil.isNotEmpty(notExistsUserIdList)) {
            throw new CheckedException("通过用户ID查询不到对应的用户信息，请检查用户信息是否完整，ID：" + StrUtil.join(",", notExistsUserIdList));
        }
    }

    private RankProcessFlowViewDto getRankProcessFlowViewDto(List<ReceiveLog> receiveLogs, String articleNo, String lineId, String processCode, HangerLineViewDto lineViewDto, String realArticleNo) {
        RankProcessFlowViewDto viewDto = null;
        if (!ClassRoom.getAllLineId().contains(lineId)) {
            // 线外
            if (StrUtil.isNotBlank(articleNo) && StrUtil.isNotBlank(lineViewDto.getDeptId())) {
                String[] split = lineViewDto.getDeptId().split(",");
                // 查询已派工或未派工的线外派工数据
                List<DispatchViewDto> dispatchViewDtos = hangerDispatchClient.queryList(DispatchQueryDto.builder().deptIdList(Arrays.stream(split).toList()).articleNo(articleNo).statusList(Arrays.asList(0, 1)).build());
                if (CollUtil.isNotEmpty(dispatchViewDtos)) {
                    List<String> dispatchIdList = dispatchViewDtos.stream().map(DispatchViewDto::getId).toList();
                    List<RankProcessFlowViewDto> processList = rankProcessFlowClient.queryList(RankProcessFlowQueryDto.builder().rankIdList(dispatchIdList).build());
                    if (CollUtil.isNotEmpty(processList)) {
                        viewDto = processList.stream().filter(i -> StrUtil.equals(i.getProcessCode(), processCode)).findFirst().orElse(null);
                    }
                }
            }
            if (viewDto == null) {
                throw new CheckedException("通过指定的工序代码在线外派工中查不到对应的数据，请查验数据的完整性");
            }
        } else {
            // 线内
            List<RankProcessFlowViewDto> processList = rankProcessFlowClient.queryList(RankProcessFlowQueryDto.builder()
                    .articleNo(realArticleNo).deptId(receiveLogs.get(0).getDeptId()).build());
            if (CollUtil.isEmpty(processList)) {
                throw new CheckedException("查询不到对应人机排位的工序流，请查验数据的完整性");
            }
            viewDto = processList.stream().filter(i -> StrUtil.equals(i.getProcessCode(), processCode)).findFirst().orElse(null);
            if (viewDto == null) {
                throw new CheckedException("通过指定的工序代码在人机排位工序流中查不到对应的数据，请查验数据的完整性");
            }
        }
        return viewDto;
    }

    /**
     * 检查是否超报
     *
     * @param list
     */
    private String checkSummary(List<YieldApprove> list) {
        Map<String, List<YieldApprove>> articleNoList = list.stream().collect(Collectors.groupingBy(YieldApprove::getArticleNo));
        for (String articleNo : articleNoList.keySet()) {
            //领裁数
            Integer totalNum = 0;
            HangerReceiveSummary hangerReceiveSummary = hangerReceiveSummaryDao.selectOne(new LambdaQueryWrapper<HangerReceiveSummary>()
                    .eq(HangerReceiveSummary::getArticleNo, articleNo)
                    .eq(HangerReceiveSummary::getLineId, list.get(0).getLineId()));
            if (hangerReceiveSummary != null) {
                totalNum = hangerReceiveSummary.getNum();
            }

            //获取该组已经上报的产量
            List<YieldApproveSummary> summaryList = yieldApproveSummaryBiz.list(new LambdaQueryWrapper<YieldApproveSummary>()
                    .eq(YieldApproveSummary::getLineId, list.get(0).getLineId())
                    .eq(YieldApproveSummary::getArticleNo, articleNo)
                    .eq(YieldApproveSummary::getTenantId, list.get(0).getTenantId()));
            if (summaryList == null) {
                summaryList = new ArrayList<>();
            }
            //获取该组已经上报的产量
            List<YieldApproveUserSummary> userSummaryList = yieldApproveUserSummaryBiz.list(new LambdaQueryWrapper<YieldApproveUserSummary>()
                    .eq(YieldApproveUserSummary::getLineId, list.get(0).getLineId())
                    .eq(YieldApproveUserSummary::getArticleNo, articleNo)
                    .eq(YieldApproveUserSummary::getTenantId, list.get(0).getTenantId()));
            if (summaryList == null) {
                summaryList = new ArrayList<>();
            }
            //待审核的数据
            List<YieldApproveUndoneVo> undoneList = yieldApproveDao.getProcessCodeGroup(
                    YieldApproveProcessSummaryQueryDto.builder()
                            .tenantId(list.get(0).getTenantId())
                            .lineId(list.get(0).getLineId())
                            .articleNo(articleNo)
                            .approveStatus(YieldApproveStatus.SUBMIT.getCode())
                            .nePresentDate(list.get(0).getPresentDate())
                            .build());
            if (CollUtil.isEmpty(undoneList)) {
                undoneList = new ArrayList<>();
            }
            //检查员工扣减数
            checkUserDeduction(articleNo, articleNoList, userSummaryList);

            //检查工序超报数
            for (List<YieldApprove> value : articleNoList.get(articleNo)
                    .stream().collect(Collectors.groupingBy(YieldApprove::getProcessLibCode)).values()) {
                //本次提交总数
                int sum = value.stream().mapToInt(YieldApprove::getPresentNum).sum();
                if (sum == 0) {
                    //可能是前置工序，如果报工总量为0就跳过检查
                    continue;
                }
                YieldApprove fire = value.get(0);
                //工序编码
                String processLibCode = fire.getProcessLibCode();

                YieldApproveSummary yieldApproveSummary = summaryList.stream()
                        .filter(s -> s.getProcessLibCode().equals(processLibCode))
                        .findFirst()
                        .orElse(YieldApproveSummary.builder().summaryNum(0).build());

                YieldApproveUndoneVo undoneVo = undoneList.stream().filter(s -> s.getProcessLibCode().equals(processLibCode))
                        .findFirst()
                        .orElse(YieldApproveUndoneVo.builder().num(0).build());
                //检查领裁数+已上报数+本次上报数是否超报
                //计算超过数量
                int exceedNum = (sum + undoneVo.getNum() + yieldApproveSummary.getSummaryNum()) - totalNum;
                if (exceedNum > 0) {
                    return String.format("货号：%s,工序:%s | %s,已超报请进行修改！领裁数量：%s,已上报数：%s,待审核数%s,本次上报%s,超过数量%s",
                            articleNo,
                            processLibCode,
                            fire.getProcessLibName(),
                            totalNum,
                            yieldApproveSummary.getSummaryNum(),
                            undoneVo.getNum(),
                            sum,
                            exceedNum);
                }
            }
        }
        return null;
    }

    private static void checkUserDeduction(String articleNo, Map<String, List<YieldApprove>> articleNoList, List<YieldApproveUserSummary> userSummaryList) {
        for (List<YieldApprove> value : articleNoList.get(articleNo)
                .stream().collect(Collectors.groupingBy(s -> s.getProcessLibCode() + s.getUserWorkCode())).values()) {
            //本次提交总数
            int sum = value.stream().mapToInt(YieldApprove::getPresentNum).sum();
            //如果是负数要检查是否扣减超过提报
            if (sum < 0) {
                YieldApprove fire = value.get(0);
                //工序编码
                String processLibCode = fire.getProcessLibCode();
                YieldApproveUserSummary yieldApproveUserSummary = userSummaryList.stream()
                        .filter(s -> s.getProcessLibCode().equals(processLibCode) && s.getUserWorkCode().equals(fire.getUserWorkCode()))
                        .findFirst()
                        .orElse(YieldApproveUserSummary.builder().summaryNum(0).build());
                int deductionNum = sum + yieldApproveUserSummary.getSummaryNum();
                if (deductionNum < 0) {
                    throw new CheckedException(String.format("货号：%s,工序:%s | %s,扣减超过上报数请进行修改！员工已上报数：%s,本次扣减%s,超过数量%s",
                            articleNo,
                            processLibCode,
                            fire.getProcessLibName(),
                            yieldApproveUserSummary.getSummaryNum(),
                            sum,
                            deductionNum));
                }
            }
        }
    }

    /**
     * 回写到产量汇总表
     *
     * @param list
     */
    private void handleSummary(List<YieldApprove> list) {
        List<YieldApproveSummary> addList = new ArrayList<>();
        List<YieldApproveSummary> updateList = new ArrayList<>();
        Map<String, List<YieldApprove>> articleNoList = list.stream().filter(s -> s.getPresentNum() != 0)
                .collect(Collectors.groupingBy(YieldApprove::getArticleNo));
        for (String articleNo : articleNoList.keySet()) {
            List<YieldApproveSummary> summaryList = yieldApproveSummaryBiz.list(new LambdaQueryWrapper<YieldApproveSummary>()
                    .eq(YieldApproveSummary::getLineId, list.get(0).getLineId())
                    .eq(YieldApproveSummary::getArticleNo, articleNo)
                    .eq(YieldApproveSummary::getTenantId, list.get(0).getTenantId()));
            //工序
            for (List<YieldApprove> value : articleNoList.get(articleNo)
                    .stream().collect(Collectors.groupingBy(YieldApprove::getProcessLibCode)).values()) {
                int sum = value.stream().mapToInt(YieldApprove::getPresentNum).sum();
                YieldApprove fire = value.get(0);
                YieldApproveSummary data = summaryList.stream()
                        .filter(s -> s.getProcessLibCode().equals(fire.getProcessLibCode()))
                        .findFirst()
                        .orElse(null);
                if (data != null) {
                    data.setSummaryNum(data.getSummaryNum() + sum);
                    data.setReportType(fire.getReportType());
                    updateList.add(data);
                } else {
                    addList.add(YieldApproveSummary.builder()
                            .articleNo(fire.getArticleNo())
                            .processLibId(fire.getProcessLibId())
                            .processLibCode(fire.getProcessLibCode())
                            .processLibName(fire.getProcessLibName())
                            .lineCode(fire.getLineCode())
                            .lineName(fire.getLineName())
                            .lineId(fire.getLineId())
                            .summaryNum(sum)
                            .reportType(fire.getReportType())
                            .build());
                }
            }
        }

        if (CollUtil.isNotEmpty(addList)) {
            VOUtil.fillCreateList(addList);
            yieldApproveSummaryBiz.saveBatch(addList);
        }
        if (CollUtil.isNotEmpty(updateList)) {
            VOUtil.fillUpdateList(updateList);
            yieldApproveSummaryBiz.updateBatchById(updateList);
        }
    }

    /**
     * 回写到用户表汇总表
     *
     * @param list
     */
    private void handleUserSummary(List<YieldApprove> list) {
        List<YieldApproveUserSummary> addList = new ArrayList<>();
        List<YieldApproveUserSummary> updateList = new ArrayList<>();
        for (List<YieldApprove> value : list.stream().collect(Collectors
                //货号+人员+工序
                .groupingBy(s -> s.getArticleNo() + "-" + s.getProcessLibCode() + "-" + s.getUserId())).values()) {
            int sum = value.stream().mapToInt(YieldApprove::getPresentNum).sum();
            YieldApprove fire = value.get(0);
            YieldApproveUserSummary one = yieldApproveUserSummaryBiz.getOne(new LambdaQueryWrapper<YieldApproveUserSummary>()
                    .eq(YieldApproveUserSummary::getLineId, fire.getLineId())
                    .eq(YieldApproveUserSummary::getArticleNo, fire.getArticleNo())
                    .eq(YieldApproveUserSummary::getProcessLibCode, fire.getProcessLibCode())
                    .eq(YieldApproveUserSummary::getUserWorkCode, fire.getUserWorkCode())
                    .eq(YieldApproveUserSummary::getTenantId, fire.getTenantId())
                    .last("limit 1"));
            if (one == null) {
                one = YieldApproveUserSummary.builder()
                        .articleNo(fire.getArticleNo())
                        .processLibId(fire.getProcessLibId())
                        .processLibCode(fire.getProcessLibCode())
                        .processLibName(fire.getProcessLibName())
                        .lineId(fire.getLineId())
                        .lineCode(fire.getLineCode())
                        .lineName(fire.getLineName())
                        .summaryNum(sum)
                        .userWorkCode(fire.getUserWorkCode())
                        .userName(fire.getUserName())
                        .userId(fire.getUserId())
                        .reportType(fire.getReportType())
                        .build();
                one.setTenantId(fire.getTenantId());
                addList.add(one);
            } else {
                one.setSummaryNum(one.getSummaryNum() + sum);
                one.setReportType(fire.getReportType());
                updateList.add(one);
            }
        }

        if (CollUtil.isNotEmpty(addList)) {
            VOUtil.fillCreateList(addList);
            yieldApproveUserSummaryBiz.saveBatch(addList);
        }
        if (CollUtil.isNotEmpty(updateList)) {
            VOUtil.fillUpdateList(updateList);
            yieldApproveUserSummaryBiz.updateBatchById(updateList);
        }
    }

    /**
     * 更新吊挂产量上报数量
     *
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean updatePresentNum(YieldApprovePutVo modifyDto) {
        // 1.查询数据是否存在
        YieldApprove yieldApprove = yieldApproveBiz.queryById(modifyDto.getId());

        if (Optional.ofNullable(yieldApprove).isEmpty()) {
            throw new ServiceException("需要修改的信息不存在");
        }
        if (yieldApprove.getApproveStatus() > YieldApproveStatus.SUBMIT.getCode()) {
            throw new CheckedException("已审核，无法修改");
        }
        // 2.获取当前操作人信息
        LoginUser user = LoginHelper.getLoginUser();

        // 3.重新组装需要变更的数据
        yieldApprove.setPresentNum(modifyDto.getPresentNum());
        yieldApprove.setRenderTime(LocalDateTime.now());
        yieldApprove.setRenderUserId(user.getUserId());
        yieldApprove.setRenderUserName(user.getNickname());
        yieldApprove.setRemark(modifyDto.getRemark());

        // 4.更新产量上报信息
        return yieldApproveBiz.updateById(yieldApprove);
    }

    @Override
    public Object queryLineListAudit() {

        List<YieldApproveGetUndoneVo> undoneList = yieldApproveDao.getAuditList(LoginHelper.getLoginUser().getTenantId());
        for (YieldApproveGetUndoneVo data : undoneList) {
            data.setApproveStatusName(YieldApproveStatus.getNameByCode(data.getApproveStatus()));
        }
        return undoneList;
    }

    /**
     * 根据条件查询产量列表
     *
     * @param queryYieldApproveDto 查询条件
     * @return
     */
    @Override
    public PageInfo<YieldApproveViewDto> queryListAudit(YieldApproveQueryDto queryYieldApproveDto) {
        PageHelper.startPage(queryYieldApproveDto.getIndex(), queryYieldApproveDto.getSize());
        List<YieldApprove> yieldApproves = yieldApproveBiz.list(new LambdaQueryWrapper<YieldApprove>()
                .eq(YieldApprove::getLineId, queryYieldApproveDto.getLineId())
                .eq(YieldApprove::getPresentDate, queryYieldApproveDto.getPresentDate())
                .eq(YieldApprove::getApproveStatus, YieldApproveStatus.SUBMIT.getCode())
                .apply("present_num<>day_num")
                .orderByAsc(YieldApprove::getArticleNo, YieldApprove::getProcessLibCode));
        //无审核数据
        if (CollUtil.isEmpty(yieldApproves)) {
            return null;
        }

        List<YieldApproveViewDto> yieldApproveViewDtos = YieldApproveMapper.INSTANCE.entityList2ViewDtoList(yieldApproves);
        //处理数据
        initListResult(yieldApproveViewDtos);

        return new PageInfo<>(yieldApproveViewDtos);
    }

    @Override
    public void exportYieldApprove(YieldApproveQueryDto param, HttpServletResponse response) {

        initQuery(param);
        //查询数据
        List<YieldApprove> yieldApproves = yieldApproveBiz.queryList(param);
        if (CollUtil.isEmpty(yieldApproves)) {
            throw new CheckedException("无数据导出");
        }
        List<YieldApproveViewDto> dtoList = YieldApproveMapper.INSTANCE.entityList2ViewDtoList(yieldApproves);
        initListResult(dtoList);
        initWages(dtoList);
        List<YieldApproveExportVo> list = BeanUtil.copyToList(dtoList, YieldApproveExportVo.class);
        //导出数据
        ExcelUtil.exportExcel(list, "产量上报", YieldApproveExportVo.class, response);
    }

    /**
     * 初始化查询参数
     *
     * @param param 参数
     */
    private void initQuery(YieldApproveQueryDto param) {
        if (CommonStringUtils.isBlank(param.getLineId())
                && CollUtil.isEmpty(param.getPresentDates())
                && CollUtil.isEmpty(param.getCreateTimeList())) {
            throw new CheckedException("创建时间或报工时间或产线是必选");
        }

        // 报工时间
        if (CollUtil.isNotEmpty(param.getPresentDates())) {
            String startDayDate = param.getPresentDates().get(0);
            String endDayDate = param.getPresentDates().get(1);
            if (StrUtil.isNotBlank(startDayDate)) {
                param.setStartPresentDate(LocalDateTimeUtil.convertStringToYMD(startDayDate));
            }
            if (StrUtil.isNotBlank(endDayDate)) {
                param.setEndPresentDate(LocalDateTimeUtil.convertStringToYMD(endDayDate));
            }
        }
        // 创建时间
        if (CollUtil.isNotEmpty(param.getCreateTimeList())) {
            List<String> dayDates = param.getCreateTimeList();
            LocalDateTime startDateTime = LocalDateTimeUtil.convertStringToYMD(dayDates.get(0)).atStartOfDay();
            LocalDateTime endDateTime = LocalDateTimeUtil.convertStringToYMD(dayDates.get(1)).atStartOfDay();
            param.setStartCreateTime(LocalDateTimeUtil.getDayStart(startDateTime));
            param.setEndCreateTime(LocalDateTimeUtil.getDayEnd(endDateTime));
        }
    }


    /**
     * 吊挂产量上报
     *
     * @param yieldApproveQueryDto 查询参数
     * @param response             响应
     */
    @Override
    public void exportOutLineReport(YieldApproveQueryDto yieldApproveQueryDto, HttpServletResponse response) {
        initQuery(yieldApproveQueryDto);
        //查询数据
        List<YieldApprove> yieldApproves = yieldApproveBiz.queryList(yieldApproveQueryDto);
        if (CollUtil.isEmpty(yieldApproves)) {
            throw new CheckedException("无数据导出");
        }
        List<YieldApproveViewDto> dtoList = YieldApproveMapper.INSTANCE.entityList2ViewDtoList(yieldApproves);
        initListResult(dtoList);
        initWages(dtoList);
        List<YieldApproveOutLineExportVo> list = BeanUtil.copyToList(dtoList, YieldApproveOutLineExportVo.class);
        //导出数据
        ExcelUtil.exportExcel(list, "产量上报", YieldApproveOutLineExportVo.class, response);

    }
}
