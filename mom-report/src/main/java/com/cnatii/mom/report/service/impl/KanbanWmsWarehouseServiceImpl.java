package com.cnatii.mom.report.service.impl;


import cn.hutool.core.collection.CollUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.wms.client.InReceiptClient;
import com.cnatii.mom.common.wms.client.OutReceiptClient;
import com.cnatii.mom.common.wms.client.WarehouseLocationClient;
import com.cnatii.mom.common.wms.dto.query.InReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.query.OutReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.query.WarehouseLocationQueryDto;
import com.cnatii.mom.common.wms.dto.view.InReceiptViewDto;
import com.cnatii.mom.common.wms.dto.view.OutReceiptViewDto;
import com.cnatii.mom.common.wms.dto.view.WarehouseLocationViewDto;
import com.cnatii.mom.report.service.KanbanWmsWarehouseService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


/**
 * <p>
 *  仓库看板
 * </p>
 *
 * @author hcy
 * @since 2024-09-06
 */
@Service
@RequiredArgsConstructor
public class KanbanWmsWarehouseServiceImpl implements KanbanWmsWarehouseService {

    @Resource
    private InReceiptClient inReceiptClient;

    @Resource
    private OutReceiptClient outReceiptClient;

    @Resource
    private WarehouseLocationClient warehouseLocationClient;


    /**
     * 查询仓库统计
     * @return
     */
    @Override
    public JSONObject queryWarehouseStatistics() {

        //返回
        JSONObject result = new JSONObject();

        //库内总数量 = 已入库数量
        List<InReceiptViewDto> inReceiptViewDtos = inReceiptClient.queryList(InReceiptQueryDto.builder().inStatus(BooleanEnum.YES.getIntCode()).eqTenantId(TenantEnum.CHANGTING.getCode()).sortStatus(Boolean.FALSE).selectColumns(List.of("sum(in_quantity) as in_quantity")).build());
        if (CollUtil.isNotEmpty(inReceiptViewDtos) && inReceiptViewDtos.stream().anyMatch(Objects::nonNull)){
            result.put("totalInQuantity",inReceiptViewDtos.get(0).getInQuantity().intValue());
        }else {
            result.put("totalInQuantity",0);
        }
        //有货库位 = 已入库关联库位
        int idleLocationNum = 0;
        int useLocationNum = 0;
        List<InReceiptViewDto> locationList = inReceiptClient.queryList(InReceiptQueryDto.builder().inStatus(BooleanEnum.YES.getIntCode()).eqTenantId(TenantEnum.CHANGTING.getCode()).sortStatus(Boolean.FALSE).selectColumns(List.of("DISTINCT location_id")).build());
        if (CollUtil.isNotEmpty(locationList) && locationList.stream().anyMatch(Objects::nonNull)){
            List<String> locationIdList = locationList.stream().filter(Objects::nonNull).map(InReceiptViewDto::getLocationId).distinct().toList();
            useLocationNum = locationIdList.size();
            List<WarehouseLocationViewDto> warehouseLocationViewDtos = warehouseLocationClient.queryList(WarehouseLocationQueryDto.builder().eqTenantId(TenantEnum.CHANGTING.getCode()).notIdList(locationIdList).build());

            //闲置库位
            if (CollUtil.isNotEmpty(warehouseLocationViewDtos)){
                idleLocationNum = warehouseLocationViewDtos.size();
            }
        }else {
            List<WarehouseLocationViewDto> warehouseLocationViewDtos = warehouseLocationClient.queryList(WarehouseLocationQueryDto.builder().eqTenantId(TenantEnum.CHANGTING.getCode()).build());
            if (CollUtil.isNotEmpty(warehouseLocationViewDtos)){
                idleLocationNum = warehouseLocationViewDtos.size();
            }
        }
        //空闲库位 = 去除已入库关联库位
        result.put("idleLocationNum",idleLocationNum);
        //已使用库位数量
        result.put("useLocationNum",useLocationNum);



        //待入库任务数
        List<InReceiptViewDto> waitInReceiptViewDtos = inReceiptClient.queryList(InReceiptQueryDto.builder().eqTenantId(TenantEnum.CHANGTING.getCode()).inStatus(BooleanEnum.NO.getIntCode()).sortStatus(Boolean.FALSE).selectColumns(List.of("count(id) as in_quantity")).build());
        if (CollUtil.isNotEmpty(waitInReceiptViewDtos) && waitInReceiptViewDtos.stream().anyMatch(Objects::nonNull)){
            result.put("waitInQuantity",waitInReceiptViewDtos.get(0).getInQuantity().intValue());
        }else {
            result.put("waitInQuantity",0);
        }



        //待出库任务数
        List<OutReceiptViewDto> outReceiptViewDtos = outReceiptClient.queryList(OutReceiptQueryDto.builder().eqTenantId(TenantEnum.CHANGTING.getCode()).outStatus(Boolean.FALSE).sortStatus(Boolean.FALSE).selectColumns(List.of("count(id) as out_quantity")).build());
        if (CollUtil.isNotEmpty(outReceiptViewDtos) && outReceiptViewDtos.stream().anyMatch(Objects::nonNull)){
            result.put("waitOutQuantity",outReceiptViewDtos.get(0).getOutQuantity().intValue());
        }else {
            result.put("waitOutQuantity",0);
        }


        return result;
    }

    /**
     * 查询待入库列表
     * @return
     */
    @Override
    public JSONArray queryWaitInputList() {
        //查询最新的数据即可，看板展示不了那么多数据
        PageInfo<InReceiptViewDto> dtoPageInfo = inReceiptClient.queryInReceiptPage(InReceiptQueryDto.builder().index(1).size(30).eqTenantId(TenantEnum.CHANGTING.getCode()).inStatus(BooleanEnum.NO.getIntCode()).build());
        if (dtoPageInfo == null){
            return new JSONArray();
        }

        JSONArray returnArray = new JSONArray();
        dtoPageInfo.getList().forEach(item -> {
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("materialCode",item.getMaterialCode());
            jsonObject.put("materialName",item.getMaterialName());
            jsonObject.put("materialType",item.getMaterialType());
            jsonObject.put("customer",item.getCustomer());
            jsonObject.put("inQuantity",item.getInQuantity());
            returnArray.add(jsonObject);
        });

        return returnArray;

    }

    /**
     * 查询待出库列表
     * @return
     */
    @Override
    public JSONArray queryWaitOutList() {
        //查询最新的数据即可，看板展示不了那么多数据
        PageInfo<OutReceiptViewDto> dtoPageInfo = outReceiptClient.queryOutReceiptPage(OutReceiptQueryDto.builder().index(1).size(30).eqTenantId(TenantEnum.CHANGTING.getCode()).outStatus(Boolean.FALSE).build());
        if (dtoPageInfo == null){
            return new JSONArray();
        }


        JSONArray returnArray = new JSONArray();
        dtoPageInfo.getList().forEach(item -> {
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("materialCode",item.getMaterialCode());
            jsonObject.put("materialName",item.getMaterialName());
//            jsonObject.put("materialType",);
            jsonObject.put("stockQuantity",item.getStockQuantity());
            jsonObject.put("spareQuantity",item.getSpareQuantity());
            jsonObject.put("outQuantity",item.getOutQuantity());
            jsonObject.put("pickingTime",item.getPickingTime());

            returnArray.add(jsonObject);
        });

        return returnArray;
    }
}
