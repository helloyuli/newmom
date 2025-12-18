package com.cnatii.mom.wms.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.utils.LocalDateTimeUtil;
import com.cnatii.mom.common.enums.wms.RelaxClothStatus;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.product.client.ShippingOrderDetailsClient;
import com.cnatii.mom.common.product.dto.query.ShippingOrderDetailsQueryDto;
import com.cnatii.mom.common.product.dto.view.ShippingOrderDetailsViewDto;
import com.cnatii.mom.common.wms.dto.query.RelaxClothDetailQueryDto;
import com.cnatii.mom.common.wms.dto.query.RelaxClothQueryDto;
import com.cnatii.mom.common.wms.dto.view.RelaxClothDetailViewDto;
import com.cnatii.mom.wms.biz.RelaxClothBiz;
import com.cnatii.mom.wms.biz.RelaxClothDetailBiz;
import com.cnatii.mom.wms.entity.RelaxCloth;
import com.cnatii.mom.wms.service.RelaxClothDetailService;
import com.cnatii.mom.wms.vo.output.RelaxClothDetailExportVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * WMS松布管理明细 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-06-18
 */
@Service
public class RelaxClothDetailServiceImpl implements RelaxClothDetailService {

    @Resource
    private RelaxClothDetailBiz biz;

    @Resource
    private RelaxClothBiz relaxClothBiz;

    @Resource
    private ShippingOrderDetailsClient shippingOrderDetailsClient;


    @Override
    public PageInfo<RelaxClothDetailViewDto> queryRelaxClothDetailPage(RelaxClothQueryDto queryRelaxClothDto) {
        //查询条件初始化
        RelaxClothDetailQueryDto relaxClothDetailQueryDto = queryInit(queryRelaxClothDto);
        if (relaxClothDetailQueryDto == null) {
            return null;
        }

        PageInfo<RelaxClothDetailViewDto> relaxClothDetailViewDtoPageInfo = biz.queryRelaxClothDetailPage(relaxClothDetailQueryDto.setRelaxClothId(queryRelaxClothDto.getRelaxClothId()));


        if (relaxClothDetailViewDtoPageInfo == null) {
            return null;
        }
        List<String> idList = relaxClothDetailViewDtoPageInfo.getList().stream().map(RelaxClothDetailViewDto::getRelaxClothId).distinct().collect(Collectors.toList());
        List<String> shippingOrderDetailsIdList = relaxClothDetailViewDtoPageInfo.getList().stream().map(RelaxClothDetailViewDto::getShippingOrderDetailsId).distinct().collect(Collectors.toList());
        Map<String, ShippingOrderDetailsViewDto> shippingOrderDetailsViewDtoMap = new HashMap<>();
        if (CollUtil.isNotEmpty(shippingOrderDetailsIdList)) {
            List<ShippingOrderDetailsViewDto> shippingOrderDetailsViewDtos = shippingOrderDetailsClient.queryList(ShippingOrderDetailsQueryDto.builder().idList(shippingOrderDetailsIdList).build());
            if (CollUtil.isNotEmpty(shippingOrderDetailsViewDtos)) {
                shippingOrderDetailsViewDtoMap = shippingOrderDetailsViewDtos.stream().collect(Collectors.toMap(ShippingOrderDetailsViewDto::getId, Function.identity()));
            }
        }


        List<RelaxCloth> relaxCloths = relaxClothBiz.queryList(RelaxClothQueryDto.builder().idList(idList).build());
        Map<String, List<RelaxCloth>> relaxClothMap = new HashMap<>();
        if (CollUtil.isNotEmpty(relaxCloths)) {
            relaxClothMap = relaxCloths.stream().collect(Collectors.groupingBy(RelaxCloth::getId));
        }
        for (RelaxClothDetailViewDto relaxClothDetailViewDto : relaxClothDetailViewDtoPageInfo.getList()) {

            if (relaxClothMap.containsKey(relaxClothDetailViewDto.getRelaxClothId())) {
                RelaxCloth relaxCloth = relaxClothMap.get(relaxClothDetailViewDto.getRelaxClothId()).get(0);
                relaxClothDetailViewDto.setRelaxClothCode(relaxCloth.getRelaxClothCode());
                relaxClothDetailViewDto.setModelCode(relaxCloth.getModelCode());
                relaxClothDetailViewDto.setStyleClassifyName(relaxCloth.getStyleClassifyName());
                relaxClothDetailViewDto.setColor(relaxCloth.getColor());
                relaxClothDetailViewDto.setArticleNo(relaxCloth.getArticleNo());
                relaxClothDetailViewDto.setMaterialCode(relaxCloth.getMaterialCode());
                relaxClothDetailViewDto.setMaterialName(relaxCloth.getMaterialName());
                relaxClothDetailViewDto.setUnit(relaxCloth.getUnit());
                relaxClothDetailViewDto.setRelaxClothDays(relaxCloth.getRelaxClothDays());
                relaxClothDetailViewDto.setRelaxClothResult(RelaxClothStatus.getNameByCode(relaxCloth.getRelaxClothResultStatus()));
                relaxClothDetailViewDto.setCropCode(relaxCloth.getCropCode());
                relaxClothDetailViewDto.setPickingTime(relaxCloth.getPickingTime());
                if (shippingOrderDetailsViewDtoMap.containsKey(relaxClothDetailViewDto.getShippingOrderDetailsId())) {
                    ShippingOrderDetailsViewDto shippingOrderDetailsViewDto = shippingOrderDetailsViewDtoMap.get(relaxClothDetailViewDto.getShippingOrderDetailsId());
                    relaxClothDetailViewDto.setShippingOrderNumber(shippingOrderDetailsViewDto.getShippingOrderNumber());
                    relaxClothDetailViewDto.setFabricWidth(shippingOrderDetailsViewDto.getFabricWidth().intValue());
                    relaxClothDetailViewDto.setGrammage(shippingOrderDetailsViewDto.getGrammage().intValue());
                    relaxClothDetailViewDto.setPurchaseQuantity(shippingOrderDetailsViewDto.getPurchaseQuantity());
                    relaxClothDetailViewDto.setOrderDetailRowNo(String.valueOf(shippingOrderDetailsViewDto.getOrderDetailRowNo()));
                }
            }

        }


        return relaxClothDetailViewDtoPageInfo;
    }

    /**
     * 查询条件初始化
     *
     * @param queryRelaxClothDto
     */
    private RelaxClothDetailQueryDto queryInit(RelaxClothQueryDto queryRelaxClothDto) {
        List<String> relaxIdList = new ArrayList<>();
        if (StrUtil.isNotEmpty(queryRelaxClothDto.getRelaxClothCode())
                || StrUtil.isNotEmpty(queryRelaxClothDto.getModelCode())
                || StrUtil.isNotEmpty(queryRelaxClothDto.getStyleClassifyName())
                || queryRelaxClothDto.getRelaxClothTime() != null) {
            List<RelaxCloth> relaxCloths = relaxClothBiz.queryList(queryRelaxClothDto);
            if (CollUtil.isEmpty(relaxCloths)) {
                return null;
            }
            relaxIdList = relaxCloths.stream().map(RelaxCloth::getId).collect(Collectors.toList());
        }

        RelaxClothDetailQueryDto relaxClothDetailQueryDto = new RelaxClothDetailQueryDto();
        relaxClothDetailQueryDto.setRelaxClothIdList(relaxIdList);
        if (CollUtil.isNotEmpty(queryRelaxClothDto.getRelaxClothStartTimeList())) {
            List<String> dayDates = queryRelaxClothDto.getRelaxClothStartTimeList();
            LocalDateTime startDateTime = LocalDateTimeUtil.convertStringToYMD(dayDates.get(0).toString()).atStartOfDay();
            LocalDateTime endDateTime = LocalDateTimeUtil.convertStringToYMD(dayDates.get(1).toString()).atStartOfDay();
            relaxClothDetailQueryDto.setRelaxClothStartTime(LocalDateTimeUtil.getDayStart(startDateTime));
            relaxClothDetailQueryDto.setRelaxClothEndTime(LocalDateTimeUtil.getDayEnd(endDateTime));
        }

        // 松布中
        if (queryRelaxClothDto.getCompletedStatus() != null && 2 == queryRelaxClothDto.getCompletedStatus()) {
            relaxClothDetailQueryDto.setGtRelaxClothQuietTime(LocalDateTime.now());
        }
        return relaxClothDetailQueryDto;
    }

    /**
     * 导出
     *
     * @param relaxClothQueryDto 松弛布料查询dto
     * @param response           回答
     * @author lifuhao
     * @date 2024/06/24 14:54:19
     */
    @Override
    public void export(RelaxClothQueryDto relaxClothQueryDto, HttpServletResponse response) {
        List<String> idList = relaxClothQueryDto.getIdList();
        PageInfo<RelaxClothDetailViewDto> relaxClothDetailViewDtoPageInfo = queryRelaxClothDetailPage(relaxClothQueryDto);
        if (relaxClothDetailViewDtoPageInfo == null) {
            throw new CheckedException("无数据导出");
        }
        List<RelaxClothDetailViewDto> relaxClothDetailViewDtoList = new ArrayList<>();
        if (CollUtil.isNotEmpty(idList)) {
            relaxClothDetailViewDtoList = relaxClothDetailViewDtoPageInfo.getList().stream().filter(r -> idList.contains(r.getId())).collect(Collectors.toList());
        } else {
            relaxClothDetailViewDtoList = relaxClothDetailViewDtoPageInfo.getList();
        }

        List<RelaxClothDetailExportVo> list = new ArrayList<>();
        // 封装要导出的数据
        for (RelaxClothDetailViewDto relaxCloth : relaxClothDetailViewDtoList) {

            RelaxClothDetailExportVo relaxClothDetailExportVo = RelaxClothDetailExportVo
                    .builder()
                    .relaxClothCode(relaxCloth.getRelaxClothCode())
//                    .materialCode(relaxCloth.getMaterialCode())
//                    .materialName(relaxCloth.getMaterialName())
                    .modelCode(relaxCloth.getModelCode())
                    .styleClassifyName(relaxCloth.getStyleClassifyName())
                    .color(relaxCloth.getColor())
                    .articleNo(relaxCloth.getArticleNo())
                    .deliveryDyelot(relaxCloth.getDeliveryDyelot())
                    .codeLength(relaxCloth.getCodeLength())
                    .relaxClothStartTime(relaxCloth.getRelaxClothStartTime())
                    .relaxClothEndTime(relaxCloth.getRelaxClothEndTime())
//                    .remarks(relaxCloth.getRemarks())
                    .updateName(relaxCloth.getUpdateName())
                    .createTime(relaxCloth.getCreateTime())
                    .relaxClothResult("已完成")
                    .build();

            list.add(relaxClothDetailExportVo);
        }

        // 导出数据
        ExcelUtil.exportExcel(list, "松布管理导出", RelaxClothDetailExportVo.class, response);
    }
}
