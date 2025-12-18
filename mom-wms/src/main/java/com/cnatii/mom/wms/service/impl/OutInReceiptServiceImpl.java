package com.cnatii.mom.wms.service.impl;


import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.utils.LocalDateTimeUtil;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.wms.InOutStatus;
import com.cnatii.mom.common.enums.wms.OutStatus;
import com.cnatii.mom.common.enums.wms.RelaxClothStatus;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.wms.dto.query.*;
import com.cnatii.mom.common.wms.dto.view.OutInReceiptViewDto;
import com.cnatii.mom.wms.biz.*;
import com.cnatii.mom.wms.entity.*;
import com.cnatii.mom.wms.service.OutInReceiptService;
import com.cnatii.mom.wms.vo.output.OutInReceiptExportVo;
import com.cnatii.mom.wms.vo.output.OutReceiptExportVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <p>
 * WMS出入库汇总 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-06-12
 */
@Service
public class OutInReceiptServiceImpl implements OutInReceiptService {

    @Resource
    private OutInReceiptBiz biz;

    @Resource
    private WarehouseBiz warehouseBiz;

    @Resource
    private WarehouseAreaBiz warehouseAreaBiz;

    @Resource
    private WarehouseLocationBiz warehouseLocationBiz;

    /**
     * 导出出入库汇总数据
     *
     * @param outInReceiptQueryDto 导出出入库汇总数据dto
     * @param response             回答
     * @author lifuhao
     * @date 2024/06/12 20:14:39
     */
    @Override
    public void export(OutInReceiptQueryDto outInReceiptQueryDto, HttpServletResponse response) {
        PageInfo<OutInReceiptViewDto> queryOutInReceiptPage = biz.queryOutInReceiptPage(outInReceiptQueryDto);
        if (queryOutInReceiptPage == null) {
            throw new CheckedException("无数据导出");
        }

        Map<String, String> warehouseMap = getWarehouseMap();
        Map<String, String> warehouseAreaMap = getWarehouseAreaMap();
        Map<String, String> warehouseLocationMap = getWarehouseLocationMap();
        List<OutInReceiptExportVo> list = new ArrayList<>();
        // 封装要导出的数据
        for (OutInReceiptViewDto outInReceipt : queryOutInReceiptPage.getList()) {
            OutInReceiptExportVo outInReceiptExportVo = new OutInReceiptExportVo();
            BeanUtils.copyProperties(outInReceipt, outInReceiptExportVo);

            if (warehouseMap.containsKey(outInReceipt.getWarehouseId())) {
                outInReceiptExportVo.setWarehouseName(warehouseMap.get(outInReceipt.getWarehouseId()));
            }
            if (warehouseAreaMap.containsKey(outInReceipt.getWarehouseAreaId())) {
                outInReceiptExportVo.setWarehouseAreaName(warehouseAreaMap.get(outInReceipt.getWarehouseAreaId()));
            }
            if (warehouseLocationMap.containsKey(outInReceipt.getWarehouseLocationId())) {
                outInReceiptExportVo.setWarehouseLocationName(warehouseLocationMap.get(outInReceipt.getWarehouseLocationId()));
            }
            list.add(outInReceiptExportVo);

        }

        //导出数据
        ExcelUtil.exportExcel(list, "出入库汇总信息导出", OutInReceiptExportVo.class, response);
    }

    /**
     * 在出入库汇总页面查询  分页
     *
     * @param queryOutInReceiptDto 查询出入库dto
     * @return {@link PageInfo }<{@link OutInReceiptViewDto }>
     * @author lifuhao
     * @date 2024/06/13 11:05:55
     */
    @Override
    public PageInfo<OutInReceiptViewDto> queryOutInReceiptPage(OutInReceiptQueryDto queryOutInReceiptDto) {

        //获取查询日期区间
        if (CollUtil.isNotEmpty(queryOutInReceiptDto.getTimeList())) {
            List<String> dayDates = queryOutInReceiptDto.getTimeList();
            LocalDateTime startDateTime = LocalDateTimeUtil.convertStringToYMD(dayDates.get(0).toString()).atStartOfDay();
            LocalDateTime endDateTime = LocalDateTimeUtil.convertStringToYMD(dayDates.get(1).toString()).atStartOfDay();
            queryOutInReceiptDto.setStartCreateTime(LocalDateTimeUtil.getDayStart(startDateTime));
            queryOutInReceiptDto.setEndCreateTime(LocalDateTimeUtil.getDayEnd(endDateTime));
        }


        PageInfo<OutInReceiptViewDto> pageInfo = biz.queryOutInReceiptPage(queryOutInReceiptDto);

        if (pageInfo == null) {
            return null;
        }
        Map<String, String> warehouseMap = getWarehouseMap();
        Map<String, String> warehouseAreaMap = getWarehouseAreaMap();
        Map<String, String> warehouseLocationMap = getWarehouseLocationMap();
        for (OutInReceiptViewDto outInReceiptViewDto : pageInfo.getList()) {
            if (warehouseMap.containsKey(outInReceiptViewDto.getWarehouseId())) {
                outInReceiptViewDto.setWarehouseName(warehouseMap.get(outInReceiptViewDto.getWarehouseId()));
            }
            if (warehouseAreaMap.containsKey(outInReceiptViewDto.getWarehouseAreaId())) {
                outInReceiptViewDto.setWarehouseAreaName(warehouseAreaMap.get(outInReceiptViewDto.getWarehouseAreaId()));
            }
            if (warehouseLocationMap.containsKey(outInReceiptViewDto.getWarehouseLocationId())) {
                outInReceiptViewDto.setWarehouseLocationName(warehouseLocationMap.get(outInReceiptViewDto.getWarehouseLocationId()));
            }
        }
        return pageInfo;
    }

    public Map<String, String> getWarehouseMap() {
        Map<String, String> warehouseMap = warehouseBiz
                .queryList(new WarehouseQueryDto()).stream().collect(Collectors.toMap(Warehouse::getId, Warehouse::getWarehouseName));
        return warehouseMap;
    }

    public Map<String, String> getWarehouseAreaMap() {
        Map<String, String> warehouseAreaMap = warehouseAreaBiz
                .queryList(new WarehouseAreaQueryDto()).stream().collect(Collectors.toMap(WarehouseArea::getId, WarehouseArea::getAreaName));
        return warehouseAreaMap;
    }

    public Map<String, String> getWarehouseLocationMap() {
        Map<String, String> warehouseLocationMap = warehouseLocationBiz
                .queryList(new WarehouseLocationQueryDto()).stream().collect(Collectors.toMap(WarehouseLocation::getId, WarehouseLocation::getLocationName));
        return warehouseLocationMap;
    }

}
