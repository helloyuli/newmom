package com.cnatii.mom.report.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.IdUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.data.client.DataWorkshopClient;
import com.cnatii.mom.common.data.dto.view.DataWorkshopViewDto;
import com.cnatii.mom.common.enums.data.WorkshopCodeEnum;
import com.cnatii.mom.common.enums.report.MatingStatisticStatus;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.client.InstructFormCropSortClient;
import com.cnatii.mom.common.product.client.ProductModelWorkshopCourseClient;
import com.cnatii.mom.common.product.dto.query.InstructFormCropSortQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelWorkshopCourseQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructFormCropSortViewDto;
import com.cnatii.mom.common.product.dto.view.ModelWorkshopCourseViewDto;
import com.cnatii.mom.common.report.dto.params.ReportMatingStatisticQueryDto;
import com.cnatii.mom.report.biz.DeliveryStatisticBiz;
import com.cnatii.mom.report.biz.DeliveryStatisticItemBiz;
import com.cnatii.mom.report.dao.MatingStatisticDetailDao;
import com.cnatii.mom.report.entity.DeliveryStatistic;
import com.cnatii.mom.report.entity.DeliveryStatisticItem;
import com.cnatii.mom.report.entity.MatingStatisticDetail;
import com.cnatii.mom.report.service.DeliveryStatisticItemService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class DeliveryStatisticItemServiceImpl implements DeliveryStatisticItemService {
    @Resource
    private DeliveryStatisticBiz deliveryStatisticBiz;
    @Resource
    private DeliveryStatisticItemBiz deliveryStatisticItemBiz;
    @Resource
    private MatingStatisticDetailDao detailDao;
    @Resource
    private InstructFormCropSortClient instructFormCropSortClient;
    @Resource
    private DataWorkshopClient dataWorkshopClient;
    @Resource
    private ProductModelWorkshopCourseClient workshopCourseClient;

    @Override
    public void deliveryStatisticAnalysis(ReportMatingStatisticQueryDto param) {
        log.info("开始进行配送报表分析：start:" + param.getStartCreateTime() + ";end:" + param.getEndCreateTime());
        List<String> workshopCodeList = getWorkshopCodeList();

        List<MatingStatisticDetail> list = detailDao.selectList(new LambdaQueryWrapper<MatingStatisticDetail>()
                .gt(MatingStatisticDetail::getNumber, 0)
                .gt(MatingStatisticDetail::getUpdateTime, param.getStartCreateTime())
                .le(MatingStatisticDetail::getUpdateTime, param.getEndCreateTime())
                .in(MatingStatisticDetail::getWorkshopCode, workshopCodeList));
        log.info("配送报表分析条数：{}", list.size());
        for (List<MatingStatisticDetail> value : list.stream().collect(Collectors
                //款号+租户+指令单号
                .groupingBy(s -> s.getModelId() + "-" + s.getTenantId() + "-" + s.getInstructFormCode() + "-" + s.getNextId())).values()) {
            MatingStatisticDetail fire = value.get(0);
            //获取顺序号的数据
            DeliveryStatistic data = deliveryStatisticBiz.getOne(new LambdaQueryWrapper<DeliveryStatistic>()
                    .eq(DeliveryStatistic::getModelId, fire.getModelId())
                    .eq(DeliveryStatistic::getTenantId, fire.getTenantId())
                    .eq(DeliveryStatistic::getInstructFormCode, fire.getInstructFormCode())
                    .eq(DeliveryStatistic::getSerialNumber, fire.getNextId()));
            //确定是否需要初始化
            if (data == null) {
                initData(fire, workshopCodeList);
                data = deliveryStatisticBiz.getOne(new LambdaQueryWrapper<DeliveryStatistic>()
                        .eq(DeliveryStatistic::getModelId, fire.getModelId())
                        .eq(DeliveryStatistic::getTenantId, fire.getTenantId())
                        .eq(DeliveryStatistic::getInstructFormCode, fire.getInstructFormCode())
                        .eq(DeliveryStatistic::getSerialNumber, fire.getNextId()));
                if (data == null) {
                    log.error("配送报表初始化异常，款号：{" + fire.getModelCode() + "}，指令单号：{" + fire.getInstructFormCode() + "}，顺序号：{" + fire.getNextId() + "}");
                    continue;
                }
            }
            List<DeliveryStatisticItem> itemList = deliveryStatisticItemBiz.list(new LambdaQueryWrapper<DeliveryStatisticItem>()
                    .eq(DeliveryStatisticItem::getMainId, data.getId()));
            List<String> workshopIdList = value.stream().map(MatingStatisticDetail::getWorkshopId).distinct().collect(Collectors.toList());
            for (String workshopId : workshopIdList) {
                DeliveryStatisticItem item = itemList.stream().filter(s -> s.getWorkshopId().equals(workshopId)).findFirst().orElse(null);
                if (item == null) {
                    DataWorkshopViewDto dataWorkshop = dataWorkshopClient.queryById(workshopId);
                    item = DeliveryStatisticItem.builder()
                            .workshopId(dataWorkshop.getId())
                            .workshopName(dataWorkshop.getName())
                            .workshopCode(dataWorkshop.getCode())
                            .quality(data.getQuality())
                            .status(MatingStatisticStatus.INIT.getCode())
                            .mainId(data.getId())
                            .build();
                    log.error("配送报表新增Item数据：mainId:{};dataWorkshop:{}", data.getId(), dataWorkshop.getCode());
                    VOUtil.fillCreateSpecial(item);
                    deliveryStatisticItemBiz.save(item);
                }
                Integer num = detailDao.queryMinNum(data.getModelId(), data.getInstructFormCode(), item.getWorkshopCode(), data.getSerialNumber());
                if (num == null) {
                    num = 0;
                }
                item.setIsSkipAutoFill(true);
                item.setQuality(num);

                setWorkshopCodeStatus(data, item);
            }
            VOUtil.fillUpdateListSpecial(itemList);
            deliveryStatisticItemBiz.updateBatchById(itemList);

            //更新主表
            int min = itemList.stream().mapToInt(DeliveryStatisticItem::getQuality).min().orElse(0);
            data.setQuality(min);
            setDataStatus(data);
            deliveryStatisticBiz.updateById(data);
        }
    }

    private void setWorkshopCodeStatus(DeliveryStatistic data, DeliveryStatisticItem item) {
        if (item.getQuality() > 0 ){

            if (item.getQuality() < data.getTotalQuality()){
                //部分完成
                item.setStatus(MatingStatisticStatus.NOT_COMPLETE.getCode());
            }else if (item.getQuality() >= data.getTotalQuality()){
                item.setStatus(MatingStatisticStatus.COMPLETE.getCode());
            }
            switch (item.getWorkshopCode()) {
                case "CJ":
                    data.setCJStatus(MatingStatisticStatus.getNameByCode(item.getStatus()));
                    break;
                case "CJYP":
                    data.setCJYPStatus(MatingStatisticStatus.getNameByCode(item.getStatus()));
                    break;
                case "WFYXH":
                    data.setWFYXHStatus(MatingStatisticStatus.getNameByCode(item.getStatus()));
                    break;
                case "PTZXW":
                    data.setPTXWZStatus(MatingStatisticStatus.getNameByCode(item.getStatus()));
                    break;
                case "MB":
                    data.setMBStatus(MatingStatisticStatus.getNameByCode(item.getStatus()));
                    break;
                case "TH":
                    data.setTHStatus(MatingStatisticStatus.getNameByCode(item.getStatus()));
                    break;
                case "CR":
                    data.setCRStatus(MatingStatisticStatus.getNameByCode(item.getStatus()));
                    break;
                case "CPCS":
                    data.setCPCSStatus(MatingStatisticStatus.getNameByCode(item.getStatus()));
                    break;
                default:
                    break;

            }

        }
    }

    private void setDataStatus(DeliveryStatistic data) {
        if (data.getQuality() >= data.getTotalQuality()) {
            data.setStatus(MatingStatisticStatus.COMPLETE.getCode());
            data.setCompleteTime(LocalDateTime.now());
        }else if (data.getQuality() > 0 && data.getQuality() < data.getTotalQuality()){
            //部分完成状态
            data.setStatus(MatingStatisticStatus.NOT_COMPLETE.getCode());
        }
    }

    private static List<String> getWorkshopCodeList() {
        List<String> workshopCodeList = new ArrayList<>();
        workshopCodeList.add(WorkshopCodeEnum.CJ.getCode());
        workshopCodeList.add(WorkshopCodeEnum.CJYP.getCode());
        workshopCodeList.add(WorkshopCodeEnum.WFYXH.getCode());
        workshopCodeList.add(WorkshopCodeEnum.PTZXW.getCode());
        workshopCodeList.add(WorkshopCodeEnum.MB.getCode());
        workshopCodeList.add(WorkshopCodeEnum.TH.getCode());
        workshopCodeList.add(WorkshopCodeEnum.CR.getCode());
        workshopCodeList.add(WorkshopCodeEnum.CPCS.getCode());
        return workshopCodeList;
    }

    void initData(MatingStatisticDetail fire, List<String> workshopCodeList) {
        log.info("初始化<DeliveryStatistic>款号：{}", fire.getModelCode());
        List<InstructFormCropSortViewDto> sortList = instructFormCropSortClient.queryList(InstructFormCropSortQueryDto.builder()
                .instructFormId(fire.getInstructFormId()).build());
        List<DeliveryStatistic> addList = sortList.stream().map(s -> DeliveryStatistic.builder()
                .id(IdUtil.getSnowflakeNextIdStr())
                .modelCode(fire.getModelCode())
                .modelId(fire.getModelId())
                .instructFormCode(fire.getInstructFormCode())
                .instructFormId(fire.getInstructFormId())
                .measures(s.getMeasures())
                .totalQuality(s.getQuality())
                .articleNo(s.getArticleNo())
                .serialNumber(s.getSerialNumber())
                .colour(s.getColour())
                .status(0)
                .quality(s.getQuality())
                .build()).collect(Collectors.toList());
        //初始化子表
        for (DeliveryStatistic deliveryStatistic : addList) {
            deliveryStatistic.setTenantId(fire.getTenantId());
        }
        initItemData(fire, workshopCodeList, addList);
        VOUtil.fillCreateListSpecial(addList);
        deliveryStatisticBiz.saveBatch(addList);
    }

    private void initItemData(MatingStatisticDetail fire, List<String> workshopCodeList, List<DeliveryStatistic> addList) {
        List<DeliveryStatisticItem> addItemList = new ArrayList<>();
        for (String workshopCode : workshopCodeList) {
            DataWorkshopViewDto dataWorkshopViewDto = dataWorkshopClient.queryByCode(workshopCode);
            if (dataWorkshopViewDto == null) {
                log.error("工段不存在；code：" + workshopCode);
                throw new RuntimeException("工段不存在");
            }
            if (dataWorkshopViewDto.getCurrencyStatus()) {
                List<ModelWorkshopCourseViewDto> modelWorkshopCourseViewDtos = workshopCourseClient.queryList(ModelWorkshopCourseQueryDto.builder()
                        .eqModelId(fire.getModelId())
                        .dataWorkshopId(dataWorkshopViewDto.getId())
                        .status(true)
                        .tenantId(fire.getTenantId())
                        .build());
                if (CollectionUtil.isEmpty(modelWorkshopCourseViewDtos)) {
                    continue;
                }
            }
            for (DeliveryStatistic data : addList) {
                addItemList.add(DeliveryStatisticItem.builder()
                        .workshopName(dataWorkshopViewDto.getName())
                        .workshopId(dataWorkshopViewDto.getId())
                        .workshopCode(dataWorkshopViewDto.getCode())
                        .status(MatingStatisticStatus.INIT.getCode())
                        .remark("初始化")
                        .mainId(data.getId())
                        .quality(0)
                        .build());

                switch (dataWorkshopViewDto.getCode()) {
                    case "CJ":
                        data.setCJStatus(MatingStatisticStatus.INIT.getName());
                        data.setCJWorkshopId(dataWorkshopViewDto.getId());
                        break;
                    case "CJYP":
                        data.setCJYPStatus(MatingStatisticStatus.INIT.getName());
                        data.setCJYPWorkshopId(dataWorkshopViewDto.getId());
                        break;
                    case "WFYXH":
                        data.setWFYXHStatus(MatingStatisticStatus.INIT.getName());
                        data.setWFYXHWorkshopId(dataWorkshopViewDto.getId());
                        break;
                    case "PTZXW":
                        data.setPTXWZStatus(MatingStatisticStatus.INIT.getName());
                        data.setPTXWZWorkshopId(dataWorkshopViewDto.getId());
                        break;
                    case "MB":
                        data.setMBStatus(MatingStatisticStatus.INIT.getName());
                        data.setMBWorkshopId(dataWorkshopViewDto.getId());
                        break;
                    case "TH":
                        data.setTHStatus(MatingStatisticStatus.INIT.getName());
                        data.setTHWorkshopId(dataWorkshopViewDto.getId());
                        break;
                    case "CR":
                        data.setCRStatus(MatingStatisticStatus.INIT.getName());
                        data.setCRWorkshopId(dataWorkshopViewDto.getId());
                        break;
                    case "CPCS":
                        data.setCPCSStatus(MatingStatisticStatus.INIT.getName());
                        data.setCPCSWorkshopId(dataWorkshopViewDto.getId());
                        break;
                    default:
                        break;

                }
            }

        }
        VOUtil.fillCreateListSpecial(addItemList);
        deliveryStatisticItemBiz.saveBatch(addItemList);
    }
}
