package com.cnatii.mom.pdm.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.http.TotalVO;
import com.cnatii.mom.common.data.client.DataBrandClient;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.dto.query.DataBrandQueryDto;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataBrandViewDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.pdm.SamplingTaskProocessStatus;
import com.cnatii.mom.common.enums.pdm.SamplingTaskStatus;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.pdm.dto.query.*;
import com.cnatii.mom.common.pdm.dto.view.DevelopProblemItemViewDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskAllocationViewDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskProocessViewDto;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.client.ProductModelColourGroupClient;
import com.cnatii.mom.common.product.dto.query.ModelColourGroupQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelColourGroupViewDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.pdm.biz.*;
import com.cnatii.mom.pdm.entity.ModelSamplingTask;
import com.cnatii.mom.pdm.entity.SeamingReport;
import com.cnatii.mom.pdm.mapper.ModelSamplingTaskAllocationMapper;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.service.PdmReportService;
import com.cnatii.mom.pdm.vo.output.*;
import com.cnatii.mom.pdm.vo.poi.EasySampleCapacityDetailVo;
import com.cnatii.mom.pdm.vo.poi.EasySampleCapacitySummaryVo;
import com.cnatii.mom.pdm.vo.query.SampleCapacityQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 班组管理表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Service
@RequiredArgsConstructor
public class PdmReportServiceImpl implements PdmReportService {
    @Resource
    private ModelSamplingTaskAllocationBiz allocationBiz;

    @Resource
    private DataBrandClient brandClient;

    @Resource
    private DataDictionaryDetailClient detailClient;

    @Resource
    private ModelSamplingTaskBiz modelSamplingTaskBiz;

    @Resource
    private ProductModelClient modelClient;

    @Resource
    private ProductModelColourGroupClient colourGroupClient;

    @Resource
    private SeamingReportBiz seamingReportBiz;

    @Resource
    private ModelSamplingTaskProocessBiz processBiz;

    @Resource
    private AccountUserClient userClient;

    @Resource
    private DevelopProblemItemBiz itemBiz;



    /**
     *  样衣产能汇总
     *
     * @param putVo 查询vo
     * @return {@link PageInfo }<{@link SampleCapacitySummaryVo }>
     */
    @Override
    public RestResult<List<SampleCapacitySummaryVo>> sampleCapacitySummary(SampleCapacityQueryVo putVo) {
        // 获取查询参数
        List<String> dateList = putVo.getDayDateList();
        if (CollUtil.isEmpty(dateList)) {
            throw new ServiceException("请选择日期");
        }
        ModelSamplingTaskAllocationQueryDto queryDto = getAllocationQueryDto(dateList, putVo);
        List<ModelSamplingTaskAllocationViewDto> viewDtoList = allocationBiz.querySampleSummaryList(queryDto);
        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        // 分组
        Map<GroupingKey, List<ModelSamplingTaskAllocationViewDto>> taskAllocationMap =
                viewDtoList.stream().collect(Collectors.groupingBy(task ->
                        new GroupingKey(
                                task.getWorkTeamId(),
                                task.getQuarterDictionaryDetailCode(),
                                task.getStageDictionaryDetailCode(),
                                task.getBrandId(),
                                task.getReprintTimes())));
        // 品牌
        Map<String, String> brandMap = getBrandMap();
        // 阶段
        Map<String, String> stageMap = getDictionaryDetailMap(SelectDataSource.DEVELOPMENT_PHASE.getCode(), "1", null);
        // 季度
        Map<String, String> quarterMap = getDictionaryDetailMap(SelectDataSource.QUARTER.getCode(), null, null);
        // 遍历
        List<SampleCapacitySummaryVo> summaryVoList = new ArrayList<>(taskAllocationMap.keySet().size());
        Byte prepareCode = SamplingTaskStatus.PREPARE.getCode();
        Byte completeCode = SamplingTaskStatus.COMPLETE.getCode();
        // 总生产中款数
        Integer totalProductionNum = 0;
        // 总完成中款数
        Integer totalCompleteNum = 0;
        for (Map.Entry<GroupingKey, List<ModelSamplingTaskAllocationViewDto>> all : taskAllocationMap.entrySet()) {
            List<ModelSamplingTaskAllocationViewDto> taskAllocationViewDtoList = all.getValue();
            ModelSamplingTaskAllocationViewDto first = taskAllocationViewDtoList.get(0);
            String brandName = brandMap.getOrDefault(first.getBrandId(), "");
            String quarterName = quarterMap.getOrDefault(first.getQuarterDictionaryDetailCode(), "");
            String stageName = stageMap.getOrDefault(first.getStageDictionaryDetailCode(), "");
            if (StrUtil.isNotBlank(stageName) && first.getReprintTimes() != null) {
                stageName = stageName + "(" + first.getReprintTimes() + ")";
            }
            SampleCapacitySummaryVo summaryVo = SampleCapacitySummaryVo.builder()
                    .workTeamId(first.getWorkTeamId())
                    .workTeamName(first.getWorkTeamName())
                    .brandId(first.getBrandId())
                    .brandName(brandName)
                    .quarterDictionaryDetailCode(first.getQuarterDictionaryDetailCode())
                    .quarterDictionaryDetailName(quarterName)
                    .stageDictionaryDetailCode(first.getStageDictionaryDetailCode())
                    .stageDictionaryDetailName(stageName)
                    .build();
            // 生产中数量
            long productionNum = taskAllocationViewDtoList.stream().filter(dto -> prepareCode.equals(dto.getSamplingStatus()))
                    .map(ModelSamplingTaskAllocationViewDto::getModelId).distinct().count();
            // 完成数量
            long completeOrderNum = taskAllocationViewDtoList.stream().filter(dto -> completeCode.equals(dto.getSamplingStatus()))
                    .map(ModelSamplingTaskAllocationViewDto::getModelId).distinct().count();
            // 转为int
            int productionNumInt = Math.toIntExact(productionNum);
            int completeOrderNumInt = Math.toIntExact(completeOrderNum);
            //  总和
            int total = Math.addExact(productionNumInt, completeOrderNumInt);
            summaryVo.setTotalOrderNum(total)
                    .setProductionOrderNum(productionNumInt)
                    .setCompleteOrderNum(completeOrderNumInt);
            // 总计
            totalProductionNum = Math.addExact(totalProductionNum, productionNumInt);
            totalCompleteNum = Math.addExact(totalCompleteNum, completeOrderNumInt);
            summaryVo.setDayDateList(dateList);

            // 查询冗余字段
            summaryVo.setWorkTeamIdList(List.of(first.getWorkTeamId()));
            summaryVo.setBrandIdList(List.of(first.getBrandId()));
            summaryVo.setQuarterDictionaryDetailCodeList(List.of(first.getQuarterDictionaryDetailCode()));
            summaryVo.setStageDictionaryDetailCodeList(List.of(first.getStageDictionaryDetailCode()));

            summaryVoList.add(summaryVo);
        }

        List<TotalVO> totalList = List.of(
                TotalVO.builder().title("生产款数").number(String.valueOf(totalProductionNum)).build(),
                TotalVO.builder().title("已完成款数").number(String.valueOf(totalCompleteNum)).build(),
                TotalVO.builder().title("总款数").number(String.valueOf(totalProductionNum + totalCompleteNum)).build());
        return RestResult.success(summaryVoList, totalList);
    }

    /**
     *  样衣产能汇总导出
     *
     * @param putVo 查询vo
     */
    @Override
    public void sampleCapacitySummaryExport(SampleCapacityQueryVo putVo, HttpServletResponse response) {
        RestResult<List<SampleCapacitySummaryVo>> restResult = this.sampleCapacitySummary(putVo);
        if (!restResult.isSuccess()) {
            throw new ServiceException(restResult.getErrMsg());
        }
        // 获取数据
        List<SampleCapacitySummaryVo> summaryVoList = restResult.getBody();
        if (CollUtil.isEmpty(summaryVoList)) {
            throw new ServiceException("暂无数据导出");
        }

        List<EasySampleCapacitySummaryVo> summaryVos = ModelSamplingTaskAllocationMapper.INSTANCE.easyVoList2SummaryVo(summaryVoList);
        ExcelUtil.exportExcel(summaryVos, "样衣产能汇总" , EasySampleCapacitySummaryVo.class, response);
    }

    /**
     *  获取字典明细map
     *
     * @param selectCode 选择代码
     * @param memo 备注
     * @return {@link Map }<{@link String }, {@link String }>
     */
    private Map<String, String> getDictionaryDetailMap(String selectCode, String memo, List<String> codeList) {
        List<DataDictionaryDetailViewDto> detailViewDtoList = detailClient.queryList(DataDictionaryDetailQueryDto.builder()
                .dictionaryCode(selectCode).dictCodeList(codeList).memo(memo).build());
        if (CollUtil.isEmpty(detailViewDtoList)) {
            return Collections.emptyMap();
        }
        return detailViewDtoList.stream().collect(Collectors.toMap(DataDictionaryDetailViewDto::getDictCode,
                DataDictionaryDetailViewDto::getDictName));
    }

    /**
     *  获取品牌map
     *
     * @return {@link Map }<{@link String }, {@link String }>
     */
    private Map<String, String> getBrandMap() {
        List<DataBrandViewDto> dataBrandViewDtoList = brandClient.queryList(DataBrandQueryDto.builder().build());
        if (CollUtil.isEmpty(dataBrandViewDtoList)) {
            return Collections.emptyMap();
        }
        return dataBrandViewDtoList.stream().collect(Collectors.toMap(DataBrandViewDto::getId,
                DataBrandViewDto::getBrandName));
    }

    /**
     *  获取查询参数
     *
     * @param putVo 查询vo
     * @return {@link ModelSamplingTaskAllocationQueryDto }
     */
    private  ModelSamplingTaskAllocationQueryDto getAllocationQueryDto(List<String> dateList, SampleCapacityQueryVo putVo) {
        ModelSamplingTaskAllocationQueryDto queryDto = ModelSamplingTaskAllocationQueryDto.builder()
            .workTeamId(putVo.getWorkTeamId())
            .quarterDictionaryDetailCode(putVo.getQuarterDictionaryDetailCode())
            .stageDictionaryDetailCode(putVo.getStageDictionaryDetailCode())
            .brandId(putVo.getBrandId())
            .build();
        // 开始时间
        intiQueryTime(dateList, queryDto);
        return queryDto;
    }

    /**
     *  初始化查询时间
     *
     * @param dateList 日期列表
     * @param queryDto 查询dto
     */
    private void intiQueryTime(List<String> dateList, ModelSamplingTaskAllocationQueryDto queryDto) {
        LocalDateTime startTime  = Convert.toLocalDateTime(dateList.get(0));
        // 结束时间
        LocalDateTime endTime = Convert.toLocalDateTime(dateList.get(1));
        queryDto.setStartCreateTime(LocalDateTimeUtil.beginOfDay(startTime));
        queryDto.setEndCreateTime(LocalDateTimeUtil.endOfDay(endTime));
    }


    private record GroupingKey(String workTeamId, String quarterCode, String stageCode, String brandId, Integer reprintTimes) {

    }


    /**
     *  样衣产能明细
     *
     * @param putVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link SampleCapacitySummaryVo }>>
     */
    @Override
    public RestResult<List<SampleCapacitySummaryVo>> sampleCapacityDetailPage(SampleCapacityQueryVo putVo) {
        // 校验参数
        List<String> dateList = putVo.getDayDateList();
        if (CollUtil.isEmpty(dateList)) {
            throw new ServiceException("请选择日期");
        }
        ModelSamplingTaskAllocationQueryDto queryDto = ModelSamplingTaskAllocationMapper.INSTANCE.capacityQueryVo2Dto(putVo);
        intiQueryTime(dateList, queryDto);
        PageInfo<ModelSamplingTaskAllocationViewDto> dtoPageInfo = allocationBiz.queryTaskItemPage(queryDto);
        if (dtoPageInfo == null) {
            return RestResult.success(Collections.emptyList());
        }

        List<ModelSamplingTaskAllocationViewDto> dtoList = dtoPageInfo.getList();
        List<SampleCapacitySummaryVo> summaryVoList = getCapacitySummaryVoList(dtoList);

        // 汇总数据
        List<String> taskIdList = dtoList.stream().map(ModelSamplingTaskAllocationViewDto::getSampleingTaskId).distinct().toList();
        Integer seamingReportSum = getSeamingReportSumMap(taskIdList);
        // 总件数
        Integer totalSampleQuantity = summaryVoList.stream()
                .map(SampleCapacitySummaryVo::getSampleQuantity).filter(Objects::nonNull).mapToInt(Integer::intValue).sum();
        // 款总数
        long modelCount = summaryVoList.stream().map(SampleCapacitySummaryVo::getModelId).distinct().count();
        List<TotalVO> totalList = List.of(
                TotalVO.builder().title("款数").number(String.valueOf(modelCount)).build(),
                TotalVO.builder().title("总件数").number(String.valueOf(totalSampleQuantity)).build(),
                TotalVO.builder().title("完成件数").number(String.valueOf(seamingReportSum)).build());
        Page page = PageMapper.INSTANCE.mapping(dtoPageInfo);
        return RestResult.success(summaryVoList, page, totalList);
    }

    /**
     *  获取样衣产能明细
     *
     * @param dtoList dto列表
     * @return {@link List }<{@link SampleCapacitySummaryVo }>
     */
    private List<SampleCapacitySummaryVo> getCapacitySummaryVoList(List<ModelSamplingTaskAllocationViewDto> dtoList) {
        // 款式列表主键
        List<String> modelIdlList = dtoList.stream().map(ModelSamplingTaskAllocationViewDto::getModelId).distinct().toList();
        // 获取款号映射
        Map<String, ModelViewDto> modelMap = getModelMap(modelIdlList);
        // 获取款对应的sku值
        Map<String, Integer> modelSkuMap = new HashMap<>();
        Map<String, LocalDate> modelReleaseTimeMap = new HashMap<>();
        getModelColourGroupMap(modelIdlList, modelSkuMap, modelReleaseTimeMap);
        List<SampleCapacitySummaryVo> summaryVoList = new ArrayList<>();
        for (ModelSamplingTaskAllocationViewDto viewDto : dtoList) {
            SampleCapacitySummaryVo summaryVo = SampleCapacitySummaryVo.builder().build();
            summaryVo.setWorkTeamId(viewDto.getWorkTeamId())
                    .setWorkTeamName(viewDto.getWorkTeamName());
            String modelId = viewDto.getModelId();
            // 获取款号信息
            ModelViewDto modelViewDto = modelMap.get(modelId);
            if (modelViewDto != null) {
                summaryVo
                        .setModelCode(modelViewDto.getModelCode())
                        .setStyleClassifyName(modelViewDto.getStyleClassifyName())
                        .setStageDictionaryDetailName(modelViewDto.getStageDictionaryDetailName())
                        .setQuarterDictionaryDetailName(modelViewDto.getQuarterDictionaryDetailName())
                        .setBrandName(modelViewDto.getBrandName()).setDeliveryDate(modelViewDto.getDeliveryDate())
                        .setModelId(modelId);
            }

            summaryVo.setSamplingStatusName(SamplingTaskStatus.getNameByCode(viewDto.getSamplingStatus()));
            summaryVo.setColorName(viewDto.getColorName());
            Integer sampleQuantity = viewDto.getSampleQuantity();
            summaryVo.setSampleQuantity(sampleQuantity);

            // 色组个数
            summaryVo.setColorGroupNum(modelSkuMap.get(modelId));
            summaryVo.setReleaseTime(modelReleaseTimeMap.get(modelId + "-" + viewDto.getArticleNo()));

            // 缝制完成时间
            summaryVo.setReportCompleteDate(viewDto.getReportCompleteDate());
            summaryVoList.add(summaryVo);
        }
        return summaryVoList;
    }

    /**
     *  样衣产能明细导出
     *
     * @param putVo 查询vo
     * @param response 响应
     */
    @Override
    public void sampleCapacityDetailExport(SampleCapacityQueryVo putVo, HttpServletResponse response) {
        // 校验参数
        List<String> dateList = putVo.getDayDateList();
        if (CollUtil.isEmpty(dateList)) {
            throw new ServiceException("请选择日期");
        }
        ModelSamplingTaskAllocationQueryDto queryDto = ModelSamplingTaskAllocationMapper.INSTANCE.capacityQueryVo2Dto(putVo);
        intiQueryTime(dateList, queryDto);
        List<ModelSamplingTaskAllocationViewDto> list = allocationBiz.queryTaskItemList(queryDto);
        if (CollUtil.isEmpty(list)) {
            throw new ServiceException("没有数据");
        }
        List<SampleCapacitySummaryVo> summaryVoList = getCapacitySummaryVoList(list);
        // 数据转换
        List<EasySampleCapacityDetailVo> summaryVos = ModelSamplingTaskAllocationMapper.INSTANCE.easyVoList2DetailVo(summaryVoList);

        ExcelUtil.exportExcel(summaryVos, "样衣产能明细", EasySampleCapacityDetailVo.class, response);
    }

    /**
     *  获取打样任务对应的缝制数
     *
     * @param taskIdList 打样任务id列表
     * @return {@link Map }<{@link String }, {@link Integer }>
     */
    private Integer getSeamingReportSumMap(List<String> taskIdList) {
        List<SeamingReport> seamingReportList = seamingReportBiz.queryList(SeamingReportQueryDto.builder()
                .sampleingTaskIdList(taskIdList).build());
        if (CollUtil.isEmpty(seamingReportList)) {
            return 0;
        }
        return seamingReportList.stream().mapToInt(SeamingReport::getReportNum).sum();
    }


        /**
         *  获取款对应的sku值
         *
         * @param modelIdlList 模型id列表
         * @return {@link Map }<{@link String }, {@link Integer }>
         */
    private void getModelColourGroupMap(List<String> modelIdlList, Map<String, Integer> modelSkuMap, Map<String, LocalDate> modelReleaseTimeMap) {
        List<ModelColourGroupViewDto> colourGroupViewDtoList = colourGroupClient.queryList(ModelColourGroupQueryDto.builder()
                .modelIdList(modelIdlList).build());
        if (CollUtil.isEmpty(colourGroupViewDtoList)) {
            return;
        }
        for (ModelColourGroupViewDto colourGroupViewDto : colourGroupViewDtoList) {
            String modelId = colourGroupViewDto.getModelId();
            modelSkuMap.merge(modelId, 1, Integer::sum);
            LocalDate releaseTime = colourGroupViewDto.getReleaseTime();
            if (releaseTime != null) {
                modelReleaseTimeMap.put(modelId + "-" + colourGroupViewDto.getColourArticleNo(), colourGroupViewDto.getReleaseTime());
            }

        }

    }

    /**
     *  获取模型map
     *
     * @param modelIdlList 模型id列表
     * @return {@link Map }<{@link String }, {@link ModelViewDto }>
     */
    private Map<String, ModelViewDto> getModelMap(List<String> modelIdlList) {
        List<ModelViewDto> modelViewDtoList = modelClient.queryList(ModelQueryDto.builder().idList(modelIdlList).build());
        if (CollUtil.isEmpty(modelViewDtoList)) {
            return Collections.emptyMap();
        }
        return modelViewDtoList.stream().collect(Collectors.toMap(ModelViewDto::getId,
                Function.identity()));
    }


    /**
     *  跟单汇总
     *
     * @param putVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link JSONObject }>>
     */
    @Override
    public RestResult<List<TaskProcessSummaryGetVo>> taskProcessSummary(SampleCapacityQueryVo putVo) {
        List<String> dayDateList = putVo.getDayDateList();
        if (CollUtil.isEmpty(dayDateList)) {
            throw new ServiceException("请选择日期");
        }
        ModelSamplingTaskProocessQueryDto queryDto = getProcessQueryDto(putVo, dayDateList);
        String userId = queryDto.getLikeDefaultResponsibilityPersonId();
        boolean notBlank = StrUtil.isNotBlank(userId);
        List<ModelSamplingTaskProocessViewDto> proocessViewDtoList = processBiz.queryTaskleftProocessList(queryDto);
        if (CollUtil.isEmpty(proocessViewDtoList)) {
            return RestResult.success(new ArrayList<>());
        }

        // 完成数
        Map<String, Integer> completeProcessMap = new HashMap<>();
        // 代办
        Map<String, Integer> noteProcessMap = new HashMap<>();
        // 员工列表
        Set<String> employeeNameSet = new HashSet<>();
        Set<String> quarterSet = new HashSet<>();
        Set<String> stageSet = new HashSet<>();
        // 用户id列表
        Set<String> employeeIdSet = new HashSet<>();
        List<ModelSamplingTaskProocessViewDto> validProcessList = proocessViewDtoList.stream()
                .filter(view -> StrUtil.isNotBlank(view.getDefaultResponsibilityPersonName())).toList();

        validProcessList.forEach(view -> {
            boolean isComplete = Objects.equals(view.getModelTaskFlag(), SamplingTaskProocessStatus.COMPLETE.getCode());
            String[] personId = view.getDefaultResponsibilityPersonId().split(",");
            String quarter = view.getQuarterDictionaryDetailCode();
            String stage = view.getStageDictionaryDetailCode();

            quarterSet.add(quarter);
            stageSet.add(stage);
            List<String> personIdList = Arrays.stream(personId).toList();
            if (notBlank) {
                personIdList  = personIdList.stream().filter(id -> Objects.equals(id, userId)).toList();
            }
            personIdList.forEach(id -> {
                String personKey = quarter + "-" + stage + "-" + id;
                if (isComplete) {
                    completeProcessMap.merge(personKey, 1, Integer::sum);
                } else {
                    noteProcessMap.merge(personKey, 1, Integer::sum);
                }
                employeeNameSet.add(personKey);
                employeeIdSet.add(id);
            });
        });

        // 查询对应的用户列表信息
        Map<String, String> userMap = getUserMap(employeeIdSet);
        // 季度
        Map<String, String> quarterMap = getDictionaryDetailMap(SelectDataSource.QUARTER.getCode(), null, new ArrayList<>(quarterSet));
        // 阶段
        Map<String, String> stageMap = getDictionaryDetailMap(SelectDataSource.DEVELOPMENT_PHASE.getCode(), null, new ArrayList<>(stageSet));

        List<TaskProcessSummaryGetVo> processSummaryGetVoList = new ArrayList<>();
        // 完成数
        Integer completeTotalNum = 0;
        // 代办数
        Integer noteTotalNum = 0;
        // 总订单数
        Integer totalOrderNum = 0;
        for (String employeeKey : employeeNameSet) {
            String[] parts = employeeKey.split("-", 3);
            if (parts.length >= 3) {
                TaskProcessSummaryGetVo summaryGetVo = TaskProcessSummaryGetVo.builder().build();
                String employeeId = parts[2];
                summaryGetVo.setEmployeeId(employeeId);
                summaryGetVo.setEmployeeName(userMap.get(employeeId));
                summaryGetVo.setQuarterDictionaryDetailName(quarterMap.getOrDefault(parts[0], ""));
                summaryGetVo.setStageDictionaryDetailName(stageMap.getOrDefault(parts[1], ""));

                // 查询字段
                summaryGetVo.setQuarterDictionaryDetailCodeList(Collections.singletonList(parts[0]));
                summaryGetVo.setStageDictionaryDetailCodeList(Collections.singletonList(parts[1]));
                summaryGetVo.setDayDateList(dayDateList);

                Integer completeNum = completeProcessMap.getOrDefault(employeeKey, 0);
                Integer noteNum = noteProcessMap.getOrDefault(employeeKey, 0);
                completeTotalNum += completeNum;
                noteTotalNum += noteNum;
                summaryGetVo.setCompleteNum(completeNum);
                summaryGetVo.setNoteNum(noteNum);
                int totalNum = completeNum + noteNum;
                totalOrderNum += totalNum;
                summaryGetVo.setTotalNum(totalNum);
                processSummaryGetVoList.add(summaryGetVo);
            }
        }

        List<TotalVO> totalList = List.of(
                TotalVO.builder().title("代办总数").number(String.valueOf(noteTotalNum)).build(),
                TotalVO.builder().title("完成数").number(String.valueOf(completeTotalNum)).build(),
                TotalVO.builder().title("总订单数").number(String.valueOf(totalOrderNum)).build());


        return RestResult.success(processSummaryGetVoList, totalList);
    }

    /**
     *  流程订单汇总报表
     *
     * @param putVo 查询vo
     * @param response 响应
     */
    @Override
    public void taskProcessSummaryExport(SampleCapacityQueryVo putVo, HttpServletResponse response) {
        RestResult<List<TaskProcessSummaryGetVo>> result = this.taskProcessSummary(putVo);
        if (!result.isSuccess()) {
            throw new ServiceException(result.getErrMsg());
        }
        List<TaskProcessSummaryGetVo> list = result.getBody();
        if (CollUtil.isEmpty(list)) {
            throw new ServiceException("没有数据可导出，请检查！");
        }
        ExcelUtil.exportExcel(list, putVo.getProcessName() + "订单汇总", TaskProcessSummaryGetVo.class, response);

    }

    /**
     *  查询对应的用户列表信息
     *
     * @param employeeNameSet 员工名称集合
     * @return {@link Map }<{@link String }, {@link AccountUserViewDto }>
     */
    private Map<String, String> getUserMap(Set<String> employeeNameSet) {
        List<AccountUserViewDto> userViewDtoList = userClient.queryList(AccountUserQueryDto.builder()
                .idList(new ArrayList<>(employeeNameSet)).build());
        if (CollUtil.isEmpty(userViewDtoList)) {
            return new HashMap<>();
        }

        return userViewDtoList.stream().collect(Collectors.toMap(AccountUserViewDto::getId,
                AccountUserViewDto::getName, (u1, u2) -> u1));
    }

    /**
     *  跟单员订单明细报表
     *
     * @param putVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link JSONObject }>>
     */
    @Override
    public RestResult<List<TaskProcessDetailGetVo>> taskProcessDetailPage(SampleCapacityQueryVo putVo) {
        // 如果是对应的defaultResponsibilityPersonId不为空的
        ModelSamplingTaskProocessQueryDto queryDto = getProcessDetailDto(putVo);
        AccountUserViewDto userById = userClient.getUserById(putVo.getEmployeeId());
        if (userById == null) {
            throw new ServiceException("用户不存在");
        }

        PageInfo<ModelSamplingTaskProocessViewDto> pageInfo = processBiz.queryTaskAndProocessPage(queryDto);
        if (pageInfo == null) {
            return RestResult.success(null);
        }

        // 提取打样任务主键信息
        List<ModelSamplingTaskProocessViewDto> infoList = pageInfo.getList();
        List<TaskProcessDetailGetVo> taskProcessDetailGetVoList = getProcessDetailGetVoList(infoList, userById);
        Page page = PageMapper.INSTANCE.mapping(pageInfo);

        return RestResult.success(taskProcessDetailGetVoList, page);
    }


    private ModelSamplingTaskProocessQueryDto getProcessDetailDto(SampleCapacityQueryVo putVo) {
        List<String> dayDateList = putVo.getDayDateList();
        String employeeId = putVo.getEmployeeId();
        if (CollUtil.isEmpty(dayDateList) || StrUtil.isBlank(employeeId)) {
            throw new ServiceException("请选择日期或者用户");
        }

        return getProcessQueryDto(putVo, dayDateList);
    }

    /**
     *  跟单员订单明细报表
     *
     * @param infoList 列表
     * @param userById 员工主键
     * @return {@link List }<{@link TaskProcessDetailGetVo }>
     */
    private List<TaskProcessDetailGetVo> getProcessDetailGetVoList(List<ModelSamplingTaskProocessViewDto> infoList, AccountUserViewDto userById) {
        // 款式交期
        List<String> modelIdList = infoList.stream().map(ModelSamplingTaskProocessViewDto::getModelId).distinct().toList();
        Map<String, ModelViewDto> modelMap = getModelMap(modelIdList);

        // 遍历数据
        String name = userById.getName();
        List<TaskProcessDetailGetVo> taskProcessDetailGetVoList = new ArrayList<>();
        for (ModelSamplingTaskProocessViewDto view : infoList) {
            TaskProcessDetailGetVo taskProcessDetailGetVo = new TaskProcessDetailGetVo();
            // 姓名
            taskProcessDetailGetVo.setEmployeeName(name);
            // 款号
            taskProcessDetailGetVo.setModelCode(view.getModelCode());
            taskProcessDetailGetVo.setModelId(view.getModelId());
            // 状态
            taskProcessDetailGetVo.setModelTaskFlagName(SamplingTaskProocessStatus.getNameByCode(view.getModelTaskFlag()));

            ModelViewDto modelViewDto = modelMap.get(view.getModelId());
            if (modelViewDto != null) {
                // 季度
                taskProcessDetailGetVo.setQuarterDictionaryDetailName(modelViewDto.getQuarterDictionaryDetailName());
                // 阶段
                taskProcessDetailGetVo.setStageDictionaryDetailName(modelViewDto.getStageDictionaryDetailName());
                // 品名
                taskProcessDetailGetVo.setStyleClassifyName(modelViewDto.getStyleClassifyName());
                // 品牌
                taskProcessDetailGetVo.setBrandName(modelViewDto.getBrandName());
                // 交期
                taskProcessDetailGetVo.setDeliveryDate(modelViewDto.getDeliveryDate());
            }

            // 分配时间
            taskProcessDetailGetVo.setCreateTime(view.getCreateTime());
            // 完成时间
            taskProcessDetailGetVo.setActualFinishTime(view.getActualFinishTime());
            taskProcessDetailGetVoList.add(taskProcessDetailGetVo);
        }
        return taskProcessDetailGetVoList;
    }

    /**
     *  跟单员订单汇总报表
     *
     * @param putVo 查询vo
     * @param response 响应
     */
    @Override
    public void taskProcessDetailExport(SampleCapacityQueryVo putVo, HttpServletResponse response) {
        ModelSamplingTaskProocessQueryDto queryDto = getProcessDetailDto(putVo);
        AccountUserViewDto userById = userClient.getUserById(putVo.getEmployeeId());
        if (userById == null) {
            throw new ServiceException("用户不存在");
        }

        List<ModelSamplingTaskProocessViewDto> list = processBiz.queryTaskAndProocessList(queryDto);
        if (CollUtil.isEmpty(list)) {
            throw new ServiceException("没有数据可导出，请检查！");
        }

        List<TaskProcessDetailGetVo> taskProcessDetailGetVoList = getProcessDetailGetVoList(list, userById);
        ExcelUtil.exportExcel(taskProcessDetailGetVoList, putVo.getProcessName() + "订单明细", TaskProcessDetailGetVo.class, response);
    }

    /**
     *  获取跟单汇总查询dto
     *
     * @param putVo 查询vo
     * @param dayDateList 日期列表
     * @return {@link ModelSamplingTaskProocessQueryDto }
     */
    private ModelSamplingTaskProocessQueryDto getProcessQueryDto(SampleCapacityQueryVo putVo, List<String> dayDateList) {
        ModelSamplingTaskProocessQueryDto queryDto = ModelSamplingTaskProocessQueryDto.builder()
                .quarterDictionaryDetailCodeList(putVo.getQuarterDictionaryDetailCodeList())
                .stageDictionaryDetailCodeList(putVo.getStageDictionaryDetailCodeList())
                .brandIdList(putVo.getBrandIdList())
                .processName(putVo.getProcessName())
                .styleClassifyNameList(putVo.getStyleClassifyNameList())
                .modelCode(putVo.getModelCode())
                .defaultResponsibilityPersonName(putVo.getEmployeeName())
                .likeDefaultResponsibilityPersonId(putVo.getEmployeeId())
                .build();
        LocalDateTime startTime  = Convert.toLocalDateTime(dayDateList.get(0));
        // 结束时间
        LocalDateTime endTime = Convert.toLocalDateTime(dayDateList.get(1));
        queryDto.setStartCreateTime(LocalDateTimeUtil.beginOfDay(startTime));
        queryDto.setEndCreateTime(LocalDateTimeUtil.endOfDay(endTime));
        return queryDto;
    }


    /**
     *  品质问题报表
     *
     * @param putVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link JSONObject }>>
     */
    @Override
    public RestResult<List<QualitySummaryGetVo>> qualitySummary(SampleCapacityQueryVo putVo) {
        List<String> dayDateList = putVo.getDayDateList();
        if (CollUtil.isEmpty(dayDateList)) {
            throw new ServiceException("请选择日期");
        }
        LocalDateTime startTime  = Convert.toLocalDateTime(dayDateList.get(0));
        LocalDateTime endTime = Convert.toLocalDateTime(dayDateList.get(1));

        // 季度列表
        List<String> quarterCodeList = putVo.getQuarterDictionaryDetailCodeList();
        // 阶段列表
        List<String> stageCodeList = putVo.getStageDictionaryDetailCodeList();
        DevelopProblemItemQueryDto itemQueryDto = DevelopProblemItemQueryDto.builder()
                .quarterCodedList(quarterCodeList).stageCodedList(stageCodeList)
                .startCreateTime(LocalDateTimeUtil.beginOfDay(startTime)).endCreateTime(LocalDateTimeUtil.endOfDay(endTime))
                .problemReasonCodeList(putVo.getProblemReasonCodeList()).build();
        List<DevelopProblemItemViewDto> itemViewDtoList = itemBiz.queryItemList(itemQueryDto);
        if (CollUtil.isEmpty(itemViewDtoList)) {
            return RestResult.success(null);
        }

        // 季度映射
        Map<String, String> quarterMap = getDictionaryDetailMap(SelectDataSource.QUARTER.getCode(), null, quarterCodeList);
        // 阶段映射
        Map<String, String> stageMap = getDictionaryDetailMap(SelectDataSource.DEVELOPMENT_PHASE.getCode(), null, stageCodeList);
        Map<String, Set<String>> problemIdMap = new HashMap<>();
        Map<String, Integer> problemCountMap = new HashMap<>();

        for (DevelopProblemItemViewDto viewDto : itemViewDtoList) {
            String quarterCode = viewDto.getQuarterCode();
            String stageCode = viewDto.getStageCode();

            String key = quarterCode + "-" + stageCode;
            String reasonName = viewDto.getProblemReasonName();
            if (StrUtil.isNotBlank(reasonName)) {
                Set<String> problemReasonSet = problemIdMap.computeIfAbsent(key, k -> new HashSet<>());
                problemReasonSet.add(reasonName);
            }

            problemCountMap.merge(key, 1, Integer::sum);
        }

        // 构建返回结果
        List<QualitySummaryGetVo> summaryGetVoList = new ArrayList<>(problemIdMap.size());
        for (Map.Entry<String, Set<String>> entry : problemIdMap.entrySet()) {
            String key = entry.getKey();
            Set<String> problemReasons = entry.getValue();

            // 拆分key
            String[] split = key.split("-", 2);
            if (split.length != 2) {
                continue;
            }
            QualitySummaryGetVo summaryGetVo = QualitySummaryGetVo.builder()
                    .quarterName(quarterMap.getOrDefault(split[0], split[0]))
                    .stageName(stageMap.getOrDefault(split[1], split[1]))
                    .problemReasonName(String.join(",", problemReasons))
                    .problemCount(problemCountMap.getOrDefault(key, 0))
                    .build();
            summaryGetVoList.add(summaryGetVo);
        }

        return RestResult.success(summaryGetVoList);
    }

    /**
     *  品质问题报表导出
     *
     * @param putVo 查询vo
     * @param response 响应
     */
    @Override
    public void qualitySummaryExport(SampleCapacityQueryVo putVo, HttpServletResponse response) {
        RestResult<List<QualitySummaryGetVo>> listRestResult = this.qualitySummary(putVo);
        if (!listRestResult.isSuccess()) {
            throw new ServiceException(listRestResult.getMsg());
        }
        List<QualitySummaryGetVo> list = listRestResult.getBody();
        if (CollUtil.isEmpty(list)) {
            throw new ServiceException("没有数据可导出，请检查！");
        }
        ExcelUtil.exportExcel(list, "订单中单率报表导出" , QualitySummaryGetVo.class, response);
    }

    /**
     *  订单中单率报表
     *
     * @param putVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link JSONObject }>>
     */
    @Override
    public RestResult<List<OrderSingleRateGetVo>> orderSingleRate(SampleCapacityQueryVo putVo) {
        // 季度
        List<String> quarterCodeList = putVo.getQuarterDictionaryDetailCodeList();
        if (CollUtil.isEmpty(quarterCodeList)) {
            throw new ServiceException("请选择季度");
        }
        // 固定阶段查询
        List<String> stageNameList = CollUtil.toList("一选", "二选", "销样", "大货");
        List<ModelViewDto> modelViewDtoList = modelClient.queryList(ModelQueryDto.builder().quarterDictionaryDetailCodeList(quarterCodeList)
                .brandIdList(putVo.getBrandIdList()).stageDictionaryDetailNameList(stageNameList).build());
        if (CollUtil.isEmpty(modelViewDtoList)) {
            return RestResult.success(null);
        }
        Map<String, List<ModelViewDto>> modelGroup = modelViewDtoList.stream().collect(Collectors.groupingBy(dto -> dto.getQuarterDictionaryDetailCode()
                + "-" + dto.getBrandId()));
        List<OrderSingleRateGetVo> singleRateGetVoList = new ArrayList<>(modelGroup.size());
        for (Map.Entry<String, List<ModelViewDto>> modelEntry : modelGroup.entrySet()) {
            List<ModelViewDto> modelList = modelEntry.getValue();
            // 一选数量
            AtomicInteger oneChoiceCount = new AtomicInteger();
            // 二选数量
            AtomicInteger twoChoiceCount = new AtomicInteger();
            // 二选新增数
            AtomicInteger twoChoiceNewCount = new AtomicInteger();
            // 销样数
            AtomicInteger saleCount = new AtomicInteger();
            // 销样新增数
            AtomicInteger saleNewCount = new AtomicInteger();
            // 大货数
            AtomicInteger bigCount = new AtomicInteger();
            // 大货新增数
            AtomicInteger bigNewCount = new AtomicInteger();
            // 二选新增数判断逻辑: 二选新增数 = 一个款没有一选阶段，然后有二选阶段这个就是新增数
            // 销样新增数判断逻辑: 销样新增数 = 一个款没有二选阶段，然后有销样阶段这个就是新增数
            // 大货新增数判断逻辑: 大货新增数 = 一个款没有销样阶段，然后有大货阶段这个就是新增数
            modelList.stream().collect(Collectors.groupingBy(ModelViewDto::getModelCode)).forEach((modelCode, list) -> {
                // 判断各阶段是否存在
                boolean hasOneChoice = list.stream().anyMatch(model -> "一选".equals(model.getStageDictionaryDetailName()));
                boolean hasTwoChoice = list.stream().anyMatch(model -> "二选".equals(model.getStageDictionaryDetailName()));
                boolean hasSaleSample = list.stream().anyMatch(model -> "销样".equals(model.getStageDictionaryDetailName()));
                boolean hasBulk = list.stream().anyMatch(model -> "大货".equals(model.getStageDictionaryDetailName()));

                // 统计各阶段数量
                if (hasOneChoice) {
                    oneChoiceCount.getAndIncrement();
                }
                if (hasTwoChoice) {
                    twoChoiceCount.getAndIncrement();
                }
                if (hasSaleSample) {
                    saleCount.getAndIncrement();
                }
                if (hasBulk) {
                    bigCount.getAndIncrement();
                }

                // 二选新增数 = 有二选但没有一选
                if (hasTwoChoice && !hasOneChoice) {
                    twoChoiceNewCount.getAndIncrement();
                }
                // 销样新增数 = 有销样但没有二选
                if (hasSaleSample && !hasTwoChoice) {
                    saleNewCount.getAndIncrement();
                }

                // 大货新增数 = 有大货但没有销样
                if (hasBulk && !hasSaleSample) {
                    bigNewCount.getAndIncrement();
                }
            });

            ModelViewDto modelViewDto = modelList.get(0);

            int oneChoiceTotal = oneChoiceCount.get();
            int twoChoiceTotal = twoChoiceCount.get();
            int twoChoiceNew = twoChoiceNewCount.get();
            int saleSampleTotal = saleCount.get();
            int saleSampleNew = saleNewCount.get();
            int bulkTotal = bigCount.get();
            int bulkNew = bigNewCount.get();
            String bulkOrderRate = saleSampleTotal == 0 ? "0%" :
                    String.format("%.2f%%", (double)(bulkTotal - bulkNew) / saleSampleTotal * 100);

            OrderSingleRateGetVo singleRateGetVo = OrderSingleRateGetVo.builder()
                    .quarterName(modelViewDto.getQuarterDictionaryDetailName())
                    .brandName(modelViewDto.getBrandName())
                    .oneChoiceNum(oneChoiceTotal)
                    .oneChoiceEliminateRate(getEliminationRate(oneChoiceTotal, twoChoiceTotal, twoChoiceNew))
                    .twoChoiceNum(twoChoiceTotal)
                    .twoChoiceEliminateRate(getEliminationRate(twoChoiceTotal, saleSampleTotal, saleSampleNew))
                    .saleNum(saleSampleTotal)
                    .saleEliminateRate(getEliminationRate(twoChoiceTotal, bulkTotal, bulkNew))
                    .bigNum(bulkTotal)
                    .singleRate(bulkOrderRate)
                    .build();
            singleRateGetVoList.add(singleRateGetVo);

        }
        return RestResult.success(singleRateGetVoList);
    }

    /**
     * 订单中单率报表导出
     *
     * @param putVo 查询vo
     * @param response 响应
     */
    @Override
    public void orderSingleRateExport(SampleCapacityQueryVo putVo, HttpServletResponse response) {
        RestResult<List<OrderSingleRateGetVo>> result = this.orderSingleRate(putVo);
        if (!result.isSuccess()) {
            throw new ServiceException(result.getErrMsg());
        }
        List<OrderSingleRateGetVo> singleRateGetVoList = result.getBody();
        if (CollUtil.isEmpty(singleRateGetVoList)) {
            throw new ServiceException("没有数据可导出，请检查！");
        }
        ExcelUtil.exportExcel(singleRateGetVoList, "订单中单率报表导出" , OrderSingleRateGetVo.class, response);
    }

    /**
     *  获取单件率
     *
     * @param oneChoiceTotal 一选总数
     * @param twoChoiceTotal 二选总数
     * @param twoChoiceNew 二选新增数
     * @return {@link String }
     */
    private String getEliminationRate(int oneChoiceTotal, int twoChoiceTotal, int twoChoiceNew) {
        return oneChoiceTotal == 0 ? "0%" :
                String.format("%.2f%%", (double)(oneChoiceTotal - (twoChoiceTotal - twoChoiceNew)) / oneChoiceTotal * 100);
    }


}
