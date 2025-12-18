package com.cnatii.mom.pdm.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSON;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataUnitClient;
import com.cnatii.mom.common.data.dto.query.DataUnitQueryDto;
import com.cnatii.mom.common.data.dto.view.DataUnitViewDto;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.pdm.dto.add.WarehouseAreaAddDto;
import com.cnatii.mom.common.pdm.dto.query.WarehouseAreaQueryDto;
import com.cnatii.mom.common.pdm.dto.query.WarehouseLocalQueryDto;
import com.cnatii.mom.common.pdm.dto.query.WarehouseQueryDto;
import com.cnatii.mom.common.pdm.dto.view.WarehouseAreaViewDto;
import com.cnatii.mom.pdm.biz.WarehouseAreaBiz;
import com.cnatii.mom.pdm.biz.WarehouseBiz;
import com.cnatii.mom.pdm.biz.WarehouseLocalBiz;
import com.cnatii.mom.pdm.entity.Warehouse;
import com.cnatii.mom.pdm.entity.WarehouseArea;
import com.cnatii.mom.pdm.entity.WarehouseLocal;
import com.cnatii.mom.pdm.mapper.WarehouseAreaMapper;
import com.cnatii.mom.pdm.mapper.WarehouseMapper;
import com.cnatii.mom.pdm.service.WarehouseAreaService;
import com.cnatii.mom.pdm.vo.output.WarehouseAreaGetVo;
import com.cnatii.mom.pdm.vo.output.WarehouseGetVo;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 库区维护表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Service
@RequiredArgsConstructor
public class WarehouseAreaServiceImpl implements WarehouseAreaService {

    private final WarehouseAreaBiz biz;
    private final WarehouseBiz warehouseBiz;
    private final WarehouseLocalBiz warehouseLocalBiz;


    @Override
    public Boolean add(WarehouseAreaAddDto addDto) {
        //统计数量
        int count = biz.totoalCount() + 1;
        //仓库编号生成
        addDto.setAreaCode("KQ"+ String.format("%04d", count));
        Warehouse warehouse = warehouseBiz.queryById(addDto.getWarehouseId());
        if (ObjectUtil.isNotEmpty(warehouse)){
            addDto.setWarehouseCode(warehouse.getWarehouseName());
        }

        return biz.add(addDto);
    }


    @Override
    public PageInfo<WarehouseAreaViewDto> queryWarehouseAreaPage(WarehouseAreaQueryDto queryWarehouseAreaDto) {

        PageInfo<WarehouseAreaViewDto> dtoPageInfo = biz.queryWarehouseAreaPage(queryWarehouseAreaDto);
        if (dtoPageInfo == null){
            return null;
        }

        List<WarehouseAreaViewDto> list = dtoPageInfo.getList();

        Map<String, String> warehouseMap = new HashMap<>();
        List<String> warehouseId = list.stream().map(WarehouseAreaViewDto::getWarehouseId).toList();
        List<Warehouse> warehouses = warehouseBiz.queryList(WarehouseQueryDto.builder().idList(warehouseId).build());
        if (CollUtil.isNotEmpty(warehouses)){
            warehouseMap = warehouses.stream().collect(Collectors.toMap(Warehouse::getId, Warehouse::getWarehouseName));
        }

        Map<String, String> finalWarehouseMap = warehouseMap;
        list.forEach(f -> {
            f.setWarehouseName(finalWarehouseMap.get(f.getWarehouseId()));
            if (f.getAreaType() != null){
                f.setAreaTypeName(f.getAreaType().equals(BooleanEnum.NO.getCode()) ? "备料区" : "拣货区");
            }
        });

        return dtoPageInfo;
    }

    @Override
    public Boolean delete(String id) {

        List<WarehouseLocal> warehouseLocals = warehouseLocalBiz.queryList(WarehouseLocalQueryDto.builder().areaId(id).build());
        if (CollUtil.isNotEmpty(warehouseLocals)){
            throw new ServiceException("库区已关联库位不可删除,库位:"+ warehouseLocals.stream().map(WarehouseLocal::getLocalCode).collect(Collectors.joining(",")));
        }

        return biz.delete(id);
    }


    @Override
    public Boolean batchDelete(List<String> idList) {
        List<WarehouseLocal> warehouseLocals = warehouseLocalBiz.queryList(WarehouseLocalQueryDto.builder().areaIdList(idList).build());
        if (CollUtil.isNotEmpty(warehouseLocals)){
            throw new ServiceException("库区已关联库位不可删除,库区:"+ warehouseLocals.stream().map(WarehouseLocal::getLocalCode).collect(Collectors.joining(",")));
        }
        return biz.removeBatchByIds(idList);
    }

    @Override
    public void exportXls(HttpServletResponse response, WarehouseAreaQueryDto queryWarehouseAreaDto) {
        List<WarehouseArea> warehouseAreas = biz.queryList(queryWarehouseAreaDto);
        if (CollUtil.isEmpty(warehouseAreas)){
            throw new ServiceException("查询不到数据");
        }

        List<WarehouseAreaGetVo> list = WarehouseAreaMapper.INSTANCE.entityList2VoList(warehouseAreas);

        //仓库
        Map<String, String> warehouseMap = new HashMap<>();
        List<String> warehouseId = list.stream().map(WarehouseAreaGetVo::getWarehouseId).toList();
        List<Warehouse> warehouses = warehouseBiz.queryList(WarehouseQueryDto.builder().idList(warehouseId).build());
        if (CollUtil.isNotEmpty(warehouses)){
            warehouseMap = warehouses.stream().collect(Collectors.toMap(Warehouse::getId, Warehouse::getWarehouseName));
        }


        for (WarehouseAreaGetVo i : list) {
            i.setStatusName(i.getStatus() ? "启用" : "禁用");
            i.setWarehouseName(warehouseMap.get(i.getWarehouseId()));
        }

        ExcelUtil.exportExcel(list, "warehouseAre", WarehouseAreaGetVo.class, response);

    }
}
