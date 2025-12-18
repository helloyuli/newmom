package com.cnatii.mom.report.service.impl;

import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ExportParams;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.afterturn.easypoi.excel.entity.enmus.ExcelType;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.enums.crop.InspectTypeEnum;
import com.cnatii.mom.common.enums.hanger.ClassRoom;
import com.cnatii.mom.common.enums.product.DefaultWorkShop;
import com.cnatii.mom.common.excel.utils.EasyPoiExcelUtil;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.hanger.client.YieldDayClient;
import com.cnatii.mom.common.hanger.dto.query.YieldDayQueryDto;
import com.cnatii.mom.common.hanger.dto.view.YieldDayViewDto;
import com.cnatii.mom.common.product.client.*;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.*;
import com.cnatii.mom.common.report.dto.query.DailyAssetVolumeQueryDto;
import com.cnatii.mom.common.report.dto.query.ReceiveLogQueryDto;
import com.cnatii.mom.common.report.dto.view.DailyAssetVolumeViewDto;
import com.cnatii.mom.common.report.dto.view.ReceiveLogViewDto;
import com.cnatii.mom.report.biz.DailyAssetVolumeBiz;
import com.cnatii.mom.report.biz.ReceiveLogBiz;
import com.cnatii.mom.report.entity.DailyAssetVolume;
import com.cnatii.mom.report.mapper.DailyAssetVolumeMapper;
import com.cnatii.mom.report.service.FinanceReportService;
import com.cnatii.mom.report.vo.export.DailyAssetAttendExportVo;
import com.cnatii.mom.report.vo.export.DailyAssetVolumeExportVo;
import com.cnatii.mom.report.vo.export.WorkshopProductionExportVo;
import com.cnatii.mom.report.vo.output.DailyAssetTopExportVo;
import com.cnatii.mom.report.vo.query.FinanceReportQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 财务报表-服务实现类
 *
 * @author WangY
 * @date 2024/09/12
 */
@Service
public class FinanceReportServiceImpl implements FinanceReportService {

    @Resource
    private ReportRecordClient reportRecordClient;

    @Resource
    private ReportRecordCropClient reportRecordCropClient;

    @Resource
    private YieldDayClient yieldDayClient;

    @Resource
    private ProductModelClient productModelClient;

    @Resource
    private OrderDetailsClient orderDetailsClient;

    @Resource
    private ProductModelPartClient productModelPartClient;

    @Resource
    private DailyAssetVolumeBiz dailyAssetVolumeBiz;

    @Resource
    private InstructFormCropSortClient instructFormCropSortClient;

    @Resource
    private ReceiveLogBiz receiveLogBiz;

    @Resource
    private ProductModelColourGroupClient productModelColourGroupClient;

    /**
     * 每日资产量报表
     *
     * @param queryVo 查询vo
     */
    @Override
    public PageInfo<DailyAssetVolumeViewDto> dailyAssetVolumeReport(FinanceReportQueryVo queryVo) {
        DailyAssetVolumeQueryDto build = initQueryVo(queryVo);
        PageInfo<DailyAssetVolumeViewDto> viewDtoPageInfo = dailyAssetVolumeBiz.queryDailyAssetVolumePage(build);
        if (viewDtoPageInfo == null) {
            return null;
        }
        for (DailyAssetVolumeViewDto volumeViewDto : viewDtoPageInfo.getList()) {
             volumeViewDto.setAttendStatusName(volumeViewDto.getAttendStatus() ? "全勤" : "缺勤");
        }

        return viewDtoPageInfo;
    }

    /**
     * 初始化查询对象
     *
     * @param queryVo 查询vo
     * @return {@link DailyAssetVolumeQueryDto }
     */
    private DailyAssetVolumeQueryDto initQueryVo(FinanceReportQueryVo queryVo) {
        //条件处理
        if (CollUtil.isEmpty(queryVo.getDateList())) {
            throw new CheckedException("时间区间不能为空");
        }
        //课室
//        List<String> lineIdList = ClassRoom.getAllLineId();
//        if (queryVo.getClassRoomCode() != null) {
//            lineIdList = ClassRoom.getLineIdListByCode(queryVo.getClassRoomCode());
//        }

        //查询
        DailyAssetVolumeQueryDto build = new DailyAssetVolumeQueryDto();
//        build.setLineIdList(lineIdList);
        build.setLineId(queryVo.getLineId());
        build.setWorkNo(queryVo.getWorkNo());
        build.setAttendStatus(queryVo.getAttendStatus());
        build.setStartDayDate(LocalDate.parse(queryVo.getDateList().get(0)));
        build.setEndDayDate(LocalDate.parse(queryVo.getDateList().get(1)));
        if (CollUtil.isNotEmpty(queryVo.getAmountList())) {
            build.setMinAmount(new BigDecimal(queryVo.getAmountList().get(0)));
            build.setMaxAmount(new BigDecimal(queryVo.getAmountList().get(1)));
        }
        build.setModelCode(queryVo.getModelCode());
        build.setStyleClassifyName(queryVo.getStyleClassifyName());
        build.setIndex(queryVo.getIndex());
        build.setSize(queryVo.getSize());
        build.setSortColumn("-day_date,+line_code");
        return build;
    }

    /**
     * 导出每日资产量报告
     *
     * @param queryVo  查询vo
     * @param response 响应
     */
    @Override
    public void exportDailyAssetVolumeReport(FinanceReportQueryVo queryVo, HttpServletResponse response) {
        DailyAssetVolumeQueryDto queryDto = this.initQueryVo(queryVo);
        queryDto.setSortColumn("+userId");
        List<DailyAssetVolume> dailyAssetVolumes = dailyAssetVolumeBiz.queryList(queryDto);
        if (CollUtil.isEmpty(dailyAssetVolumes)) {
            throw new CheckedException("没有可以导出的数据");
        }
        List<DailyAssetVolumeExportVo> exportList = DailyAssetVolumeMapper.INSTANCE.entityList2ExportList(dailyAssetVolumes);
        //计算每个用户的金额
//        exportList.stream().collect(Collectors.groupingBy(DailyAssetVolumeExportVo::getUserId)).forEach((userId, tmpList) -> {
//            BigDecimal userAmount = tmpList.stream().map(DailyAssetVolumeExportVo::getAmount).reduce(BigDecimal.ZERO, BigDecimal::add);
//            for (DailyAssetVolumeExportVo vo : tmpList) {
//                vo.setUserAmount(userAmount);
//            }
//        });
        try {
            ExportParams exportParams = new ExportParams();
            exportParams.setType(ExcelType.XSSF);
            EasyPoiExcelUtil.exportExcel(exportList, DailyAssetVolumeExportVo.class, LocalDate.now() + "日件资产量报表", exportParams, response);
        } catch (IOException e) {
            throw new CheckedException("导出失败");
        }
    }

    /**
     * 车间生产报表
     *
     * @param queryVo 查询vo
     */
    @Override
    public JSONArray workshopProductionReport(FinanceReportQueryVo queryVo) {
        //处理时间查询
        if (StrUtil.isBlank(queryVo.getDate())) {
            throw new CheckedException("查询时间不能为空");
        }

        boolean existProduct = queryVo.getProductFlag() != null && queryVo.getProductFlag() == 1;

        InitDataMap result = getInitDataMap(queryVo);
        if (result == null) {
            return null;
        }

        JSONArray returnArray = new JSONArray();
        //初始化表头
        initTableHead(returnArray);

        if (CollUtil.isNotEmpty(result.modelList())) {
            for (ModelViewDto modelViewDto : result.modelList()) {
                JSONArray dataArray = new JSONArray();
                //款式数据
                dataArray.add(initJb(modelViewDto.getModelCode()));
                dataArray.add(initJb(modelViewDto.getStyleClassifyName()));
                //订单数据

                long orderNum = getOrderNum(result,modelViewDto);
                dataArray.add(initJb(orderNum));
                //指令单数量
                long instructNum = getInstructNum(result,modelViewDto);
                //生产数量
                long cropNum = 0L;
                Long ironNum = 0L;
                if (CollUtil.isNotEmpty(result.yieldMap()) && result.yieldMap().containsKey(modelViewDto.getId())) {
                    cropNum = result.yieldMap().get(modelViewDto.getId()).getCropNum();
                    ironNum = result.yieldMap().get(modelViewDto.getId()).getIronNum();
                }
                //过滤车缝数量为0的记录
                if (existProduct && cropNum == 0) {
                    continue;
                }
                //配套相关数量
                int crNum = 0;
                int xyNum = 0;
                int thNum = 0;
                int mbNum = 0;
                if (CollUtil.isNotEmpty(result.ptMap()) && result.ptMap().containsKey(modelViewDto.getId())) {
                    List<ReportRecordCropViewDto> tmpPtList = result.ptMap().get(modelViewDto.getId());
                    crNum = tmpPtList.stream().filter(e -> DefaultWorkShop.CR.getCode().equals(e.getWorkshopCode())).mapToInt(ReportRecordCropViewDto::getReportCount).sum();
                    xyNum = tmpPtList.stream().filter(e -> DefaultWorkShop.PTZXW.getCode().equals(e.getWorkshopCode())).mapToInt(ReportRecordCropViewDto::getReportCount).sum();
                    thNum = tmpPtList.stream().filter(e -> DefaultWorkShop.TH.getCode().equals(e.getWorkshopCode())).mapToInt(ReportRecordCropViewDto::getReportCount).sum();
                    mbNum = tmpPtList.stream().filter(e -> DefaultWorkShop.MB.getCode().equals(e.getWorkshopCode())).mapToInt(ReportRecordCropViewDto::getReportCount).sum();
                }
                dataArray.add(initJb(instructNum));
                //裁片数量
                int partCount = getPartCount(result,modelViewDto);
                dataArray.add(initJb(partCount));
                //合计裁片数
                long sumPartCount = partCount * instructNum;
                dataArray.add(initJb(sumPartCount));
                //裁床
                int fbCount = getFbCount(result, modelViewDto);
                //验片
                int ypNum = getYpNum(result, modelViewDto, partCount);
                //实际数量
                setActualQuantity(dataArray, cropNum, ironNum, crNum, xyNum, thNum, mbNum, fbCount, ypNum);
                //差异数
                setDifference(returnArray, dataArray, instructNum, cropNum, ironNum, crNum, xyNum, thNum, mbNum, sumPartCount, fbCount, ypNum);
            }
        }

        return returnArray;
    }

    private void setActualQuantity(JSONArray dataArray, long cropNum, Long ironNum, int crNum, int xyNum, int thNum, int mbNum, int fbCount, int ypNum) {
        //裁床
        dataArray.add(initJb(fbCount == 0 ? "" : fbCount));
        //验片
        dataArray.add(initJb(ypNum == 0 ? "" : ypNum));
        //烫画
        dataArray.add(initJb(thNum == 0 ? "" : thNum));
        //线外
        dataArray.add(initJb(xyNum == 0 ? "" : xyNum));
        //模板
        dataArray.add(initJb(mbNum == 0 ? "" : mbNum));
        //充绒
        dataArray.add(initJb(crNum == 0 ? "" : crNum));
        //车缝
        dataArray.add(initJb(cropNum == 0 ? "" : cropNum));
        //大烫
        dataArray.add(initJb(ironNum == 0 ? "" : ironNum));
        //包装
        dataArray.add(initJb(""));
    }

    private void setDifference(JSONArray returnArray, JSONArray dataArray, long instructNum, long cropNum, Long ironNum, int crNum, int xyNum, int thNum, int mbNum, long sumPartCount, int fbCount, int ypNum) {
        //裁床
        dataArray.add(initJb(instructNum - fbCount == 0 ? "" : instructNum - fbCount));
        //验片
        dataArray.add(initJb(sumPartCount - ypNum == 0 ? "" : sumPartCount - ypNum));
        //烫画
        dataArray.add(initJb(instructNum - thNum == 0 ? "" : instructNum - thNum));
        //线外
        dataArray.add(initJb(instructNum - xyNum == 0 ? "" : instructNum - xyNum));
        //模板
        dataArray.add(initJb(instructNum - mbNum == 0 ? "" : instructNum - mbNum));
        //充绒
        dataArray.add(initJb(instructNum - crNum == 0 ? "" : instructNum - crNum));
        //车缝
        dataArray.add(initJb(instructNum - cropNum == 0 ? "" : instructNum - cropNum));
        //大烫
        dataArray.add(initJb(instructNum - ironNum == 0 ? "" : instructNum - ironNum));
        //包装
        dataArray.add(initJb(""));
        returnArray.add(dataArray);
    }


    /**
     * 导出车间生产报表
     *
     * @param queryVo  查询vo
     * @param response 响应
     */
    @Override
    public void exportWorkshopProductionReport(FinanceReportQueryVo queryVo, HttpServletResponse response) {
        //初始化键值对数据
        InitDataMap result = getInitDataMap(queryVo);
        if (result == null) {
            throw new CheckedException("初始化数据失败");
        }
        List<WorkshopProductionExportVo> exportList = new ArrayList<>();
        //初始化导出对象列表
        initExportList(result, exportList);
        if (CollUtil.isEmpty(exportList)) {
            throw new CheckedException("没有可以导出的数据");
        }
        try {
            ExportParams exportParams = new ExportParams();
            exportParams.setType(ExcelType.XSSF);
            EasyPoiExcelUtil.exportExcel(exportList, WorkshopProductionExportVo.class, LocalDate.now() + "车间生产报表", exportParams, response);
        } catch (IOException e) {
            throw new CheckedException("车间生产报表导出失败");
        }
    }

    /**
     * 初始化导出列表
     *
     * @param result     结果
     * @param exportList 出口清单
     */
    private void initExportList(InitDataMap result, List<WorkshopProductionExportVo> exportList) {
        if (CollUtil.isEmpty(result.modelList())) {
            return;
        }
        for (ModelViewDto modelViewDto : result.modelList()) {
            WorkshopProductionExportVo tmpVo = new WorkshopProductionExportVo();
            //款式数据
            tmpVo.setModelCode(modelViewDto.getModelCode());
            tmpVo.setStyleClassifyName(modelViewDto.getStyleClassifyName());
            //订单数据
            long orderNum = getOrderNum(result, modelViewDto);
            tmpVo.setOrderNum(orderNum);
            //指令单数量
            long instructNum = getInstructNum(result, modelViewDto);
            //生产数量
            long cropNum = 0L;
            Long ironNum = 0L;
            if (CollUtil.isNotEmpty(result.yieldMap()) && result.yieldMap().containsKey(modelViewDto.getId())) {
                cropNum = result.yieldMap().get(modelViewDto.getId()).getCropNum();
                ironNum = result.yieldMap().get(modelViewDto.getId()).getIronNum();
            }
            //配套相关数量
            int crNum = 0;
            int xyNum = 0;
            int thNum = 0;
            int mbNum = 0;
            if (CollUtil.isNotEmpty(result.ptMap()) && result.ptMap().containsKey(modelViewDto.getId())) {
                List<ReportRecordCropViewDto> tmpPtList = result.ptMap().get(modelViewDto.getId());
                crNum = tmpPtList.stream().filter(e -> DefaultWorkShop.CR.getCode().equals(e.getWorkshopCode())).mapToInt(ReportRecordCropViewDto::getReportCount).sum();
                xyNum = tmpPtList.stream().filter(e -> DefaultWorkShop.PTZXW.getCode().equals(e.getWorkshopCode())).mapToInt(ReportRecordCropViewDto::getReportCount).sum();
                thNum = tmpPtList.stream().filter(e -> DefaultWorkShop.TH.getCode().equals(e.getWorkshopCode())).mapToInt(ReportRecordCropViewDto::getReportCount).sum();
                mbNum = tmpPtList.stream().filter(e -> DefaultWorkShop.MB.getCode().equals(e.getWorkshopCode())).mapToInt(ReportRecordCropViewDto::getReportCount).sum();
            }
            tmpVo.setProductNum(instructNum);
            //裁片数量
            int partCount = getPartCount(result, modelViewDto);
            tmpVo.setPartCount((long) partCount);
            //合计裁片数
            long sumPartCount = partCount * instructNum;
            tmpVo.setSumPartCount(sumPartCount);
            //裁床
            int fbCount = getFbCount(result, modelViewDto);
            //验片
            int ypNum = getYpNum(result, modelViewDto, partCount);
            //实际数量
            WorkshopProductionExportVo.ProductCount realCount = new WorkshopProductionExportVo.ProductCount();
            realCount.setCcNum((long) fbCount);
            realCount.setYpNum((long) ypNum);
            realCount.setCfNum(cropNum);
            realCount.setDtNum(ironNum);
            realCount.setBzNum(null);
            realCount.setCrNum((long) crNum);
            realCount.setXyNum((long) xyNum);
            realCount.setThNum((long) thNum);
            realCount.setMbjNum((long) mbNum);
            tmpVo.setRealCount(CollUtil.toList(realCount));
            //差异数
            WorkshopProductionExportVo.ProductCount catCount = new WorkshopProductionExportVo.ProductCount();
            catCount.setCcNum(instructNum - fbCount);
            catCount.setYpNum(sumPartCount - ypNum);
            catCount.setCfNum(instructNum - cropNum);
            catCount.setDtNum(instructNum - ironNum);
            catCount.setBzNum(null);
            catCount.setCrNum(instructNum - crNum);
            catCount.setXyNum(instructNum - xyNum);
            catCount.setThNum(instructNum - thNum);
            catCount.setMbjNum(instructNum - mbNum);
            tmpVo.setCatCount(CollUtil.toList(catCount));
            exportList.add(tmpVo);
        }
    }


    /**
     * 基础数据元组
     *
     * @author WangY
     * @date 2024/09/12
     */
    private record InitDataMap(Map<String, List<ReportRecordViewDto>> fbMap,
                               Map<String, List<ReportRecordCropViewDto>> ptMap,
                               Map<String, YieldDayViewDto> yieldMap,
                               List<ModelViewDto> modelList,
                               Map<String, OrderDetailsViewDto> detailMap,
                               Map<String, List<ModelPartViewDto>> partMap,
                               Map<String, InstructFormCropSortViewDto> instructFormMap,
                               Map<String, Integer> ypNumberMap) {
    }

    /**
     * 初始化表头
     *
     * @param returnArray 返回数组
     */
    private void initTableHead(JSONArray returnArray) {
        JSONArray firstHead = new JSONArray();
        JSONArray secondHead = new JSONArray();
        //第一层表头
        firstHead.add(initJb("款号", null, 2));
        firstHead.add(initJb("品名", null, 2));
        firstHead.add(initJb("订单数量", null, 2));
        firstHead.add(initJb("指令单数量", null, 2));
        firstHead.add(initJb("裁片数量", null, 2));
        firstHead.add(initJb("合计裁片数量", null, 2));
        firstHead.add(initJb("实际产量", 9, null));
        firstHead.add(initJb("差异数", 9, null));
        returnArray.add(firstHead);
        //第二层表头
        for (int i = 0; i < 2; i++) {
            secondHead.add(initJb("裁床"));
            secondHead.add(initJb("验片"));
            secondHead.add(initJb("烫画"));
            secondHead.add(initJb("线外"));
            secondHead.add(initJb("模板机"));
            secondHead.add(initJb("充绒"));
            secondHead.add(initJb("车缝"));
            secondHead.add(initJb("大烫"));
            secondHead.add(initJb("包装"));
        }
        returnArray.add(secondHead);
    }


    /**
     * 初始化数据映射
     *
     * @param queryVo 查询vo
     * @return {@link InitDataMap }
     */
    private InitDataMap getInitDataMap(FinanceReportQueryVo queryVo) {
        LocalDate startDate = LocalDateTimeUtil.parse(queryVo.getDate(), "yyyy-MM").toLocalDate();
        LocalDate endDate = YearMonth.of(startDate.getYear(), startDate.getMonth()).atEndOfMonth();
        //所有款式汇总
        Set<String> modelIdList = new HashSet<>();
        //分包报工：report_record
        List<ReportRecordViewDto> fbList = reportRecordClient.querySumCountByModelId(ReportRecordQueryDto.builder()
                .startReportDate(LocalDateTimeUtil.format(startDate, "yyyy-MM-dd"))
                .endReportDate(LocalDateTimeUtil.format(endDate, "yyyy-MM-dd"))
                .modelCode(queryVo.getModelCode())
                .reportType(InspectTypeEnum.FB.getCode()).build());
        Map<String, List<ReportRecordViewDto>> fbMap = null;
        if (CollUtil.isNotEmpty(fbList)) {
            modelIdList.addAll(fbList.stream().map(ReportRecordViewDto::getModelId).distinct().toList());
            fbMap = fbList.stream().collect(Collectors.groupingBy(ReportRecordViewDto::getModelId));
        }

        // 配套线外：report_record_crop
        List<ReportRecordCropViewDto> ptList = reportRecordCropClient.querySumCountByModelIdAndNextId(ReportRecordCropQueryDto.builder()
                .startReportDate(LocalDateTimeUtil.format(startDate, "yyyy-MM-dd"))
                .endReportDate(LocalDateTimeUtil.format(endDate, "yyyy-MM-dd"))
                .modelCode(queryVo.getModelCode())
                .reportType(InspectTypeEnum.CROP_LINE_OUT.getCode()).build());
        Map<String, List<ReportRecordCropViewDto>> ptMap = null;
        if (CollUtil.isNotEmpty(ptList)) {
            modelIdList.addAll(ptList.stream().map(ReportRecordCropViewDto::getModelId).distinct().toList());
            ptMap = ptList.stream().collect(Collectors.groupingBy(ReportRecordCropViewDto::getModelId));
        }
        // 车缝：hanger_yield_day
        List<YieldDayViewDto> yieldList = yieldDayClient.querySumCountByModelId(YieldDayQueryDto.builder()
                .startDayDate(startDate).endDayDate(endDate).modelCode(queryVo.getModelCode()).build());
        Map<String, YieldDayViewDto> yieldMap = null;
        if (CollUtil.isNotEmpty(yieldList)) {
            modelIdList.addAll(yieldList.stream().map(YieldDayViewDto::getModelId).distinct().toList());
            yieldMap = yieldList.stream().collect(Collectors.toMap(YieldDayViewDto::getModelId, Function.identity()));
        }

        //验片：领裁
        List<ReceiveLogViewDto> ypList = receiveLogBiz.queryReceiveCountByArticleNo(ReceiveLogQueryDto.builder()
                .receiveDateStart(startDate).receiveDateEnd(endDate).build());
        Map<String, Integer> ypNumberMap = new HashMap<>();
        if (CollUtil.isNotEmpty(ypList)) {
            Map<String, List<ReceiveLogViewDto>> ypMap = ypList.stream().collect(Collectors.groupingBy(ReceiveLogViewDto::getArticleNo));
            Set<String> articleNoList = ypMap.keySet();
            List<ModelColourGroupViewDto> colourList = productModelColourGroupClient.queryList(ModelColourGroupQueryDto.builder()
                    .colourArticleNoList(new ArrayList<>(articleNoList)).build());
            List<String> ypModelIdList = null;
            if (CollUtil.isNotEmpty(colourList)) {
                ypModelIdList = colourList.stream().map(ModelColourGroupViewDto::getModelId).distinct().toList();
                modelIdList.addAll(ypModelIdList);
            }
            if (CollUtil.isNotEmpty(ypModelIdList)) {
                for (String tmpModelId : ypModelIdList) {
                    List<ModelColourGroupViewDto> tmpArticleNoList = colourList.stream().filter(i -> i.getModelId().equals(tmpModelId)).toList();
                    int ypNumber = 0;
                    for (ModelColourGroupViewDto tmpColourGroup : tmpArticleNoList) {
                        int sumYpNum = ypMap.get(tmpColourGroup.getColourArticleNo()).stream().mapToInt(ReceiveLogViewDto::getNum).sum();
                        ypNumber = ypNumber + sumYpNum;
                    }
                    ypNumberMap.put(tmpModelId, ypNumber);
                }
            }
        }

        if (CollUtil.isEmpty(modelIdList)) {
            return null;
        }
        //查询款式列表
        List<ModelViewDto> modelList = productModelClient.queryAllModelList(ModelQueryDto.builder().idList(new ArrayList<>(modelIdList)).styleClassifyName(queryVo.getStyleClassifyName())
                .modelCode(queryVo.getModelCode()).build());
        if (CollUtil.isEmpty(modelList)) {
            return null;
        }
        //查询订单数量
        List<OrderDetailsViewDto> orderDetailList = orderDetailsClient.querySumCountByModelId(OrderDetailsQueryDto.builder().styleIdList(new ArrayList<>(modelIdList)).build());
        Map<String, OrderDetailsViewDto> detailMap = null;
        if (CollUtil.isNotEmpty(orderDetailList)) {
            detailMap = orderDetailList.stream().collect(Collectors.toMap(OrderDetailsViewDto::getStyleId, Function.identity()));
        }
        //查询指令单数量
        List<InstructFormCropSortViewDto> instructFormList = instructFormCropSortClient.querySumQualityByModelId(InstructFormCropSortQueryDto.builder().modelIdList(new ArrayList<>(modelIdList)).build());
        Map<String, InstructFormCropSortViewDto> instructFormMap = null;
        if (CollUtil.isNotEmpty(instructFormList)) {
            instructFormMap = instructFormList.stream().collect(Collectors.toMap(InstructFormCropSortViewDto::getModelId, Function.identity()));
        }

        //查询裁片数量
        List<ModelPartViewDto> partList = productModelPartClient.queryList(ModelPartQueryDto.builder().modelIdList(new ArrayList<>(modelIdList)).build());
        Map<String, List<ModelPartViewDto>> partMap = null;
        if (CollUtil.isNotEmpty(partList)) {
            partMap = partList.stream().collect(Collectors.groupingBy(ModelPartViewDto::getModelId));
        }
        return new InitDataMap(fbMap, ptMap, yieldMap, modelList, detailMap, partMap, instructFormMap, ypNumberMap);
    }


    private JSONObject initJb(Object object) {
        return this.initJb(object, null, null, 100);
    }

    private JSONObject initJb(Object object, Integer width) {
        return this.initJb(object, null, null, width);
    }

    private JSONObject initJb(Object object, Integer colspan, Integer rowspan) {
        return this.initJb(object, colspan, rowspan, 100);
    }

    private JSONObject initJb(Object object, Integer colspan, Integer rowspan, Integer width) {
        JSONObject jb = new JSONObject();
        jb.put("text", object);
        if (colspan != null) {
            jb.put("colspan", colspan);
        }
        if (rowspan != null) {
            jb.put("rowspan", rowspan);
        }
        jb.put("style", "min-width:" + width + "px");
        return jb;
    }

    private long getOrderNum(InitDataMap result, ModelViewDto modelViewDto) {
        long orderNum = 0L;
        if (CollUtil.isNotEmpty(result.detailMap()) && result.detailMap().containsKey(modelViewDto.getId())) {
            orderNum = result.detailMap().get(modelViewDto.getId()).getNumber();
        }
        return orderNum;
    }

    private long getInstructNum(InitDataMap result, ModelViewDto modelViewDto) {
        long instructNum = 0;
        if (CollUtil.isNotEmpty(result.instructFormMap) && result.instructFormMap.containsKey(modelViewDto.getId())) {
            instructNum = result.instructFormMap.get(modelViewDto.getId()).getQuality().longValue();
        }
        return instructNum;
    }

    private int getPartCount(InitDataMap result, ModelViewDto modelViewDto) {
        int partCount = 0;
        if (CollUtil.isNotEmpty(result.partMap()) && result.partMap().containsKey(modelViewDto.getId())) {
            partCount = result.partMap().get(modelViewDto.getId()).size();
        }
        return partCount;
    }

    private int getFbCount(InitDataMap result, ModelViewDto modelViewDto) {
        int fbCount = 0;
        if (CollUtil.isNotEmpty(result.fbMap()) && result.fbMap().containsKey(modelViewDto.getId())) {
            List<ReportRecordViewDto> fbList = result.fbMap.get(modelViewDto.getId());
            fbCount = fbList.stream().filter(i -> "A".equals(i.getPrintPartCode())).mapToInt(ReportRecordViewDto::getReportCount).sum();
        }
        return fbCount;
    }

    private int getYpNum(InitDataMap result, ModelViewDto modelViewDto, int partCount) {
        int ypNum = 0;
        if (CollUtil.isNotEmpty(result.ypNumberMap()) && result.ypNumberMap().containsKey(modelViewDto.getId())) {
            ypNum = result.ypNumberMap().get(modelViewDto.getId()) * partCount;
        }
        return ypNum;
    }


    /**
     *  通过excel导入考勤
     *
     * @param file 文件
     */
    @Override
    public Boolean importAttend(MultipartFile file) {

        InputStream fileStream;
        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new ServiceException("文件损坏，无法导入");
        }

        //1.获取印绣花导入数据转换
        ImportParams params = new ImportParams();
        List<DailyAssetAttendExportVo> importMapList;
        try {
            importMapList = ExcelImportUtil.importExcel(fileStream, DailyAssetAttendExportVo.class, params);
        } catch (Exception e) {
            throw new ServiceException("导入Excel出错");
        }
        if (CollUtil.isEmpty(importMapList)) {
            throw new ServiceException("导入数据为空");
        }
        // 提取最早日期和最晚日期
        LocalDate minDate = null;
        LocalDate maxDate = null;
        Set<String> workNoSet = new HashSet<>();
        Map<String, Boolean> attendMap = new HashMap<>();
        for (DailyAssetAttendExportVo vo : importMapList) {
            if (StrUtil.isBlank(vo.getWorkNo()) && StrUtil.isBlank(vo.getUserName())) {
                break;
            }
            LocalDate date = vo.getDayDate();
            if (minDate == null || date.isBefore(minDate)) {
                minDate = date;
            }
            if (maxDate == null || date.isAfter(maxDate)) {
                maxDate = date;
            }
            workNoSet.add(vo.getWorkNo());

            // key -> 产线_工号_日期
            String key = vo.getLineName() + "_" + vo.getWorkNo() + "_" + date;
            boolean timeStringRegex = checkTimeStringRegex(vo.getAttendTime());
            attendMap.put(key, timeStringRegex);

        }

        List<DailyAssetVolume> volumeList = dailyAssetVolumeBiz.queryList(DailyAssetVolumeQueryDto
                .builder().workNoList(new ArrayList<>(workNoSet)).minDayDate(minDate).maxDayDate(maxDate).build());
        if (CollUtil.isEmpty(volumeList)) {
            throw new ServiceException("没有查询到该日期的产量数据");
        }

        List<DailyAssetVolume> updateList = volumeList.stream()
                .filter(assetVolume -> {
                    String key = assetVolume.getLineName() + "_" + assetVolume.getWorkNo() + "_" + assetVolume.getDayDate();
                    return attendMap.containsKey(key);
                })
                .peek(assetVolume -> {
                    String key = assetVolume.getLineName() + "_" + assetVolume.getWorkNo() + "_" + assetVolume.getDayDate();
                    Boolean aBoolean = attendMap.get(key);
                    assetVolume.setAttendStatus(aBoolean);
                    if (!aBoolean) {
                        assetVolume.setAmount(BigDecimal.ZERO);
                    } else {
                        assetVolume.setAmount(assetVolume.getPrice().multiply(new BigDecimal(assetVolume.getDayNum())));
                    }
                })
                .collect(Collectors.toList());

        if (CollUtil.isEmpty(updateList)) {
            return false;
        }

        return dailyAssetVolumeBiz.updateBatchById(updateList);
    }

    /**
     *  修改考勤
     *
     * @param queryVo 查询参数
     * @return {@link Boolean }
     */
    @Override
    public Boolean updateAttend(FinanceReportQueryVo queryVo) {
        Boolean attendStatus = queryVo.getAttendStatus();
        if (attendStatus == null) {
            throw new ServiceException("请选择考勤状态");
        }
        List<DailyAssetVolume> volumeList = dailyAssetVolumeBiz
                .list(new QueryWrapper<DailyAssetVolume>().in("id", queryVo.getIdList()));
        if (CollUtil.isEmpty(volumeList)) {
            throw new ServiceException("没有查询到数据,更新失败。");
        }

        volumeList.forEach(dailyAssetVolume -> {
            dailyAssetVolume.setAttendStatus(attendStatus);
            if (attendStatus) {
                dailyAssetVolume.setAmount(dailyAssetVolume.getPrice().multiply(BigDecimal.valueOf(dailyAssetVolume.getDayNum())));
            } else {
                dailyAssetVolume.setAmount(BigDecimal.ZERO);
            }
        });

        return dailyAssetVolumeBiz.updateBatchById(volumeList);
    }

    /**
     *  获取每日资产量报表(一级页面)
     *
     * @param queryVo 查询参数
     * @return {@link PageInfo }<{@link DailyAssetVolumeViewDto }>
     */
    @Override
    public PageInfo<DailyAssetVolumeViewDto> topDailyAssetVolumeReport(FinanceReportQueryVo queryVo) {
        // 初始化查询条件
        List<String> dateList = queryVo.getDateList();
        if (CollUtil.isEmpty(dateList)) {
            throw new CheckedException("时间区间不能为空");
        }

        DailyAssetVolumeQueryDto queryDto = getAssetVolumeQueryDto(queryVo, dateList);
        PageInfo<DailyAssetVolumeViewDto> dtoPageInfo = dailyAssetVolumeBiz.topDailyAssetVolumeReport(queryDto);
        if (dtoPageInfo == null) {
            return new PageInfo<>();
        }

        dtoPageInfo.getList().forEach(volumeViewDto -> volumeViewDto.setDateList(dateList));
        return dtoPageInfo;
    }

    /**
     *  获取每日资产量报表(二级页面)
     *
     * @param queryVo 查询参数
     * @param dateList 时间区间
     * @return {@link DailyAssetVolumeQueryDto }
     */
    private static DailyAssetVolumeQueryDto getAssetVolumeQueryDto(FinanceReportQueryVo queryVo, List<String> dateList) {
        return DailyAssetVolumeQueryDto.builder()
                .startDayDate(LocalDate.parse(dateList.get(0)))
                .endDayDate(LocalDate.parse(dateList.get(1)))
                .lineId(queryVo.getLineId())
                .workNo(queryVo.getWorkNo())
                .userName(queryVo.getUserName())
                .index(queryVo.getIndex())
                .size(queryVo.getSize())
                .build();
    }

    /**
     *  导出每日资产量报表
     *
     * @param queryVo 查询参数
     * @param response 响应
     */
    @Override
    public void exportTopDailyAsset(FinanceReportQueryVo queryVo, HttpServletResponse response) {
        // 初始化查询条件
        List<String> dateList = queryVo.getDateList();
        if (CollUtil.isEmpty(dateList)) {
            throw new CheckedException("时间区间不能为空");
        }

        DailyAssetVolumeQueryDto queryDto = getAssetVolumeQueryDto(queryVo, dateList);
        List<DailyAssetVolume> list = dailyAssetVolumeBiz.topDailyAssetVolumeReportList(queryDto);
        if (CollUtil.isEmpty(list)) {
            throw new ServiceException("没有查询到数据");
        }

        List<DailyAssetTopExportVo> topExportVos = DailyAssetVolumeMapper.INSTANCE.entityList2TopExportList(list);
        ExcelUtil.exportExcel(topExportVos, "每日资产量报表", DailyAssetTopExportVo.class, response);
    }


    /**
     *  检查时间字符串是否符合要求
     *
     * @param timeString 时间字符串
     * @return boolean
     */
    public boolean checkTimeStringRegex(String timeString) {
        if (timeString == null || timeString.isEmpty()) {
            return false;
        }

        // 匹配至少包含两个时间格式的字符串
        String timePattern = "\\d{2}";
        int matchCount = 0;

        String[] parts = timeString.split(";");
        for (String part : parts) {
            if (part != null && part.trim().matches(timePattern)) {
                matchCount++;
            }
        }

        return matchCount >= 2;
    }
}
