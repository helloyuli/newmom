package com.cnatii.mom.third.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.core.constant.CommonConstant;
import com.cnatii.mom.common.third.dto.zzmes.*;
import com.cnatii.mom.third.config.DSKeyConfig;
import com.cnatii.mom.third.dao.zzmes.*;
import com.cnatii.mom.third.entity.zzmes.*;
import com.cnatii.mom.third.mapper.zzmes.DevBomItemColorMapper;
import com.cnatii.mom.third.mapper.zzmes.DevBomItemMapper;
import com.cnatii.mom.third.mapper.zzmes.PlanOrderMapper;
import com.cnatii.mom.third.mapper.zzmes.PlanOrderSizeDetailMapper;
import com.cnatii.mom.third.service.ZZMesService;
import com.cnatii.mom.third.vo.input.ZZMesPlanOrderParam;
import com.xxl.job.core.context.XxlJobHelper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class ZZMesServiceImpl implements ZZMesService {
    @Resource
    private DevBomDao devBomDao;
    @Resource
    private DevBomItemColorDao devBomItemColorDao;
    @Resource
    private DevBomItemDao devBomItemDao;
    @Resource
    private DevBomSampleDetailDao devBomSampleDetailDao;
    @Resource
    private PlanOrderDao planOrderDao;
    @Resource
    private PlanOrderDetailDao planOrderDetailDao;
    @Resource
    private PlanOrderSizeDetailDao planOrderSizeDetailDao;
    @Resource
    private PlanSchemeDetailDao planSchemeDetailDao;


    @DS(DSKeyConfig.ZZMES)
    @Override
    public List<ThirdZZMesPlanOrderDto> getOrderInfo(ThirdZZMesQueryOrderParam queryDto) {
        ZZMesPlanOrderParam param = ZZMesPlanOrderParam.builder()
                .seriesName(queryDto.getSeriesName())
                .stageName(queryDto.getStageDictionaryDetailName())
                .build();
        if (queryDto.getAuditDate() != null) {
            // 如果查询日期不为空，则设置查询参数
            long startDate = queryDto.getAuditDate().atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
            long endDate = queryDto.getAuditDate().plusDays(1).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
            param.setStartDate(startDate);
            param.setEndDate(endDate);
        }
        List<ThirdZZMesPlanOrderDto> list = planOrderDao.getOrderInfo(param);
        if (list.isEmpty()) {
            return new ArrayList<>();
        }
        List<Long> idList = list.stream().map(ThirdZZMesPlanOrderDto::getId).toList();
        List<ThirdZZMesPlanOrderDetailDto> detailDtoList = planOrderDetailDao.qryPlanOrderDetailList(idList);

        List<Long> detailIdList = detailDtoList.stream().map(ThirdZZMesPlanOrderDetailDto::getId).toList();
        List<PlanOrderSizeDetailEntity> sizeEntityList = planOrderSizeDetailDao.qryPlanOrderSizeDetailList(detailIdList);
        List<ThirdZZMesPlanOrderSizeDetailDto> sizeDetailDtoList = PlanOrderSizeDetailMapper.INSTANCE.entityList2DtoList(sizeEntityList);

        for (ThirdZZMesPlanOrderDetailDto planOrderDetailDto : detailDtoList) {
            List<ThirdZZMesPlanOrderSizeDetailDto> sizeList = sizeDetailDtoList
                    .stream().filter(s -> s.getDetailId().equals(planOrderDetailDto.getId()))
                    .toList();
            planOrderDetailDto.setSizeList(sizeList);
        }
        List<ThirdZZMesPlanOrderDto> orderList = new ArrayList<>();
        for (ThirdZZMesPlanOrderDto data : list) {
            //以下是初始化数据
            assert data != null;
            data.setOrderBatch("正式订单");
            data.setQuarter(getQuarter(data));

            List<ThirdZZMesPlanOrderDetailDto> detailList = detailDtoList.stream()
                    .filter(s -> s.getOrderId().equals(data.getId()))
                    .toList();
            //按照款号分组
            List<ThirdZZMesPlanOrderDto> finalOrderList = orderList;
            //按照款号-尺码组-交期分组
            detailList.stream().collect(Collectors.groupingBy(s -> s.getStyleNo() + "-" + s.getSizeGroup() + s.getDeliveryDate()))
                    .forEach((key, details) -> {
                                ThirdZZMesPlanOrderDto newData = new ThirdZZMesPlanOrderDto();
                                BeanUtils.copyProperties(data, newData);
                                newData.setStyleNo(details.get(0).getStyleNo());
                                newData.setSapNo(details.get(0).getSapNo());
                                newData.setStageNm(details.get(0).getStageNm());
                                newData.setId(details.get(0).getId());
                                newData.setDetailList(details);
                                int totalQuantity = details.stream()
                                        .flatMap(detail -> detail.getSizeList().stream())
                                        .mapToInt(ThirdZZMesPlanOrderSizeDetailDto::getQuantity)
                                        .sum();
                                newData.setTotalQuantity(totalQuantity);
                                finalOrderList.add(newData);
                            }
                    );
        }
        if (StringUtils.isNotBlank(queryDto.getModelCode())) {
            orderList = orderList.stream().filter(s -> s.getStyleNo().equals(queryDto.getModelCode())).toList();
        }
        return orderList;
    }

    private String getQuarter(ThirdZZMesPlanOrderDto data) {
        //按照22Q3冠军-国旗 获取季度22Q3的季度信息
        int i = data.getSeriesNm().indexOf("Q");
        if (i > 0 && data.getSeriesNm().length() >= i + 2) {
            return data.getSeriesNm().substring(i - 2, i + 2);
        } else {
            //下单日期时间戳转成时间
            LocalDate localDate = LocalDate.ofInstant(Instant.ofEpochMilli(data.getOrderDate()), ZoneId.systemDefault());
            //获取季度信息
            return String.valueOf(localDate.getYear()).substring(2) + "Q" + ((localDate.getMonthValue() - 1) / 3 + 1);
        }
    }

    @DS(DSKeyConfig.ZZMES)
    @Override
    public List<ThirdZZMesDevBomDto> getBom(ThirdZZMesQueryOrderParam queryDto) {
//        InterceptorIgnoreHelper.handle(IgnoreStrategy.builder().tenantLine(true).build());
//        // 执行需要忽略多租户的代码
//        InterceptorIgnoreHelper.clearIgnoreStrategy();

        ZZMesPlanOrderParam param = ZZMesPlanOrderParam.builder()
                .modelCode(queryDto.getModelCode())
                .seriesName(queryDto.getSeriesName())
                .stageName(queryDto.getStageDictionaryDetailName())
                .build();
        if (queryDto.getAuditDate() != null) {
            // 如果查询日期不为空，则设置查询参数
            long startDate = queryDto.getAuditDate().atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
            long endDate = queryDto.getAuditDate().plusDays(1).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
            param.setStartDate(startDate);
            param.setEndDate(endDate);
        }
        List<ThirdZZMesDevBomDto> bomInfo = devBomDao.getBomInfoByUpdateTime(param);
        if (bomInfo.isEmpty()) {
            XxlJobHelper.log("找不到需要同步的BOM数据");
            return new ArrayList<>();
        }
        List<Long> bomIdList = bomInfo.stream().map(ThirdZZMesDevBomDto::getId).toList();
        List<DevBomItemColorEntity> bomItemColorList = devBomItemColorDao.selectList(new LambdaQueryWrapper<DevBomItemColorEntity>()
                .eq(DevBomItemColorEntity::getDisabled, CommonConstant.DISABLED_NORMAL)
                .in(DevBomItemColorEntity::getBomId, bomIdList));
        List<DevBomItemEntity> bomItemList = devBomItemDao.selectList(new LambdaQueryWrapper<DevBomItemEntity>()
                .eq(DevBomItemEntity::getDisabled, CommonConstant.DISABLED_NORMAL)
                .in(DevBomItemEntity::getBomId, bomIdList));
        List<ThirdZZMesDevBomItemDto> itemDtoList = DevBomItemMapper.INSTANCE.entityList2DtoList(bomItemList);
        List<ThirdZZMesDevBomItemColorDto> bomItemColorDtoList = DevBomItemColorMapper.INSTANCE.entityList2DtoList(bomItemColorList);
        List<ThirdZZMesDevBomSampleDetailDto> sampleList = devBomSampleDetailDao.getBomSampleDetailByBomId(bomIdList);

        for (ThirdZZMesDevBomDto mesDevBomDto : bomInfo) {
            switch (mesDevBomDto.getStyleNo().substring(1, 2)) {
                case "5" -> mesDevBomDto.setSexName("男");
                case "6" -> mesDevBomDto.setSexName("女");
                default -> mesDevBomDto.setSexName("中性");
            }

            // 设置物料信息
            List<ThirdZZMesDevBomItemDto> itemList = itemDtoList.stream()
                    .filter(item -> item.getBomId().equals(mesDevBomDto.getId()))
                    .toList();
            mesDevBomDto.setItemList(itemList);

            if ("大货".equals(mesDevBomDto.getStageNm())) {
                List<PlanOrderEntity> orerList = planOrderDao.selectList(new LambdaQueryWrapper<PlanOrderEntity>()
                        .eq(PlanOrderEntity::getDisabled, CommonConstant.DISABLED_NORMAL)
                        .eq(PlanOrderEntity::getSeriesNm, mesDevBomDto.getSeriesNm()));
                if (CollUtil.isEmpty(orerList)) {
                    continue;
                }
                fillBom(mesDevBomDto, orerList);
            } else {
                fillPdmBom(mesDevBomDto, sampleList, bomItemColorList);
            }
            for (ThirdZZMesDevBomItemDto itemDto : itemList) {
                // 设置颜色信息
                itemDto.setItemColorList(getItemColorList(mesDevBomDto, itemDto, bomItemColorDtoList));
            }
        }
        return bomInfo;
    }

    private void fillBom(ThirdZZMesDevBomDto mesDevBomDto, List<PlanOrderEntity> orerList) {
        ThirdZZMesPlanOrderDto thirdZZMesPlanOrderDto = PlanOrderMapper.INSTANCE.entity2Dto(orerList.get(0));
        List<ThirdZZPlanColorSizeDto> colorSizeDtoList = devBomDao.getBomSizeByOrderId(List.of((thirdZZMesPlanOrderDto.getId())));
        // 设置季度
        mesDevBomDto.setQuarter(getQuarter(thirdZZMesPlanOrderDto));
        // 设置颜色尺码信息
        List<ThirdZZPlanColorSizeDto> sizeDtoList = colorSizeDtoList.stream()
                .filter(size -> size.getSeriesNo().equals(mesDevBomDto.getSeriesNo())
                        && size.getStyleNo().equals(mesDevBomDto.getStyleNo())).toList();
        //按照尺码ID分组
        List<ThirdZZMesDevBomSizeDto> sizeList = new ArrayList<>(sizeDtoList.stream()
                .collect(Collectors.groupingBy(ThirdZZPlanColorSizeDto::getSizeId)).values().stream().map(
                        sizes -> {
                            ThirdZZMesDevBomSizeDto sizeDto = new ThirdZZMesDevBomSizeDto();
                            BeanUtils.copyProperties(sizes.get(0), sizeDto);
                            return sizeDto;
                        }
                ).toList());
        mesDevBomDto.setSizeList(sizeList.stream().sorted(Comparator.comparing(ThirdZZMesDevBomSizeDto::getSizeSort)).toList());
        //按照颜色分组
        List<ThirdZZMesDevBomColorDto> colorList = sizeDtoList.stream()
                .collect(Collectors.groupingBy(ThirdZZPlanColorSizeDto::getArticleNo))
                .values()
                .stream()
                .map(
                        colors -> {
                            ThirdZZMesDevBomColorDto colorDto = new ThirdZZMesDevBomColorDto();
                            BeanUtils.copyProperties(colors.get(0), colorDto);
                            // 设置颜色编号 552211804-1切割
                            colorDto.setColorSystemNo("-" + colorDto.getArticleNo().split("-")[1]);
                            return colorDto;
                        }
                ).toList();
        mesDevBomDto.setColorList(colorList);
    }

    private void fillPdmBom(ThirdZZMesDevBomDto mesDevBomDto, List<ThirdZZMesDevBomSampleDetailDto> sampleList, List<DevBomItemColorEntity> bomItemColorList) {
        List<PlanSchemeDetailEntity> planSchemeDetailList = planSchemeDetailDao.selectList(new LambdaQueryWrapper<PlanSchemeDetailEntity>()
                .eq(PlanSchemeDetailEntity::getDisabled, CommonConstant.DISABLED_NORMAL)
                .eq(PlanSchemeDetailEntity::getSeriesNm, mesDevBomDto.getSeriesNm())
                .eq(PlanSchemeDetailEntity::getStyleNo, mesDevBomDto.getStyleNo()));
        if (CollUtil.isNotEmpty(planSchemeDetailList)) {
            // 设置季度
            PlanSchemeDetailEntity planSchemeDetailEntity = planSchemeDetailList.get(0);
            mesDevBomDto.setQuarter(planSchemeDetailEntity.getSeason());
            List<ThirdZZMesDevBomColorDto> list = planSchemeDetailList.stream().map(s -> {
                ThirdZZMesDevBomColorDto thirdZZMesDevBomColorDto = new ThirdZZMesDevBomColorDto();
                thirdZZMesDevBomColorDto.setArticleNo(s.getStyleNo() + s.getColorSystemNo());
                thirdZZMesDevBomColorDto.setColorSystemNo(s.getColorSystemNo());
                thirdZZMesDevBomColorDto.setColorNm(s.getColorNm());
                thirdZZMesDevBomColorDto.setColorNo(s.getColorNo());
                return thirdZZMesDevBomColorDto;
            }).toList();
            mesDevBomDto.setColorList(list);
        } else {
            //安装创建时间获取季度信息
            LocalDate localDate = LocalDate.ofInstant(Instant.ofEpochMilli(mesDevBomDto.getCreateDatetime()), ZoneId.systemDefault());
            //获取季度信息
            mesDevBomDto.setQuarter(String.valueOf(localDate.getYear()).substring(2) + "Q" + ((localDate.getMonthValue() - 1) / 3 + 1));

            //按照颜色分组
            List<ThirdZZMesDevBomColorDto> colorList = bomItemColorList.stream()
                    .filter(s -> s.getBomId().equals(mesDevBomDto.getId()))
                    .collect(Collectors.groupingBy(DevBomItemColorEntity::getColorSystemNo))
                    .keySet()
                    .stream()
                    .map(
                            colorSystemNo -> {
                                ThirdZZMesDevBomColorDto colorDto = new ThirdZZMesDevBomColorDto();
                                colorDto.setColorSystemNo(colorSystemNo);
                                colorDto.setArticleNo(mesDevBomDto.getStyleNo() + colorSystemNo);
                                colorDto.setColorNm("无赛事策划表" + mesDevBomDto.getStyleNo() + colorSystemNo);
                                return colorDto;
                            }
                    ).toList();
            mesDevBomDto.setColorList(colorList);
        }

        //开发样衣
        List<ThirdZZMesDevBomSampleDetailDto> bomSampleList = sampleList.stream()
                .filter(sample -> sample.getBomId().equals(mesDevBomDto.getId()))
                .toList();
        mesDevBomDto.setSampleList(bomSampleList);

        //尺码
        List<ThirdZZMesDevBomSizeDto> sizeList = bomSampleList.stream()
                .collect(Collectors.groupingBy(s -> s.getSize() + "-" + s.getSizeGroupId())).values().stream().map(
                        sampleDetailDtoList -> {
                            ThirdZZMesDevBomSampleDetailDto sampleDetailDto = sampleDetailDtoList.get(0);
                            ThirdZZMesDevBomSizeDto sizeDto = new ThirdZZMesDevBomSizeDto();
                            sizeDto.setSize(sampleDetailDto.getSize());
                            sizeDto.setSizeGroup(sampleDetailDto.getSizeGroup());
                            sizeDto.setSizeGroupNm(sampleDetailDto.getSizeGroupNm());
                            sizeDto.setSizeId(sampleDetailDto.getSizeId());
                            sizeDto.setSizeSpec(sampleDetailDto.getSizeSpec());
                            sizeDto.setSizeSort(sampleDetailDto.getSizeSort());
                            return sizeDto;
                        }
                ).toList();
        mesDevBomDto.setSizeList(sizeList.stream().sorted(Comparator.comparing(ThirdZZMesDevBomSizeDto::getSizeSort)).toList());
    }

    private static List<ThirdZZMesDevBomItemColorDto> getItemColorList(ThirdZZMesDevBomDto mesDevBomDto, ThirdZZMesDevBomItemDto itemDto, List<ThirdZZMesDevBomItemColorDto> bomItemColorDtoList) {
        List<ThirdZZMesDevBomItemColorDto> itemColorList = bomItemColorDtoList.stream()
                .filter(color -> color.getBomItemId().equals(itemDto.getId()))
                .toList();
        // 如果颜色列表为空，则管理货号，无颜色
        if (CollUtil.isEmpty(itemColorList)) {
            return mesDevBomDto.getColorList().stream().map(s -> {
                ThirdZZMesDevBomItemColorDto thirdZZMesDevBomItemColorDto = new ThirdZZMesDevBomItemColorDto();
                thirdZZMesDevBomItemColorDto.setBomItemId(itemDto.getId());
                thirdZZMesDevBomItemColorDto.setBomId(itemDto.getBomId());
                thirdZZMesDevBomItemColorDto.setColorSystemNo(s.getColorSystemNo());


                thirdZZMesDevBomItemColorDto.setMaterialNo(itemDto.getMaterialNo());
                thirdZZMesDevBomItemColorDto.setColorSystemNo(s.getColorSystemNo());
                return thirdZZMesDevBomItemColorDto;
            }).toList();
        } else {
            return itemColorList;
        }
    }
}
