package com.cnatii.mom.report.service.impl;

import cn.afterturn.easypoi.excel.ExcelExportUtil;
import cn.afterturn.easypoi.excel.entity.ExportParams;
import cn.afterturn.easypoi.excel.entity.params.ExcelExportEntity;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.crop.client.CropDispatchClient;
import com.cnatii.mom.common.crop.client.CropInstructFormClient;
import com.cnatii.mom.common.crop.client.CropSupermarketClient;
import com.cnatii.mom.common.crop.client.InstructFormPrintClient;
import com.cnatii.mom.common.crop.dto.query.CropDispatchQueryDto;
import com.cnatii.mom.common.crop.dto.query.CropInstructFormQueryDto;
import com.cnatii.mom.common.crop.dto.query.CropSupermarketQueryDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormPrintQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropDispatchViewDto;
import com.cnatii.mom.common.crop.dto.view.CropInstructFormViewDto;
import com.cnatii.mom.common.crop.dto.view.CropSupermarketViewDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormPrintViewDto;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.client.DataWorkshopClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.query.DataWorkshopQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.data.dto.view.DataWorkshopViewDto;
import com.cnatii.mom.common.entity.vo.ChildrenDTO;
import com.cnatii.mom.common.entity.vo.ColumnsDTO;
import com.cnatii.mom.common.entity.vo.DynamicTableTitleVo;
import com.cnatii.mom.common.entity.vo.TableConfigDTO;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.crop.CraftDictionaryDetailCodeStatus;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.data.WorkshopCodeEnum;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.client.*;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.*;
import com.cnatii.mom.common.report.dto.query.ReceiveLogQueryDto;
import com.cnatii.mom.report.biz.MatingStatisticDetailBiz;
import com.cnatii.mom.report.biz.MatingStatisticItemBiz;
import com.cnatii.mom.report.biz.MatingStatisticMainBiz;
import com.cnatii.mom.report.biz.ReceiveLogBiz;
import com.cnatii.mom.report.dao.MatingStatisticDao;
import com.cnatii.mom.report.dao.MatingStatisticDetailDao;
import com.cnatii.mom.report.entity.*;
import com.cnatii.mom.report.mapper.PageMapper;
import com.cnatii.mom.report.service.MatingStatisticService;
import com.cnatii.mom.report.vo.output.MatingStatisticDetailTitleVo;
import com.cnatii.mom.report.vo.output.MatingStatisticGetVo;
import com.cnatii.mom.report.vo.query.MatingStatisticDetailQueryVo;
import com.cnatii.mom.report.vo.query.MatingStatisticQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.stereotype.Service;

import java.net.URLEncoder;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/**
 * <p>
 * 报工记录表 服务实现类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-11-24
 */
@Slf4j
@Service
public class MatingStatisticServiceImpl implements MatingStatisticService {
    @Resource
    private MatingStatisticMainBiz biz;
    @Resource
    private MatingStatisticDao dao;
    @Resource
    private MatingStatisticItemBiz itemBiz;
    @Resource
    private MatingStatisticDetailDao detailDao;
    @Resource
    private MatingStatisticDetailBiz detailBiz;
    @Resource
    private ProductModelPartClient modelPartClient;
    @Resource
    private InstructFormCropSortClient instructFormCropSortClient;
    //    @Resource
//    private ModelProcessLibClient modelProcessLibClient;
    @Resource
    private ProductModelWorkshopTimeClient productModelWorkshopTimeClient;

    @Resource
    private ProductModelClient modelClient;

    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;

    @Resource
    private ProductModelColourGroupClient productModelColourGroupClient;

    @Resource
    private OrderDetailsClient orderDetailsClient;
    @Resource
    private InstructFormPrintClient instructFormPrintClient;

    @Resource
    private ProductCropPlanTimesClient productCropPlanTimesClient;

    @Resource
    private CropDispatchClient cropDispatchClient;

    @Resource
    private ModelAnalysisClient modelAnalysisClient;

    @Resource
    private ReportRecordCropClient reportRecordCropClient;

    @Resource
    private ReceiveLogBiz receiveLogBiz;
    @Resource
    private DataWorkshopClient dataWorkshopClient;

    @Resource
    private ModelAnalysisProcessClient modelAnalysisProcessClient;

    @Resource
    private CropSupermarketClient cropSupermarketClient;

    @Resource
    private CropInstructFormClient cropInstructFormClient;

    @Override
    public List<MatingStatisticGetVo> query(MatingStatisticQueryVo queryProductModelWorkshopCourseVo) {


        if (queryProductModelWorkshopCourseVo.getSize() == null) {
            queryProductModelWorkshopCourseVo.setSize(10);
        }
        LambdaQueryWrapper<MatingStatistic> wrapper = new LambdaQueryWrapper<MatingStatistic>()
                .orderByDesc(MatingStatistic::getUpdateTime)
                .last("LIMIT " + queryProductModelWorkshopCourseVo.getSize());
        if (StrUtil.isNotBlank(queryProductModelWorkshopCourseVo.getModelCode())) {
            wrapper = wrapper.eq(MatingStatistic::getModelCode, queryProductModelWorkshopCourseVo.getModelCode());
        }
        if (queryProductModelWorkshopCourseVo.getState() != null && queryProductModelWorkshopCourseVo.getState() != 0) {
            wrapper = wrapper.eq(MatingStatistic::getStatus, queryProductModelWorkshopCourseVo.getState());
        }


        //季度-品牌
        if (StrUtil.isNotBlank(queryProductModelWorkshopCourseVo.getQuarterDictionaryDetailCode())
                || StrUtil.isNotBlank(queryProductModelWorkshopCourseVo.getBrandId())) {
            ModelQueryDto modelQueryDto = ModelQueryDto.builder()
                    .eqQuarterDictionaryDetailCode(queryProductModelWorkshopCourseVo.getQuarterDictionaryDetailCode())
                    .eqBrandId(queryProductModelWorkshopCourseVo.getBrandId())
                    .build();
            List<ModelViewDto> modelViewDtoList = modelClient.queryAllModelList(modelQueryDto);

            if (CollUtil.isNotEmpty(modelViewDtoList)) {
                List<String> modelIdList = modelViewDtoList.stream().map(ModelViewDto::getId).toList();
                wrapper = wrapper.in(MatingStatistic::getModelId, modelIdList);
            }
        }

        List<MatingStatistic> matingStatisticList = dao.selectList(wrapper);
        List<MatingStatisticGetVo> list = new ArrayList<>();

        //裁剪CJ、编号BH、验片 、印绣花、配套线外组 PTZXW、烫画TH、模版MB、激/切胶冲孔QJCK、配送车间

        List<WorkshopCodeEnum> workshopCodeEnums = new ArrayList<>();
        workshopCodeEnums.add(WorkshopCodeEnum.CJ);
        workshopCodeEnums.add(WorkshopCodeEnum.BH);
        workshopCodeEnums.add(WorkshopCodeEnum.CJYP);
        workshopCodeEnums.add(WorkshopCodeEnum.WFYXH);
        workshopCodeEnums.add(WorkshopCodeEnum.WFXH);
        workshopCodeEnums.add(WorkshopCodeEnum.PTZXW);
        workshopCodeEnums.add(WorkshopCodeEnum.TH);
        workshopCodeEnums.add(WorkshopCodeEnum.MB);
        workshopCodeEnums.add(WorkshopCodeEnum.QJCK);
        workshopCodeEnums.add(WorkshopCodeEnum.PSCJ);

        List<String> codeList = workshopCodeEnums.stream().map(WorkshopCodeEnum::getCode).toList();

        List<DataWorkshopViewDto> workshopViewDtos = dataWorkshopClient.queryList(DataWorkshopQueryDto.builder().codeList(codeList).build());
        Map<String, String> codeAndIdMap = workshopViewDtos.stream().collect(Collectors.toMap(DataWorkshopViewDto::getCode, DataWorkshopViewDto::getId));


        for (MatingStatistic data : matingStatisticList) {
            Integer orderNum = data.getOrderNumber();
            List<MatingStatisticGetVo.ProcessInfo> detailList1 = new ArrayList<>();


            //改为固定的 裁剪、编号、验片、印绣花、配套线外组、烫画、模版、激/切胶冲孔、配送车间共计9个节点

            List<MatingStatisticMain> dataList = biz.list(new LambdaQueryWrapper<MatingStatisticMain>()
                    .eq(MatingStatisticMain::getModelId, data.getModelId())
                    .orderByAsc(MatingStatisticMain::getSort));

            Map<String, List<MatingStatisticMain>> matingStatisticMainGroupMap = dataList.stream().filter(f -> StrUtil.isNotBlank(f.getWorkshopCode())).collect(Collectors.groupingBy(MatingStatisticMain::getWorkshopId));
            for (WorkshopCodeEnum workshopCodeEnum : workshopCodeEnums) {

                String workShopCode = workshopCodeEnum.getCode();
                String workShopName = workshopCodeEnum.getName();

                MatingStatisticGetVo.ProcessInfo processInfo = MatingStatisticGetVo.ProcessInfo.builder()
                        .title(workShopName)
                        .titleColor("")
                        .totalNum(orderNum)
                        .titleColor("#006EFF")
                        .currentQuantity(0)
                        .build();

                String workShopCodeId = codeAndIdMap.get(workshopCodeEnum.getCode());
                if (workShopCodeId == null) {
                    continue;
                }

                //数量设置
                List<MatingStatisticMain> statisticMainList = matingStatisticMainGroupMap.get(workShopCodeId);

                if (CollUtil.isNotEmpty(statisticMainList)) {
                    processInfo.setWorkshopId(statisticMainList.get(0).getWorkshopId());
                    processInfo.setTitle(statisticMainList.get(0).getWorkshopName());

                    int currentQuantity = statisticMainList.stream().filter(f -> f.getNumber() != null).mapToInt(MatingStatisticMain::getNumber).sum();
                    processInfo.setCurrentQuantity(currentQuantity);

                }

                detailList1.add(processInfo);
            }

            detailList1.add(MatingStatisticGetVo.ProcessInfo.builder()
                    .title("合计")
                    .titleColor("")
                    .totalNum(orderNum)
                    .titleColor("#006EFF")
                    .currentQuantity(data.getNumber())
                    .build());

            MatingStatisticGetVo build = MatingStatisticGetVo.builder()
                    .id(data.getId())
                    .modelId(data.getModelId())
                    .modelCode(data.getModelCode())
                    .orderNum(orderNum)
                    .instructFormCode(data.getInstructFormCode())
                    .detailsList(detailList1)
                    .build();
            list.add(build);
        }
        return list;
    }

    @Override
    public List<Object> queryDetail(String id) {
        MatingStatistic matingStatistic = dao.selectById(id);
        if (matingStatistic == null) {
            throw new CheckedException("参数有误！");
        }
        List<MatingStatisticItem> list = itemBiz.list(new LambdaQueryWrapper<MatingStatisticItem>()
                .eq(MatingStatisticItem::getModelId, matingStatistic.getModelId())
                .eq(MatingStatisticItem::getInstructFormCode, matingStatistic.getInstructFormCode())
                .orderByAsc(MatingStatisticItem::getPartCode));

        //跟据裁片分组
        Map<String, List<MatingStatisticItem>> collect = list.stream().collect(Collectors
                .groupingBy(MatingStatisticItem::getModelPartId, LinkedHashMap::new, Collectors.toList()));
        List<Object> reList = new ArrayList<>();
        for (String key : collect.keySet()) {
            MatingStatisticItem item = collect.get(key).get(0);
            Map<String, String> map = new HashMap<>();
            map.put("part_name", item.getModelPartName());
            map.put("part_code", item.getPartCode());
            //拼接工段信息
            for (MatingStatisticItem matingStatisticItem : collect.get(key)) {
                map.put(matingStatisticItem.getWorkshopCode(), matingStatisticItem.getNumber().toString());
            }
            reList.add(map);
        }

        return reList;
    }

    @Override
    public MatingStatisticDetailTitleVo queryDetailTitle(MatingStatisticDetailQueryVo queryVo) {
        MatingStatistic matingStatistic = dao.selectById(queryVo.getId());
        if (matingStatistic == null) {
            throw new CheckedException("参数有误！");
        }
        MatingStatisticMain main = biz.getOne(new LambdaQueryWrapper<MatingStatisticMain>()
                .eq(MatingStatisticMain::getModelId, matingStatistic.getModelId())
                .eq(MatingStatisticMain::getInstructFormCode, matingStatistic.getInstructFormCode())
                .eq(MatingStatisticMain::getWorkshopId, queryVo.getWorkshopId()), false);
        if (main == null) {
            throw new CheckedException("参数有误：工段不存在！");
        }

        long finishedNxtIdNum = detailBiz.count(new LambdaQueryWrapper<MatingStatisticDetail>()
                .eq(MatingStatisticDetail::getModelId, matingStatistic.getModelId())
                .eq(MatingStatisticDetail::getInstructFormCode, matingStatistic.getInstructFormCode())
                .eq(MatingStatisticDetail::getWorkshopId, queryVo.getWorkshopId())
                .apply("total_quality=number"));

        long unfinishedNxtIdNNum = detailBiz.count(new LambdaQueryWrapper<MatingStatisticDetail>()
                .eq(MatingStatisticDetail::getModelId, matingStatistic.getModelId())
                .eq(MatingStatisticDetail::getInstructFormCode, matingStatistic.getInstructFormCode())
                .eq(MatingStatisticDetail::getWorkshopId, queryVo.getWorkshopId())
                .apply("total_quality!=number"));

        Integer nextIdNum = detailDao.queryMaxNextId(matingStatistic.getModelId(), queryVo.getWorkshopId(), matingStatistic.getInstructFormCode());
        MatingStatisticDetailTitleVo vo = MatingStatisticDetailTitleVo.builder()
                .nextIdNum(nextIdNum)
                .id(queryVo.getId())
                .workshopId(queryVo.getWorkshopId())
                .title(matingStatistic.getInstructFormCode() + "-" + main.getWorkshopName())
                .totalNum(matingStatistic.getOrderNumber())
                .finishNum(main.getNumber())
                .unfinishedNum(matingStatistic.getOrderNumber() - main.getNumber())
                .unfinishedNxtIdNNum(finishedNxtIdNum)
                .finishedNxtIdNum(unfinishedNxtIdNNum)
                .build();
        return vo;
    }

    @Override
    public List<Object> queryDetailTableData(MatingStatisticDetailQueryVo queryVo) {
        MatingStatistic matingStatistic = dao.selectById(queryVo.getId());
        if (matingStatistic == null) {
            throw new CheckedException("参数有误！");
        }
        int start = (queryVo.getIndex() - 1) * queryVo.getSize();
        int end = (queryVo.getIndex()) * queryVo.getSize();
        List<MatingStatisticDetail> list = detailBiz.list(new LambdaQueryWrapper<MatingStatisticDetail>()
                .eq(MatingStatisticDetail::getModelId, matingStatistic.getModelId())
                .eq(MatingStatisticDetail::getInstructFormCode, matingStatistic.getInstructFormCode())
                .eq(MatingStatisticDetail::getWorkshopId, queryVo.getWorkshopId())
                .eq(MatingStatisticDetail::getStatus, matingStatistic.getStatus())
                .ge(MatingStatisticDetail::getNextId, start)
                .le(MatingStatisticDetail::getNextId, end)
                .orderByAsc(MatingStatisticDetail::getNextId));
        if (CollUtil.isEmpty(list)) {
            throw new CheckedException("该工段尚未报工！");
        }
        List<Object> reList = new ArrayList<>();
        List<InstructFormCropSortViewDto> instructFormCropSortViewDtos = instructFormCropSortClient
                .queryList(InstructFormCropSortQueryDto.builder()
                        .instructFormId(matingStatistic.getInstructFormId()).build());
        instructFormCropSortViewDtos = instructFormCropSortViewDtos.stream()
                .filter(s -> s.getSerialNumber() >= start && s.getSerialNumber() <= end)
                .sorted(Comparator.comparing(InstructFormCropSortViewDto::getSerialNumber))
                .toList();
        List<ModelAnalysisProcessViewDto> processList = modelAnalysisProcessClient.queryProcessList(ModelAnalysisProcessQueryDto.builder().eqModelId(matingStatistic.getModelId())
                .workshop(queryVo.getWorkshopId()).build());
        for (InstructFormCropSortViewDto instructFormCropSortViewDto : instructFormCropSortViewDtos) {
            List<ModelAnalysisProcessViewDto> processLibViewList = processList.stream()
                    .filter(s -> s.getArticleNo().equals(instructFormCropSortViewDto.getArticleNo()))
                    .collect(Collectors.toList());

            if (CollUtil.isEmpty(processLibViewList)) {
                queryDetailByWorkshop(instructFormCropSortViewDto, list, reList);
            } else {
                queryDetailByProcess(instructFormCropSortViewDto, processLibViewList, list, processList, reList);
            }
        }

        return reList;
    }

    private static void queryDetailByProcess(InstructFormCropSortViewDto instructFormCropSortViewDto, List<ModelAnalysisProcessViewDto> processLibViewList, List<MatingStatisticDetail> list, List<ModelAnalysisProcessViewDto> processList, List<Object> reList) {
        for (ModelAnalysisProcessViewDto processLibViewDto : processLibViewList) {
            List<MatingStatisticDetail> dataList = list.stream()
                    .filter(s -> s.getNextId().equals(instructFormCropSortViewDto.getSerialNumber())
                            && s.getProcessId().equals(processLibViewDto.getProcessId()))
                    .collect(Collectors.toList());
            if (CollUtil.isEmpty(dataList)) {
                return;
            }
            Map<String, Object> map = new HashMap<>();
            map.put("serialNumber", instructFormCropSortViewDto.getSerialNumber().toString());
            map.put("articleNo", instructFormCropSortViewDto.getArticleNo());
            map.put("colour", instructFormCropSortViewDto.getColour());
            map.put("measures", instructFormCropSortViewDto.getMeasures());
            map.put("quality", instructFormCropSortViewDto.getQuality().toString());
            map.put("processName", processLibViewDto.getProcessName());
            //前端判断是否合并
            Map<String, Integer> sur = new HashMap<>();
            sur.put("rowSpan", processLibViewList.get(0).equals(processList) ? processLibViewList.size() : 0);
            map.put("sort_cellConfig", sur);

            Integer min = instructFormCropSortViewDto.getQuality();
            //按照裁片分组
            for (List<MatingStatisticDetail> value : dataList.stream().collect(Collectors.groupingBy(MatingStatisticDetail::getModelPartId)).values()) {
                int sum = value.stream().mapToInt(MatingStatisticDetail::getNumber).sum();
                if (min > sum) {
                    min = sum;
                }
                map.put(value.get(0).getPartCode(), String.valueOf(sum));
            }
            //已配套件数
            map.put("currentQuantity", String.valueOf(min));
            //状态
            map.put("state", min.equals(instructFormCropSortViewDto.getQuality()) ? "已配套" : "未配套");
            reList.add(map);
        }
    }

    private static void queryDetailByWorkshop(InstructFormCropSortViewDto instructFormCropSortViewDto, List<MatingStatisticDetail> list, List<Object> reList) {
        List<MatingStatisticDetail> dataList = list.stream()
                .filter(s -> s.getNextId().equals(instructFormCropSortViewDto.getSerialNumber()))
                .collect(Collectors.toList());
        if (CollUtil.isEmpty(dataList)) {
            return;
        }

        Map<String, String> map = new HashMap<>();
        map.put("serialNumber", instructFormCropSortViewDto.getSerialNumber().toString());
        map.put("articleNo", instructFormCropSortViewDto.getArticleNo());
        map.put("colour", instructFormCropSortViewDto.getColour());
        map.put("measures", instructFormCropSortViewDto.getMeasures());
        map.put("quality", instructFormCropSortViewDto.getQuality().toString());

        Integer min = instructFormCropSortViewDto.getQuality();
        //按照裁片分组
        for (List<MatingStatisticDetail> value : dataList.stream().collect(Collectors.groupingBy(MatingStatisticDetail::getModelPartId)).values()) {
            int sum = value.stream().mapToInt(MatingStatisticDetail::getNumber).sum();
            if (min > sum) {
                min = sum;
            }
            map.put(value.get(0).getPartCode(), String.valueOf(sum));
        }
        //已配套件数
        map.put("currentQuantity", String.valueOf(min));
        //状态
        map.put("state", min.equals(instructFormCropSortViewDto.getQuality()) ? "已配套" : "未配套");
        reList.add(map);
    }

    @Override
    public DynamicTableTitleVo queryDetailByProcessTitle(MatingStatisticDetailQueryVo queryVo) {
        MatingStatistic matingStatistic = dao.selectById(queryVo.getId());
        if (matingStatistic == null) {
            throw new CheckedException("参数有误！");
        }
        List<ColumnsDTO> columnsList = new ArrayList<>();
        TableConfigDTO vo = TableConfigDTO.builder()
                .isHideOperation(true)
                .isHidePagination(true)
                .rowKey(queryVo.getId())
                .columns(columnsList)
                .build();
        columnsList.add(ColumnsDTO.builder().title("顺序号").dataIndex("serialNumber").build());
        columnsList.add(ColumnsDTO.builder().title("状态").dataIndex("state").build());
        columnsList.add(ColumnsDTO.builder().title("货号").dataIndex("articleNo").build());
        columnsList.add(ColumnsDTO.builder().title("颜色").dataIndex("colour").build());
        columnsList.add(ColumnsDTO.builder().title("尺码").dataIndex("measures").build());
        columnsList.add(ColumnsDTO.builder().title("件数").dataIndex("quality").build());
        columnsList.add(ColumnsDTO.builder().title("已配套件数").dataIndex("currentQuantity").build());

        List<ModelAnalysisProcessViewDto> processList = modelAnalysisProcessClient.queryProcessList(ModelAnalysisProcessQueryDto.builder()
                .eqModelId(matingStatistic.getModelId())
                .workshop(queryVo.getWorkshopId())
                .build());
        if (!CollUtil.isEmpty(processList)) {
            columnsList.add(ColumnsDTO.builder().title("工序名称").dataIndex("processName").build());
        }

        List<ModelPartViewDto> modelPartViewDtoList = modelPartClient.queryList(ModelPartQueryDto.builder()
                .modelId(matingStatistic.getModelId())
                .tenantId(matingStatistic.getTenantId())
                .build());
        for (ModelPartViewDto modelPartViewDto : modelPartViewDtoList) {
            columnsList.add(ColumnsDTO.builder()
                    .title(modelPartViewDto.getPartName())
                    .dataIndex(modelPartViewDto.getPartCode())
                    .build());
        }
        return DynamicTableTitleVo.builder().tableConfig(vo).build();
    }

    @Override
    public DynamicTableTitleVo queryWorkSchemeTitleById(MatingStatisticDetailQueryVo queryVo) {
        MatingStatistic matingStatistic = dao.selectById(queryVo.getId());
        if (matingStatistic == null) {
            throw new CheckedException("参数有误！");
        }
        List<MatingStatisticMain> list = biz.list(new LambdaQueryWrapper<MatingStatisticMain>()
                .eq(MatingStatisticMain::getModelId, matingStatistic.getModelId())
                .eq(MatingStatisticMain::getInstructFormCode, matingStatistic.getInstructFormCode())
                .orderByAsc(MatingStatisticMain::getSort));

        List<ModelWorkshopTimeViewDto> modelWorkshopTimes = productModelWorkshopTimeClient.queryList(ModelWorkshopTimeQueryDto.builder()
                .eqModelId(matingStatistic.getModelId())
                .build());
        List<ColumnsDTO> columnsList = new ArrayList<>();
        TableConfigDTO vo = TableConfigDTO.builder()
                .isHideOperation(true)
                .isHidePagination(true)
                .rowKey(queryVo.getId())
                .columns(columnsList)
                .build();
        columnsList.add(ColumnsDTO.builder().title("裁片名称").dataIndex("part_name").build());
        columnsList.add(ColumnsDTO.builder().title("布种名称").dataIndex("part_code").build());
        for (MatingStatisticMain main : list) {
            List<ChildrenDTO> childrenList = new ArrayList<>();
            ChildrenDTO childrenDTO = ChildrenDTO.builder()
                    .dataIndex(main.getWorkshopCode())
                    .key(main.getId())
                    .title("")
                    .build();
            ModelWorkshopTimeViewDto workshopTime = modelWorkshopTimes.stream()
                    .filter(s -> s.getDataWorkshopId().equals(main.getWorkshopId()))
                    .findFirst().orElse(null);
            if (workshopTime != null && workshopTime.getSelectTime() != null) {
                childrenDTO.setTitle(workshopTime.getSelectTime().format(DateTimeFormatter.ofPattern("MM月dd日")));
            }
            childrenList.add(childrenDTO);
            ColumnsDTO column = ColumnsDTO.builder()
                    .title(main.getWorkshopName())
                    .children(childrenList)
                    .build();
            columnsList.add(column);
        }
        return DynamicTableTitleVo.builder().tableConfig(vo).build();
    }


    /**
     * 配套统计报表-新接口
     *
     * @param queryVo
     * @return
     */
    @Override
    public RestResult<ObjectNode> statistics(MatingStatisticQueryVo queryVo) {

        if (StrUtil.isBlank(queryVo.getQuarterDictionaryDetailCode()) && StrUtil.isBlank(queryVo.getModelId())) {
            throw new ServiceException("[季度]或[款号]是必填其中一个的");
        }

        List<String> modelIdList = new ArrayList<>();
        if (StrUtil.isNotBlank(queryVo.getModelId())) {
            PageInfo<ModelViewDto> modelViewDtoPageInfo = modelClient.queryModelPage(ModelQueryDto.builder()
                    .brandId(queryVo.getBrandId())
                    .quarterDictionaryDetailCode(queryVo.getQuarterDictionaryDetailCode())
                    .id(queryVo.getModelId())
                    .build());
            if (modelViewDtoPageInfo == null || CollUtil.isEmpty(modelViewDtoPageInfo.getList())){
                return RestResult.success(null);
            }
             modelIdList = modelViewDtoPageInfo.getList().stream().map(ModelViewDto::getId).distinct().toList();
        }

        //款号（这里需要特殊处理一下，款式只关联有订单数量的，所以这里查询有订单数量的id，下面再查一次）
        PageInfo<ModelViewDto> pageInfo = modelClient.statisticsPage(ModelQueryDto.builder().size(queryVo.getSize()).index(queryVo.getIndex())
                .idList(modelIdList).quarterDictionaryDetailCode(queryVo.getQuarterDictionaryDetailCode()).build());
        if (pageInfo == null) {
            return RestResult.success(null);
        }

//        List<ModelViewDto> modelViewDtos = modelClient.queryList(ModelQueryDto.builder().idList(pageInfo.getList().stream()
//                .map(ModelViewDto::getId).collect(Collectors.toList())).build());

        //合计返回页数据
        Map<String, Object> footerTotal = new HashMap<>();
        //合计前置条件合计
        setFooterTotal(footerTotal);
        ArrayList<HashMap<String, Object>> hashMaps = new ArrayList<>();

        //处理配套数据
        handleStatistics(pageInfo.getList(), footerTotal, hashMaps);

        //合计汇总
        Page page = PageMapper.INSTANCE.mapping(pageInfo);

        ObjectNode returnNode = JsonUtils.createJson();
        returnNode.putPOJO("data", hashMaps);
        returnNode.putPOJO("footerTotal", footerTotal);
        return RestResult.success(returnNode, page);
    }


    @Override
    public RestResult<ObjectNode> statisticsTitle() {


        List<ObjectNode> columnsList = new ArrayList<>();
        ObjectNode vo = JsonUtils.createJson();
        vo.put("isHideOperation", true);
        vo.put("isHidePagination", false);
        vo.put("wrapperClassName", "zf-common-footer-total-children");
        vo.put("rowKey", IdUtil.getSnowflakeNextIdStr());
        vo.putPOJO("columns", columnsList);


        columnsList.add(getModelCodeColumns());
        columnsList.add(JsonUtils.createJson().put("title", "套装标识").put("dataIndex", "suit").put("filter", Boolean.TRUE).put("width", 150));
        columnsList.add(JsonUtils.createJson().put("title", "订单数").put("dataIndex", "orderNumberTotal").put("filter", Boolean.TRUE).put("width", 150));
        columnsList.add(JsonUtils.createJson().put("title", "裁剪主身数").put("dataIndex", "cropMainNumberTotal").put("filter", Boolean.TRUE).put("width", 150));
        columnsList.add(JsonUtils.createJson().put("title", "裁剪配套数").put("dataIndex", "cropNumberTotal").put("filter", Boolean.TRUE).put("width", 150));
        columnsList.add(JsonUtils.createJson().put("title", "未裁剪数").put("dataIndex", "waitCropNumberTotal").put("filter", Boolean.TRUE).put("width", 150));
        columnsList.add(JsonUtils.createJson().put("title", "印绣花发出").put("dataIndex", "dispatchDeliveryNumber").put("filter", Boolean.TRUE).put("width", 150));
        columnsList.add(JsonUtils.createJson().put("title", "印绣花回").put("dataIndex", "dispatchReceiveNumber").put("filter", Boolean.TRUE).put("width", 150));
        columnsList.add(JsonUtils.createJson().put("title", "差异数").put("dataIndex", "diffNumber").put("filter", Boolean.TRUE).put("width", 150));
        columnsList.add(JsonUtils.createJson().put("title", "配套线外").put("dataIndex", WorkshopCodeEnum.PTZXW.getCode() + "Number").put("filter", Boolean.TRUE).put("width", 150));
        columnsList.add(JsonUtils.createJson().put("title", "模板").put("dataIndex", WorkshopCodeEnum.MB.getCode() + "Number").put("filter", Boolean.TRUE).put("width", 150));
        columnsList.add(JsonUtils.createJson().put("title", "充绒").put("dataIndex", WorkshopCodeEnum.CR.getCode() + "Number").put("filter", Boolean.TRUE).put("width", 150));
        columnsList.add(JsonUtils.createJson().put("title", "仓库线外").put("dataIndex", WorkshopCodeEnum.CKXWZ.getCode() + "Number").put("filter", Boolean.TRUE).put("width", 150));
        columnsList.add(JsonUtils.createJson().put("title", "烫画").put("dataIndex", WorkshopCodeEnum.TH.getCode() + "Number").put("filter", Boolean.TRUE).put("width", 150));
        columnsList.add(JsonUtils.createJson().put("title", "裁片入库数").put("dataIndex", "storedCutPieces").put("filter", Boolean.TRUE).put("width", 150));
        columnsList.add(JsonUtils.createJson().put("title", "发车间数").put("dataIndex", "receiveLogNumTotal").put("filter", Boolean.TRUE).put("width", 150));
        columnsList.add(JsonUtils.createJson().put("title", "未发数").put("dataIndex", "waitReceiveLogNumTotal").put("filter", Boolean.TRUE).put("width", 150));


        return RestResult.success(JsonUtils.createJson().putPOJO("tableConfig", vo));
    }

    /**
     * 导出配套统计
     *
     * @param queryVo
     * @param response
     */
    @Override
    public void exportStatistics(MatingStatisticQueryVo queryVo, HttpServletResponse response) {

        //款号
        List<ModelViewDto> modelViewDtos = modelClient.queryList(ModelQueryDto.builder().id(queryVo.getModelId()).brandId(queryVo.getBrandId())
                .quarterDictionaryDetailCode(queryVo.getQuarterDictionaryDetailCode()).build());
        if (CollUtil.isEmpty(modelViewDtos)) {
            throw new ServiceException("查询不到款式数据");
        }
        List<ExcelExportEntity> headList = new ArrayList<>();
        headList.add(new ExcelExportEntity("款号", "modelCode"));
        headList.add(new ExcelExportEntity("套装标识", "suit"));
        headList.add(new ExcelExportEntity("订单数", "orderNumberTotal"));
        headList.add(new ExcelExportEntity("裁剪主身数", "cropMainNumberTotal"));
        headList.add(new ExcelExportEntity("裁剪配套数", "cropNumberTotal"));
        headList.add(new ExcelExportEntity("未裁剪数", "waitCropNumberTotal"));
        headList.add(new ExcelExportEntity("印绣花回", "dispatchReceiveNumber"));
        headList.add(new ExcelExportEntity("印绣花发", "dispatchDeliveryNumber"));
        headList.add(new ExcelExportEntity("差异数", "diffNumber"));
        headList.add(new ExcelExportEntity("裁片入库数", "storedCutPieces"));
        headList.add(new ExcelExportEntity("配套线外", WorkshopCodeEnum.PTZXW.getCode() + "Number"));
        headList.add(new ExcelExportEntity("模板", WorkshopCodeEnum.MB.getCode() + "Number"));
        headList.add(new ExcelExportEntity("充绒", WorkshopCodeEnum.CR.getCode() + "Number"));
        headList.add(new ExcelExportEntity("发车间", "receiveLogNumTotal"));
        headList.add(new ExcelExportEntity("未发数", "waitReceiveLogNumTotal"));

        //合计返回页数据
        HashMap<String, Object> footerTotal = new HashMap<>();
        //合计前置条件合计
        setFooterTotal(footerTotal);
        ArrayList<HashMap<String, Object>> hashMaps = new ArrayList<>();
        //处理配套数据
        handleStatistics(modelViewDtos, footerTotal, hashMaps);
        hashMaps.add(footerTotal);

        try {
            ExportParams exportParams = new ExportParams();
            Workbook sheets = ExcelExportUtil.exportExcel(exportParams, headList, hashMaps);
            String fileName = "配套统计" + System.currentTimeMillis() + ".xls";
            response.setHeader("content-Type", "application/vnd.ms-excel;charset=UTF-8");
            response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(fileName, "utf-8"));
            //写入流中
            ServletOutputStream outputStream = response.getOutputStream();
            sheets.write(outputStream);
            sheets.close();
            outputStream.close();
        } catch (Exception e) {
            throw new ServiceException("导出文件异常");
        }


    }


    /**
     * 获取款配送表数据
     *
     * @return
     */
    private ObjectNode getModelCodeColumns() {

        ObjectNode modelCodeColumns = JsonUtils.createJson()
                .put("title", "款号")
                .put("dataIndex", "modelCode")
                .put("filterSearch", false)
                .put("valueType", "page_drilldown_menu")
                .put("filter", true);
        ObjectNode fieldProps = JsonUtils.createJson();
        modelCodeColumns.putPOJO("fieldProps", fieldProps);
        ObjectNode modalConfig = JsonUtils.createJson();
        fieldProps.putPOJO("modalConfig", modalConfig);
        modalConfig.put("mode", "multiple");
        modalConfig.putPOJO("parameterConfiguration", List.of("modelId"));

        ObjectNode addRouter = JsonUtils.createJson();
        modalConfig.putPOJO("addRouter", addRouter);
        addRouter.put("id", "1739278160855232512");
        addRouter.put("parentId", "1740285472931770368");
        addRouter.put("title", "配送表");
        addRouter.put("component", "ReportTable");
        addRouter.put("targetId", "distribution-schedule");

        ObjectNode sonPageListOne = JsonUtils.createJson();
        addRouter.putPOJO("sonPageList", List.of(sonPageListOne));
        sonPageListOne.put("id", "1739278160855232512");
        sonPageListOne.put("parentId", "1740285472931770368");
        sonPageListOne.put("title", "配送表");
        sonPageListOne.put("sort", "4");
        sonPageListOne.put("component", "ReportTable");
        sonPageListOne.put("targetId", "distribution-schedule");
        return modelCodeColumns;
    }


    /**
     * 设置合计
     *
     * @param footerTotal
     */
    private void setFooterTotal(Map<String, Object> footerTotal) {
        footerTotal.put("modelCode", "合计");
        footerTotal.put("orderNumberTotal", 0);
        footerTotal.put("cropNumberTotal", 0);
        footerTotal.put("waitCropNumberTotal", 0);
        footerTotal.put("dispatchReceiveNumber", 0);
        footerTotal.put("dispatchDeliveryNumber", 0);
        footerTotal.put("diffNumber", 0);
        footerTotal.put("storedCutPieces", 0);
        footerTotal.put(WorkshopCodeEnum.PTZXW.getCode() + "Number", 0);
        footerTotal.put(WorkshopCodeEnum.MB.getCode() + "Number", 0);
        footerTotal.put(WorkshopCodeEnum.CR.getCode() + "Number", 0);
        footerTotal.put(WorkshopCodeEnum.CKXWZ.getCode() + "Number", 0);
        footerTotal.put(WorkshopCodeEnum.TH.getCode() + "Number", 0);
        footerTotal.put("receiveLogNumTotal", 0);
        footerTotal.put("waitReceiveLogNumTotal", 0);
        footerTotal.put("cropMainNumberTotal", 0);
    }

    /**
     * 处理配套数据
     *
     * @param modelViewDtos
     * @param footerTotal
     * @param hashMaps
     */
    private void handleStatistics(List<ModelViewDto> modelViewDtos, Map<String, Object> footerTotal, ArrayList<HashMap<String, Object>> hashMaps) {
        HandleStatisticsParamMap result = getHandleStatisticsParamMap(modelViewDtos);


        for (ModelViewDto modelViewDto : modelViewDtos) {
            HashMap<String, Object> hashMap = new HashMap<>();
            //款号
            String id = modelViewDto.getId();
            hashMap.put("key", id);
            hashMap.put("id", id);

            // 前端冗余
            hashMap.put("modelId", id);
            hashMap.put("modelCode", modelViewDto.getModelCode());
            hashMap.put("suit", modelViewDto.getSuit());

            // 获取套装标识对应货号的相关数据
            List<String> mainPartCodeList = new ArrayList<>();
            List<String> articleNoList = getSuitArticleNoList(modelViewDto, result, mainPartCodeList);

            //订单数
            hashMap.put("orderNumberTotal",  result.modelIdAndNextIdGroup().get(modelViewDto.getId()) == null ? 0 :
                    result.modelIdAndNextIdGroup().get(modelViewDto.getId())
                            .stream()
                            .filter(i -> articleNoList.contains(i.getArticleNo()))
                            .map(InstructFormCropSortViewDto::getQuality)
                            .reduce(Integer::sum).orElse(0));
            //裁剪数(比较对应布种是否有裁剪数)
            AtomicInteger cropNumTotal = getCropNumTotal(modelViewDto, result, articleNoList);
            //裁剪数
            hashMap.put("cropNumberTotal", cropNumTotal.get());
            //待裁剪数
            hashMap.put("waitCropNumberTotal", Integer.parseInt(hashMap.get("orderNumberTotal").toString()) - cropNumTotal.get());
            //印绣花发
            //印绣花回
            List<Integer> dispatchReceiveNumber = new ArrayList<>();
            List<Integer> dispatchDeliveryNumber = new ArrayList<>();
            List<CropDispatchViewDto> cropDispatchViewDtoList = result.cropDispatchViewDtoMap().getOrDefault(modelViewDto.getId(),new ArrayList<>());
            cropDispatchViewDtoList = cropDispatchViewDtoList.stream().filter(i -> articleNoList.contains(i.getArticleNo())).toList();
            if (CollUtil.isNotEmpty(cropDispatchViewDtoList)){
                Map<Integer, List<CropDispatchViewDto>> nextIdDispatchGroup = cropDispatchViewDtoList.stream().collect(Collectors.groupingBy(CropDispatchViewDto::getNextId));
                if (nextIdDispatchGroup != null) {
                    List<InstructFormCropSortViewDto> nextIdDtoList = result.modelIdAndNextIdGroup().get(modelViewDto.getId());
                    if (nextIdDtoList != null) {
                        nextIdDtoList.stream().filter(i -> articleNoList.contains(i.getArticleNo())).forEach(nextIdDto -> {
                            List<CropDispatchViewDto> dispatchViewDtoList = nextIdDispatchGroup.get(nextIdDto.getSerialNumber());
                            if (CollUtil.isNotEmpty(dispatchViewDtoList)) {
                                //看是否有多个裁片，如果有的话，按照裁片分组取最小的数量
                                Integer receiveNumber = dispatchViewDtoList.stream().collect(Collectors.groupingBy(CropDispatchViewDto::getModelPartId,
                                        Collectors.summingInt(CropDispatchViewDto::getReceiveNumber))).entrySet().stream().min(Map.Entry.comparingByValue()).get().getValue();
                                dispatchReceiveNumber.add(receiveNumber);
                                Integer deliveryNumber = dispatchViewDtoList.stream().collect(Collectors.groupingBy(CropDispatchViewDto::getModelPartId,
                                        Collectors.summingInt(CropDispatchViewDto::getDeliveryNumber))).entrySet().stream().min(Map.Entry.comparingByValue()).get().getValue();
                                dispatchDeliveryNumber.add(deliveryNumber);
                            }
                        });
                    }
                }
            }

            int sumDispatchReceiveNumber = dispatchReceiveNumber.stream().mapToInt(Integer::intValue).sum();
            int sumDispatchDeliveryNumber = dispatchDeliveryNumber.stream().mapToInt(Integer::intValue).sum();
            //印绣花回收数量
            hashMap.put("dispatchReceiveNumber", sumDispatchReceiveNumber);
            //印绣花外发数量
            hashMap.put("dispatchDeliveryNumber", sumDispatchDeliveryNumber);
            //差异数
            hashMap.put("diffNumber", sumDispatchDeliveryNumber - sumDispatchReceiveNumber);
            //裁片入库数
            List<Integer> storedCutPieces = new ArrayList<>();
            if (CollUtil.isNotEmpty(result.modelIdAndSupermarketMap()) && result.modelIdAndSupermarketMap().containsKey(modelViewDto.getId())) {
                List<CropSupermarketViewDto> supermarketList = result.modelIdAndSupermarketMap().get(modelViewDto.getId())
                        .stream().filter(i -> articleNoList.contains(i.getArticleNo())).toList();
                if (CollUtil.isNotEmpty(supermarketList)) {
                     supermarketList.stream().collect(Collectors.groupingBy(CropSupermarketViewDto::getNextId)).forEach((nextId, tmpList) -> {
                         Set<String> supermarketSet = tmpList.stream().map(CropSupermarketViewDto::getModelPartCode).collect(Collectors.toSet());
                         CropSupermarketViewDto cropSupermarketViewDto = tmpList.get(0);
                         Map<Integer, Set<String>> nextIdMap = result.modelIdAndArticleNoNextIdAndPartCodeGroup()
                                 .get(modelViewDto.getId()+"-"+cropSupermarketViewDto.getArticleNo());
                         if (nextIdMap != null && nextIdMap.containsKey(nextId)){
                             Set<String> tmpPartCodeSet = nextIdMap.get(nextId);
                             if (CollUtil.isNotEmpty(tmpPartCodeSet) && supermarketSet.containsAll(tmpPartCodeSet)) {
                                 storedCutPieces.add(tmpList.get(0).getNumber());
                             }
                         }

                     });
                }
            }
            hashMap.put("storedCutPieces", storedCutPieces.stream().mapToInt(Integer::intValue).sum());
            //配套线外

            //模板
            //充绒
//            hashMap.put(WorkshopCodeEnum.PTZXW.getCode() + "Number", 0);
//            hashMap.put(WorkshopCodeEnum.MB.getCode() + "Number", 0);
//            hashMap.put(WorkshopCodeEnum.CR.getCode() + "Number", 0);
            setPtzxwAndMbAndCrNumber(modelViewDto, result, hashMap, articleNoList);


            //发车间
            AtomicInteger receiveLogNumTotal = new AtomicInteger(0);
//            List<String> articleNoList = result.modelIdAndArticleNoGroup().get(modelViewDto.getId());
            for (String articleNo : articleNoList) {
                Integer receiveLogNum = result.articleNoAndNumGroup().get(articleNo);
                if (receiveLogNum != null) {
                    receiveLogNumTotal.getAndAdd(receiveLogNum);
                }
            }
            hashMap.put("receiveLogNumTotal", receiveLogNumTotal.get());
            //未发数
            hashMap.put("waitReceiveLogNumTotal", Integer.parseInt(hashMap.get("orderNumberTotal").toString()) - receiveLogNumTotal.get());

            // 主身裁剪数
            Integer mainPartCodeNumberTotal = 0;
            List<InstructFormPrintViewDto> instructFormPrintViewDtos = result.instructFormPrintNumberMap.get(modelViewDto.getId());
            if (CollUtil.isNotEmpty(instructFormPrintViewDtos)){
                mainPartCodeNumberTotal = instructFormPrintViewDtos.stream()
                        .filter(i -> articleNoList.contains(i.getArticleNo()) && mainPartCodeList.contains(i.getPartCode()))
                        .map(InstructFormPrintViewDto::getNumber).reduce(Integer::sum).orElse(0);
            }
            hashMap.put("cropMainNumberTotal", mainPartCodeNumberTotal);
            hashMaps.add(hashMap);


            //合计获取
            footerTotal.put("orderNumberTotal", Integer.parseInt(footerTotal.get("orderNumberTotal").toString()) + Integer.parseInt(hashMap.get("orderNumberTotal").toString()));
            footerTotal.put("cropNumberTotal", Integer.parseInt(footerTotal.get("cropNumberTotal").toString()) + Integer.parseInt(hashMap.get("cropNumberTotal").toString()));
            footerTotal.put("waitCropNumberTotal", Integer.parseInt(footerTotal.get("waitCropNumberTotal").toString()) + Integer.parseInt(hashMap.get("waitCropNumberTotal").toString()));
            footerTotal.put("dispatchReceiveNumber", Integer.parseInt(footerTotal.get("dispatchReceiveNumber").toString()) + Integer.parseInt(hashMap.get("dispatchReceiveNumber").toString()));
            footerTotal.put("dispatchDeliveryNumber", Integer.parseInt(footerTotal.get("dispatchDeliveryNumber").toString()) + Integer.parseInt(hashMap.get("dispatchDeliveryNumber").toString()));
            footerTotal.put("diffNumber", Integer.parseInt(footerTotal.get("diffNumber").toString()) + Integer.parseInt(hashMap.get("diffNumber").toString()));
            footerTotal.put("storedCutPieces", Integer.parseInt(footerTotal.get("storedCutPieces").toString()) + Integer.parseInt(hashMap.get("storedCutPieces").toString()));
            footerTotal.put(WorkshopCodeEnum.PTZXW.getCode() + "Number", getWorkShopNumber(footerTotal, hashMap, WorkshopCodeEnum.PTZXW.getCode() + "Number"));
            footerTotal.put(WorkshopCodeEnum.MB.getCode() + "Number", getWorkShopNumber(footerTotal, hashMap, WorkshopCodeEnum.MB.getCode() + "Number"));
            footerTotal.put(WorkshopCodeEnum.CR.getCode() + "Number", getWorkShopNumber(footerTotal, hashMap, WorkshopCodeEnum.CR.getCode() + "Number"));
            footerTotal.put(WorkshopCodeEnum.CKXWZ.getCode() + "Number", getWorkShopNumber(footerTotal, hashMap, WorkshopCodeEnum.CKXWZ.getCode() + "Number"));
            footerTotal.put(WorkshopCodeEnum.TH.getCode() + "Number", getWorkShopNumber(footerTotal, hashMap, WorkshopCodeEnum.TH.getCode() + "Number"));
            footerTotal.put("receiveLogNumTotal", Integer.parseInt(footerTotal.get("receiveLogNumTotal").toString()) + Integer.parseInt(hashMap.get("receiveLogNumTotal").toString()));
            footerTotal.put("waitReceiveLogNumTotal", Integer.parseInt(footerTotal.get("waitReceiveLogNumTotal").toString()) + Integer.parseInt(hashMap.get("waitReceiveLogNumTotal").toString()));
            footerTotal.put("cropMainNumberTotal", Integer.parseInt(footerTotal.get("cropMainNumberTotal").toString()) + Integer.parseInt(hashMap.get("cropMainNumberTotal").toString()));
        }
    }

    private static List<String> getSuitArticleNoList(ModelViewDto modelViewDto, HandleStatisticsParamMap result, List<String> mainPartCodeList) {
        Map<String, List<ModelColourGroupViewDto>> modelColourGroupMap = result.modelColourGroupMap;
        List<String> articleNoList;

        if (modelColourGroupMap.containsKey(modelViewDto.getId())) {
            List<ModelColourGroupViewDto> colourGroupList = modelColourGroupMap.get(modelViewDto.getId());

            if (StrUtil.isNotBlank(modelViewDto.getSuit())) {
                // 有套装标识，只获取对应套装的货号
                articleNoList = colourGroupList.stream()
                        .filter(s -> modelViewDto.getSuit().equals(s.getSuit()))
                        .map(ModelColourGroupViewDto::getColourArticleNo)
                        .filter(StrUtil::isNotBlank)
                        .distinct()
                        .toList();
            } else {
                // 无套装标识，获取所有货号
                articleNoList = colourGroupList.stream()
                        .map(ModelColourGroupViewDto::getColourArticleNo)
                        .filter(StrUtil::isNotBlank)
                        .distinct()
                        .toList();
            }
            mainPartCodeList.addAll(colourGroupList.stream().map(ModelColourGroupViewDto::getIndexPartCode).filter(StrUtil::isNotBlank).distinct().toList());
        } else {
            articleNoList = new ArrayList<>();
        }
        return articleNoList;
    }

    /**
     *  获取车间数据
     *
     * @param footerTotal   footerTotal
     * @param hashMap   hashMap
     * @param workshopStr   workshopStr
     * @return {@link Integer }
     */
    private Integer getWorkShopNumber(Map<String, Object> footerTotal, HashMap<String, Object> hashMap, String workshopStr) {
        String totalWorkShopNumber = footerTotal.get(workshopStr) != null ?
                footerTotal.get(workshopStr).toString() : "";
        String workShopNumber = hashMap.get(workshopStr) != null ?
                hashMap.get(workshopStr).toString() : "";
        if (StrUtil.isNotBlank(totalWorkShopNumber) && StrUtil.isNotBlank(workShopNumber)) {
            return Integer.parseInt(totalWorkShopNumber) + Integer.parseInt(workShopNumber);
        } else if (StrUtil.isNotBlank(totalWorkShopNumber) && StrUtil.isBlank(workShopNumber)) {
            return Integer.parseInt(totalWorkShopNumber);
        } else if (StrUtil.isBlank(totalWorkShopNumber) && StrUtil.isNotBlank(workShopNumber)) {
            return Integer.parseInt(workShopNumber);
        }
        return null;
    }

    private static void setPtzxwAndMbAndCrNumber(ModelViewDto modelViewDto, HandleStatisticsParamMap result, HashMap<String, Object> hashMap,
                                                 List<String> articleNoList) {
        //获取过滤后的工段工序映射
        Map<String, Set<String>> workshopIdAndProcessCodeGroup = getFilteredWorkshopProcessMap(modelViewDto, result, articleNoList);

        // 获取过滤后的报工记录分组
        Map<Integer, Map<String, List<ReportRecordCropViewDto>>> nextIdAndWorkshopCodereportRecordCropsGroup = getFilteredReportRecordGroup(modelViewDto, result, articleNoList);

        if (workshopIdAndProcessCodeGroup != null && nextIdAndWorkshopCodereportRecordCropsGroup != null) {
            List<InstructFormCropSortViewDto> nextIdDDtoList = result.modelIdAndNextIdGroup().get(modelViewDto.getId());
            if (nextIdDDtoList != null) {
                //遍历顺序号，比对对应的工序是否全部完成，完整取顺序号数量
                Map<Integer, Map<String, List<ReportRecordCropViewDto>>> finalNextIdAndWorkshopCodereportRecordCropsGroup = nextIdAndWorkshopCodereportRecordCropsGroup;
                nextIdDDtoList.stream().filter(s -> articleNoList.contains(s.getArticleNo())).forEach(nextIdDDto -> {
                    Map<String, List<ReportRecordCropViewDto>> workshopCodereportRecordCropsGroup = finalNextIdAndWorkshopCodereportRecordCropsGroup.computeIfAbsent(nextIdDDto.getSerialNumber(), k -> new HashMap<>());
                    //工段校验
                    for (String workshopCode : result.ptWorkshopCodeList()) {
                        //对应工段报工的数据
                        List<ReportRecordCropViewDto> reportRecordCropList = workshopCodereportRecordCropsGroup.get(workshopCode);
                        //工序编码
                        //查询工段id（这里反查一下是因为工序编排那边的数据，工段可能是空的，为了保险起见，还是用id）
                        String workshopId = result.workshopCodeAndIdMap().get(workshopCode);
                        if (workshopId == null) {
                            continue;
                        }
                        Set<String> processCodeList = workshopIdAndProcessCodeGroup.get(workshopId);
                        if (CollUtil.isNotEmpty(processCodeList)) {
                            hashMap.putIfAbsent(workshopCode + "Number", "0");
                            if (reportRecordCropList != null) {
                                //配套报工工序编码
                                Set<String> cropProcessCodeList = reportRecordCropList.stream().map(ReportRecordCropViewDto::getProcessLibCode).collect(Collectors.toSet());
                                //如果报工的工序编码  包含所有的款式工序编码，则说明对应的工段报工全部完成了
                                if (cropProcessCodeList.containsAll(processCodeList)) {
                                    hashMap.put(workshopCode + "Number", hashMap.containsKey(workshopCode + "Number") ? Integer.parseInt(hashMap.get(workshopCode + "Number").toString()) + nextIdDDto.getQuality() : "0");
                                }
                            }
                        }

                    }

                });
            }
        }
    }



    /**
     * 获取过滤后的工段工序映射
     */
    private static Map<String, Set<String>> getFilteredWorkshopProcessMap(ModelViewDto modelViewDto,
                                                                          HandleStatisticsParamMap result,
                                                                          List<String> articleNoList) {
        List<ModelAnalysisProcessViewDto> modelAnalysisProcesses = result.modelAnalysisProcessMap().get(modelViewDto.getId());

        if (CollUtil.isEmpty(modelAnalysisProcesses)) {
            return null;
        }

        List<ModelAnalysisProcessViewDto> filteredProcesses = modelAnalysisProcesses.stream()
                .filter(process -> articleNoList.contains(process.getArticleNo()))
                .toList();

        if (CollUtil.isEmpty(filteredProcesses)) {
            return null;
        }

        return filteredProcesses.stream()
                .collect(Collectors.groupingBy(ModelAnalysisProcessViewDto::getWorkshop,
                        Collectors.mapping(ModelAnalysisProcessViewDto::getProcessCode,
                                Collectors.toSet())));
    }


    /**
     * 获取过滤后的报工记录分组
     */
    private static Map<Integer, Map<String, List<ReportRecordCropViewDto>>> getFilteredReportRecordGroup(
            ModelViewDto modelViewDto, HandleStatisticsParamMap result, List<String> articleNoList) {

        List<ReportRecordCropViewDto> reportRecords = result.reportRecordCropMap().get(modelViewDto.getId());

        if (CollUtil.isEmpty(reportRecords)) {
            return null;
        }

        List<ReportRecordCropViewDto> filteredRecords = reportRecords.stream()
                .filter(record -> articleNoList.contains(record.getArticleNo()))
                .toList();

        if (CollUtil.isEmpty(filteredRecords)) {
            return new HashMap<>();
        }

        return filteredRecords.stream()
                .collect(Collectors.groupingBy(ReportRecordCropViewDto::getPrintNextId,
                        Collectors.groupingBy(ReportRecordCropViewDto::getWorkshopCode)));
    }


    private static AtomicInteger getDispatchReceiveNumber(ModelViewDto modelViewDto, HandleStatisticsParamMap result) {
        AtomicInteger dispatchReceiveNumber = new AtomicInteger(0);

        return dispatchReceiveNumber;
    }

    private static AtomicInteger getCropNumTotal(ModelViewDto modelViewDto, HandleStatisticsParamMap result, List<String> articleNoList) {
        AtomicInteger cropNumTotal = new AtomicInteger(0);
        // 裁剪计划裁次对应布种
        Map<String, Set<String>> modelIdAndPartCodeListGroup = result.modelIdAndPartCodeListGroup();

        //顺序号遍历(比对布种 是否 是全部完成)
        List<InstructFormCropSortViewDto> nextIdList = result.modelIdAndNextIdGroup().get(modelViewDto.getId());
        if (nextIdList == null){
            return cropNumTotal;
        }
        nextIdList.stream().filter(s -> articleNoList.contains(s.getArticleNo())).forEach(nextid -> {
            // 菲票打印，分组规则款-> 顺序号 , 布种
            Map<Integer, Set<String>> nextIdAndPartCodeGroup =
                    result.modelIdAndArticleNoNextIdAndPartCodeGroup().get(nextid.getModelId() + "-" + nextid.getArticleNo());
            if (nextIdAndPartCodeGroup != null) {
                Set<String> partCodeListFb = nextIdAndPartCodeGroup.get(nextid.getSerialNumber());
                if (partCodeListFb != null) {
                    if (modelIdAndPartCodeListGroup.containsKey(nextid.getModelId() + "-" + nextid.getArticleNo())) {
                        Set<String> partCodeList = modelIdAndPartCodeListGroup.get(nextid.getModelId() + "-" + nextid.getArticleNo());
                        if (partCodeListFb.size() >= partCodeList.size()) {
                            //如果报工布种大于裁剪计划裁次布种，则全部完成
                            cropNumTotal.getAndAdd(nextid.getQuality());
                        }
                    }
                }
            }
        });
//        List<String> partCodeList = result.modelIdAndPartCodeListGroup().get(modelViewDto.getId());
//        if (partCodeList != null) {
            //顺序号遍历(比对布种 是否 是全部完成)
//            List<InstructFormCropSortViewDto> nextIdList = result.modelIdAndNextIdGroup().get(modelViewDto.getId());
//            Map<String, Set<String>> modelIdAndArticleNoAndNextIdAndPartCodeGroup = result.modelIdAndArticleNoAndNextIdAndPartCodeGroup;
//            nextIdList.forEach(nextid -> {
//                Set<String> partCodeListFb = new HashSet<>();
//                String key = modelViewDto.getId() + "-" + nextid.getArticleNo() + "-" + nextid.getSerialNumber();
//                if (modelIdAndArticleNoAndNextIdAndPartCodeGroup.containsKey(key)){
//                    partCodeListFb = modelIdAndArticleNoAndNextIdAndPartCodeGroup.get(key);
//                }
//                if (partCodeListFb != null) {
//                    if (partCodeListFb.size() >= partCodeList.size()) {
//                        //如果报工布种大于裁剪计划裁次布种，则全部完成
//                        cropNumTotal.getAndAdd(nextid.getQuality());
//                    }
//                }
//            });
//        }
        return cropNumTotal;
    }

    private HandleStatisticsParamMap getHandleStatisticsParamMap(List<ModelViewDto> modelViewDtos) {

        //款式主键
        List<String> modelIdList = modelViewDtos.stream().map(ModelViewDto::getId).distinct().toList();
        //货号
        List<ModelColourGroupViewDto> modelColourGroupViewDtos = productModelColourGroupClient.queryList(ModelColourGroupQueryDto.builder().modelIdList(modelIdList).build());
        Map<String, List<String>> modelIdAndArticleNoGroup = modelColourGroupViewDtos.stream().collect(Collectors.groupingBy(ModelColourGroupViewDto::getModelId, Collectors.mapping(ModelColourGroupViewDto::getColourArticleNo, Collectors.toList())));
        Map<String, List<ModelColourGroupViewDto>> modelColourGroupMap = modelColourGroupViewDtos.stream().collect(Collectors.groupingBy(ModelColourGroupViewDto::getModelId));

        //订单数
        Map<String, Long> orderNumSumGroup = new HashMap<>();
        List<OrderDetailsViewDto> orderDetailsViewDtos = orderDetailsClient.queryList(OrderDetailsQueryDto.builder().styleIdList(modelIdList).build());
        if (CollUtil.isNotEmpty(orderDetailsViewDtos)) {
            orderNumSumGroup = orderDetailsViewDtos.stream().filter(i -> StrUtil.isNotBlank(i.getStyleId()) && i.getNumber()!= null).collect(Collectors.groupingBy(OrderDetailsViewDto::getStyleId, Collectors.summingLong(OrderDetailsViewDto::getNumber)));
        }


        //裁剪,取值:对应顺序号，拉布裁剪记录表中对应顺序号()，全部布种分包完成，则将对应分包数体现在裁剪中，点击裁剪直接跳转到拉布裁剪记录表中，对应款拉布信息
        Map<String, Map<Integer, Set<String>>> modelIdAndNextIdAndPartCodeGroup = new HashMap<>();
        Map<String, Map<Integer, Set<String>>> modelIdAndArticleNoNextIdAndPartCodeGroup = new HashMap<>();
        Map<String, Set<String>> modelIdAndArticleNoAndNextIdAndPartCodeGroup = new HashMap<>();
        Map<String, List<InstructFormPrintViewDto>> instructFormPrintNumberMap = new HashMap<>();
        //查询菲票,菲票只要生成就默认分包
        InstructFormPrintQueryDto formPrintQueryDto = InstructFormPrintQueryDto.builder().modelIdList(modelIdList).build();
        formPrintQueryDto.setSelectColumns(List.of("model_id","article_no","crop_plan_times_id", "next_id", "part_code","SUM(number) AS number"));
        formPrintQueryDto.setGroupByColumns(List.of("model_id","article_no","crop_plan_times_id", "next_id", "part_code"));
        formPrintQueryDto.setSortStatus(Boolean.FALSE);
        List<InstructFormPrintViewDto> formPrintViewDtos = instructFormPrintClient.queryList(formPrintQueryDto);
        if (CollUtil.isNotEmpty(formPrintViewDtos)) {
            //按款+布种分组 --> 再按照顺序号分组
            modelIdAndNextIdAndPartCodeGroup = formPrintViewDtos.stream()
                    .collect(Collectors.groupingBy(InstructFormPrintViewDto::getModelId,
                            Collectors.groupingBy(InstructFormPrintViewDto::getNextId,
                                    Collectors.mapping(InstructFormPrintViewDto::getPartCode, Collectors.toSet()))));
            // 按款+货号分组 再按顺序号分组
            modelIdAndArticleNoNextIdAndPartCodeGroup = formPrintViewDtos.stream()
                    .collect(Collectors.groupingBy(s -> s.getModelId() + "-" + s.getArticleNo(),
                            Collectors.groupingBy(InstructFormPrintViewDto::getNextId,
                                    Collectors.mapping(InstructFormPrintViewDto::getPartCode, Collectors.toSet()))));

            // 按款分组
            instructFormPrintNumberMap = formPrintViewDtos.stream().collect(Collectors.groupingBy(InstructFormPrintViewDto::getModelId));

            // 按款+货号+顺序号分组
            modelIdAndArticleNoAndNextIdAndPartCodeGroup = formPrintViewDtos.stream()
                    .collect(Collectors.groupingBy(i -> i.getModelId() + "-" + i.getArticleNo() + "-" + i.getNextId(),
                            Collectors.mapping(InstructFormPrintViewDto::getPartCode, Collectors.toSet())));
        }

        //查询工作指令单顺序号  过滤培训样
        Map<String, List<InstructFormCropSortViewDto>> modelIdAndNextIdGroup = new HashMap<>();
        List<InstructFormCropSortViewDto> formCropSortViewDtos = instructFormCropSortClient.queryList(InstructFormCropSortQueryDto.builder()
                .modelIdList(modelViewDtos.stream().map(ModelViewDto::getId).toList()).trainNextStatus(Boolean.FALSE).build());
        if (CollUtil.isNotEmpty(formCropSortViewDtos)) {
            //按照款式分组，过滤顺序号出来
            modelIdAndNextIdGroup = formCropSortViewDtos.stream().collect(Collectors.groupingBy(InstructFormCropSortViewDto::getModelId, Collectors.toList()));
        }


//        //裁剪计划裁次 ----> (这里为什么不查唛架，因为唛架可能新增布种，然后裁剪计划没更新就会有布种的差异)
//        Map<String, List<String>> modelIdAndPartCodeListGroup = new HashMap<>();
//        ProductCropPlanTimesQueryDto planTimesQueryDto = ProductCropPlanTimesQueryDto.builder().selectColumns(List.of("model_id","article_no","part_code")).groupByColumns(List.of("model_id","article_no","part_code")).modelIdList(modelViewDtos.stream().map(ModelViewDto::getId).toList()).build();
//        planTimesQueryDto.setSortStatus(Boolean.FALSE);
//        List<ProductCropPlanTimesViewDto> planTimesViewDtos = productCropPlanTimesClient.queryList(planTimesQueryDto);
//        if (CollUtil.isNotEmpty(planTimesViewDtos)) {
//            //按照款号和布种分组
//            modelIdAndPartCodeListGroup = planTimesViewDtos.stream().collect(Collectors.groupingBy(s -> s.getModelId()+"-"+s.getArticleNo(), Collectors.mapping(ProductCropPlanTimesViewDto::getPartCode, Collectors.toList())));
//        }

        //印绣花回 印绣花明细取值（工段为印花/绣花/烫画），收回数累计（两个裁片都存在外发取收回数最少得裁片）
        Map<String, Map<Integer, List<CropDispatchViewDto>>> modelIdAndNextIdDispatchGroup = new HashMap<>();
        Map<String, List<CropDispatchViewDto>> cropDispatchViewDtoMap = new HashMap<>();
        CropDispatchQueryDto dispatchQueryDto = CropDispatchQueryDto.builder()
                .modelIdList(modelIdList)
                .craftDictionaryDetailCodeList(Arrays.asList(CraftDictionaryDetailCodeStatus.YH.getValue().toString(), CraftDictionaryDetailCodeStatus.TH.getValue().toString(), CraftDictionaryDetailCodeStatus.XH.getValue().toString()))
                .build();
        dispatchQueryDto.setSelectColumns(List.of("model_id", "article_no", "craft_dictionary_detail_code", "model_part_id", "next_id", "receive_number", "delivery_number"));
        dispatchQueryDto.setReceiveStatus(Boolean.TRUE);
        dispatchQueryDto.setDeliveryStatus(Boolean.TRUE);
        List<CropDispatchViewDto> dispatchViewDtos = cropDispatchClient.queryList(dispatchQueryDto);
        if (CollUtil.isNotEmpty(dispatchViewDtos)) {
            modelIdAndNextIdDispatchGroup = dispatchViewDtos.stream().collect(Collectors.groupingBy(CropDispatchViewDto::getModelId, Collectors.groupingBy(CropDispatchViewDto::getNextId)));
            cropDispatchViewDtoMap = dispatchViewDtos.stream().collect(Collectors.groupingBy(CropDispatchViewDto::getModelId));
        }

        //印绣花、模板工段
        List<String> ptWorkshopCodeList = List.of(WorkshopCodeEnum.WFYXH.getCode(), WorkshopCodeEnum.WFXH.getCode(), WorkshopCodeEnum.TH.getCode(),
                WorkshopCodeEnum.PTZXW.getCode(), WorkshopCodeEnum.MB.getCode(), WorkshopCodeEnum.CR.getCode(), WorkshopCodeEnum.CKXWZ.getCode());
        List<DataWorkshopViewDto> workshopViewDtos = dataWorkshopClient.queryList(DataWorkshopQueryDto.builder().tenantId(TenantEnum.CHANGTING.getCode()).codeList(ptWorkshopCodeList).build());
        Map<String, String> workshopCodeAndIdMap = workshopViewDtos.stream().collect(Collectors.toMap(DataWorkshopViewDto::getCode, DataWorkshopViewDto::getId));


        //款式工序查询（按照对应的工段来）
        Map<String, Map<String, Set<String>>> modelIdAndWorkshopIdAndProcessCodeGroup = new HashMap<>();
        Map<String, List<ModelAnalysisProcessViewDto>> modelAnalysisProcessMap = new HashMap<>();
        Map<String, Map<Integer, Map<String, List<ReportRecordCropViewDto>>>> modelIdAndNextIdAndWorkshopCodereportRecordCropsGroup = new HashMap<>();
        Map<String, List<ReportRecordCropViewDto>> reportRecordCropMap = new HashMap<>();
        ModelAnalysisQueryDto analysisQueryDto = ModelAnalysisQueryDto.builder().modelIdList(modelIdList).stage(1).build();
        List<ModelAnalysisViewDto> modelAnalysisViewDtos = modelAnalysisClient.queryList(analysisQueryDto);

        if (CollUtil.isNotEmpty(modelAnalysisViewDtos)) {
            List<ModelAnalysisProcessViewDto> analysisProcessList = modelAnalysisProcessClient.querySimpleList(ModelAnalysisProcessSimpleQueryDto.builder()
                    .modelIdList(modelIdList)
                    .analysisIdList(modelAnalysisViewDtos.stream().map(ModelAnalysisViewDto::getId).toList())
                    .workShopIdList(workshopViewDtos.stream().map(DataWorkshopViewDto::getId).toList())
                    .disableFlag(BooleanEnum.NO.getCode().intValue())
                    .build());

            if (CollUtil.isNotEmpty(analysisProcessList)) {
                modelAnalysisProcessMap = analysisProcessList.stream().collect(Collectors.groupingBy(ModelAnalysisProcessViewDto::getModelId));
                modelIdAndWorkshopIdAndProcessCodeGroup = analysisProcessList.stream().collect(Collectors.groupingBy(ModelAnalysisProcessViewDto::getModelId, Collectors.groupingBy(ModelAnalysisProcessViewDto::getWorkshop, Collectors.mapping(ModelAnalysisProcessViewDto::getProcessCode, Collectors.toSet()))));
            }
        }
        //线外工序/模板/充绒取值,取值:车缝/配套线外报工，配套车缝线外报工表取值（工段为配套线外/模版/充绒），对应款/顺序号全部工序扫码完成后，按顺序号取报工数最少得得到对应顺序号配套数据，然后按顺序号汇总。
        //product_report_record_crop 配套线外报工
        //配套线外工段
        ReportRecordCropQueryDto recordCropQueryDto = ReportRecordCropQueryDto.builder().modelIdList(modelIdList).workshopCodeList(ptWorkshopCodeList).build();
        List<ReportRecordCropViewDto> reportRecordCropViewDtos = reportRecordCropClient.queryList(recordCropQueryDto);
        if (CollUtil.isNotEmpty(reportRecordCropViewDtos)) {
            modelIdAndNextIdAndWorkshopCodereportRecordCropsGroup = reportRecordCropViewDtos.stream().collect(Collectors.groupingBy(ReportRecordCropViewDto::getModelId, Collectors.groupingBy(ReportRecordCropViewDto::getPrintNextId, Collectors.groupingBy(ReportRecordCropViewDto::getWorkshopCode))));
            reportRecordCropMap = reportRecordCropViewDtos.stream().collect(Collectors.groupingBy(ReportRecordCropViewDto::getModelId));
        }

        // 查询培训裁剪样顺序号信息 配送表有些数据需要过滤掉培训样顺序号的数据  培训样裁剪不在裁床裁
        Map<String, List<Integer>> pxySerialNumberMap = new HashMap<>();
        List<InstructFormCropSortViewDto> instructFormCropSortViewDtos = instructFormCropSortClient.queryList(InstructFormCropSortQueryDto.builder()
                .modelIdList(modelViewDtos.stream().map(ModelViewDto::getId).toList())
                .trainNextStatus(Boolean.TRUE).build());
        if (CollUtil.isNotEmpty(instructFormCropSortViewDtos)){
            pxySerialNumberMap = instructFormCropSortViewDtos.stream().collect(Collectors.groupingBy(InstructFormCropSortViewDto::getArticleNo, Collectors.mapping(InstructFormCropSortViewDto::getSerialNumber, Collectors.toList())));
        }

        //吊挂领裁日志
        Map<String, Integer> articleNoAndNumGroup = new HashMap<>();
        ReceiveLogQueryDto receiveLogQueryDto = ReceiveLogQueryDto.builder().articleNoList(modelColourGroupViewDtos.stream().map(ModelColourGroupViewDto::getColourArticleNo).distinct().toList()).build();
        List<ReceiveLog> receiveLogList = receiveLogBiz.queryList(receiveLogQueryDto);
        if (CollUtil.isNotEmpty(receiveLogList)) {
            // 变量转换
            Map<String, List<Integer>> finalPxySerialNumberMap = pxySerialNumberMap;
            articleNoAndNumGroup = receiveLogList.stream().filter(i -> !finalPxySerialNumberMap.getOrDefault(i.getArticleNo(), new ArrayList<>()).contains(i.getSerialNumber())).collect(Collectors.groupingBy(ReceiveLog::getArticleNo, Collectors.summingInt(ReceiveLog::getNum)));
        }


        //查询裁片超市
        List<String> selectColumns = List.of("model_id","article_no","next_id","model_part_code","part_code","number");
        CropSupermarketQueryDto supermarketQueryDto = CropSupermarketQueryDto.builder().sortStatus(Boolean.FALSE).selectColumns(selectColumns).groupByColumns(selectColumns).modelIdList(modelIdList).build();
        List<CropSupermarketViewDto> cropSupermarketViewDtoList = cropSupermarketClient.queryList(supermarketQueryDto);
        Map<String, List<CropSupermarketViewDto>> supermarketMap = null;
        if (CollUtil.isNotEmpty(cropSupermarketViewDtoList)) {
             supermarketMap = cropSupermarketViewDtoList.stream().collect(Collectors.groupingBy(CropSupermarketViewDto::getModelId));
        }


        // 裁剪计划对应布种信息
        List<CropInstructFormViewDto> formViewDtoList = cropInstructFormClient.queryList(CropInstructFormQueryDto.builder().modelIdList(modelIdList).build());
        Map<String, Set<String>> modelIdAndPartCodeListGroup = new HashMap<>();
        if (CollUtil.isNotEmpty(formViewDtoList)) {
            modelIdAndPartCodeListGroup = formViewDtoList.stream().collect(Collectors.groupingBy(s -> s.getModelId()+"-"+s.getArticleNo(),
                    Collectors.mapping(CropInstructFormViewDto::getPartCode, Collectors.toSet())));
        }


        return new HandleStatisticsParamMap(modelIdAndArticleNoGroup, orderNumSumGroup, modelIdAndNextIdAndPartCodeGroup,
                modelIdAndArticleNoAndNextIdAndPartCodeGroup, modelIdAndNextIdGroup, modelIdAndPartCodeListGroup,
                modelIdAndNextIdDispatchGroup, ptWorkshopCodeList, workshopCodeAndIdMap, modelIdAndWorkshopIdAndProcessCodeGroup,
                modelIdAndNextIdAndWorkshopCodereportRecordCropsGroup, articleNoAndNumGroup, supermarketMap, modelColourGroupMap,
                modelIdAndArticleNoNextIdAndPartCodeGroup, cropDispatchViewDtoMap, modelAnalysisProcessMap, reportRecordCropMap,
                instructFormPrintNumberMap);
    }

    private record HandleStatisticsParamMap(Map<String, List<String>> modelIdAndArticleNoGroup,
                                            Map<String, Long> orderNumSumGroup,
                                            Map<String, Map<Integer, Set<String>>> modelIdAndNextIdAndPartCodeGroup,
                                            Map<String, Set<String>> modelIdAndArticleNoAndNextIdAndPartCodeGroup,
                                            Map<String, List<InstructFormCropSortViewDto>> modelIdAndNextIdGroup,
                                            Map<String, Set<String>> modelIdAndPartCodeListGroup,
                                            Map<String, Map<Integer, List<CropDispatchViewDto>>> modelIdAndNextIdDispatchGroup,
                                            List<String> ptWorkshopCodeList, Map<String, String> workshopCodeAndIdMap,
                                            Map<String, Map<String, Set<String>>> modelIdAndWorkshopIdAndProcessCodeGroup,
                                            Map<String, Map<Integer, Map<String, List<ReportRecordCropViewDto>>>> modelIdAndNextIdAndWorkshopCodereportRecordCropsGroup,
                                            Map<String, Integer> articleNoAndNumGroup,
                                            Map<String, List<CropSupermarketViewDto>> modelIdAndSupermarketMap,
                                            Map<String, List<ModelColourGroupViewDto>> modelColourGroupMap,
                                            Map<String, Map<Integer, Set<String>>> modelIdAndArticleNoNextIdAndPartCodeGroup,
                                            Map<String, List<CropDispatchViewDto>> cropDispatchViewDtoMap,
                                            Map<String, List<ModelAnalysisProcessViewDto>> modelAnalysisProcessMap,
                                            Map<String, List<ReportRecordCropViewDto>> reportRecordCropMap,
                                            Map<String, List<InstructFormPrintViewDto>> instructFormPrintNumberMap) {
    }

}
