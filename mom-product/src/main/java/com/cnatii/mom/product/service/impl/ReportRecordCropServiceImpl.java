package com.cnatii.mom.product.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.cnatii.mom.common.account.client.AccountDeptClient;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.domain.model.LoginUser;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.utils.CommonDateUtils;
import com.cnatii.mom.common.crop.client.InstructFormMarkerPropClient;
import com.cnatii.mom.common.crop.client.InstructFormPrintClient;
import com.cnatii.mom.common.crop.client.MatingKittingProgressClient;
import com.cnatii.mom.common.crop.dto.modify.MatingKittingProgressModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormMarkerPropQueryDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormPrintQueryDto;
import com.cnatii.mom.common.crop.dto.query.MatingKittingProgressQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormMarkerPropViewDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormPrintViewDto;
import com.cnatii.mom.common.crop.dto.view.MatingKittingProgressViewDto;
import com.cnatii.mom.common.data.client.DataWorkshopClient;
import com.cnatii.mom.common.data.dto.query.DataWorkshopQueryDto;
import com.cnatii.mom.common.data.dto.view.DataWorkshopViewDto;
import com.cnatii.mom.common.enums.crop.CropPrintType;
import com.cnatii.mom.common.enums.crop.InspectTypeEnum;
import com.cnatii.mom.common.enums.data.WorkshopCodeEnum;
import com.cnatii.mom.common.enums.hanger.RedisConstant;
import com.cnatii.mom.common.enums.hanger.YieldApproveStatus;
import com.cnatii.mom.common.enums.product.DefaultWorkShop;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.product.dto.add.ReportRecordCropAddDto;
import com.cnatii.mom.common.product.dto.add.ReportRecordCropWorkshopAuditAddDto;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.*;
import com.cnatii.mom.common.redis.utils.RedisUtils;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.ReportRecordCropMapper;
import com.cnatii.mom.product.service.ModelAnalysisProcessService;
import com.cnatii.mom.product.service.ReportRecordCropService;
import com.cnatii.mom.product.vo.input.ReportRecordBagPostVoV2;
import com.cnatii.mom.product.vo.input.ReportRecordCropPutVo;
import com.cnatii.mom.product.vo.input.ReportRecordForPCPostVo;
import com.cnatii.mom.product.vo.output.*;
import com.cnatii.mom.product.vo.query.ReportRecordCropQueryVo;
import com.cnatii.mom.product.vo.query.ReportRecordMoreQueryVoV2;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 配套线外报工记录表 服务实现类
 * </p>
 *
 * @author liyang
 * @since 2024-05-10
 */
@RequiredArgsConstructor
@Slf4j
@Service
public class ReportRecordCropServiceImpl implements ReportRecordCropService {

    private final ReportRecordCropBiz recordCropBiz;
    private final ModelAnalysisProcessService analysisProcessService;
    private final ModelDispatchBiz modelDispatchBiz;
    private final ModelColourGroupBiz modelColourGroupBiz;
    private final ModelBiz modelBiz;

    @Resource
    private AccountDeptClient accountDeptClient;
    @Resource
    private InstructFormPrintClient instructFormPrintClient;
    @Resource
    private AccountUserClient userClient;
    @Resource
    private DataWorkshopClient workshopClient;
    @Resource
    private BiweeklyPlanItemBiz biweeklyPlanItemBiz;

    @Resource
    private ReportRecordCropWorkshopAuditBiz recordCropWorkshopAuditBiz;

    @Resource
    private DataWorkshopClient dataWorkshopClient;

    @Resource
    private ModelAnalysisProcessBiz modelAnalysisProcessBiz;

    @Resource
    private InstructFormCropSortServiceImpl sortService;


    @Resource
    private ModelAnalysisDispatchBiz modelAnalysisDispatchBiz;

    @Resource
    private ModelAnalysisDispatchProcessBiz modelAnalysisDispatchProcessBiz;

    @Resource
    private ModelAnalysisDispatchProcessPersonBiz modelAnalysisDispatchProcessPersonBiz;

    @Resource
    private InstructFormMarkerPropClient instructFormMarkerPropClient;
    @Resource
    private InstructSettingOrderBiz instructSettingOrderBiz;
    @Resource
    private InstructFormCropSortBiz instructFormCropSortBiz;

    @Resource
    private MatingKittingProgressClient matingKittingProgressClient;

    @Override
    public List<InstructFormPrintViewDto> queryPrintList(ReportRecordQueryDto dto) {
        List<InstructFormPrintViewDto> printViewDtoList = instructFormPrintClient.queryList(InstructFormPrintQueryDto.builder().id(dto.getPrintId()).build());
        if (CollectionUtil.isEmpty(printViewDtoList)) {
            throw new ServiceException("不存在的包id");
        }
        InstructFormPrintViewDto printViewDto = printViewDtoList.get(0);
        if (CropPrintType.MAX.getValue().equals(printViewDto.getPrintType())) {
            throw new ServiceException("大包码不支持报工");
        }
        // 1 该包次的款式所有的工序
        List<ModelAnalysisProcessViewDto> list = analysisProcessService.queryAudited(ModelAnalysisProcessQueryDto.builder().eqModelId(printViewDto.getModelId()).articleNo(printViewDto.getArticleNo()).neWorkshopName("吊挂").build());
        if (CollectionUtil.isEmpty(list)) {
            throw new ServiceException("该包次的款式暂未配置工序");
        }
        Set<String> processIdSet = list.stream().map(ModelAnalysisProcessViewDto::getProcessId).collect(Collectors.toSet());

        // 2 这个包次的同批次包的 所有报工的记录
        String bagUnique = printViewDto.getInstructFormId() + "," + printViewDto.getBedNumber() + "," + printViewDto.getNextId() + "," + printViewDto.getModelPartId();
        List<ReportRecordCrop> recordList = recordCropBiz.queryList(ReportRecordCropQueryDto.builder().modelId(printViewDto.getModelId()).eqArticleNo(printViewDto.getArticleNo()).eqBagUnique(bagUnique).reportType(InspectTypeEnum.CROP_LINE_OUT.getCode()).build());
        Map<String, Set<String>> printIdMap = recordList.stream().collect(Collectors.groupingBy(ReportRecordCrop::getPrintId, Collectors.mapping(ReportRecordCrop::getProcessLibId, Collectors.toSet())));

        // 3 已经报了所有工序的 小包id
        List<String> filterPrintIdList = printIdMap.keySet().stream().filter(i -> processIdSet.equals(printIdMap.get(i))).toList();
        InstructFormPrintQueryDto printQueryDto = InstructFormPrintQueryDto.builder().instructFormId(printViewDto.getInstructFormId()).bedNumber(printViewDto.getBedNumber()).nextId(printViewDto.getNextId()).modelPartId(printViewDto.getModelPartId()).neIdList(filterPrintIdList).printType(printViewDto.getPrintType()).build();
        return instructFormPrintClient.queryList(printQueryDto);
    }

    @Override
    public List<BaoGongGetVo> queryProcessList(ReportRecordMoreQueryVoV2 vo) {
        List<InstructFormPrintViewDto> printViewDtoList = instructFormPrintClient.queryList(InstructFormPrintQueryDto.builder().idList(vo.getBagIdList()).build());
        if (CollectionUtil.isEmpty(printViewDtoList)) {
            throw new ServiceException("不存在的包id");
        }
        printViewDtoList.forEach(i -> {
            if (CropPrintType.MAX.getValue().equals(i.getPrintType())) {
                throw new ServiceException("大包码不支持报工");
            }
        });
        List<String> printIdList = printViewDtoList.stream().map(InstructFormPrintViewDto::getId).toList();
        InstructFormPrintViewDto printViewDto = printViewDtoList.get(0);
        // 1 该包次的款式所有的工序
        List<ModelAnalysisProcessViewDto> list = analysisProcessService.queryAudited(ModelAnalysisProcessQueryDto.builder().eqModelId(printViewDto.getModelId()).articleNo(printViewDto.getArticleNo()).neWorkshopName(DefaultWorkShop.DG.getName()).build());
        if (CollectionUtil.isEmpty(list)) {
            throw new ServiceException("该包次的款式暂未配置工序");
        }
        //重新获取当前顺序号下的所有菲票
        List<InstructFormPrintViewDto> allPrintList = instructFormPrintClient.queryList(InstructFormPrintQueryDto.builder().modelId(printViewDto.getModelId()).eqArticleNo(printViewDto.getArticleNo()).nextId(printViewDto.getNextId()).build());
        //计算菲票总数量
        int maxSum = 0;
        Map<String, List<InstructFormPrintViewDto>> printMap = allPrintList.stream().collect(Collectors.groupingBy(InstructFormPrintViewDto::getModelPartId));
        if (CollUtil.isNotEmpty(printMap)) {
            //获取任意一个键值对,获取分组后的List,然后计算顺序号总数(因为数量统计只到顺序号级别，考虑到多裁片，因此用裁片分组，然后任取其一)
            Map.Entry<String, List<InstructFormPrintViewDto>> next = printMap.entrySet().iterator().next();
            maxSum = next.getValue().stream().mapToInt(InstructFormPrintViewDto::getNumber).sum();
        }
        Set<String> processIdSet = new HashSet<>();
        Map<String, String> processIdCodeMap = new HashMap<>();
        Map<String, String> processIdNameMap = new HashMap<>();
        Map<String, String> processIdWorkShopMap = new HashMap<>();
        List<String> workshopIds = new ArrayList<>();
        list.forEach(i -> {
            processIdSet.add(i.getProcessId());
            processIdCodeMap.put(i.getProcessId(), i.getProcessCode());
            processIdNameMap.put(i.getProcessId(), i.getProcessName());
            processIdWorkShopMap.put(i.getProcessId(), i.getWorkshop());
            workshopIds.add(i.getWorkshop());
        });
        List<DataWorkshopViewDto> workshopList = workshopClient.queryList(DataWorkshopQueryDto.builder().idList(workshopIds).build());
        if (CollectionUtil.isEmpty(workshopList)) {
            throw new ServiceException("工序编排里的工序没有工段id");
        }
        // all workshop map
        Map<String, DataWorkshopViewDto> workshopMap = workshopList.stream().collect(Collectors.toMap(DataWorkshopViewDto::getId, Function.identity()));

        List<ReportRecordCrop> recordList = recordCropBiz.queryList(ReportRecordCropQueryDto.builder().printIdList(printIdList).reportType(InspectTypeEnum.CROP_LINE_OUT.getCode()).build());
        Map<String, List<String>> printIdMap = recordList.stream().collect(Collectors.groupingBy(ReportRecordCrop::getPrintId, Collectors.mapping(ReportRecordCrop::getProcessLibId, Collectors.toList())));

        // 所有没有报工的工序
        Set<String> resultProcessSet = new HashSet<>();
        for (String printId : printIdList) {
            if (!printIdMap.containsKey(printId)) {
                resultProcessSet.addAll(processIdSet);
                break;
            }
            List<String> reportRecordCropList = printIdMap.get(printId);
            processIdSet.forEach(i -> {
                if (!reportRecordCropList.contains(i)) {
                    resultProcessSet.add(i);
                }
            });
        }
        if (CollectionUtil.isEmpty(resultProcessSet)) {
            throw new ServiceException("所有工序都已经报工");
        }

        int finalMaxSum = maxSum;
        List<BaoGongGetVo.ProcessInfo> processInfoList = resultProcessSet.stream().map(i -> {
            BaoGongGetVo.ProcessInfo processInfo = new BaoGongGetVo.ProcessInfo();
            processInfo.setProcessLibId(i);
            processInfo.setProcessLibCode(processIdCodeMap.getOrDefault(i, "未知工序"));
            processInfo.setProcessLibName(processIdNameMap.getOrDefault(i, "未知工序"));
            processInfo.setWorkshopId(processIdWorkShopMap.get(i));
            processInfo.setNumber(finalMaxSum);
            return processInfo;
        }).toList();

        // 4. 查出这个包指派给这个人的所有工序
        List<ModelDispatch> dispatchList = modelDispatchBiz.queryList(ModelDispatchQueryDto.builder().userIds(vo.getUserId()).eqModelId(printViewDto.getModelId()).build());
        List<String> userProcessIdList = dispatchList.stream().map(ModelDispatch::getProcessLibId).toList();

        List<BaoGongGetVo> resultList = new ArrayList<>();
        List<BaoGongGetVo.ProcessInfo> l = processInfoList.stream().filter(i -> userProcessIdList.contains(i.getProcessLibId())).toList();
        BaoGongGetVo zpgw = new BaoGongGetVo();
        zpgw.setProcessInfoList(l);
        zpgw.setWorkshopId("zpgw");
        zpgw.setWorkshopCode("zpgw");
        zpgw.setWorkshopName("指派给我");
        resultList.add(zpgw);
        // 根据工段信息 分组
        List<String> workshopIdList = processInfoList.stream().map(BaoGongGetVo.ProcessInfo::getWorkshopId).distinct().toList();
        workshopIdList.forEach(i -> {
            List<BaoGongGetVo.ProcessInfo> list1 = processInfoList.stream().filter(j -> i.equals(j.getWorkshopId())).toList();
            if (CollectionUtil.isNotEmpty(list1)) {
                BaoGongGetVo vo1 = new BaoGongGetVo();
                vo1.setProcessInfoList(list1);
                vo1.setWorkshopId(i);
                DataWorkshopViewDto workshopViewDto = workshopMap.getOrDefault(i, new DataWorkshopViewDto());
                vo1.setWorkshopCode(workshopViewDto.getCode());
                vo1.setWorkshopName(workshopViewDto.getName());
                resultList.add(vo1);
            }
        });
        return resultList;
    }


    @Transactional(rollbackFor = Exception.class)
    @Override
    public Boolean add(ReportRecordBagPostVoV2 vo) {
        //获取相关菲票的信息
        List<InstructFormPrintViewDto> printViewDtoList = instructFormPrintClient.queryList(InstructFormPrintQueryDto.builder().idList(vo.getBagIdList()).build());
        if (CollectionUtil.isEmpty(printViewDtoList)) {
            throw new ServiceException("不存在的包id");
        }
        // (同安)APP-配套线外报工-报工提交
        if (StrUtil.isNotBlank(printViewDtoList.get(0).getCropInstructFormMarkerPropId())) {
            return this.taCreate(printViewDtoList, vo);
        }
        // 获取工序详情
        List<String> processList = vo.getProcessInfoList().stream().map(ReportRecordBagPostVoV2.ProcessInfo::getProcessLibId).toList();
        // 取出工序的详细数据
        InstructFormPrintViewDto printViewDto = printViewDtoList.get(0);
        List<ModelAnalysisProcessViewDto> list = analysisProcessService.queryAudited(ModelAnalysisProcessQueryDto.builder().eqModelId(printViewDto.getModelId()).articleNo(printViewDto.getArticleNo()).processIdList(processList).build());
        if (CollectionUtil.isEmpty(list)) {
            throw new ServiceException("该包次的款式暂未配置工序");
        }
        // 获取当前新增报工数据 工序id:报工数量
        Map<String, Integer> newReportMap = vo.getProcessInfoList().stream().collect(Collectors.toMap(ReportRecordBagPostVoV2.ProcessInfo::getProcessLibId, info -> Optional.ofNullable(info.getNumber()).orElse(0) // 设置默认值为 0
        ));
        //检查超报等情况
        checkData(vo, printViewDtoList);
        List<ReportRecordCropAddDto> addReportRecordDtoList = new ArrayList<>();
        // 支持重复报工：不管有没有报过，都添加新的报工记录
        LoginUser loginUser = LoginHelper.getLoginUser();
        assert loginUser != null;
        printViewDtoList.forEach(i -> {
            list.forEach(j -> {
                ReportRecordCropAddDto dto = this.buildReportRecordAddDto(j, i, null, loginUser);
                Integer userCount = newReportMap.getOrDefault(j.getProcessId(), 0);
                dto.setReportCount(userCount); // 设置用户报工数量
                addReportRecordDtoList.add(dto);
            });
        });

        if (CollectionUtil.isEmpty(addReportRecordDtoList)) {
            throw new ServiceException("没有可报工的工序");
        }
        return recordCropBiz.batchAdd(addReportRecordDtoList);
    }

    private void checkData(ReportRecordBagPostVoV2 vo, List<InstructFormPrintViewDto> printViewDtoList) {
        printViewDtoList.forEach(i -> {
            if (CropPrintType.MAX.getValue().equals(i.getPrintType())) {
                throw new ServiceException("大包码不支持报工");
            }
        });
        // 校验重复工序
        List<String> errorMessage = vo.getProcessInfoList().stream().collect(Collectors.groupingBy(ReportRecordBagPostVoV2.ProcessInfo::getProcessLibId)).values().stream().filter(list -> list.size() > 1).map(list -> list.stream().map(ReportRecordBagPostVoV2.ProcessInfo::getProcessLibName).collect(Collectors.joining(",")) + "工序主键一致").collect(Collectors.toList());
        if (!errorMessage.isEmpty()) {
            throw new CheckedException("以下" + errorMessage.size() + "对工序存在工序主键一致问题 " + String.join(",", errorMessage) + " 数据存在异常，请与后台联系");
        }
        InstructFormPrintViewDto printViewDto = printViewDtoList.get(0);
        List<ReportRecordCrop> reportList = recordCropBiz.queryList(ReportRecordCropQueryDto.builder().eqModelId(printViewDto.getModelId()).eqArticleNo(printViewDto.getArticleNo()).printNextId(printViewDto.getNextId()).reportType(InspectTypeEnum.CROP_LINE_OUT.getCode()).build());
        // 获取可报工最大数量
        int maxSum = 0;
        List<InstructFormCropSortViewDto> cropSortList = sortService.queryList(InstructFormCropSortQueryDto.builder().modelId(printViewDto.getModelId()).eqArticleNo(printViewDto.getArticleNo()).serialNumber(printViewDto.getNextId()).build());
        if (CollUtil.isNotEmpty(cropSortList)) {
            maxSum = cropSortList.stream().mapToInt(InstructFormCropSortViewDto::getQuality).sum();
        }

        // 只保留当前勾选工序的已有报工数据
        Set<String> processIdSet = vo.getProcessInfoList().stream().map(ReportRecordBagPostVoV2.ProcessInfo::getProcessLibId).collect(Collectors.toSet());
        Map<String, Integer> existingReportedMap = reportList.stream().filter(r -> processIdSet.contains(r.getProcessLibId())).collect(Collectors.groupingBy(ReportRecordCrop::getProcessLibId, Collectors.summingInt(ReportRecordCrop::getReportCount)));

        // 校验报工数量和超限
        String currentUser = LoginHelper.getNickname();
        Map<String, List<ReportRecordCrop>> processReportMap = reportList.stream().filter(r -> processIdSet.contains(r.getProcessLibId())).collect(Collectors.groupingBy(ReportRecordCrop::getProcessLibId));
        List<String> errorMsg = new ArrayList<>();
        List<String> fullProcessMsgs = new ArrayList<>();

        for (ReportRecordBagPostVoV2.ProcessInfo info : vo.getProcessInfoList()) {
            Integer number = info.getNumber();
            if (number == null || number < 0) {
                throw new ServiceException("工序[" + info.getProcessLibName() + "]报工数量无效");
            }
            String processId = info.getProcessLibId();
            int alreadyReported = existingReportedMap.getOrDefault(processId, 0);

            // 按用户统计历史报工
            Map<String, Integer> historyUserTotalMap = new HashMap<>();
            List<ReportRecordCrop> records = processReportMap.getOrDefault(processId, Collections.emptyList());
            for (ReportRecordCrop record : records) {
                historyUserTotalMap.merge(record.getUserName(), record.getReportCount(), Integer::sum);
            }
            int currentUserNewCount = number;
            Map<String, Integer> totalUserMap = new HashMap<>(historyUserTotalMap);
            totalUserMap.put(currentUser, historyUserTotalMap.getOrDefault(currentUser, 0) + currentUserNewCount);

            int totalReported = totalUserMap.values().stream().mapToInt(Integer::intValue).sum();
            int availableReportCount = maxSum - alreadyReported;

            if (totalReported > maxSum) {
                StringBuilder detail = new StringBuilder();
                historyUserTotalMap.forEach((user, count) -> {
                    detail.append("\n     ").append(info.getProcessLibName()).append("*").append(count).append(" ").append(user).append(" ");
                });
                String warningMsg = String.format("报工数量大于菲票允许最大数量，请检阅：\n" + "工序名称：%s\n" + "菲票最大报工数：%d\n" + "历史已报工数：%d\n" + "当前用户新增：%d\n" + "可报工数：%d\n" + "当前报工详情（仅历史）：%s", info.getProcessLibName(), maxSum, alreadyReported, currentUserNewCount, availableReportCount, detail.toString());
                errorMsg.add(warningMsg);
            } else if (number == 0) {
                StringBuilder detail = new StringBuilder();
                historyUserTotalMap.forEach((user, count) -> {
                    detail.append("\n     ").append(info.getProcessLibName()).append("*").append(count).append(" ").append(user).append(" ");
                });
                fullProcessMsgs.add(detail.toString());
            }
        }

        if (!errorMsg.isEmpty()) {
            throw new ServiceException(String.join("", errorMsg));
        }
        if (!fullProcessMsgs.isEmpty()) {
            throw new ServiceException("该工序已报完，请检阅：" + String.join("", fullProcessMsgs));
        }
    }


    /**
     * (同安)APP-配套线外报工-报工提交
     *
     * @param vo
     * @return
     */
    @Transactional(rollbackFor = Exception.class)
    public Boolean taCreate(List<InstructFormPrintViewDto> printViewDtoList, ReportRecordBagPostVoV2 vo) {

        //多色合裁配套报工，需要指定对应的货号(特殊处理一下)
        String articleNo = vo.getProcessInfoList().get(0).getArticleNo();
        if (StrUtil.isNotBlank(articleNo)){
            printViewDtoList.forEach(f -> {
                f.setArticleNo(articleNo);
            });
        }

        //校验重复工序、校验工序数量
        checkRepeatProcess(vo);
        // 取任意一个菲票用于后续查询
        InstructFormPrintViewDto printViewDto = printViewDtoList.iterator().next();

        String cropInstructFormMarkerPropId = printViewDto.getCropInstructFormMarkerPropId();
        if (StrUtil.isBlank(cropInstructFormMarkerPropId)) {
            //一般不需要校验，防止出问题还是扫一下
            throw new ServiceException("菲票没有绑定裁剪任务单");
        }
        //查询裁剪指令单
        List<InstructFormMarkerPropViewDto> formMarkerPropViewDtos = instructFormMarkerPropClient.queryList(InstructFormMarkerPropQueryDto.builder().id(cropInstructFormMarkerPropId).build());
        if (CollUtil.isEmpty(formMarkerPropViewDtos)) {
            throw new ServiceException("菲票绑定裁剪指令单不存在");
        }
        InstructFormMarkerPropViewDto formMarkerPropViewDto = formMarkerPropViewDtos.get(0);
        //查询裁剪指令单订单数量
        List<InstructSettingOrder> instructSettingOrders = instructSettingOrderBiz.queryList(InstructSettingOrderQueryDto.builder()
                .productInstructCropId(formMarkerPropViewDto.getProductInstructCropId())
                .measures(printViewDto.getMeasures())
                .articleNo(printViewDto.getArticleNo())
                .build());
        if (CollUtil.isEmpty(instructSettingOrders)) {
            throw new ServiceException("裁剪指令单订单数量不存在");
        }
        // 获取裁剪指令单尺码订单数量(最大报工数)
        int maxSum = instructSettingOrders.stream().mapToInt(InstructSettingOrder::getSumNum).sum();


        //查询当前款式+裁剪指令单+尺码 下的所有报工数据
        List<ReportRecordCrop> reportList = recordCropBiz.queryList(ReportRecordCropQueryDto.builder()
                .eqArticleNo(printViewDto.getArticleNo())
                .measures(printViewDto.getMeasures())
                .productInstructCropId(formMarkerPropViewDto.getProductInstructCropId()).reportType(InspectTypeEnum.CROP_LINE_OUT.getCode()).build());
        //对当前勾选工序进行校验，获取当前勾选工序
        List<String> reportProcessList = vo.getProcessInfoList().stream().map(ReportRecordBagPostVoV2.ProcessInfo::getProcessLibId).toList();
        // 只保留当前勾选工序的已有报工数据
        Map<String, Integer> existingReportedMap = reportList.stream().filter(r -> reportProcessList.contains(r.getProcessLibId())) // 仅筛选当前勾选的工序
                .collect(Collectors.groupingBy(ReportRecordCrop::getProcessLibId, Collectors.summingInt(ReportRecordCrop::getReportCount)));

        // 获取当前新增报工数据
        Map<String, Integer> newReportMap = vo.getProcessInfoList().stream().collect(Collectors.toMap(ReportRecordBagPostVoV2.ProcessInfo::getProcessLibId, info -> Optional.ofNullable(info.getNumber()).orElse(0) // 设置默认值为 0
        ));
        // 报工工序 map
        Map<String, String> submitMap = vo.getProcessInfoList().stream().collect(Collectors.toMap(ReportRecordBagPostVoV2.ProcessInfo::getProcessLibId, ReportRecordBagPostVoV2.ProcessInfo::getProcessLibName));

        // 校验是否超限
        List<String> errorMsg = new ArrayList<>();
        for (String processId : reportProcessList) {
            String processName = submitMap.getOrDefault(processId, "未知工序");
            //历史已报工数量
            int alreadyReported = existingReportedMap.getOrDefault(processId, 0);
            //最新提交报工数量
            int currentToNewReportCount = newReportMap.getOrDefault(processId, 0);
            // 计算可报工数
            int availableReportCount = maxSum - alreadyReported;
            // 判断是否超出总数量（含已有报工量 + 本次新增 > 裁剪指令单该尺码数量）
            if (alreadyReported + currentToNewReportCount > maxSum) {
                String warningMsg = String.format("报工数量大于菲票允许最大数量，请检阅：\n" + "工序名称：%s\n" + "菲票最大报工数：%d\n" + "历史已报工数：%d\n" + "当前用户新增：%d\n" + "可报工数：%s", processName, maxSum, alreadyReported, currentToNewReportCount, availableReportCount);
                errorMsg.add(warningMsg);
            }
        }
        if (!errorMsg.isEmpty()) {
            String warningMsg = String.join("", errorMsg);
            throw new ServiceException(warningMsg);
        }

        // 2. step1 data compare with this user submit process
        // 获取工序详情
        Map<String, ReportRecordBagPostVoV2.ProcessInfo> processInfoMap = vo.getProcessInfoList().stream().collect(Collectors.toMap(ReportRecordBagPostVoV2.ProcessInfo::getProcessLibId, Function.identity(), (v1, v2) -> v2));
        List<String> processList = processInfoMap.keySet().stream().toList();


        //查询工序
        List<ModelAnalysisDispatch> modelAnalysisDispatchList = modelAnalysisDispatchBiz.queryList(ModelAnalysisDispatchQueryDto.builder().modelId(printViewDto.getModelId()).articleNo(printViewDto.getArticleNo()).dispatchType(false).build());

        // 取出工序的详细数据
        ModelAnalysisDispatchProcessQueryDto processQueryDto = ModelAnalysisDispatchProcessQueryDto.builder().build();
        processQueryDto.setDispatchIdList(modelAnalysisDispatchList.stream().map(ModelAnalysisDispatch::getId).toList());
        processQueryDto.setProcessIdList(processList);
        List<ModelAnalysisDispatchProcess> dispatchProcesses = modelAnalysisDispatchProcessBiz.queryList(processQueryDto);
        if (CollectionUtil.isEmpty(dispatchProcesses)) {
            throw new ServiceException("该包次的款式暂未配置工序");
        }

        // build ReportRecordAddDto
        List<ReportRecordCropAddDto> addReportRecordDtoList = new ArrayList<>();
        LoginUser loginUser = LoginHelper.getLoginUser();
        // 支持重复报工：不管有没有报过，都添加新的报工记录
        printViewDtoList.forEach(formPrintViewDto -> {
            dispatchProcesses.forEach(dispatchProcess -> {
                ModelAnalysisProcessViewDto modelAnalysisProcessViewDto = ModelAnalysisProcessViewDto.builder().processId(dispatchProcess.getProcessId()).processCode(dispatchProcess.getProcessCode()).processName(dispatchProcess.getProcessName()).workshop(dispatchProcess.getWorkshopId()).workshopNo(dispatchProcess.getWorkshopCode()).workshopName(dispatchProcess.getWorkshopName()).build();
                ReportRecordCropAddDto dto = this.buildReportRecordAddDto(modelAnalysisProcessViewDto, formPrintViewDto, formMarkerPropViewDto, loginUser);
                Integer userCount = newReportMap.getOrDefault(dispatchProcess.getProcessId(), 0);
                //为零不添加报工
                if (userCount != 0) {
                    dto.setReportCount(userCount); // 设置用户指定数量
                    addReportRecordDtoList.add(dto);
                }
            });
        });

        if (CollectionUtil.isEmpty(addReportRecordDtoList)) {
            throw new ServiceException("没有可报工的工序");
        }

        return recordCropBiz.batchAdd(addReportRecordDtoList);
    }

    private static void checkRepeatProcess(ReportRecordBagPostVoV2 vo) {
        // 校验：是否勾选了重复的工序
        List<String> errorMessage = new ArrayList<>();
        if (CollUtil.isNotEmpty(vo.getProcessInfoList())) {
            vo.getProcessInfoList().stream().collect(Collectors.groupingBy(ReportRecordBagPostVoV2.ProcessInfo::getProcessLibId)).forEach((tmpProcessLibId, tmpList) -> {
                if (CollUtil.isNotEmpty(tmpList) && tmpList.size() > 1) {
                    errorMessage.add(tmpList.stream().map(ReportRecordBagPostVoV2.ProcessInfo::getProcessLibName).collect(Collectors.joining(",")) + "工序主键一致");
                }
            });
        }
        if (CollUtil.isNotEmpty(errorMessage)) {
            throw new CheckedException("以下" + errorMessage.size() + "对工序存在工序主键一致问题 " + String.join(",", errorMessage) + " 数据存在异常，请与后台联系");
        }

        // 校验 number 是否有效
        vo.getProcessInfoList().forEach(info -> {
            if (info.getNumber() == null || info.getNumber() < 0) {
                throw new ServiceException("报工数量无效，请检查输入");
            }
        });
    }


    @Override
    public PageInfo<ReportRecordPTGetVo> queryPage(ReportRecordCropQueryDto queryDto) {
        queryDto.setReportType(InspectTypeEnum.CROP_LINE_OUT.getCode());
        //获取一级分页数据
        PageInfo<ReportRecordCropViewDto> info = recordCropBiz.queryPageGroupOne(queryDto);
        PageInfo<ReportRecordPTGetVo> result = new PageInfo<>();
        if (CollUtil.isEmpty(info.getList())) {
            return result;
        }
        BeanUtils.copyProperties(info, result);
        List<ReportRecordCropViewDto> list = info.getList();
        List<ReportRecordPTGetVo> voList = new ArrayList<>();
        //获取二级，三级数据的键值对
        List<String> articleNoList = list.stream().map(ReportRecordCropViewDto::getArticleNo).distinct().toList();
        ReportRecordCropQueryDto secondQueryDto = ReportRecordCropQueryDto.builder().articleNoList(articleNoList).reportType(InspectTypeEnum.CROP_LINE_OUT.getCode()).userId(queryDto.getUserId()).startReportDate(queryDto.getStartReportDate()).endReportDate(queryDto.getEndReportDate()).processLibName(queryDto.getProcessLibName()).printNextId(queryDto.getPrintNextId()).build();
        List<ReportRecordCrop> reportRecordCrops = recordCropBiz.queryCountByProcessAndNextId(secondQueryDto);
        Map<String, List<ReportRecordCrop>> secondMap = null;
        if (CollUtil.isNotEmpty(reportRecordCrops)) {
            secondMap = reportRecordCrops.stream().collect(Collectors.groupingBy(ReportRecordCrop::getArticleNo));
        }

        Map<String, List<ReportRecordCrop>> finalSecondMap = secondMap;
        list.forEach(i -> {
            //写入一级数据
            ReportRecordPTGetVo vo = ReportRecordPTGetVo.builder().articleNo(i.getArticleNo()).totalCount(i.getReportCount()).build();
            List<ReportRecordCropGetVo> secondList = new ArrayList<>();
            if (CollUtil.isNotEmpty(finalSecondMap) && finalSecondMap.containsKey(i.getArticleNo())) {
                List<ReportRecordCrop> tmpSecond = finalSecondMap.get(i.getArticleNo());
                //二级数据
                tmpSecond.stream().collect(Collectors.groupingBy(ReportRecordCrop::getProcessLibCode)).forEach((processCode, tmpList) -> {
                    ReportRecordCropGetVo secondVo = new ReportRecordCropGetVo();
                    secondVo.setProcessLibCode(processCode);
                    secondVo.setProcessLibName(tmpList.get(0).getProcessLibName());
                    secondVo.setColourDetails(tmpList.get(0).getColourDetails());
                    secondVo.setReportCount(tmpList.stream().mapToInt(ReportRecordCrop::getReportCount).sum());
                    List<ReportRecordCropGetVo> thirdList = new ArrayList<>();
                    //三级数据
                    tmpList.stream().peek(p -> p.setPrintNextId(p.getPrintNextId() == null ? 0 : p.getPrintNextId())).collect(Collectors.groupingBy(ReportRecordCrop::getPrintNextId)).forEach((nextId, tmpThirdList) -> {
                        ReportRecordCropGetVo thirdVo = new ReportRecordCropGetVo();
                        thirdVo.setProcessLibCode(processCode);
                        thirdVo.setPrintNextId(nextId);
                        thirdVo.setReportCount(tmpThirdList.stream().mapToInt(ReportRecordCrop::getReportCount).sum());
                        thirdVo.setReportDate(tmpThirdList.stream().sorted(Comparator.comparing(ReportRecordCrop::getReportDate).reversed()).map(ReportRecordCrop::getReportDate).findFirst().orElse(null));
                        thirdList.add(thirdVo);
                    });
                    secondVo.setThirdList(thirdList);
                    secondList.add(secondVo);
                });
                vo.setSecondList(secondList);
                voList.add(vo);
            }
        });
        result.setList(voList);
        return result;
    }

    @Override
    public PageInfo<ReportRecordCropViewDto> queryReportRecordPage(ReportRecordCropQueryDto cropQueryDto) {

        //查询条件初始化
        queryDtoInit(cropQueryDto);

        PageInfo<ReportRecordCropViewDto> info = recordCropBiz.queryReportRecordCropPage(cropQueryDto);
        if (info == null) {
            return null;
        }
        List<ReportRecordCropViewDto> list = info.getList();
        List<String> deptIdList = list.stream().map(ReportRecordCropViewDto::getDeptId).distinct().toList();
        List<AccountDeptViewDto> deptList = accountDeptClient.getAll(AccountDeptQueryDto.builder().idList(deptIdList).build());
        Map<String, String> deptMap = deptList.stream().collect(Collectors.toMap(AccountDeptViewDto::getId, AccountDeptViewDto::getName));
        for (ReportRecordCropViewDto i : list) {
            i.setLineName(deptMap.getOrDefault(i.getDeptId(), ""));
            //如果是同步过的，也需要审核通过
            i.setAuditStatusName(i.getAuditStatus().equals(YieldApproveStatus.INIT.getCode()) ? "待审核" : "审核通过");
            if (StrUtil.isNotBlank(i.getProductInstructCropId())) {
                i.setAuditStatusName(YieldApproveStatus.getNameByCode(i.getAuditStatus()));
                if (i.getAuditStatus().equals(YieldApproveStatus.END.getCode())) {
                    i.setAuditStatusName("审核通过");
                }else if (i.getAuditStatus().equals(YieldApproveStatus.INIT.getCode())){
                    i.setAuditStatusName("待审核");
                }
                //待审核按钮状态设置 0-可操作，1-已审核不可操作
                i.setBtnsStatus(1);
                if (i.getAuditStatus().equals(YieldApproveStatus.SUBMIT.getCode())) {
                    i.setBtnsStatus(0);
                }
            }
        }
        info.setList(list);
        return info;
    }

    private static void queryDtoInit(ReportRecordCropQueryDto cropQueryDto) {
        if (CollUtil.isNotEmpty(cropQueryDto.getReportDateList())) {
            cropQueryDto.setStartReportDate(cropQueryDto.getReportDateList().get(0));
            cropQueryDto.setEndReportDate(cropQueryDto.getReportDateList().get(1));
        }
        cropQueryDto.setSortColumn("+processLibId,+userId,+printNextId,+printId, -id");
        if (cropQueryDto.getAuditQueryType() != null && cropQueryDto.getAuditQueryType() == 2) {
            cropQueryDto.setNeAuditStatus(YieldApproveStatus.INIT.getCode());
        }
        if (StrUtil.isNotBlank(cropQueryDto.getWorkNo())) {
            cropQueryDto.setLikeWorkNo(cropQueryDto.getWorkNo().trim());
        }
        if (StrUtil.isNotBlank(cropQueryDto.getUserName())) {
            cropQueryDto.setLikeUserName(cropQueryDto.getUserName().trim());
        }
    }

    @Override
    public Boolean addBGForPC(ReportRecordForPCPostVo vo) {
        ReportRecordCrop recordCrop = recordCropBiz.queryById(vo.getId());
        if (Objects.isNull(recordCrop)) {
            throw new ServiceException("报工记录不存在");
        }
        AccountUserViewDto userViewDto = userClient.getUserById(vo.getUserId());
        if (Objects.isNull(userViewDto)) {
            throw new ServiceException("用户不存在");
        }
        ModelAnalysisProcess process = modelAnalysisProcessBiz.queryByModel(ModelAnalysisProcessQueryDto.builder().eqProcessCode(vo.getProcessLibCode()).eqProcessName(vo.getProcessLibName()).build());
        if (Objects.isNull(process)) {
            throw new ServiceException("工序名与工序编码不存在工序分析中，请确认是否输入正确");
        }
        ReportRecordCropAddDto dto = new ReportRecordCropAddDto();
        BeanUtils.copyProperties(recordCrop, dto);
        dto.setProcessLibCode(vo.getProcessLibCode());
        dto.setProcessLibName(vo.getProcessLibName());
        dto.setReportCount(vo.getReportCount());
        dto.setReportDate(vo.getReportDate());
        dto.setUserId(userViewDto.getId());
        dto.setWorkNo(userViewDto.getWorkNo());
        dto.setUserName(userViewDto.getName());
        dto.setDeptId(userViewDto.getDeptId());
        dto.setCreator(null);
        dto.setCreateName(null);
        dto.setUpdater(null);
        dto.setUpdateName(null);
        dto.setUpdateTime(null);
        return recordCropBiz.add(dto);
    }

    @Override
    public void queryReportRecordPageExport(ReportRecordCropQueryDto cropQueryDto, HttpServletResponse response) {
        if (CollectionUtil.isEmpty(cropQueryDto.getWorkshopIdList())) {
            throw new CheckedException("工段不能为空");
        }
        if (CollUtil.isNotEmpty(cropQueryDto.getReportDateList())) {
            cropQueryDto.setStartReportDate(cropQueryDto.getReportDateList().get(0));
            cropQueryDto.setEndReportDate(cropQueryDto.getReportDateList().get(1));
        }
        cropQueryDto.setSortColumn("+processLibId,+userId,+printNextId,+printId,-id");
        List<ReportRecordCrop> list = recordCropBiz.queryList(cropQueryDto);
        if (CollUtil.isEmpty(list)) {
            throw new CheckedException("无数据，无法导出");
        }
        List<String> deptIdList = list.stream().map(ReportRecordCrop::getDeptId).distinct().toList();
        List<AccountDeptViewDto> deptList = accountDeptClient.getAll(AccountDeptQueryDto.builder().idList(deptIdList).build());
        Map<String, String> deptMap = deptList.stream().collect(Collectors.toMap(AccountDeptViewDto::getId, AccountDeptViewDto::getName));
        List<ReportRecordCropGetVo> result = ReportRecordCropMapper.INSTANCE.entityList2VoList(list);
        for (ReportRecordCropGetVo i : result) {
            i.setLineName(deptMap.getOrDefault(i.getDeptId(), ""));
            i.setAuditStatusName(i.getAuditStatus().equals(YieldApproveStatus.INIT.getCode()) ? "待审核" : "审核通过");
        }
        ExcelUtil.exportExcel(result, "ReportRecordCrop", ReportRecordCropGetVo.class, response);
    }

    /**
     * 配套生产报工审核列表(查询领裁顺序号)
     *
     * @param params
     * @return 返回数据
     */
    @Override
    public RestResult<List<JSONObject>> cropProduceToExamine(String params) {
        //解析请求数据
            JSONObject parseObject = JSON.parseObject(params);
        //查询条件校验工段
        //工段
        if (!parseObject.containsKey("workshopCode") || StrUtil.isBlank(parseObject.getString("workshopCode"))) {
            throw new ServiceException("工段必填");
        }


        //工段
        //查询双周计划
        InstructFormCropSortQueryDto sortQueryDto = JSON.parseObject(params, InstructFormCropSortQueryDto.class);
        //配套生产报工审核列表(查询领裁顺序号)查询条件初始化
        if (cropSortQueryCheckInit(parseObject, sortQueryDto)) {
            return RestResult.success(null);
        }

        PageInfo<InstructFormCropSortViewDto> itemViewDtoPageInfo = instructFormCropSortBiz.queryCropSortPlanPage(sortQueryDto);

        if (itemViewDtoPageInfo == null) {
            return RestResult.success(null);
        }

        CropExamineListInitResult examineListInitResult = getCropExamineListInitResult(itemViewDtoPageInfo, parseObject);


        examineListInitResult.viewDtoPageInfoList().forEach(f -> {
            JSONObject object = new JSONObject();
            examineListInitResult.objectArrayList().add(object);
            // 回显季度阶段
            if (examineListInitResult.finalModelMap().containsKey(f.getModelId())) {
                Model model = examineListInitResult.finalModelMap().get(f.getModelId());
                object.put("quarterDictionaryDetailName", model.getQuarterDictionaryDetailName());
                object.put("stageDictionaryDetailName", model.getStageDictionaryDetailName());
                object.put("modelCode", model.getModelCode());
            }
            object.put("modelId", f.getModelId());
            object.put("realityDeliveryTime", f.getRealityDeliveryTime());
            object.put("articleNo", f.getArticleNo());
            object.put("printNextId", f.getSerialNumber());
            object.put("measures", f.getMeasures());
            object.put("number", f.getQuality());
            object.put("workshopCode", parseObject.getString("workshopCode"));
            object.put("workshopName", WorkshopCodeEnum.getNameByCode(parseObject.getString("workshopCode")));
            //报工产量汇总
            object.put("reportCountSum_danger", Boolean.TRUE);
            object.put("reportCountSum", 0);

            //审核按钮状态置灰
//            object.put("btnsStatus",BooleanEnum.NO.getIntCode());
            //0:审核，1:空，2:禁用
            //满足条件
            object.put("btnsStatus", "1");
            //配套审核列表返回状态特殊处理
            cropProduceToExamineNodeInitResult(f, examineListInitResult, object);
        });
        //返回数据
        Page page = PageMapper.INSTANCE.mapping(itemViewDtoPageInfo);
        return RestResult.success(examineListInitResult.objectArrayList(), page);
    }

    /**
     * 配套审核列表返回状态特殊处理
     * @param f
     * @param examineListInitResult
     * @param object
     */
    private static void cropProduceToExamineNodeInitResult(InstructFormCropSortViewDto f, CropExamineListInitResult examineListInitResult, JSONObject object) {
        if (examineListInitResult.finalAuditMap().containsKey(f.getId())) {
            LocalDateTime createTime = examineListInitResult.finalAuditMap().get(f.getId()).get(0).getCreateTime();
            //已审核过的不需要处理
            object.put("btnsStatus", "2");
            object.put("reportCountSum", f.getQuality());
            object.put("reportCountSum_danger", Boolean.FALSE);
            object.put("auditTime", createTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        } else if (examineListInitResult.processNumberMap().containsKey(f.getModelId() + "-" + f.getSerialNumber())
                && examineListInitResult.processCodeGroup().containsKey(f.getModelId() + "_" + f.getArticleNo())) {
            //顺序号报工工序
            List<ReportRecordCrop> reportRecordCrops = examineListInitResult.processNumberMap().get(f.getModelId() + "-" + f.getSerialNumber());
            List<String> reportPorcessCodeList = new ArrayList<>();
            if (CollUtil.isNotEmpty(reportRecordCrops)){
                reportPorcessCodeList = reportRecordCrops.stream().map(ReportRecordCrop::getProcessLibCode).distinct().toList();
            }
            //该货号全部工序
            Set<String> processCodeSet = examineListInitResult.processCodeGroup().get(f.getModelId() + "_" + f.getArticleNo());
            //计算工序最小数量
//                Optional<ReportRecordCrop> reportRecordCropOptional = reportRecordCrops.stream().min(Comparator.comparing(ReportRecordCrop::getReportCount));
            if (reportRecordCrops.size() < processCodeSet.size()) {
                //该货号全部工序不等于报工工序数量，最小工序为0,按钮为空
                object.put("btnsStatus", "1");
                object.put("reportCountSum", 0);
                object.put("reportCountSum_danger", Boolean.TRUE);
            } else if (CollUtil.isNotEmpty(reportRecordCrops) && new HashSet<>(reportPorcessCodeList).containsAll(processCodeSet)) {
                // 校验所有工序报工数量和顺序号数量都要一致才能提交审核
                List<String> passProcessCodeList = new ArrayList<>();
                reportRecordCrops.stream().collect(Collectors.groupingBy(ReportRecordCrop::getProcessLibCode)).forEach((processLibCode, reportRecordCropViewDtoList1) -> {
                    int sum = reportRecordCropViewDtoList1.stream().mapToInt(ReportRecordCrop::getReportCount).sum();
                    if (f.getQuality() == sum) {
                        passProcessCodeList.add(processLibCode);
                    }
                });
                Boolean b = passProcessCodeList.size() >= processCodeSet.size() && new HashSet<>(passProcessCodeList).containsAll(processCodeSet);
                ReportRecordCrop reportRecordCrop = reportRecordCrops.get(0);
//                    ReportRecordCrop reportRecordCrop = reportRecordCropOptional.get();
                object.put("reportCountSum", reportRecordCrop.getReportCount());
                object.put("reportCountSum_danger", b ? Boolean.FALSE : Boolean.TRUE);
                //没有审核过的数据需要处理审核
                object.put("btnsStatus", b ? "0" : "1");
            }
        }
    }

    private CropExamineListInitResult getCropExamineListInitResult(PageInfo<InstructFormCropSortViewDto> itemViewDtoPageInfo, JSONObject parseObject) {
        //查询对应工段已审核数据
        List<ReportRecordCropWorkshopAudit> recordCropWorkshopAudits = recordCropWorkshopAuditBiz.queryList(ReportRecordCropWorkshopAuditQueryDto.builder()
                .instructFormCropSortIdList(itemViewDtoPageInfo.getList().stream().map(InstructFormCropSortViewDto::getId).toList()).workshopCode(parseObject.getString("workshopCode")).build());
        //        Map<String, Boolean> booleanMap;
        Map<String, List<ReportRecordCropWorkshopAudit>> auditMap;
        if (CollUtil.isNotEmpty(recordCropWorkshopAudits)) {
            auditMap = recordCropWorkshopAudits.stream().filter(i -> Boolean.TRUE.equals(i.getAuditStatus())).collect(Collectors.groupingBy(ReportRecordCropWorkshopAudit::getInstructFormCropSortId));
        } else {
            auditMap = new HashMap<>();
        }

        DataWorkshopViewDto dataWorkshopViewDto = dataWorkshopClient.queryByCode(parseObject.getString("workshopCode"));
        if (dataWorkshopViewDto == null) {
            throw new ServiceException("查询不到工段数据");
        }


        // 1-查询工序(校验该工段下所以工序)
        Map<String, Set<String>> processCodeGroup;
        List<ModelAnalysisProcessViewDto> processViewDtos = analysisProcessService.queryAudited(ModelAnalysisProcessQueryDto.builder()
                .modelIdList(itemViewDtoPageInfo.getList().stream().map(InstructFormCropSortViewDto::getModelId).distinct().toList())
                .workshop(dataWorkshopViewDto.getId()).build());
        if (CollUtil.isNotEmpty(processViewDtos)) {
            processCodeGroup = processViewDtos.stream().collect(Collectors.groupingBy(g -> g.getModelId() + "_" + g.getArticleNo(), Collectors.mapping(ModelAnalysisProcessViewDto::getProcessCode, Collectors.toSet())));
        } else {
            processCodeGroup = new HashMap<>();
        }

        //根据工段+货号+顺序号查询配套报工审核(查询实际件数) (汇总查询)
        List<InstructFormCropSortViewDto> viewDtoPageInfoList = itemViewDtoPageInfo.getList();
        // 查询款式数据
        List<String> modelIdList = viewDtoPageInfoList.stream().map(InstructFormCropSortViewDto::getModelId).distinct().toList();
        List<Model> models = modelBiz.queryList(ModelQueryDto.builder().idList(modelIdList).build());
        Map<String, Model> modelMap = new HashMap<>();
        if (CollUtil.isNotEmpty(models)) {
            modelMap = models.stream().collect(Collectors.toMap(Model::getId, Function.identity()));
        }

        //查询配套报工工序最小报工数据
        Map<String, List<ReportRecordCrop>> processNumberMap = getProcessNumberMap(viewDtoPageInfoList, parseObject);
        //遍历处理列表数据
        List<JSONObject> objectArrayList = new ArrayList<>();
        Map<String, Model> finalModelMap = modelMap;
//        Map<String, List<InstructFormCropSortViewDto>> finalSerialNumberMap = serialNumberMap;
        Map<String, List<ReportRecordCropWorkshopAudit>> finalAuditMap = auditMap;
        return new CropExamineListInitResult(processCodeGroup, viewDtoPageInfoList, processNumberMap, objectArrayList, finalModelMap, finalAuditMap);
    }

    private record CropExamineListInitResult(Map<String, Set<String>> processCodeGroup, List<InstructFormCropSortViewDto> viewDtoPageInfoList, Map<String, List<ReportRecordCrop>> processNumberMap, List<JSONObject> objectArrayList, Map<String, Model> finalModelMap, Map<String, List<ReportRecordCropWorkshopAudit>> finalAuditMap) {
    }

    /**
     * 配套生产报工审核列表(查询领裁顺序号)查询条件初始化
     * @param parseObject
     * @param sortQueryDto
     * @return
     */
    private boolean cropSortQueryCheckInit(JSONObject parseObject, InstructFormCropSortQueryDto sortQueryDto) {
        // 审核状态
        Boolean isExamine = null;
        if (parseObject.containsKey("isExamine")) {
            isExamine = parseObject.getBoolean("isExamine");
        }

        // 季度阶段查询
        if (StrUtil.isNotBlank(sortQueryDto.getStageDictionaryDetailCode())
                || StrUtil.isNotBlank(sortQueryDto.getQuarterDictionaryDetailCode())
                || StrUtil.isNotBlank(sortQueryDto.getLikeModelCode())) {
            List<Model> models = modelBiz.queryList(ModelQueryDto.builder().stageDictionaryDetailCode(sortQueryDto.getStageDictionaryDetailCode())
                    .quarterDictionaryDetailCode(sortQueryDto.getQuarterDictionaryDetailCode()).likeModelCode(sortQueryDto.getLikeModelCode()).build());
            if (CollUtil.isEmpty(models)) {
                return true;
            }
            List<String> modelIdList = models.stream().map(Model::getId).toList();
            sortQueryDto.setModelIdList(modelIdList);
        }
        //查询不为空的配送时间
//        planItemQueryDto.setRealityDeliveryTimeisNotNull(true);
        sortQueryDto.setSortColumn("+a.serialNumber");
        if (isExamine != null) {
            sortQueryDto.setReportExamineStatus(isExamine);
        }
        return false;
    }

    /**
     * 配套报工工序审核列表(查询审核明细)
     *
     * @param params
     * @return
     */
    @Override
    public RestResult<List<JSONObject>> examineProcessDetailList(String params) {

        JSONObject queryObject = JSON.parseObject(params);
        //校验字段
        Object modelCode = queryObject.get("modelCode");
        Object modelId = queryObject.get("modelId");
        Object serialNumber = queryObject(queryObject);
        Object workshopCode = queryObject.get("workshopCode");
        String articleNo = queryObject.getString("articleNo");
        if (modelId == null || workshopCode == null || articleNo == null) {
            throw new ServiceException("款式和顺序号和工段和货号必填");
        }

        Model model = modelBiz.queryById(modelId.toString());
        if (model == null) {
            throw new ServiceException("款式不存在");
        }

        // 工作指令单查询
        InstructFormCropSortQueryDto cropSortQueryDto = InstructFormCropSortQueryDto.builder().modelId(model.getId())
                .serialNumber((Integer) serialNumber).build();
        InstructFormCropSort formCropSort = instructFormCropSortBiz.queryByModel(cropSortQueryDto);
        if (formCropSort == null) {
            return RestResult.success(new ArrayList<>());
        }

        //查询双周计划日计划表
//        BiweeklyPlanItemQueryDto planItemQueryDto = BiweeklyPlanItemQueryDto.builder().modelCode(queryObject.getString("modelCode"))
//                .modelId(queryObject.getString("modelId")).serialNumber(queryObject.getInteger("printNextId")).build();
//        BiweeklyPlanItem planItem = biweeklyPlanItemBiz.queryByModel(planItemQueryDto);

        //查询工段
        DataWorkshopViewDto dataWorkshopViewDto = dataWorkshopClient.queryByCode(queryObject.getString("workshopCode"));
        if (dataWorkshopViewDto == null) {
            throw new ServiceException("工段不存在");
        }
        List<String> workshopIdList = List.of(dataWorkshopViewDto.getId());

        //查询配套报工表
        ReportRecordCropQueryDto cropQueryDto = ReportRecordCropQueryDto.builder().build();
        List<String> goupList = List.of("id", "model_id", "process_lib_id", "process_lib_code", "process_lib_name", "user_name");
        List<String> list = new ArrayList<>();
        list.addAll(goupList);
        list.add("sum(report_count) as report_count");
        cropQueryDto.setSelectColumns(list);
        cropQueryDto.setGroupByColumns(goupList);
        cropQueryDto.setEqWorkshopCode(queryObject.getString("workshopCode"));
        cropQueryDto.setModelId(queryObject.getString("modelId"));
        cropQueryDto.setArticleNo(queryObject.getString("articleNo"));
        cropQueryDto.setPrintNextId((Integer) serialNumber);
        cropQueryDto.setSortStatus(Boolean.FALSE);
        List<ReportRecordCrop> reportRecordCrops = recordCropBiz.queryList(cropQueryDto);

        //主数据填充
        JSONObject returnObj = new JSONObject();
        returnObj.put("modelId", formCropSort.getModelId());
        returnObj.put("modelCode", model.getModelCode());
        returnObj.put("articleNo", formCropSort.getArticleNo());
        returnObj.put("quarterDictionaryDetailName", model.getQuarterDictionaryDetailName());
        returnObj.put("stageDictionaryDetailName", model.getStageDictionaryDetailName());
        returnObj.put("printNextId", formCropSort.getSerialNumber());
        returnObj.put("workshopCode", queryObject.getString("workshopCode"));
        returnObj.put("workshopIdList", workshopIdList);
        returnObj.put("workshopName", WorkshopCodeEnum.getNameByCode(queryObject.getString("workshopCode")));
        returnObj.put("number", formCropSort.getQuality());
        returnObj.put("measures", formCropSort.getMeasures());
        if (CollUtil.isNotEmpty(reportRecordCrops)) {
            returnObj.put("reportRecordCropId", reportRecordCrops.get(0).getId());
        }

        // 需要展示名称 张三:10,李四:15
        reportRecordCrops.stream().collect(Collectors.groupingBy(s -> s.getModelId() + "-" + s.getProcessLibId() + "-" + s.getProcessLibCode() + "-" + s.getProcessLibName())).forEach((k, v) -> {
            ReportRecordCrop f = v.get(0);
            Integer reportCountSum = v.stream().map(ReportRecordCrop::getReportCount).reduce(Integer::sum).get();
            Map<String, List<ReportRecordCrop>> reportRecordCropMap = v.stream().filter(s -> StrUtil.isNotBlank(s.getUserName())).collect(Collectors.groupingBy(ReportRecordCrop::getUserName));
            List<String> userNameList = new ArrayList<>();
            reportRecordCropMap.forEach((k1, v1) -> {
                userNameList.add(k1 + ":" + v1.stream().map(ReportRecordCrop::getReportCount).reduce(Integer::sum).orElse(0));
            });
            //工序
            if (CollUtil.isNotEmpty(userNameList)) {
                returnObj.put(f.getProcessLibCode(), StrUtil.join(",", userNameList));
            } else {
                returnObj.put(f.getProcessLibCode(), reportCountSum);
            }
        });

        //遍历填充工序数据
//        reportRecordCrops.forEach(f -> {
//            //工序
//            returnObj.put(f.getProcessLibCode(),f.getReportCount());
//        });

        return RestResult.success(List.of(returnObj));
    }


    /**
     * 获取顺序号
     *
     * @param queryObject json
     * @return {@link Object }
     */
    private Object queryObject(JSONObject queryObject) {
        // 获取参数
        Object serialNumber = queryObject.get("printNextId");
        // 报表体跳转冗余字段
        Object serialNumber1 = queryObject.get("serialNumber");
        if (serialNumber == null && serialNumber1 == null) {
            throw new ServiceException("请选择顺序号");
        }
        return serialNumber == null ? serialNumber1 : serialNumber;
    }

    /**
     * 配套报工工序审核列表(查询审核明细标题) -- 表头
     *
     * @param params
     * @return
     */
    @Override
    public RestResult<JSONObject> examineProcessDetailTitle(String params) {

        JSONObject queryObject = JSON.parseObject(params);

        String modelId = queryObject.getString("modelId");
        String modelCode = queryObject.getString("modelCode");
        Object serialNumber = queryObject(queryObject);
        String workshopCode = queryObject.getString("workshopCode");
        String articleNo = queryObject.getString("articleNo");

        if (modelId == null || serialNumber == null || workshopCode == null || articleNo == null) {
            throw new ServiceException("款式和顺序号和工段和货号必填");
        }

        //查询双周计划日计划表
        InstructFormCropSortQueryDto cropSortQueryDto = InstructFormCropSortQueryDto.builder().modelId(modelId)
                .serialNumber((Integer) serialNumber).build();
        InstructFormCropSort formCropSort = instructFormCropSortBiz.queryByModel(cropSortQueryDto);
        if (formCropSort == null) {
            throw new ServiceException("工作指令单顺序号为空");
        }

        List<JSONObject> columns = new ArrayList<>();
        //工单
        JSONObject columnObj = new JSONObject();
        columnObj.put("title", "款号");
        columnObj.put("dataIndex", "modelCode");
        columns.add(columnObj);
        columnObj = new JSONObject();
        columnObj.put("title", "货号");
        columnObj.put("dataIndex", "articleNo");
        columns.add(columnObj);
        columnObj = new JSONObject();
        columnObj.put("title", "季度");
        columnObj.put("dataIndex", "quarterDictionaryDetailName");
        columns.add(columnObj);
        columnObj = new JSONObject();
        columnObj.put("title", "阶段");
        columnObj.put("dataIndex", "stageDictionaryDetailName");
        columns.add(columnObj);
        columnObj = new JSONObject();
        columnObj.put("title", "顺序号");
        columnObj.put("dataIndex", "printNextId");
        columns.add(columnObj);
        columnObj = new JSONObject();
        columnObj.put("title", "尺码");
        columnObj.put("dataIndex", "measures");
        columns.add(columnObj);
        columnObj = new JSONObject();
        columnObj.put("title", "件数");
        columnObj.put("dataIndex", "number");
        //设置二级页面跳转三级页面数据
        handleSettingSkipData(columnObj);
        columns.add(columnObj);
        columnObj = new JSONObject();
        columnObj.put("title", "工段");
        columnObj.put("dataIndex", "workshopName");
        columns.add(columnObj);

        DataWorkshopViewDto dataWorkshopViewDto = dataWorkshopClient.queryByCode(queryObject.getString("workshopCode"));
        if (dataWorkshopViewDto == null) {
            throw new ServiceException("查询不到工段数据");
        }
        //查询工序
        List<ModelAnalysisProcessViewDto> list = analysisProcessService.queryAudited(ModelAnalysisProcessQueryDto.builder().eqModelId(queryObject.getString("modelId")).workshop(dataWorkshopViewDto.getId()).articleNo(articleNo).build());
        if (CollUtil.isEmpty(list)) {
            throw new ServiceException("没有查询到工序信息");
        }

        //查询工序去重
        LinkedHashMap<String, List<ModelAnalysisProcessViewDto>> processMap = list.stream().collect(Collectors.groupingBy(ModelAnalysisProcessViewDto::getProcessCode, LinkedHashMap::new, Collectors.toList()));
        processMap.forEach((k, v) -> {
            ModelAnalysisProcessViewDto processViewDto = v.get(0);
            JSONObject processObj = new JSONObject();
            processObj.put("width", 200);
            processObj.put("title", processViewDto.getProcessName());
            processObj.put("dataIndex", processViewDto.getProcessCode());
            columns.add(processObj);
        });

        //组装返回数据
        JSONObject tableConfigObj = new JSONObject();
        tableConfigObj.put("columns", columns);
        tableConfigObj.put("rowKey", "id");
        // 前端隐藏操作栏 参数
//        tableConfigObj.put("isHideOperation",true);
        JSONObject returnObj = new JSONObject();
        returnObj.put("tableConfig", tableConfigObj);

        return RestResult.success(returnObj);
    }

    /**
     * 设置二级页面跳转三级页面数据
     *
     * @param columnObj
     */
    private void handleSettingSkipData(JSONObject columnObj) {

        columnObj.put("valueType", "page_drilldown_menu");
        columnObj.put("fieldProps", new JSONObject() {{
            put("modalConfig", new JSONObject() {{
                put("parameterConfiguration", List.of("modelId", "printNextId", "workshopIdList"));
                put("addRouter", new JSONObject() {{
                    put("id", "1747543067858006016");
                    put("parentId", "1740285472931770368");
                    put("title", "配套线外报工明细");
                    put("component", "ZFCommonTable");
                    put("targetId", "artisan-statistics-detail");
                    put("c", List.of(new JSONObject() {{
                        put("id", "1747543067858006016");
                        put("parentId", "1740285472931770368");
                        put("title", "配套线外报工明细");
                        put("sort", "6");
                        put("component", "ZFCommonTable");
                        put("targetId", "artisan-statistics-detail");
                    }}));
                }});
            }});
        }});
    }


    /**
     * 配套报工工序审核列表(审核通过)
     *
     * @param params
     * @return
     */
    @Override
    public Boolean examineProcessNextId(String params) {
        JSONObject queryObject = JSON.parseObject(params);
        //审核条件
        String modelId = queryObject.getString("modelId");
        Integer serialNumber = queryObject.getInteger("printNextId");
        String workshopCode = queryObject.getString("workshopCode");
        if (StrUtil.isBlank(modelId) || serialNumber == null || StrUtil.isBlank(workshopCode)) {
            throw new ServiceException("款式、顺序号、工段必填");
        }
        // 获取审核日期
        LocalDate auditDate = getLocalDate(queryObject);
        // 查询款式信息
        Model model = modelBiz.queryById(modelId);
        if (model == null) {
            throw new ServiceException("没有查询到款式信息");
        }

        //查询对应的报工数据，修改审核记录数据
        // 1-查询对应的报工数据，修改审核记录数据
        InstructFormCropSort formCropSort = instructFormCropSortBiz.queryByModel(InstructFormCropSortQueryDto.builder()
                .modelId(modelId).serialNumber(serialNumber).build());
        if (formCropSort == null) {
            throw new ServiceException("没有查询到工作指令单对应顺序号");
        }

        BiweeklyPlanItemQueryDto planItemQueryDto = BiweeklyPlanItemQueryDto.builder().modelId(modelId).serialNumber(serialNumber).build();
        BiweeklyPlanItem planItem = biweeklyPlanItemBiz.queryByModel(planItemQueryDto);
        DataWorkshopViewDto dataWorkshopViewDto = dataWorkshopClient.queryByCode(workshopCode);
        if (dataWorkshopViewDto == null) {
            throw new ServiceException("查询不到工段数据");
        }
        // 1-查询工序(校验该工段下所以工序)
        List<ModelAnalysisProcessViewDto> processViewDtos = analysisProcessService.queryAudited(ModelAnalysisProcessQueryDto.builder()
                .eqModelId(modelId)
                .workshop(dataWorkshopViewDto.getId())
                .articleNo(formCropSort.getArticleNo())
                .build());
        if (CollUtil.isEmpty(processViewDtos)) {
            throw new ServiceException("没有查询到工序信息");
        }
        List<String> processCodeList = processViewDtos.stream().map(ModelAnalysisProcessViewDto::getProcessCode)
                .distinct().toList();

        //查询配套报工表
        ReportRecordCropQueryDto cropQueryDto = ReportRecordCropQueryDto.builder().build();
        cropQueryDto.setEqWorkshopCode(workshopCode);
        cropQueryDto.setModelId(modelId);
        cropQueryDto.setPrintNextId(serialNumber);
        cropQueryDto.setReportType(InspectTypeEnum.CROP_LINE_OUT.getCode());
        List<ReportRecordCrop> reportRecordCrops = recordCropBiz.queryList(cropQueryDto);
        if (CollUtil.isEmpty(reportRecordCrops)) {
            throw new ServiceException("没有查询到未审核的对于工段配套报工数据");
        }
        checkKitting(reportRecordCrops, formCropSort, processCodeList);

        // 过滤出未审核的数据--》 主要兼容老的数据
        List<ReportRecordCrop> recordCrops = reportRecordCrops.stream()
                .filter(m -> YieldApproveStatus.INIT.getCode().equals(m.getAuditStatus()) ||
                        YieldApproveStatus.SUBMIT.getCode().equals(m.getAuditStatus()))
                .filter(process -> processCodeList.contains(process.getProcessLibCode()))
                .map(m -> ReportRecordCrop.builder().id(m.getId())
                        .auditTime(auditDate.atStartOfDay())
                        .auditor(LoginHelper.getUserId())
                        .auditCount(m.getReportCount())
                        .auditName(LoginHelper.getNickname())
                        .auditStatus(YieldApproveStatus.APPROVE.getCode())
                        .build())
                .toList();

        //设置双周顺序号关联工段审核数据 (多冗余一点数据,防止后续查询工段审核报表要用)
        addWorkshopAuditAddDto(formCropSort, model, workshopCode, auditDate, planItem);
        //修改审核数据
        if (CollUtil.isNotEmpty(recordCrops)){
            recordCropBiz.updateBatchById(recordCrops);
        }
        return Boolean.TRUE;
    }

    /**
     * 工段审核
     *
     * @param formCropSort 配套报工数据
     * @param model 款式信息
     * @param workshopCode 工段
     * @param auditDate 审核时间
     * @param planItem 双周计划明细
     */
    private void addWorkshopAuditAddDto(InstructFormCropSort formCropSort, Model model,
                                        String workshopCode, LocalDate auditDate, BiweeklyPlanItem planItem) {
        // 这个在反查一下库里有没有对应的数据有的话就不添加了
        List<ReportRecordCropWorkshopAudit> workshopAuditList = recordCropWorkshopAuditBiz.queryList(ReportRecordCropWorkshopAuditQueryDto.builder()
                .modelId(formCropSort.getModelId())
                .articleNo(formCropSort.getArticleNo())
                .instructFormCropSortId(formCropSort.getId())
                .serialNumber(formCropSort.getSerialNumber())
                .workshopCode(workshopCode)
                .build());
        if (CollUtil.isNotEmpty(workshopAuditList)) {
            return;
        }
        ReportRecordCropWorkshopAuditAddDto workshopAuditAddDto = ReportRecordCropWorkshopAuditAddDto.builder()
                .modelId(model.getId())
                .instructFormCropSortId(formCropSort.getId())
                .modelCode(model.getModelCode())
                .articleNo(formCropSort.getArticleNo())
                .colour(formCropSort.getColour())
                .serialNumber(formCropSort.getSerialNumber())
                .measures(formCropSort.getMeasures())
                .number(formCropSort.getQuality())
                .workshopCode(workshopCode)
                .auditStatus(Boolean.TRUE)
                .workshopName(WorkshopCodeEnum.getNameByCode(workshopCode))
                .auditDate(auditDate)
                .build();
        if (planItem != null) {
            workshopAuditAddDto.setProductBiweeklyPlanItemId(planItem.getId());
            planItem.setReportExamineStatus(Boolean.TRUE);
            biweeklyPlanItemBiz.updateById(planItem);
        }
        if (workshopAuditAddDto != null) {
            recordCropWorkshopAuditBiz.add(workshopAuditAddDto);
        }
    }

    /**
     * 配套报工审核列表对应时间
     *
     * @param queryObject 查询参数
     * @return {@link LocalDate }
     */
    private LocalDate getLocalDate(JSONObject queryObject) {
        String auditDateStr = queryObject.getString("auditDate");
        LocalDate auditDate;
        if (StrUtil.isNotBlank(auditDateStr)) {
            auditDate = LocalDate.parse(auditDateStr);
        } else {
            auditDate = LocalDate.now();
        }
        return auditDate;
    }

    /**
     *  配套报工审核列表校验齐套状态
     *
     * @param reportRecordCrops 报工数据
     * @param formCropSort 工作指令单顺序号
     * @param processCodeList 工序
     */
    private void checkKitting(List<ReportRecordCrop> reportRecordCrops, InstructFormCropSort formCropSort, List<String> processCodeList) {
        // 先检查工序数量是否一致
        Map<String, Integer> processReportCountMap = reportRecordCrops.stream()
                .collect(Collectors.groupingBy(ReportRecordCrop::getProcessLibCode,
                        Collectors.summingInt(ReportRecordCrop::getReportCount)));
        // 检查每个工序的报工数量是否与顺序号数量一致
        for (Map.Entry<String, Integer> entry : processReportCountMap.entrySet()) {
            if (!Objects.equals(formCropSort.getQuality(), entry.getValue())) {
                throw new ServiceException(entry.getKey() + " 工序报工数量与顺序号数量不一致");
            }
        }
        // 检查工序是否齐全
        if (!processReportCountMap.keySet().containsAll(processCodeList)) {
            throw new ServiceException("该工段下的顺序号报工还未齐套无法审核");
        }
    }


    /**
     * 配套报工工序审核列表(审核通过)
     *
     * @param localDateList
     * @return
     */
    @Override
    public String examineProcessByDateList(List<LocalDate> localDateList) {
        BiweeklyPlanItemQueryDto planItemQueryDto = BiweeklyPlanItemQueryDto.builder().realityDeliveryTimeList(localDateList).build();
        List<BiweeklyPlanItem> biweeklyPlanItems = biweeklyPlanItemBiz.queryList(planItemQueryDto);
        if (CollUtil.isEmpty(biweeklyPlanItems)) {
            log.error("没有查询双周日计划,不需要去实际审核计算");
            return null;
        }
        //查询以审核过的工段顺序号数据
        //查询对应工段已审核数据 (使用款id,多查询一些数据，防止)
        Map<String, Boolean> booleanMap;
        List<ReportRecordCropWorkshopAudit> recordCropWorkshopAudits = recordCropWorkshopAuditBiz.queryList(ReportRecordCropWorkshopAuditQueryDto.builder().productBiweeklyPlanItemIdList(biweeklyPlanItems.stream().map(BiweeklyPlanItem::getId).toList()).build());
        if (CollUtil.isNotEmpty(recordCropWorkshopAudits)) {
            booleanMap = recordCropWorkshopAudits.stream().collect(Collectors.toMap(m -> m.getProductBiweeklyPlanItemId() + "-" + m.getWorkshopCode(), ReportRecordCropWorkshopAudit::getAuditStatus, (existing, replacement) -> existing));
        } else {
            booleanMap = new HashMap<>();
        }


        //查询配套报工表
        List<String> modelIdList = biweeklyPlanItems.stream().map(BiweeklyPlanItem::getModelId).distinct().toList();
        List<Integer> serialNumberList = biweeklyPlanItems.stream().map(BiweeklyPlanItem::getSerialNumber).distinct().toList();
        List<String> articleNoList = biweeklyPlanItems.stream().map(BiweeklyPlanItem::getArticleNo).distinct().toList();
        ReportRecordCropQueryDto cropQueryDto = ReportRecordCropQueryDto.builder().build();
        cropQueryDto.setModelIdList(modelIdList);
        cropQueryDto.setPrintNextIdList(serialNumberList);
        cropQueryDto.setAuditStatus(YieldApproveStatus.INIT.getCode());
        List<ReportRecordCrop> reportRecordCrops = recordCropBiz.queryList(cropQueryDto);
        if (CollUtil.isEmpty(reportRecordCrops)) {
            log.error("没有配套报工表数据,不需要去实际审核计算");
            return null;
        }

        // 获取裁剪顺序号的数量
        Map<String, List<InstructFormCropSortViewDto>> serialNumberMap = new HashMap<>();
        List<InstructFormCropSortViewDto> instructFormCropSortViewDtos = sortService.queryList(InstructFormCropSortQueryDto.builder().modelIdList(modelIdList).serialNumberList(serialNumberList).articleNoList(articleNoList).build());
        if (CollUtil.isNotEmpty(instructFormCropSortViewDtos)) {
            serialNumberMap = instructFormCropSortViewDtos.stream().collect(Collectors.groupingBy(s -> s.getModelId() + "_" + s.getArticleNo() + "_" + s.getSerialNumber()));
        }

        //安装款式+顺序号 ---> 工段分组
        Map<String, Map<String, List<ReportRecordCrop>>> recordCropGroup = reportRecordCrops.stream().collect(Collectors.groupingBy(m -> m.getModelId() + "_" + m.getPrintNextId(), Collectors.groupingBy(ReportRecordCrop::getWorkshopCode)));

        //修改报工数据
        List<ReportRecordCrop> recordCrops = new ArrayList<>();
        //新增审核数据
        List<ReportRecordCropWorkshopAuditAddDto> workshopAuditAddDtos = new ArrayList<>();
        //返回预警通知组长
        List<String> warningUserIdList = new ArrayList<>();

        // 修改双周计划明细顺序号审核状态
        List<BiweeklyPlanItem> updateBiweeklyPlanItems = new ArrayList<>();

        Map<String, List<InstructFormCropSortViewDto>> finalSerialNumberMap = serialNumberMap;
        biweeklyPlanItems.forEach(f -> {
            Map<String, List<ReportRecordCrop>> workshopCodeGroupMap = recordCropGroup.get(f.getModelId() + "_" + f.getSerialNumber());
            if (CollUtil.isEmpty(workshopCodeGroupMap)) {
                return;
            }
            //顺序号数量
            Integer number;
            String key = f.getModelId() + "_" + f.getArticleNo() + "_" + f.getSerialNumber();
            if (finalSerialNumberMap.containsKey(key)) {
                number = finalSerialNumberMap.get(key).stream().mapToInt(InstructFormCropSortViewDto::getQuality).sum();
            } else {
                number = f.getNumber();
            }

            //遍历工段数据
            workshopCodeGroupMap.forEach((workshopCode, recordCropList) -> {

                //已经有审核过的数据了
                if (booleanMap.containsKey(f.getId() + "-" + workshopCode)) {
                    return;
                }

                //按照工段处理工序报工审核数据
                Map<String, Integer> processReprotCountSumMap = recordCropList.stream().collect(Collectors.groupingBy(ReportRecordCrop::getProcessLibCode, Collectors.summingInt(ReportRecordCrop::getReportCount)));
                Map.Entry<String, Integer> minEntry = processReprotCountSumMap.entrySet().stream().min(Map.Entry.comparingByValue()).orElse(null);
                if (minEntry == null) {
                    return;
                }
                //最小工序等于
                if (minEntry.getValue().equals(number)) {
                    List<ReportRecordCrop> auditRecordCrops = reportRecordCrops.stream().map(m -> ReportRecordCrop.builder().id(m.getId()).auditTime(LocalDateTime.now()).auditor("system").auditCount(m.getReportCount()).auditName("system").auditStatus(YieldApproveStatus.APPROVE.getCode()).build()).toList();
                    recordCrops.addAll(auditRecordCrops);
                    //设置双周工段审核数据

                    //设置双周顺序号关联工段审核数据 (多冗余一点数据,防止后续查询工段审核报表要用)
                    ReportRecordCropWorkshopAuditAddDto workshopAuditAddDto = ReportRecordCropWorkshopAuditAddDto.builder().productBiweeklyPlanItemId(f.getId()).modelId(f.getModelId()).modelCode(f.getModelCode()).articleNo(f.getArticleNo()).colour(f.getColour()).serialNumber(f.getSerialNumber()).measures(f.getMeasures()).number(f.getNumber()).workshopCode(workshopCode).workshopName(WorkshopCodeEnum.getNameByCode(workshopCode)).auditStatus(Boolean.TRUE).build();
                    f.setReportExamineStatus(Boolean.TRUE);
                    updateBiweeklyPlanItems.add(f);
                    workshopAuditAddDtos.add(workshopAuditAddDto);
                } else {
//                    warningUserIdList.add("工段:"  + WorkshopCodeEnum.getNameByCode(workshopCode) + " 工序编码:" + minEntry.getKey() + ",最小工序报工数量:" + minEntry.getValue());
                    warningUserIdList.add("工段:" + WorkshopCodeEnum.getNameByCode(workshopCode) + " 工序编码:" + minEntry.getKey() + ",最小工序报工数量:" + minEntry.getValue() + "不等于对应顺序号的数量:" + number);
                }
            });
        });


        //修改报工审核数据
        if (CollUtil.isNotEmpty(recordCrops)) {
            recordCropBiz.updateBatchById(recordCrops);
        }
        //新增工段审核数据
        if (CollUtil.isNotEmpty(workshopAuditAddDtos)) {
            recordCropWorkshopAuditBiz.batchAdd(workshopAuditAddDtos);
        }
        if (CollUtil.isNotEmpty(updateBiweeklyPlanItems)) {
            biweeklyPlanItemBiz.updateBatchById(updateBiweeklyPlanItems);
        }

        if (CollUtil.isNotEmpty(warningUserIdList)) {
            return JSONObject.toJSONString(warningUserIdList);
        }
        return null;
    }

    @Override
    public Boolean auditReportRecord(ReportRecordForPCPostVo vo) {
        // 1. 查询原始报工记录
        ReportRecordCrop recordCrop = recordCropBiz.queryById(vo.getId());
        if (Objects.isNull(recordCrop)) {
            throw new ServiceException("报工记录不存在");
        }

        // 2. 获取当前登录用户信息
        String auditorId = LoginHelper.getUserId();
        String auditorName = LoginHelper.getNickname();

        // 3. 更新审核相关字段
        recordCrop.setAuditStatus(YieldApproveStatus.APPROVE.getCode()); // 审核通过状态
        recordCrop.setAuditCount(recordCrop.getReportCount()); // 审核数量 = 实际报工数量
        recordCrop.setAuditor(auditorId);
        recordCrop.setAuditName(auditorName);
        recordCrop.setAuditTime(LocalDateTime.now());

        // 4. 执行更新操作
        boolean updateSuccess = recordCropBiz.updateById(recordCrop);
        if (!updateSuccess) {
            throw new ServiceException("审核失败，请重试");
        }

        //处理配套报工数据
        if (StrUtil.isNotBlank(recordCrop.getInstructFormMarkerPropId())) {
            //审核通过同步配套进度数据
            handleSyncMatingKittingNum(recordCrop);
        }

        // 相同款号，顺序号下 工序都审核完成后生成配套报工审核表
//        crettmWorkShopAudit(recordCrop);


        return updateSuccess;
    }

    /**
     * 生成配套报工审核表
     *
     * @param recordCrop
     */
    private void crettmWorkShopAudit(ReportRecordCrop recordCrop) {
        // 查询已报工数据
        List<ReportRecordCrop> recordCropList = recordCropBiz.queryList(ReportRecordCropQueryDto.builder().modelId(recordCrop.getModelId()).printNextId(recordCrop.getPrintNextId()).workshopId(recordCrop.getWorkshopId()).auditStatus(YieldApproveStatus.APPROVE.getCode()).build());

        // 查询当前款,工段下的工序信息
        List<ModelAnalysisProcessViewDto> processViewDtos = analysisProcessService.queryAudited(ModelAnalysisProcessQueryDto.builder().modelId(recordCrop.getModelId()).workshop(recordCrop.getWorkshopId()).build());

        List<ReportRecordCropWorkshopAuditAddDto> addAuditAddDtoList = new ArrayList<>();
        List<BiweeklyPlanItem> updateItemList = new ArrayList<>();
        if (CollUtil.isNotEmpty(recordCropList) && CollUtil.isNotEmpty(processViewDtos)) {
            List<String> recordCropProcessLibCodeList = recordCropList.stream().map(ReportRecordCrop::getProcessLibCode).distinct().toList();
            List<String> processViewProcessCodeList = processViewDtos.stream().map(ModelAnalysisProcessViewDto::getProcessCode).distinct().toList();
            if (recordCropProcessLibCodeList.containsAll(processViewProcessCodeList)) {
                // 查询双周计划明细数据
                List<BiweeklyPlanItem> biweeklyPlanItems = biweeklyPlanItemBiz.queryList(BiweeklyPlanItemQueryDto.builder().modelId(recordCrop.getModelId()).serialNumber(recordCrop.getPrintNextId()).articleNo(recordCrop.getArticleNo()).build());
                if (CollUtil.isNotEmpty(biweeklyPlanItems)) {
                    BiweeklyPlanItem planItem = biweeklyPlanItems.get(0);
                    //设置双周顺序号关联工段审核数据 (多冗余一点数据,防止后续查询工段审核报表要用)
                    ReportRecordCropWorkshopAuditAddDto workshopAuditAddDto = ReportRecordCropWorkshopAuditAddDto.builder().productBiweeklyPlanItemId(planItem.getId()).modelId(planItem.getModelId()).modelCode(planItem.getModelCode()).articleNo(planItem.getArticleNo()).colour(planItem.getColour()).serialNumber(planItem.getSerialNumber()).measures(planItem.getMeasures()).number(planItem.getNumber()).workshopCode(recordCrop.getWorkshopCode()).auditStatus(Boolean.TRUE).workshopName(WorkshopCodeEnum.getNameByCode(recordCrop.getWorkshopCode())).build();
                    addAuditAddDtoList.add(workshopAuditAddDto);
                    planItem.setReportExamineStatus(Boolean.TRUE);
                    updateItemList.add(planItem);
                }
            }
        }

        if (CollUtil.isNotEmpty(addAuditAddDtoList)) {
            recordCropWorkshopAuditBiz.batchAdd(addAuditAddDtoList);
        }
        if (CollUtil.isNotEmpty(updateItemList)) {
            biweeklyPlanItemBiz.updateBatchById(updateItemList);
        }
    }

    private void handleSyncMatingKittingNum(ReportRecordCrop recordCrop) {
        //处理
        //查询款是、货号对一的派工工序信息
        List<ModelAnalysisDispatch> modelAnalysisDispatcheDtoList = modelAnalysisDispatchBiz.queryList(ModelAnalysisDispatchQueryDto.builder().modelId(recordCrop.getModelId()).articleNo(recordCrop.getArticleNo()).dispatchType(Boolean.FALSE).build());
        if (CollUtil.isEmpty(modelAnalysisDispatcheDtoList)) {
            throw new ServiceException("派工工序不存在");
        }
        List<ModelAnalysisDispatchProcess> dispatchProcesses = modelAnalysisDispatchProcessBiz.queryList(ModelAnalysisDispatchProcessQueryDto.builder().dispatchIdList(modelAnalysisDispatcheDtoList.stream().map(ModelAnalysisDispatch::getId).toList()).build());
        if (CollUtil.isEmpty(dispatchProcesses)) {
            throw new ServiceException("派工工序不存在");
        }
        Set<String> processIdSet = dispatchProcesses.stream().map(ModelAnalysisDispatchProcess::getProcessId).collect(Collectors.toSet());


        //查询对应尺码全部已报工的数据
        List<ReportRecordCrop> reportRecordCrops = recordCropBiz.queryList(ReportRecordCropQueryDto.builder().modelId(recordCrop.getModelId()).articleNo(recordCrop.getArticleNo()).productInstructCropId(recordCrop.getProductInstructCropId()).measures(recordCrop.getMeasures()).auditStatus(YieldApproveStatus.APPROVE.getCode()).build());

        Map<String, Integer> processIdGroup = reportRecordCrops.stream().collect(Collectors.groupingBy(ReportRecordCrop::getProcessLibId, Collectors.summingInt(ReportRecordCrop::getReportCount)));
        //如果全部工序已报工(校验配套工序全部完工)
        if (processIdSet.containsAll(processIdGroup.keySet()) && processIdSet.size() == processIdGroup.size()) {
            //查询对应生产配套进度数据
            MatingKittingProgressQueryDto progressQueryDto = MatingKittingProgressQueryDto.builder().modelId(recordCrop.getModelId()).articleNo(recordCrop.getArticleNo()).measures(recordCrop.getMeasures()).productInstructCropId(recordCrop.getProductInstructCropId()).build();
            //查询配套进度，更新配套进度数量
            List<MatingKittingProgressViewDto> matingKittingProgressViewDtos = matingKittingProgressClient.queryList(progressQueryDto);
            if (CollUtil.isNotEmpty(matingKittingProgressViewDtos)) {
                Integer minNum = processIdGroup.values().stream().min(Integer::compareTo).orElse(0);
                MatingKittingProgressViewDto progressViewDto = matingKittingProgressViewDtos.get(0);

                //更新配套报工数量
                MatingKittingProgressModifyDto progressModifyDto = MatingKittingProgressModifyDto.builder().id(progressViewDto.getId()).modelId(recordCrop.getModelId()).modelCode(progressViewDto.getModelCode()).measures(recordCrop.getMeasures()).build();
                if (progressViewDto.getCropReportRecordNum() != null) {
                    progressModifyDto.setCropReportRecordNum(progressViewDto.getCropReportRecordNum() + minNum);
                } else {
                    progressModifyDto.setCropReportRecordNum(minNum);
                }
                matingKittingProgressClient.batchModifyNum(List.of(progressModifyDto));
            }
        }
    }

    private Map<String, List<ReportRecordCrop>> getProcessNumberMap(List<InstructFormCropSortViewDto> viewDtoPageInfoList, JSONObject parseObject) {

        ReportRecordCropQueryDto cropQueryDto = ReportRecordCropQueryDto.builder().build();
        cropQueryDto.setSelectColumns(List.of("model_id", "print_next_id", "process_lib_code", "sum(report_count) as report_count"));
        cropQueryDto.setGroupByColumns(List.of("model_id", "print_next_id", "process_lib_code"));
        cropQueryDto.setModelIdList(viewDtoPageInfoList.stream().map(InstructFormCropSortViewDto::getModelId).distinct().toList());
        cropQueryDto.setPrintNextIdList(viewDtoPageInfoList.stream().map(InstructFormCropSortViewDto::getSerialNumber).distinct().toList());
        cropQueryDto.setEqWorkshopCode(parseObject.getString("workshopCode"));
        cropQueryDto.setSortStatus(Boolean.FALSE);
        List<ReportRecordCrop> reportRecordCrops = recordCropBiz.queryList(cropQueryDto);
        //最小工序报工数据(对应工段所对应的所有工序的最小值（模板、充绒、配套）)
        Map<String, List<ReportRecordCrop>> processNumberMap;
        if (CollUtil.isNotEmpty(reportRecordCrops)) {
            processNumberMap = reportRecordCrops.stream().collect(Collectors.groupingBy(m -> m.getModelId() + "-" + m.getPrintNextId()));
        } else {
            processNumberMap = new HashMap<>();
        }
        return processNumberMap;
    }

    private ReportRecordCropAddDto buildReportRecordAddDto(ModelAnalysisProcessViewDto analysisProcessViewDto,
                                                           InstructFormPrintViewDto printViewDto,
                                                           InstructFormMarkerPropViewDto formMarkerPropViewDto,
                                                           LoginUser user) {
        ModelColourGroup modelColourGroup = modelColourGroupBiz.queryByModel(ModelColourGroupQueryDto.builder().eqModelId(printViewDto.getModelId()).colourArticleNo(printViewDto.getArticleNo()).build());
        Model model = getModelByRedis(printViewDto.getModelId());
        ReportRecordCropAddDto dto = new ReportRecordCropAddDto();
        dto.setBedNumber(printViewDto.getBedNumber());
        dto.setModelPartCode(printViewDto.getModelPartCode());
        dto.setModelPartName(printViewDto.getModelPartName());
        dto.setPrintId(printViewDto.getId());
        dto.setPrintCropTimes(printViewDto.getCropTimes());
        dto.setPrintPartCode(printViewDto.getPartCode());
        dto.setPrintNextId(printViewDto.getNextId());
        dto.setPrintPackageNumber(printViewDto.getPackageNumber());
        dto.setPrintNumber(printViewDto.getNumber());
        dto.setPrintPiecesCopy(printViewDto.getPiecesCopy());
        dto.setPrintPgNumber(printViewDto.getPgNumber());
        dto.setPrintFlowDirection(printViewDto.getFlowDirection());
        dto.setPrintSort(printViewDto.getSort());
        dto.setPrintCode(printViewDto.getCode());
        dto.setProcessLibId(analysisProcessViewDto.getProcessId());
        dto.setProcessLibCode(analysisProcessViewDto.getProcessCode());
        dto.setProcessLibName(analysisProcessViewDto.getProcessName());
        dto.setWorkshopId(analysisProcessViewDto.getWorkshop());
        dto.setWorkshopName(analysisProcessViewDto.getWorkshopName());
        dto.setWorkshopCode(analysisProcessViewDto.getWorkshopNo());
        dto.setCropCode(printViewDto.getCropCode());
        dto.setModelId(printViewDto.getModelId());
        dto.setModelCode(model.getModelCode());
        dto.setStyleClassifyId(model.getStyleClassifyId());
        dto.setStyleClassifyName(model.getStyleClassifyName());
        dto.setModelColourGroupId(modelColourGroup.getId());
        dto.setColourDetails(modelColourGroup.getColourDetails());
        dto.setArticleNo(modelColourGroup.getColourArticleNo());
        dto.setItemColour(printViewDto.getItemColour());
        dto.setUserId(user.getUserId());
        dto.setDeptId(user.getDeptId());
        dto.setWorkNo(user.getUsername());
        dto.setUserName(user.getNickname());
        dto.setMeasures(printViewDto.getMeasures());
        dto.setReportCount(printViewDto.getNumber());
        dto.setReportDate(CommonDateUtils.getDate());
        dto.setFinished((byte) 1);
        dto.setReportType(InspectTypeEnum.CROP_LINE_OUT.getCode());
        dto.setInstructFormId(printViewDto.getInstructFormId());
        if (formMarkerPropViewDto != null) {
            dto.setInstructFormMarkerPropId(formMarkerPropViewDto.getId());
            dto.setProductInstructCropId(formMarkerPropViewDto.getProductInstructCropId());
            //注： 新逻辑应该是用不到了
            String bagUnique = formMarkerPropViewDto.getProductInstructCropId() + "," + printViewDto.getArticleNo() + "," + printViewDto.getBedNumber() + "," + printViewDto.getMeasures();
            dto.setBagUnique(bagUnique);
        } else {
            String bagUnique = printViewDto.getInstructFormId() + "," + printViewDto.getBedNumber() + "," + printViewDto.getNextId() + "," + printViewDto.getModelPartId();
            dto.setBagUnique(bagUnique);
        }

        return dto;
    }

    private Model getModelByRedis(String modelId) {
        String redisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.PRODUCT_MODEL_ID + modelId;
        Model model = RedisUtils.getCacheObject(redisKey);
        if (Objects.isNull(model)) {
            model = modelBiz.queryById(modelId);
            RedisUtils.setCacheObject(redisKey, model, Duration.ofHours(4));
        }
        return model;
    }

    @Override
    public CombinedPrintProcessVO getCombinedPrintProcess(String printId, ReportRecordMoreQueryVoV2 vo) {

        InstructFormPrintViewDto instructFormPrintViewDto = instructFormPrintClient.queryByPrintId(printId);
        if (Objects.isNull(instructFormPrintViewDto)) {
            throw new ServiceException("菲票不存在！");
        }
        if (CropPrintType.MAX.getValue().equals(instructFormPrintViewDto.getPrintType())) {
            throw new ServiceException("大包码不支持报工");
        }

        if (CropPrintType.REPAIR_PRINT.getValue().equals(instructFormPrintViewDto.getPrintType())) {
            throw new ServiceException("补裁菲票不支持报工");
        }

        //新逻辑直接处理返回
        if (StrUtil.isNotBlank(instructFormPrintViewDto.getCropInstructFormMarkerPropId())) {
            return this.taCombinedPrintProcess(instructFormPrintViewDto, vo);
        }
        // 1. 该包次的款式所有的工序
        List<ModelAnalysisProcessViewDto> modelProcessList = analysisProcessService.queryAudited(ModelAnalysisProcessQueryDto.builder()
                .eqModelId(instructFormPrintViewDto.getModelId())
                .articleNo(instructFormPrintViewDto.getArticleNo()).
                neWorkshopName(DefaultWorkShop.DG.getName()).build());

        if (CollectionUtil.isEmpty(modelProcessList)) {
            throw new ServiceException("该包次的款式暂未配置工序");
        }
        // Step 1: 获取菲票列表（复用 queryPrintList 方法）
//        List<InstructFormPrintViewDto> printList = getPrintList(instructFormPrintViewDto);
//        if (CollectionUtil.isEmpty(printList)) {
//            return new CombinedPrintProcessVO();
//        }
//        InstructFormPrintViewDto printViewDto = printList.get(0);

        InstructFormPrintViewDto printViewDto = instructFormPrintViewDto;
        CombinedPrintProcessVO combinedVO = new CombinedPrintProcessVO();
        // 只保留第一个小包码（即扫码的小包）
        List<InstructFormPrintViewDto> singlePrintList = List.of(printViewDto);
        combinedVO.setPrintList(singlePrintList);
        vo.setBagIdList(Collections.singletonList(printViewDto.getId())); // 设置给工序查询使用
        // Step 3: 获取工序列表（复用 queryProcessList 方法）
        List<BaoGongGetVo> processList = getProcessList(vo.getUserId(), printViewDto, modelProcessList);
        combinedVO.setProcessList(processList);

        return combinedVO;
    }

    /**
     * APP-配套线外报工-关联包及工序查询(同安(涉及大包、小包逻辑))
     *
     * @return
     */
    public CombinedPrintProcessVO taCombinedPrintProcess(InstructFormPrintViewDto printViewDto, ReportRecordMoreQueryVoV2 vo) {
        CombinedPrintProcessVO combinedVO = new CombinedPrintProcessVO();
        //校验大小包扫码报工
        checkPrintReport(printViewDto);
        combinedVO.setPrintList(List.of(printViewDto));

        List<String> articleNoList = Arrays.stream(printViewDto.getArticleNo().split("/")).toList();
        //如果未指定货号，且是多色合裁，则返回对应货号
        if (articleNoList.size() > 1 && StrUtil.isBlank(vo.getArticleNo())){
            combinedVO.setArticleNoList(articleNoList);
            return combinedVO;
        }else if (StrUtil.isBlank(vo.getArticleNo())){
            vo.setArticleNo(printViewDto.getArticleNo());
        }


        //查询工序
        List<ModelAnalysisDispatch> modelAnalysisDispatchList = modelAnalysisDispatchBiz.queryList(ModelAnalysisDispatchQueryDto.builder().modelId(printViewDto.getModelId()).articleNo(vo.getArticleNo()).dispatchType(false).build());
        if (CollUtil.isEmpty(modelAnalysisDispatchList)) {
            throw new ServiceException("该货号未推送工序派工数据:" + printViewDto.getArticleNo());
        }
        // 查询该款式配置的所有工序
        ModelAnalysisDispatchProcessQueryDto processQueryDto = ModelAnalysisDispatchProcessQueryDto.builder()
                .dispatchIdList(modelAnalysisDispatchList.stream().map(ModelAnalysisDispatch::getId).toList())
                //只查询启用的状态
                .disableFlag(Boolean.FALSE)
                .build();
        processQueryDto.setSortColumn("+sortNum");
        List<ModelAnalysisDispatchProcess> analysisDispatchProcesses = modelAnalysisDispatchProcessBiz.queryList(processQueryDto);
        if (CollUtil.isEmpty(analysisDispatchProcesses)) {
            throw new ServiceException("该款式未配置派工工序");
        }
        // 查询指派给用户的工序
        List<String> dispatchProcessIdList = queryUserDispatchProcessIdList(vo, modelAnalysisDispatchList);


        // 查询当前扫码菲票已报工的工序
        List<ReportRecordCrop> recordList = recordCropBiz.queryList(ReportRecordCropQueryDto.builder().articleNo(vo.getArticleNo()).printIdList(List.of(printViewDto.getId())).reportType(InspectTypeEnum.CROP_LINE_OUT.getCode()).build());
        //计算报工菲票总数量
        int maxSum = getReprotMaxSum(printViewDto);

        // 已报工序 -> 总数量 map
        Map<String, Integer> reportedCountMap = recordList.stream().collect(Collectors.groupingBy(ReportRecordCrop::getProcessLibId, Collectors.summingInt(ReportRecordCrop::getReportCount)));
        List<BaoGongGetVo.ProcessInfo> processInfoList = new ArrayList<>();
        //可报工数据
        analysisDispatchProcesses.forEach(dispatchProcess -> {
            //非当前工序分配不处理
            if (!dispatchProcessIdList.contains(dispatchProcess.getId())) {
                return;
            }
            //处理分配工序数据
            BaoGongGetVo.ProcessInfo processInfo = new BaoGongGetVo.ProcessInfo();
            processInfo.setProcessLibId(dispatchProcess.getProcessId());
            processInfo.setProcessLibCode(dispatchProcess.getProcessCode());
            processInfo.setProcessLibName(dispatchProcess.getProcessName());
            processInfo.setComponent(dispatchProcess.getComponent());
            processInfo.setComponentName(dispatchProcess.getComponentName());
            processInfo.setWorkshopId(dispatchProcess.getWorkshopId());
            processInfo.setWorkshopCode(dispatchProcess.getWorkshopCode());
            processInfo.setWorkshopName(dispatchProcess.getWorkshopName());
            // 获取该工序已报数量，计算剩余可报数量
            int alreadyReported = reportedCountMap.getOrDefault(dispatchProcess.getProcessId(), 0);
            int remaining = maxSum - alreadyReported;
            processInfo.setAllowReportNumber(maxSum);
            processInfo.setCurrentNumber(alreadyReported);
            processInfo.setNumber(remaining); // 设置剩余可报数量
            //货号
            processInfo.setArticleNo(vo.getArticleNo());
            processInfoList.add(processInfo);
        });

        // 按工段分组
        Map<String, List<BaoGongGetVo.ProcessInfo>> workshopGrouped = processInfoList.stream().collect(Collectors.groupingBy(BaoGongGetVo.ProcessInfo::getWorkshopId));
        // 构造返回数据
        List<BaoGongGetVo> resultList = new ArrayList<>();
        workshopGrouped.forEach((workshopId, groupedList) -> {
            BaoGongGetVo.ProcessInfo processInfo = groupedList.get(0);

            resultList.add(BaoGongGetVo.builder().workshopId(processInfo.getWorkshopId()).workshopCode(processInfo.getWorkshopCode()).workshopName(processInfo.getWorkshopName()).processInfoList(groupedList).build());
        });
        combinedVO.setProcessList(resultList);
        return combinedVO;
    }

    /**
     * 查询扫码最大报工数
     *
     * @param printViewDto
     * @return
     */
    private int getReprotMaxSum(InstructFormPrintViewDto printViewDto) {
        return printViewDto.getNumber();

//        int maxSum = 0;
//        if (printViewDto.getPrintType().equals(CropPrintType.CLOTH_PRINT.getValue())){
//            //大包取大包数量
//            maxSum = printViewDto.getNumber();
//        }else{
//            //小包取大包数量
//            InstructFormPrintViewDto instructFormPrintViewDto = instructFormPrintClient.queryByPrintId(printViewDto.getParentId());
//            maxSum = instructFormPrintViewDto.getNumber();
//        }
//        return maxSum;
    }

    private List<String> queryUserDispatchProcessIdList(ReportRecordMoreQueryVoV2 vo, List<ModelAnalysisDispatch> modelAnalysisDispatchList) {
        List<ModelAnalysisDispatchProcessPerson> processPersonList = modelAnalysisDispatchProcessPersonBiz.queryList(ModelAnalysisDispatchProcessPersonQueryDto.builder().dispatchIdList(modelAnalysisDispatchList.stream().map(ModelAnalysisDispatch::getId).toList()).userId(vo.getUserId()).build());
        List<String> dispatchProcessIdList;
        if (CollUtil.isNotEmpty(processPersonList)) {
            dispatchProcessIdList = processPersonList.stream().map(ModelAnalysisDispatchProcessPerson::getDispatchProcessId).distinct().toList();
        } else {
            dispatchProcessIdList = new ArrayList<>();
        }
        return dispatchProcessIdList;
    }

    private void checkPrintReport(InstructFormPrintViewDto printViewDto) {
        if (Objects.isNull(printViewDto)) {
            throw new ServiceException("不存在的包id");
        }
        //校验大包、小包
        if (printViewDto.getPrintType().equals(CropPrintType.MIN.getValue())) {
            //1）已报小包校验历史报工大包
            List<ReportRecordCrop> reportRecordCrops = recordCropBiz.queryList(ReportRecordCropQueryDto.builder().printId(printViewDto.getParentId()).build());
            if (CollUtil.isNotEmpty(reportRecordCrops)) {
                throw new ServiceException("该小包码关联大包已报工过");
            }
        } else if (printViewDto.getPrintType().equals(CropPrintType.CLOTH_PRINT.getValue())) {
            //2）已报大包校验历史报工小包
            List<InstructFormPrintViewDto> formPrintViewDtos = instructFormPrintClient.queryList(InstructFormPrintQueryDto.builder().parentId(printViewDto.getId()).build());
            if (CollUtil.isEmpty(formPrintViewDtos)) {
                throw new ServiceException("该大包码未关联小包");
            }
            List<String> printIdList = formPrintViewDtos.stream().map(InstructFormPrintViewDto::getId).toList();
            List<ReportRecordCrop> reportRecordCrops = recordCropBiz.queryList(ReportRecordCropQueryDto.builder().printIdList(printIdList).build());
            if (CollUtil.isNotEmpty(reportRecordCrops)) {
                throw new ServiceException("该大包码关联的小包已报工过");
            }
        }
    }

    /**
     * 获取已经报工过的非票信息
     *
     * @param printViewDto
     * @return
     */
    private List<InstructFormPrintViewDto> getPrintList(InstructFormPrintViewDto printViewDto) {

        // 2. 这个包次的同批次包的所有报工记录
        String bagUnique = printViewDto.getInstructFormId() + "," + printViewDto.getBedNumber() + "," + printViewDto.getNextId() + "," + printViewDto.getModelPartId();

        List<ReportRecordCrop> recordList = recordCropBiz.queryList(ReportRecordCropQueryDto.builder().modelId(printViewDto.getModelId()).eqArticleNo(printViewDto.getArticleNo()).bagUnique(bagUnique).reportType(InspectTypeEnum.CROP_LINE_OUT.getCode()).build());
        if (CollUtil.isEmpty(recordList)) {
            return Collections.singletonList(printViewDto);
        }
        List<String> printIdList = recordList.stream().map(ReportRecordCrop::getPrintId).distinct().toList();
        InstructFormPrintQueryDto printQueryDto = InstructFormPrintQueryDto.builder().instructFormId(printViewDto.getInstructFormId()).bedNumber(printViewDto.getBedNumber()).nextId(printViewDto.getNextId()).modelPartId(printViewDto.getModelPartId()).idList(printIdList)//如果已经报过工就只返回报过的工序
                .printType(printViewDto.getPrintType()).build();

        return instructFormPrintClient.queryList(printQueryDto);
    }

    // 复用 queryProcessList 的核心逻辑
    private List<BaoGongGetVo> getProcessList(String userId, InstructFormPrintViewDto firstPrint, List<ModelAnalysisProcessViewDto> processList) {

        // 2. 该包次的款式所有的已报工记录
        List<ReportRecordCrop> recordList = recordCropBiz.queryList(ReportRecordCropQueryDto.builder().
                modelId(firstPrint.getModelId())
                .articleNo(firstPrint.getArticleNo())
                .printNextId(firstPrint.getNextId())
                .reportType(InspectTypeEnum.CROP_LINE_OUT.getCode()).build());
        //计算菲票总数量
        int maxSum = 0;
        // 获取裁剪信息顺序号的数量 作为可报工最大数量 菲票下的数量不准确
        List<InstructFormCropSortViewDto> instructFormCropSortViewDtos = sortService.queryList(InstructFormCropSortQueryDto.builder()
                .modelId(firstPrint.getModelId())
                .eqArticleNo(firstPrint.getArticleNo()).
                serialNumber(firstPrint.getNextId()).build());
        if (CollUtil.isNotEmpty(instructFormCropSortViewDtos)) {
            maxSum = instructFormCropSortViewDtos.stream().mapToInt(InstructFormCropSortViewDto::getQuality).sum();
        }
        // 算应报工数量
        int finalMaxSum = maxSum;
        // 已报工序 -> 总数量 map
        Map<String, Integer> reportedCountMap = new HashMap<>();
        if (CollUtil.isNotEmpty(recordList)) {
            reportedCountMap = recordList.stream()
                    .collect(Collectors.groupingBy(s -> s.getProcessLibCode() + "-" + s.getWorkshopId(), Collectors.summingInt(ReportRecordCrop::getReportCount)));
        }

        Map<String, Integer> finalReportedCountMap = reportedCountMap;
        List<BaoGongGetVo.ProcessInfo> processInfoList = processList.stream().map(i -> {
            BaoGongGetVo.ProcessInfo processInfo = new BaoGongGetVo.ProcessInfo();
            processInfo.setProcessLibId(i.getProcessId());
            processInfo.setProcessLibCode(i.getProcessCode());
            processInfo.setProcessLibName(i.getProcessName());
            processInfo.setComponent(i.getComponent());
            processInfo.setComponentName(i.getComponentName());
            processInfo.setWorkshopId(i.getWorkshop());
            processInfo.setWorkshopCode(i.getWorkshopNo());
            processInfo.setWorkshopName(i.getWorkshopName());
            // 获取该工序已报数量，计算剩余可报数量
            int alreadyReported = finalReportedCountMap.getOrDefault(i.getProcessCode() + "-" + i.getWorkshop(), 0);
            int remaining = finalMaxSum - alreadyReported;
            processInfo.setAllowReportNumber(finalMaxSum);
            processInfo.setCurrentNumber(alreadyReported);
            // 设置剩余可报数量
            processInfo.setNumber(Math.max(remaining, 0));
            return processInfo;
        }).toList();

        // 查询指派给用户的工序
        List<ModelDispatch> dispatchList = modelDispatchBiz.queryList(ModelDispatchQueryDto.builder()
                .userIds(userId)
                .eqModelId(firstPrint.getModelId())
                .build());
        List<String> userProcessIds = dispatchList.stream().map(ModelDispatch::getProcessLibId).distinct().toList();

        // 指派给我的工序
        List<BaoGongGetVo.ProcessInfo> filtered = processInfoList.stream().filter(i -> userProcessIds.contains(i.getProcessLibId())).toList();


        // 构造返回数据
        List<BaoGongGetVo> resultList = new ArrayList<>();
        if (CollUtil.isNotEmpty(filtered)) {
            //给前端构建的虚拟工段
            resultList.add(BaoGongGetVo.builder().workshopId("zpgw").workshopCode("zpgw").workshopName("指派给我").processInfoList(filtered).build());
        }

        // 按工段分组
        Map<String, List<BaoGongGetVo.ProcessInfo>> workshopGrouped = processInfoList.stream()
                .collect(Collectors.groupingBy(BaoGongGetVo.ProcessInfo::getWorkshopId));
        workshopGrouped.forEach((workshopId, groupedList) -> {
            BaoGongGetVo.ProcessInfo processInfo = groupedList.get(0);
            resultList.add(BaoGongGetVo.builder()
                    .workshopId(processInfo.getWorkshopId())
                    .workshopCode(processInfo.getWorkshopCode())
                    .workshopName(processInfo.getWorkshopName())
                    .processInfoList(groupedList)
                    .build());
        });

        return resultList;
    }

    @Override
    public PageInfo<ReportRecordPTGetVo> queryNewPage(ReportRecordCropQueryDto queryDto) {
        queryDto.setReportType(InspectTypeEnum.CROP_LINE_OUT.getCode());
        PageInfo<ReportRecordCropViewDto> info = recordCropBiz.queryPageGroupOne(queryDto);
        PageInfo<ReportRecordPTGetVo> result = new PageInfo<>();
        if (CollUtil.isEmpty(info.getList())) {
            return result;
        }
        BeanUtils.copyProperties(info, result);
        List<ReportRecordCropViewDto> list = info.getList();
        List<ReportRecordPTGetVo> voList = new ArrayList<>();

        // 获取二级，三级数据的键值对
        List<String> articleNoList = list.stream().map(ReportRecordCropViewDto::getArticleNo).distinct().toList();
        ReportRecordCropQueryDto secondQueryDto = ReportRecordCropQueryDto.builder().articleNoList(articleNoList).reportType(InspectTypeEnum.CROP_LINE_OUT.getCode()).userId(queryDto.getUserId()).startReportDate(queryDto.getStartReportDate()).endReportDate(queryDto.getEndReportDate()).printNextId(queryDto.getPrintNextId()).likeProcessLibName(queryDto.getLikeProcessLibName()).build();
        List<ReportRecordCrop> reportRecordCrops = recordCropBiz.queryList(secondQueryDto);
        // 按 articleNo 分组
        Map<String, List<ReportRecordCrop>> finalSecondMap = Optional.ofNullable(reportRecordCrops).filter(CollUtil::isNotEmpty).map(list1 -> list1.stream().collect(Collectors.groupingBy(ReportRecordCrop::getArticleNo))).orElse(new HashMap<>());

        // 构建返回结果
        list.forEach(i -> {
            ReportRecordPTGetVo vo = ReportRecordPTGetVo.builder().articleNo(i.getArticleNo()).totalCount(i.getReportCount()).build();

            List<ReportRecordCropGetVo> secondList = new ArrayList<>();
            if (CollUtil.isNotEmpty(finalSecondMap) && finalSecondMap.containsKey(i.getArticleNo())) {
                List<ReportRecordCrop> tmpSecond = finalSecondMap.get(i.getArticleNo());

                // 直接将每条记录作为单独的二级数据项进行展示
                tmpSecond.forEach(record -> {
                    ReportRecordCropGetVo secondVo = new ReportRecordCropGetVo();
                    secondVo.setProcessLibCode(record.getProcessLibCode());
                    secondVo.setProcessLibName(record.getProcessLibName());
                    secondVo.setColourDetails(record.getColourDetails());
                    secondVo.setPrintId(String.valueOf(record.getPrintNextId()));
                    secondVo.setId(record.getId());
                    secondVo.setReportDate(record.getReportDate());
                    secondVo.setWorkshopName(record.getWorkshopName());
                    secondVo.setReportCount(record.getReportCount()); // 直接使用单条记录的报工数

                    // 设置审核状态
                    if (0 == record.getAuditStatus()) {
                        secondVo.setBtnsStatus(0); // 可操作
                    } else {
                        secondVo.setBtnsStatus(1); // 已审核不可操作
                    }

                    secondList.add(secondVo);
                });
            }

            vo.setSecondList(secondList);
            voList.add(vo);
        });
        result.setList(voList);
        return result;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Boolean delete(String id) {
        // 根据 id 查询报工记录
        ReportRecordCrop record = recordCropBiz.getById(id);
        if (record == null) {
            throw new ServiceException("报工记录不存在");
        }

        // 检查审核状态，只有待审核状态才能删除
        if (0 != record.getAuditStatus() && 1 != record.getAuditStatus() ) {
            throw new ServiceException("只有待审核状态才能删除报工记录");
        }

        // 删除报工记录
        return recordCropBiz.removeById(id);
    }

    /**
     * 配套生产报工审核列表导出
     *
     * @param params   参数
     * @param response 响应
     * @author lifuhao
     * @date 2025/07/01 10:03:22
     */
    @Override
    public void cropProduceToExamineExport(String params, HttpServletResponse response) {
        // 1.解析参数
        JSONObject parseObject = JSON.parseObject(params);

        // 2.校验导出必填条件 日期和季度选一个
        if ((!parseObject.containsKey("realityDeliveryTimeList") || CollUtil.isEmpty(parseObject.getJSONArray("realityDeliveryTimeList"))) && (!parseObject.containsKey("quarterDictionaryDetailCode") || parseObject.getString("quarterDictionaryDetailCode").isEmpty())) {
            throw new ServiceException("日期和季度必选一个");
        }

        // 3.复用查询逻辑
        RestResult<List<JSONObject>> listRestResult = cropProduceToExamine(params);
        List<JSONObject> dataList = listRestResult.getBody();
        if (dataList == null || dataList.isEmpty()) {
            throw new ServiceException("暂无数据");
        }

        // 4.封装数据
        List<CropProduceToExamineExport> list = new ArrayList<>();
        for (JSONObject jsonObject : dataList) {
            // 转换成json
            String jsonStr = JSON.toJSONString(jsonObject);
            CropProduceToExamineExport cropProduceToExamineExport = JSON.parseObject(jsonStr, CropProduceToExamineExport.class);
            list.add(cropProduceToExamineExport);
        }

        // 5.导出数据
        ExcelUtil.exportExcel(list, "配套生产报工审核导出", CropProduceToExamineExport.class, response);
    }

    /**
     * APP-仓库线外报工顺序号查询
     *
     * @param queryVo 查询vo
     * @return {@link List }<{@link ReportRecordCkxwGetVo }>
     * @author lifuhao
     * @date 2025/08/13 10:23:08
     */
    @Override
    public List<ReportRecordCkxwGetVo> warehouseOfflineReporQuery(ReportRecordCropQueryVo queryVo) {

        if (StrUtil.isBlank(queryVo.getModelId()) || StrUtil.isBlank(queryVo.getProcessLibId()) || StrUtil.isBlank(queryVo.getArticleNo())) {
            throw new ServiceException("款式和工序必填");
        }
        String articleNo = queryVo.getArticleNo();
        if (StrUtil.isNotBlank(queryVo.getUserName())) {
            // 报工人查询 则只查询已经报工的数据
            List<ReportRecordCrop> reportRecordCrops = recordCropBiz.queryList(ReportRecordCropQueryDto.builder().modelId(queryVo.getModelId())
                     .articleNo(articleNo).processLibId(queryVo.getProcessLibId())
                    .likeUserName(queryVo.getUserName()).printNextId(queryVo.getPrintNextId()).build());
            List<ReportRecordCkxwGetVo> resultList = new ArrayList<>();
            for (ReportRecordCrop reportRecordCrop : reportRecordCrops) {
                resultList.add(ReportRecordCkxwGetVo.builder().printNextId(reportRecordCrop.getPrintNextId()).isReport(Boolean.TRUE).totalCount(reportRecordCrop.getReportCount())
//                        .instructFormCropSortId(reportRecordCrop.getProductInstructCropId())
                        .reportDate(reportRecordCrop.getReportDate()).reportPerson(reportRecordCrop.getUpdateName()).build());
            }
            return resultList;
        }

        // 查询当前款和工序已经报过工的数据
        List<ReportRecordCrop> reportRecordCrops = recordCropBiz.queryList(ReportRecordCropQueryDto.builder()
                .modelId(queryVo.getModelId()).processLibId(queryVo.getProcessLibId()).eqArticleNo(articleNo).build());
        // 根据顺序号分组
        Map<Integer, List<ReportRecordCrop>> reportRecordCropsMap = new HashMap<>();
        if (CollUtil.isNotEmpty(reportRecordCrops)) {
            reportRecordCropsMap = reportRecordCrops.stream().collect(Collectors.groupingBy(ReportRecordCrop::getPrintNextId));
        }

        List<InstructFormCropSort> instructFormCropSorts = instructFormCropSortBiz.queryList(InstructFormCropSortQueryDto.builder()
                .modelId(queryVo.getModelId()).articleNo(articleNo).serialNumber(queryVo.getPrintNextId()).build());
        if (CollUtil.isEmpty(instructFormCropSorts)) {
            return null;
        }
        List<ReportRecordCkxwGetVo> resultList = new ArrayList<>();
        Map<Integer, List<ReportRecordCrop>> finalReportRecordCropsMap = reportRecordCropsMap;
        instructFormCropSorts.forEach(i -> {
            ReportRecordCkxwGetVo reportRecordCkxwGetVo = ReportRecordCkxwGetVo.builder().printNextId(i.getSerialNumber()).isReport(Boolean.FALSE).totalCount(i.getQuality()).instructFormCropSortId(i.getId()).build();
            if (finalReportRecordCropsMap.containsKey(i.getSerialNumber())) {
                ReportRecordCrop reportRecordCrop = finalReportRecordCropsMap.get(i.getSerialNumber()).get(0);
                reportRecordCkxwGetVo.setIsReport(Boolean.TRUE);
                reportRecordCkxwGetVo.setReportDate(reportRecordCrop.getReportDate());
                reportRecordCkxwGetVo.setReportPerson(reportRecordCrop.getUpdateName());
            }
            resultList.add(reportRecordCkxwGetVo);
        });
        return resultList;
    }

    /**
     * APP-仓库线外报工-提交
     *
     * @param queryVo 查询vo
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2025/08/14 16:26:00
     */
    @Override
    public Boolean warehouseOfflineReporCreate(ReportRecordCropQueryVo queryVo) {
        // 必传参数校验
        if (StrUtil.isBlank(queryVo.getModelId()) || StrUtil.isBlank(queryVo.getProcessLibId()) || CollUtil.isEmpty(queryVo.getReportRecordCkxwGetVoList())) {
            return false;
        }

        // 查询款式数据
        Model model = modelBiz.queryById(queryVo.getModelId());
        if (model == null) {
            return false;
        }

        // 获取当前操作用户信息
        AccountUserViewDto userViewDto = userClient.getUserById(LoginHelper.getUserId());
        if (userViewDto == null) {
            return false;
        }

        // 查询工序数据
        List<ModelAnalysisProcess> modelAnalysisProcesses = modelAnalysisProcessBiz.queryList(ModelAnalysisProcessQueryDto.builder().modelId(queryVo.getModelId()).processIdList(Arrays.asList(queryVo.getProcessLibId())).build());
        if (CollUtil.isEmpty(modelAnalysisProcesses)) {
            return false;
        }
        ModelAnalysisProcess modelAnalysisProcess = modelAnalysisProcesses.get(0);

        // 查询裁剪顺序号信息
        List<String> instructFormCropSortIdList = queryVo.getReportRecordCkxwGetVoList().stream().map(ReportRecordCkxwGetVo::getInstructFormCropSortId).toList();
        List<InstructFormCropSort> instructFormCropSorts = instructFormCropSortBiz.queryList(InstructFormCropSortQueryDto.builder().idList(instructFormCropSortIdList).build());
        if (CollUtil.isEmpty(instructFormCropSorts)) {
            return false;
        }

        // 查询色组数据
        Map<String, ModelColourGroup> modelColourGroupMap = new HashMap<>();
        List<String> articleNoList = instructFormCropSorts.stream().map(InstructFormCropSort::getArticleNo).toList();
        List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelId(queryVo.getModelId()).colourArticleNoList(articleNoList).build());
        if (CollUtil.isNotEmpty(modelColourGroups)) {
            modelColourGroupMap = modelColourGroups.stream().collect(Collectors.toMap(ModelColourGroup::getColourArticleNo, Function.identity()));
        }

        // 组装报工数据
        List<ReportRecordCropAddDto> addDtoList = new ArrayList<>();
        for (InstructFormCropSort instructFormCropSort : instructFormCropSorts) {
            ReportRecordCropAddDto addDto = ReportRecordCropAddDto.builder().modelId(model.getId()).modelCode(model.getModelCode()).styleClassifyId(model.getStyleClassifyId()).styleClassifyName(model.getStyleClassifyName()).articleNo(instructFormCropSort.getArticleNo()).processLibId(modelAnalysisProcess.getProcessId()).processLibCode(modelAnalysisProcess.getProcessCode()).processLibName(modelAnalysisProcess.getProcessName()).workshopId(modelAnalysisProcess.getWorkshop()).workshopCode(modelAnalysisProcess.getWorkshopNo()).workshopName(modelAnalysisProcess.getWorkshopName()).reportType(InspectTypeEnum.CROP_LINE_OUT.getCode()).userId(userViewDto.getId()).deptId(userViewDto.getDeptId()).workNo(userViewDto.getWorkNo()).userName(userViewDto.getName()).printNextId(instructFormCropSort.getSerialNumber()).printNumber(instructFormCropSort.getQuality()).measures(instructFormCropSort.getMeasures()).reportCount(instructFormCropSort.getQuality()).reportDate(LocalDateTimeUtil.format(LocalDate.now(), "yyyy-MM-dd")).instructFormId(queryVo.getInstructFormId()).auditStatus(0).finished((byte) 1).build();

            if (modelColourGroupMap.containsKey(instructFormCropSort.getArticleNo())) {
                ModelColourGroup modelColourGroup = modelColourGroupMap.get(instructFormCropSort.getArticleNo());
                addDto.setColourDetails(modelColourGroup.getColourDetails());
                addDto.setModelColourGroupId(modelColourGroup.getId());
            }
            addDtoList.add(addDto);
        }

        // 保存报工数据
        if (CollUtil.isNotEmpty(addDtoList)) {
            recordCropBiz.batchAdd(addDtoList);
        }

        return true;
    }

    @Override
    public Boolean batchPass(ReportRecordCropPutVo putVo) {
        if (CollUtil.isEmpty(putVo.getIdList())) {
            throw new ServiceException("未勾选审核数据");
        }
        List<ReportRecordCrop> reportRecordCrops = recordCropBiz.queryList(ReportRecordCropQueryDto.builder().idList(putVo.getIdList()).build());
        if (CollUtil.isEmpty(reportRecordCrops)) {
            throw new ServiceException("未找到数据");
        }
        //报工数量查询
        Map<String, ReportRecordCrop> reportMap = reportRecordCrops.stream().collect(Collectors.toMap(ReportRecordCrop::getId, Function.identity()));

        List<ReportRecordCrop> recordCrops = putVo.getIdList().stream().map(m -> {

            ReportRecordCrop reportRecordCrop = reportMap.get(m);
            if (putVo.getAuditCount() == null) {
                reportRecordCrop.setAuditCount(reportRecordCrop.getReportCount());
            } else if (reportRecordCrop.getReportCount() < putVo.getAuditCount()) {
                throw new ServiceException("审核数量不能大于报工数量");
            } else {
                reportRecordCrop.setAuditCount(putVo.getAuditCount());
            }
            reportRecordCrop.setAuditor(LoginHelper.getUserId());
            reportRecordCrop.setAuditName(LoginHelper.getNickname());
            reportRecordCrop.setAuditTime(LocalDateTime.now());
            reportRecordCrop.setAuditStatus(YieldApproveStatus.APPROVE.getCode());
            return reportRecordCrop;
        }).toList();


        boolean updatedBatchById = recordCropBiz.updateBatchById(recordCrops);
        //处理配套报工数据
        if (StrUtil.isNotBlank(recordCrops.get(0).getInstructFormMarkerPropId())) {

            Map<String, List<ReportRecordCrop>> recordCropGroup = recordCrops.stream().collect(Collectors.groupingBy(g -> g.getModelId() + "," + g.getArticleNo() + "," + g.getProductInstructCropId() + "," + g.getMeasures()));
            //按照不同的货号款式尺码去进行审核计算配套数
            recordCropGroup.forEach((k, v) -> {
                ReportRecordCrop reportRecordCrop = v.get(0);
                //审核通过同步配套进度数据
                handleSyncMatingKittingNum(reportRecordCrop);
            });
            //审核通过同步配套进度数据
            recordCrops.forEach(this::handleSyncMatingKittingNum);
        }

        return updatedBatchById;
    }

    @Override
    public Boolean batchReject(ReportRecordCropPutVo putVo) {
        if (CollUtil.isEmpty(putVo.getIdList())) {
            throw new ServiceException("未勾选审核数据");
        }
        List<ReportRecordCrop> recordCrops = putVo.getIdList().stream().map(m -> ReportRecordCrop.builder().id(m).auditStatus(YieldApproveStatus.REJECT.getCode()).auditor(LoginHelper.getUserId()).auditName(LoginHelper.getNickname()).auditTime(LocalDateTime.now()).build()).toList();
        return recordCropBiz.updateBatchById(recordCrops);
    }

    /**
     * 更新配套生产报工数
     *
     * @param putVo
     * @return
     */
    @Override
    public Boolean updateNumBGForPC(ReportRecordCropPutVo putVo) {


        ReportRecordCrop reportRecordCrop = recordCropBiz.queryById(putVo.getId());
        if (!reportRecordCrop.getAuditStatus().equals(YieldApproveStatus.SUBMIT.getCode())) {
            throw new ServiceException("已审核通过不可编辑数量");
        }

        return recordCropBiz.updateById(ReportRecordCrop.builder().id(putVo.getId()).reportCount(putVo.getReportCount()).build());

    }

    @Override
    public Boolean addBgForPcExamine(ReportRecordForPCPostVo vo) {

        if (StrUtil.isBlank(vo.getModelId()) || StrUtil.isBlank(vo.getArticleNo()) || vo.getPrintNextId() == null) {
            throw new ServiceException("参数异常 款式/货号/顺序号参数不能为空!");
        }
        AccountUserViewDto userViewDto = userClient.getUserById(vo.getUserId());
        if (Objects.isNull(userViewDto)) {
            throw new ServiceException("用户不存在");
        }
        ModelAnalysisProcess process = modelAnalysisProcessBiz.queryByModel(ModelAnalysisProcessQueryDto.builder().eqProcessCode(vo.getProcessLibCode()).eqProcessName(vo.getProcessLibName()).build());
        if (Objects.isNull(process)) {
            throw new ServiceException("工序名与工序编码不存在工序分析中，请确认是否输入正确");
        }

        ReportRecordCropAddDto dto = new ReportRecordCropAddDto();
        if (StrUtil.isNotBlank(vo.getReportRecordCropId())) {
            ReportRecordCrop recordCrop = recordCropBiz.queryById(vo.getReportRecordCropId());
            if (!Objects.isNull(recordCrop)) {
                BeanUtils.copyProperties(recordCrop, dto);
            }
        } else {
            setRecordCropDto(vo, dto, process);
        }
        dto.setProcessLibId(process.getProcessId());
        dto.setProcessLibCode(vo.getProcessLibCode());
        dto.setProcessLibName(vo.getProcessLibName());
        dto.setReportCount(vo.getReportCount());
        dto.setReportDate(vo.getReportDate());
        dto.setUserId(userViewDto.getId());
        dto.setWorkNo(userViewDto.getWorkNo());
        dto.setUserName(userViewDto.getName());
        dto.setDeptId(userViewDto.getDeptId());
        dto.setAuditStatus(YieldApproveStatus.INIT.getCode());
        dto.setCreator(null);
        dto.setCreateName(null);
        dto.setUpdater(null);
        dto.setUpdateName(null);
        dto.setUpdateTime(null);

        // 查询顺序号信息
        InstructFormCropSort formCropSort = instructFormCropSortBiz.queryByModel(
                InstructFormCropSortQueryDto.builder().modelId(dto.getModelId())
                        .articleNo(dto.getArticleNo()).serialNumber(dto.getPrintNextId()).build());
        if (Objects.isNull(formCropSort)) {
            throw new ServiceException("工作指令单顺序号不存在");
        }

        // 查询已有报工记录
        ReportRecordCropQueryDto cropQueryDto = ReportRecordCropQueryDto.builder()
                .modelId(dto.getModelId())
                .articleNo(dto.getArticleNo())
                .printNextId(dto.getPrintNextId())
                .processLibCode(dto.getProcessLibCode())
                .reportType(InspectTypeEnum.CROP_LINE_OUT.getCode())
                .build();
        List<ReportRecordCrop> recordCrops = recordCropBiz.queryList(cropQueryDto);

        // 校验报工数量
        int currentReportCount = dto.getReportCount();
        int maxQuality = formCropSort.getQuality();
        int existingSum = CollectionUtil.isNotEmpty(recordCrops) ?
                recordCrops.stream().mapToInt(ReportRecordCrop::getReportCount).sum() : 0;

        if (existingSum + currentReportCount > maxQuality) {
            throw new ServiceException("报工数量不能大于工作指令单顺序号数量");
        }

        return recordCropBiz.add(dto);
    }

    private void setRecordCropDto(ReportRecordForPCPostVo vo, ReportRecordCropAddDto dto, ModelAnalysisProcess process) {
        Model model = modelBiz.queryById(vo.getModelId());
        if (Objects.isNull(model)) {
            throw new ServiceException("款式不存在");
        }
        List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().eqModelId(vo.getModelId()).colourArticleNo(vo.getArticleNo()).build());
        if (CollUtil.isEmpty(modelColourGroups)) {
            throw new ServiceException("货号信息不存在");
        }
        // 查询菲票数据
        List<InstructFormPrintViewDto> allPrintList = instructFormPrintClient.queryList(InstructFormPrintQueryDto.builder().modelId(model.getId()).eqArticleNo(vo.getArticleNo()).nextId(vo.getPrintNextId()).measures(vo.getMeasures()).build());
        if (CollUtil.isEmpty(allPrintList)) {
            throw new ServiceException("菲票信息不存在");
        }
        InstructFormPrintViewDto printViewDto = allPrintList.get(0);
        String bagUnique = printViewDto.getSuit() + "," + printViewDto.getCropInstructFormMarkerPropId() + "," + printViewDto.getBedNumber() + "," + printViewDto.getMeasures() + "," + printViewDto.getMeasuresSort();
        ModelColourGroup modelColourGroup = modelColourGroups.get(0);
        dto.setTenantId(LoginHelper.getTenantId());
        dto.setModelId(model.getId());
        dto.setModelCode(model.getModelCode());
        dto.setStyleClassifyId(model.getStyleClassifyId());
        dto.setStyleClassifyName(model.getStyleClassifyName());
        dto.setModelColourGroupId(modelColourGroup.getId());
        dto.setColourDetails(modelColourGroup.getColourDetails());
        dto.setArticleNo(modelColourGroup.getColourArticleNo());
        dto.setWorkshopId(process.getWorkshop());
        dto.setWorkshopCode(process.getWorkshopNo());
        dto.setWorkshopName(process.getWorkshopName());
        dto.setReportType(InspectTypeEnum.CROP_LINE_OUT.getCode());
        dto.setBedNumber(printViewDto.getBedNumber());
        dto.setModelPartCode(printViewDto.getModelPartCode());
        dto.setModelPartName(printViewDto.getModelPartName());
        dto.setPrintId(printViewDto.getId());
        dto.setInstructFormMarkerPropId(printViewDto.getCropInstructFormMarkerPropId());
        dto.setInstructFormId(printViewDto.getInstructFormId());
        dto.setPrintCropTimes(printViewDto.getCropTimes());
        dto.setPrintPartCode(printViewDto.getPartCode());
        dto.setPrintNextId(printViewDto.getNextId());
        dto.setPrintPackageNumber(printViewDto.getPackageNumber());
        dto.setPrintNumber(printViewDto.getNumber());
        dto.setPrintPiecesCopy(printViewDto.getPiecesCopy());
        dto.setPrintPgNumber(printViewDto.getPgNumber());
        dto.setPrintFlowDirection(printViewDto.getFlowDirection());
        dto.setPrintSort(printViewDto.getSort());
        dto.setPrintCode(printViewDto.getCode());
        dto.setBagUnique(bagUnique);
        dto.setBagType(printViewDto.getPrintType().byteValue());
        dto.setMeasures(printViewDto.getMeasures());
        dto.setCropCode(printViewDto.getCropCode());
//        dto.setAuditStatus(YieldApproveStatus.APPROVE.getCode());
        dto.setFinished((byte) 1);
        dto.setItemColour(printViewDto.getItemColour());
        dto.setProductInstructCropId(printViewDto.getProductInstructCropId());
    }


    /**
     * 配套报工分组分页查询
     *
     * @param cropQueryDto 查询参数
     * @return {@link PageInfo }<{@link ReportYieldGetVo }>
     */
    @Override
    public PageInfo<ReportYieldGetVo> outPutPage(ReportRecordCropQueryDto cropQueryDto) {
        List<String> reportDateList = cropQueryDto.getReportDateList();
        if (CollUtil.isEmpty(reportDateList)) {
            throw new ServiceException("请选择查询日期区间");
        }
        cropQueryDto.setStartReportDate(reportDateList.get(0));
        cropQueryDto.setEndReportDate(reportDateList.get(1));
        cropQueryDto.setAuditStatusList(List.of(YieldApproveStatus.APPROVE.getCode(), YieldApproveStatus.END.getCode()));
        cropQueryDto.setSortColumn("+workshop_code");
        cropQueryDto.setReportType(InspectTypeEnum.CROP_LINE_OUT.getCode());
        List<ReportRecordCrop> reportRecordCropList = recordCropBiz.queryList(cropQueryDto);
        if (CollUtil.isEmpty(reportRecordCropList)) {
            return new PageInfo<>();
        }

        // 提取主键信息
        List<String> modelIdList = new ArrayList<>();
        Map<String, List<ReportRecordCrop>> modelWorkshopMap = new HashMap<>();
        Set<String> modelIdSet = new HashSet<>();
        // 根据款式主键工段+进行分组
        initReportRecordCrop(reportRecordCropList, modelIdSet, modelIdList, modelWorkshopMap);
        List<Model> modelList = modelBiz.queryList(ModelQueryDto.builder().idList(modelIdList).build());
        Map<String, Model> modelMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelList)) {
            modelMap = modelList.stream().collect(Collectors.toMap(Model::getId, Function.identity()));
        }

        // 查询工作指令单顺序号
        List<InstructFormCropSort> instructFormCropSorts = instructFormCropSortBiz.queryList(InstructFormCropSortQueryDto
                .builder().modelIdList(modelIdList).build());
        Map<String, Set<Integer>> instructFormCropMap = new HashMap<>();
        if (CollUtil.isNotEmpty(instructFormCropSorts)) {
            instructFormCropMap = instructFormCropSorts.stream().collect(Collectors.groupingBy(InstructFormCropSort::getModelId,
                    Collectors.mapping(InstructFormCropSort::getSerialNumber, Collectors.toSet())));
        }

        List<ReportYieldGetVo> reportYieldGetVoList = new ArrayList<>();
        for (Map.Entry<String, List<ReportRecordCrop>> modelWorkshopEntry : modelWorkshopMap.entrySet()) {
            String[] modelAndCodeKey = modelWorkshopEntry.getKey().split("-", 2); // 限制分割数量
            String modelId = modelAndCodeKey[0];
            String workshopCode = modelAndCodeKey[1];

            ReportYieldGetVo yieldGetVo = new ReportYieldGetVo();
            Model model = modelMap.get(modelId);
            if (model != null) {
                yieldGetVo.setModelCode(model.getModelCode());
                yieldGetVo.setStageDictionaryDetailName(model.getStageDictionaryDetailName());
                yieldGetVo.setQuarterDictionaryDetailName(model.getQuarterDictionaryDetailName());
            }
            yieldGetVo.setWorkshopCode(workshopCode);
            yieldGetVo.setWorkshopName(WorkshopCodeEnum.getNameByCode(workshopCode));

            Set<Integer> serialNumberSet = instructFormCropMap.get(modelId);

            // 已审核的顺序号
            Set<Integer> reportOrderSet = new HashSet<>();
            // 已上报的顺序号 -> 就是对应的sync_time 这个字段不为空的数据
            Set<Integer> reportAuditSet = new HashSet<>();
            // 未上报顺序号
            Set<Integer> reportNoAuditSet = new HashSet<>();

            List<ReportRecordCrop> entryValues = modelWorkshopEntry.getValue();
            for (ReportRecordCrop reportRecordCrop : entryValues) {
                Integer printNextId = reportRecordCrop.getPrintNextId();
                reportOrderSet.add(printNextId);
                if (reportRecordCrop.getSyncTime() != null) {
                    reportAuditSet.add(printNextId);
                } else {
                    reportNoAuditSet.add(printNextId);
                }
            }

            // 未审核顺序号 -> 工作指令单-组长已审核顺序号
            Set<Integer> reportNoAuditOrderSet = new HashSet<>();
            if (CollUtil.isNotEmpty(serialNumberSet)) {
                for (Integer serialNumber : serialNumberSet) {
                    if (!reportOrderSet.contains(serialNumber)) {
                        reportNoAuditOrderSet.add(serialNumber);
                    }
                }
            }

            yieldGetVo.setLeaderApprovalOrder(buildOrderString(reportOrderSet));
            yieldGetVo.setFinanceReportOrder(buildOrderString(reportAuditSet));
            yieldGetVo.setUnFinanceReportOrder(buildOrderString(reportNoAuditSet));
            yieldGetVo.setUnReportOrder(buildOrderString(reportNoAuditOrderSet));
            reportYieldGetVoList.add(yieldGetVo);
        }

        int size = reportYieldGetVoList.size();
        Integer queryDtoSize = cropQueryDto.getSize();
        PageInfo<ReportYieldGetVo> srcPageInfo = new PageInfo<>(reportYieldGetVoList);
        srcPageInfo.setPageSize(queryDtoSize);
        srcPageInfo.setTotal(size);
        srcPageInfo.setPages((size + queryDtoSize - 1) / queryDtoSize);
        srcPageInfo.setPageNum(cropQueryDto.getIndex());
        return srcPageInfo;
    }

    /**
     *  初始化报工列表
     *
     * @param reportRecordCropList 报工列表
     * @param modelIdSet 样式主键集合
     * @param modelIdList 样式主键
     * @param modelWorkshopMap 样式工段
     */
    private void initReportRecordCrop(List<ReportRecordCrop> reportRecordCropList, Set<String> modelIdSet, List<String> modelIdList, Map<String, List<ReportRecordCrop>> modelWorkshopMap) {
        for (ReportRecordCrop recordCrop : reportRecordCropList) {
            String modelId = recordCrop.getModelId();
            if (modelIdSet.add(modelId)) {
                modelIdList.add(modelId);
            }
            String key = recordCrop.getModelId() + "-" + recordCrop.getWorkshopCode();
            modelWorkshopMap.computeIfAbsent(key, k -> new ArrayList<>()).add(recordCrop);
        }
    }

    /**
     *  构建顺序号字符串
     *
     * @param orderSet 顺序号集合
     * @return {@link String }
     */
    private String buildOrderString(Set<Integer> orderSet) {
        if (CollUtil.isEmpty(orderSet)) {
            return "";
        }
        return orderSet.stream()
                .sorted()
                .map(String::valueOf)
                .collect(Collectors.joining(","));
    }


    /**
     *  配套报工审核-新增报工-数据初始化
     *
     * @param cropQueryDto 查询参数
     * @return {@link Boolean }
     */
    @Override
    public Boolean cropReportReviewAdd(ReportRecordCropQueryDto cropQueryDto) {
        List<String> reportDateList = cropQueryDto.getReportDateList();
        String workshopCode = cropQueryDto.getWorkshopCode();
        if (CollUtil.isEmpty(reportDateList) || StrUtil.isBlank(workshopCode)) {
            throw new ServiceException("报工时间和工段必填");
        }

        cropQueryDto.setReportType(InspectTypeEnum.CROP_LINE_OUT.getCode());
        cropQueryDto.setStartReportDate(reportDateList.get(0));
        cropQueryDto.setEndReportDate(reportDateList.get(1));
        List<ReportRecordCrop> reportRecordCropList = recordCropBiz.queryList(cropQueryDto);
        if (CollUtil.isEmpty(reportRecordCropList)) {
            throw new ServiceException("无配套线外报工数据");
        }
        // 款式主键
        Set<String> modelIdSet = new HashSet<>();
        // 顺序号
        Set<Integer> serialNumberSet = new HashSet<>();
        Map<String , List<ReportRecordCrop> > modelWorkshopMap = new HashMap<>();
        for (ReportRecordCrop reportRecordCrop : reportRecordCropList) {
            String modelId = reportRecordCrop.getModelId();
            modelIdSet.add(modelId);
            serialNumberSet.add(reportRecordCrop.getPrintNextId());
            String key = reportRecordCrop.getModelId() + "_" + reportRecordCrop.getArticleNo() + "_" + reportRecordCrop.getPrintNextId();
            modelWorkshopMap.computeIfAbsent(key, k -> new ArrayList<>()).add(reportRecordCrop);
        }
        List<String> modelIdList = new ArrayList<>(modelIdSet);
        List<Integer> serialNumberList = new ArrayList<>(serialNumberSet);
        // 查询工作指令单
        Map<String, InstructFormCropSort> instructFormCropSortMap = getFormCropSortMap(modelIdList, serialNumberList);
        // 查询工序信息
        Map<String, Set<String>> analysisProcessGroup = getProcessGroup(modelIdList, workshopCode);
        // 查询双周计划
        Map<String, BiweeklyPlanItem> planItemMap = getBiweeklyPlanItemMap(modelIdList, serialNumberList);
        // 查询审核总表
        Map<String, ReportRecordCropWorkshopAudit> auditMap = getAuditMap(modelIdList, serialNumberList);
        List<ReportRecordCropWorkshopAuditAddDto> addDtoList = new ArrayList<>();
        for (Map.Entry<String, List<ReportRecordCrop>> workshopEntry : modelWorkshopMap.entrySet()) {
            String workshopEntryKey = workshopEntry.getKey();
            String[] splitKey = workshopEntryKey.split("_");
            String nextIdKey = splitKey[0] + "-" + splitKey[2];
            // 存在审核记录就不走后续逻辑
            if (auditMap.containsKey(nextIdKey)) {
                continue;
            }

            // 判断当前报工数据是否都已经审核了
            List<ReportRecordCrop> reportRecordCrops = workshopEntry.getValue();
            boolean anyMatch = reportRecordCrops.stream().anyMatch(recordCrop -> YieldApproveStatus.INIT.getCode()
                    .equals(recordCrop.getAuditStatus()));
            if (anyMatch) {
                continue;
            }
            // 取最小审核时间的报工数据
            ReportRecordCrop minAuditTimeRecordCrop = reportRecordCrops.stream()
                    .min(Comparator.comparing(ReportRecordCrop::getAuditTime)).orElse(null);
            if (minAuditTimeRecordCrop == null) {
                continue;
            }
            InstructFormCropSort formCropSort = instructFormCropSortMap.get(nextIdKey);
            if (formCropSort == null) {
                continue;
            }
            Set<String> processList = analysisProcessGroup.get(splitKey[0] + "-" + splitKey[1]);
            if (CollUtil.isEmpty(processList)) {
                continue;
            }

            Map<String, Integer> reportCountMap = reportRecordCrops.stream()
                    .collect(Collectors.groupingBy(ReportRecordCrop::getProcessLibCode, Collectors.summingInt(ReportRecordCrop::getReportCount)));
            if (!reportCountMap.keySet().containsAll(processList)) {
                continue;
            }

            Integer quality = formCropSort.getQuality();
            boolean countMatch = reportCountMap.values().stream()
                    .allMatch(count -> Objects.equals(count, quality));
            if (!countMatch) {
                continue;
            }

            // 数据封装
            ReportRecordCropWorkshopAuditAddDto workshopAuditAddDto = new ReportRecordCropWorkshopAuditAddDto();
            workshopAuditAddDto.setInstructFormCropSortId(formCropSort.getId());
            workshopAuditAddDto.setModelId(formCropSort.getModelId());
            workshopAuditAddDto.setModelCode(minAuditTimeRecordCrop.getModelCode());
            workshopAuditAddDto.setArticleNo(formCropSort.getArticleNo());
            workshopAuditAddDto.setColour(formCropSort.getColour());
            workshopAuditAddDto.setSerialNumber(quality);
            workshopAuditAddDto.setMeasures(formCropSort.getMeasures());
            workshopAuditAddDto.setNumber(formCropSort.getQuality());
            workshopAuditAddDto.setWorkshopCode(workshopCode);
            workshopAuditAddDto.setWorkshopName(WorkshopCodeEnum.getNameByCode(workshopCode));
            workshopAuditAddDto.setAuditStatus(true);
            workshopAuditAddDto.setAuditDate(LocalDate.from(minAuditTimeRecordCrop.getAuditTime()));
            BiweeklyPlanItem biweeklyPlanItem = planItemMap.get(nextIdKey);
            if (biweeklyPlanItem != null) {
                workshopAuditAddDto.setProductBiweeklyPlanItemId(biweeklyPlanItem.getId());
            }
            addDtoList.add(workshopAuditAddDto);
        }
        if (CollUtil.isEmpty(addDtoList)) {
            throw new ServiceException("无配套线外报工数据");
        }
        return recordCropWorkshopAuditBiz.batchAdd(addDtoList);
    }

    /**
     *  获取审核总表
     *
     * @param modelIdList 款式主键列表
     * @param serialNumberList 顺序号列表
     * @return {@link Map }<{@link String }, {@link ReportRecordCropWorkshopAudit }>
     */
    private Map<String, ReportRecordCropWorkshopAudit> getAuditMap(List<String> modelIdList, List<Integer> serialNumberList) {
        List<ReportRecordCropWorkshopAudit> auditList = recordCropWorkshopAuditBiz.queryList(ReportRecordCropWorkshopAuditQueryDto
                .builder().modelIdList(modelIdList).serialNumberList(serialNumberList).build());
        if (CollUtil.isEmpty(auditList)) {
            return new HashMap<>();
        }
        return auditList.stream().collect(Collectors
                .toMap(audit -> audit.getModelId() + "-" + audit.getSerialNumber(), Function.identity(), (a, b) -> a));
    }

    /**
     * 获取工作指令单
     *
     * @param modelIdList 款式主键列表
     * @param serialNumberList 顺序号列表
     * @return {@link Map }<{@link String }, {@link InstructFormCropSort }>
     */
    private Map<String, InstructFormCropSort> getFormCropSortMap(List<String> modelIdList, List<Integer> serialNumberList) {
        List<InstructFormCropSort> instructFormCropSorts = instructFormCropSortBiz.queryList(InstructFormCropSortQueryDto
                .builder().modelIdList(modelIdList).serialNumberList(serialNumberList).build());
        if (CollUtil.isEmpty(instructFormCropSorts)) {
            throw new ServiceException("查询不到工作指令单顺序号");
        }
        // 进行分组
        return instructFormCropSorts.stream().collect(Collectors
                .toMap(crop -> crop.getModelId() + "-" + crop.getSerialNumber(), Function.identity(), (a, b) -> a));
    }

    /**
     *  获取工序信息
     *
     * @param modelIdList 款式主键列表
     * @param workshopCode 工段代码
     * @return {@link Map }<{@link String }, {@link List }<{@link String }>>
     */
    private Map<String, Set<String>> getProcessGroup(List<String> modelIdList, String workshopCode) {
        List<ModelAnalysisProcess> analysisProcessList = modelAnalysisProcessBiz.queryList(ModelAnalysisProcessQueryDto.builder()
                .modelIdList(modelIdList).workshopNo(workshopCode).build());
        if (CollUtil.isEmpty(analysisProcessList)) {
            throw new ServiceException("查询不到工序信息");
        }
        return analysisProcessList.stream().collect(Collectors
                .groupingBy(process -> process.getModelId() + "-" + process.getArticleNo(),
                        Collectors.mapping(ModelAnalysisProcess::getProcessCode, Collectors.toSet())));
    }

    /**
     *  获取双周计划明细
     *
     * @param modelIdList 款式主键列表
     * @param serialNumberList 顺序号列表
     * @return {@link Map }<{@link String }, {@link BiweeklyPlanItem }>
     */
    private Map<String, BiweeklyPlanItem> getBiweeklyPlanItemMap(List<String> modelIdList, List<Integer> serialNumberList) {
        List<BiweeklyPlanItem> biweeklyPlanItemList = biweeklyPlanItemBiz.queryList(BiweeklyPlanItemQueryDto.builder()
                .modelIdList(modelIdList).serialNumberList(serialNumberList).build());
        Map<String, BiweeklyPlanItem> planItemMap = new HashMap<>();
        if (CollUtil.isNotEmpty(biweeklyPlanItemList)) {
            planItemMap = biweeklyPlanItemList.stream().collect(Collectors.toMap(item -> item.getModelId() + "-" + item.getSerialNumber(),
                    Function.identity(), (a, b) -> a));
        }
        return planItemMap;
    }


    /**
     * 获取未完成报工数据
     *
     * @param cropQueryDto 查询参数
     * @return {@link List }<{@link ReportRecordCropGetVo }>
     */
    @Override
    public List<JSONObject> unfinishedRecordCrop(ReportRecordCropQueryDto cropQueryDto) {
        List<String> reportDateList = cropQueryDto.getReportDateList();
        if (CollUtil.isEmpty(reportDateList)) {
            throw new ServiceException("请选择日期区间");
        }

        // 工段字段
        String workshopCode = cropQueryDto.getWorkshopCode();
        List<ReportRecordCrop> reportRecordCropList = recordCropBiz.queryList(ReportRecordCropQueryDto.builder()
                .workshopCode(workshopCode)
                .reportType(InspectTypeEnum.CROP_LINE_OUT.getCode())
                .auditStatus(cropQueryDto.getAuditStatus())
                .startReportDate(reportDateList.get(0))
                .endReportDate(reportDateList.get(1)).build());
        if (CollUtil.isEmpty(reportRecordCropList)) {
            return new ArrayList<>();
        }
        // 提取报工数据对应的款式主键
        Set<String> modelIdSet = new HashSet<>();
        Set<Integer> serialNumberSet = new HashSet<>();
        Map<String, Map<String, List<ReportRecordCrop>>> recordCropGroup = new HashMap<>();
        for (ReportRecordCrop recordCrop : reportRecordCropList) {
            modelIdSet.add(recordCrop.getModelId());
            serialNumberSet.add(recordCrop.getPrintNextId());
            String outerKey = recordCrop.getModelId() + "_" + recordCrop.getArticleNo() + "_" + recordCrop.getPrintNextId();
            String innerKey = recordCrop.getWorkshopCode();
            recordCropGroup.computeIfAbsent(outerKey, k -> new HashMap<>())
                    .computeIfAbsent(innerKey, k -> new ArrayList<>()).add(recordCrop);
        }

        List<String> modelIdList = new ArrayList<>(modelIdSet);
        List<Integer> serialNumberList = new ArrayList<>(serialNumberSet);
        List<InstructFormCropSort> instructFormCropSorts = instructFormCropSortBiz.queryList(InstructFormCropSortQueryDto
                .builder().modelIdList(modelIdList).serialNumberList(serialNumberList).build());
        if (CollUtil.isEmpty(instructFormCropSorts)) {
            throw new ServiceException("查询不到工作指令单顺序号");
        }

        Map<String, Integer> formCropSortMap = instructFormCropSorts.stream().collect(Collectors
                .toMap(crop -> crop.getModelId() + "-" + crop.getSerialNumber(), InstructFormCropSort::getQuality, (a, b) -> a));
        // 查询工序
        List<ModelAnalysisProcess> modelAnalysisProcessList = modelAnalysisProcessBiz.queryList(ModelAnalysisProcessQueryDto.builder()
                .modelIdList(modelIdList).workshopNo(workshopCode).build());
        if (CollUtil.isEmpty(modelAnalysisProcessList)) {
            throw new ServiceException("查询不到工序信息");
        }
        Map<String, Set<String>> analysisProcessMap = modelAnalysisProcessList.stream().collect(Collectors.groupingBy(process -> process.getModelId() + "-" + process.getArticleNo() + "-" + process.getWorkshopNo(),
                Collectors.mapping(ModelAnalysisProcess::getProcessCode, Collectors.toSet())));

        List<JSONObject> resultList = new ArrayList<>();
        for (Map.Entry<String, Map<String, List<ReportRecordCrop>>> recordCropEntry : recordCropGroup.entrySet()) {
            String outerKey = recordCropEntry.getKey();
            String[] outerKeyStr = outerKey.split("_");
            String modelId = outerKeyStr[0];
            String articleNo = outerKeyStr[1];
            String serialNumber = outerKeyStr[2];

            Integer cropSortQuality = formCropSortMap.get(modelId + "-" + serialNumber);
            if (cropSortQuality == null) {
                continue;
            }
            Map<String, List<ReportRecordCrop>> recordCropEntryValue = recordCropEntry.getValue();
            for (Map.Entry<String, List<ReportRecordCrop>> workshopCodeEntry : recordCropEntryValue.entrySet()) {
                String workshopCodeEntryKey = workshopCodeEntry.getKey();
                String analysisProcessKey = modelId + "-" + articleNo + "-" + workshopCodeEntryKey;
                Set<String> analysisProcessCode = analysisProcessMap.get(analysisProcessKey);
                if (CollUtil.isEmpty(analysisProcessCode)) {
                    continue;
                }
                List<ReportRecordCrop> workshopCodeEntryValue = workshopCodeEntry.getValue();

                Map<String, Integer> reportCountMap = workshopCodeEntryValue.stream()
                        .collect(Collectors.groupingBy(ReportRecordCrop::getProcessLibCode, Collectors.summingInt(ReportRecordCrop::getReportCount)));
                boolean isAll = reportCountMap.keySet().containsAll(analysisProcessCode);
                boolean isAllReport = isAll && reportCountMap.values().stream()
                        .allMatch(count -> count.equals(cropSortQuality));

                if (!isAllReport) {
                    JSONObject jsonObject = new JSONObject();
                    jsonObject.put("modelId", modelId);
                    jsonObject.put("articleNo", articleNo);
                    jsonObject.put("serialNumber", serialNumber);
                    jsonObject.put("workshopCode", workshopCodeEntryKey);
                    resultList.add(jsonObject);
                }
            }
        }
        return resultList;
    }
}
