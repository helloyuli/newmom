package com.cnatii.mom.pdm.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataUnitClient;
import com.cnatii.mom.common.data.dto.query.DataUnitQueryDto;
import com.cnatii.mom.common.data.dto.view.DataUnitViewDto;
import com.cnatii.mom.common.enums.pdm.StockStatus;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.pdm.dto.add.WarehouseLocalAddDto;
import com.cnatii.mom.common.pdm.dto.modify.WarehouseLocalModifyDto;
import com.cnatii.mom.common.pdm.dto.query.WarehouseAreaQueryDto;
import com.cnatii.mom.common.pdm.dto.query.WarehouseLocalQueryDto;
import com.cnatii.mom.common.pdm.dto.query.WarehouseQueryDto;
import com.cnatii.mom.common.pdm.dto.view.WarehouseLocalViewDto;
import com.cnatii.mom.pdm.biz.SampleClothingLocalBiz;
import com.cnatii.mom.pdm.biz.WarehouseAreaBiz;
import com.cnatii.mom.pdm.biz.WarehouseBiz;
import com.cnatii.mom.pdm.biz.WarehouseLocalBiz;
import com.cnatii.mom.pdm.entity.SampleClothingLocal;
import com.cnatii.mom.pdm.entity.Warehouse;
import com.cnatii.mom.pdm.entity.WarehouseArea;
import com.cnatii.mom.pdm.entity.WarehouseLocal;
import com.cnatii.mom.pdm.mapper.WarehouseLocalMapper;
import com.cnatii.mom.pdm.service.WarehouseLocalService;
import com.cnatii.mom.pdm.vo.output.WarehouseLocalGetVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 库位维护表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Service
@RequiredArgsConstructor
public class WarehouseLocalServiceImpl implements WarehouseLocalService {

    private final WarehouseLocalBiz biz;
    private final WarehouseBiz warehouseBiz;
    private final WarehouseAreaBiz warehouseAreaBiz;
    private final DataUnitClient dataUnitClient;

    @Resource
    private SampleClothingLocalBiz sampleClothingLocalBiz;

    @Override
    public Boolean add(WarehouseLocalAddDto addDto) {
        //统计数量
//        long count = biz.count() + 1;
        int count = biz.totoalCount() + 1;
        //仓库编号生成
        addDto.setLocalCode("ATCK-KQ-" + String.format("%04d", count));

        String unitCode = addDto.getUnitCode();
        if (StrUtil.isNotBlank(unitCode)) {
            List<DataUnitViewDto> unitViewDtos = dataUnitClient.queryUnitList(
                    DataUnitQueryDto.builder().eqCode(unitCode).build()
            );
            if (CollUtil.isNotEmpty(unitViewDtos)) {
                addDto.setUnitName(unitViewDtos.get(0).getName());
            } else {
                addDto.setUnitName(null); // 明确设置为空或默认值
            }
        } else {
            addDto.setUnitName(null); // 明确处理空值情况
        }
        return biz.add(addDto);
    }

    @Override
    public PageInfo<WarehouseLocalViewDto> queryWarehouseLocalPage(WarehouseLocalQueryDto queryWarehouseLocalDto) {
        PageInfo<WarehouseLocalViewDto> dtoPageInfo = biz.queryWarehouseLocalPage(queryWarehouseLocalDto);
        if (dtoPageInfo == null) {
            return null;
        }

        List<WarehouseLocalViewDto> list = dtoPageInfo.getList();

        Map<String, String> warehouseMap = new HashMap<>();
        List<String> warehouseId = list.stream().map(WarehouseLocalViewDto::getWarehouseId).toList();
        List<Warehouse> warehouses = warehouseBiz.queryList(WarehouseQueryDto.builder().idList(warehouseId).build());
        if (CollUtil.isNotEmpty(warehouses)) {
            warehouseMap = warehouses.stream().collect(Collectors.toMap(Warehouse::getId, Warehouse::getWarehouseName));
        }

        Map<String, String> areaMap = new HashMap<>();
        List<String> areaId = list.stream().map(WarehouseLocalViewDto::getAreaId).toList();
        List<WarehouseArea> warehouseAreas = warehouseAreaBiz.queryList(WarehouseAreaQueryDto.builder().idList(areaId).build());
        if (CollUtil.isNotEmpty(warehouseAreas)) {
            areaMap = warehouseAreas.stream().collect(Collectors.toMap(WarehouseArea::getId, WarehouseArea::getAreaName));
        }


        Map<String, String> finalWarehouseMap = warehouseMap;
        Map<String, String> finalAreaMap = areaMap;
        list.forEach(f -> {
            f.setWarehouseName(finalWarehouseMap.get(f.getWarehouseId()));
            f.setAreaName(finalAreaMap.get(f.getAreaId()));
        });

        return dtoPageInfo;
    }

    @Override
    public void exportXls(HttpServletResponse response, WarehouseLocalQueryDto queryWarehouseLocalDto) {
        List<WarehouseLocal> warehouseLocals = biz.queryList(queryWarehouseLocalDto);
        if (CollUtil.isEmpty(warehouseLocals)) {
            throw new ServiceException("查询不到数据");
        }

        List<WarehouseLocalGetVo> list = WarehouseLocalMapper.INSTANCE.entityList2VoList(warehouseLocals);

        //仓库
        Map<String, String> warehouseMap = new HashMap<>();
        List<String> warehouseId = list.stream().map(WarehouseLocalGetVo::getWarehouseId).toList();
        List<Warehouse> warehouses = warehouseBiz.queryList(WarehouseQueryDto.builder().idList(warehouseId).build());
        if (CollUtil.isNotEmpty(warehouses)) {
            warehouseMap = warehouses.stream().collect(Collectors.toMap(Warehouse::getId, Warehouse::getWarehouseName));
        }


        Map<String, String> areaMap = new HashMap<>();
        List<String> areaId = list.stream().map(WarehouseLocalGetVo::getAreaId).toList();
        List<WarehouseArea> warehouseAreas = warehouseAreaBiz.queryList(WarehouseAreaQueryDto.builder().idList(areaId).build());
        if (CollUtil.isNotEmpty(warehouseAreas)) {
            areaMap = warehouseAreas.stream().collect(Collectors.toMap(WarehouseArea::getId, WarehouseArea::getAreaName));
        }

        for (WarehouseLocalGetVo i : list) {
            i.setStatusName(i.getStatus() ? "启用" : "禁用");
            i.setWarehouseName(warehouseMap.get(i.getWarehouseId()));
            i.setAreaName(areaMap.get(i.getAreaId()));
        }

        ExcelUtil.exportExcel(list, "warehouseLocal", WarehouseLocalGetVo.class, response);

    }

    /**
     * 根据库位id反查仓库、库区数据
     *
     * @param warehouseLocalQueryDto
     * @return
     */
    @Override
    public HashMap<String, HashMap<String, String>> queryWarehouseMap(WarehouseLocalQueryDto warehouseLocalQueryDto) {
        List<WarehouseLocal> list = biz.queryList(warehouseLocalQueryDto);


        Map<String, Warehouse> warehouseMap = new HashMap<>();
        List<String> warehouseId = list.stream().map(WarehouseLocal::getWarehouseId).toList();
        List<Warehouse> warehouses = warehouseBiz.queryList(WarehouseQueryDto.builder().idList(warehouseId).build());
        if (CollUtil.isNotEmpty(warehouses)) {
            warehouseMap = warehouses.stream().collect(Collectors.toMap(Warehouse::getId, Function.identity()));
        }

        Map<String, WarehouseArea> areaMap = new HashMap<>();
        List<String> areaId = list.stream().map(WarehouseLocal::getAreaId).toList();
        List<WarehouseArea> warehouseAreas = warehouseAreaBiz.queryList(WarehouseAreaQueryDto.builder().idList(areaId).build());
        if (CollUtil.isNotEmpty(warehouseAreas)) {
            areaMap = warehouseAreas.stream().collect(Collectors.toMap(WarehouseArea::getId, Function.identity()));
        }

        HashMap<String, HashMap<String, String>> hashMap = new HashMap<>();

        Map<String, Warehouse> finalWarehouseMap = warehouseMap;
        Map<String, WarehouseArea> finalAreaMap = areaMap;
        list.forEach(f -> {

            HashMap<String, String> map = new HashMap<>(5);

            Warehouse warehouse = finalWarehouseMap.get(f.getWarehouseId());
            WarehouseArea area = finalAreaMap.get(f.getAreaId());
            map.put("warehouseCode", warehouse.getWarehouseCode());
            map.put("warehouseName", warehouse.getWarehouseName());
            map.put("areaCode", area.getAreaCode());
            map.put("areaName", area.getAreaName());
            map.put("localName", f.getLocalName());
            map.put("localCode", f.getLocalCode());
            hashMap.put(f.getId(), map);
        });

        return hashMap;
    }

    /**
     * 仓库、库区查询 库位id
     *
     * @param warehouseLocalQueryDto
     * @return
     */
    @Override
    public List<String> queryLocalIdList(WarehouseLocalQueryDto warehouseLocalQueryDto) {
        //查询仓库
        WarehouseLocal warehouseLocalQuery = new WarehouseLocal();
        if (StrUtil.isNotBlank(warehouseLocalQueryDto.getWarehouseCode())) {
            Warehouse warehouse = warehouseBiz.queryByModel(WarehouseQueryDto.builder()
                    .id(warehouseLocalQueryDto.getWarehouseId())
                    .warehouseCode(warehouseLocalQueryDto.getWarehouseCode())
                    .build());
            if (warehouse == null) {
                return null;
            }
            warehouseLocalQuery.setWarehouseId(warehouse.getId());
        }

        //查询库区
        if (StrUtil.isNotBlank(warehouseLocalQueryDto.getAreaCode())) {
            WarehouseArea warehouseArea = warehouseAreaBiz.queryByModel(WarehouseAreaQueryDto.builder()
                    .id(warehouseLocalQueryDto.getAreaId())
                    .areaCode(warehouseLocalQueryDto.getAreaCode())
                    .build());
            if (warehouseArea == null) {
                return null;
            }
            warehouseLocalQuery.setAreaId(warehouseArea.getId());
        }

        //根据areaId查询库位
        if (StrUtil.isNotBlank(warehouseLocalQueryDto.getAreaId())) {
            warehouseLocalQuery.setAreaId(warehouseLocalQueryDto.getAreaId());
        }

        //查询库位
        List<WarehouseLocal> warehouseLocals = biz.queryList(warehouseLocalQuery);
        if (CollUtil.isEmpty(warehouseLocals)) {
            return null;
        }

        return warehouseLocals.stream().map(WarehouseLocal::getId).toList();
    }

    /**
     * 查询库位树形数据
     *
     * @return
     */
    @Override
    public Object queryTree() {

        List<Warehouse> warehouses = warehouseBiz.queryList(WarehouseQueryDto.builder().status(Boolean.TRUE).build());
        if (CollUtil.isEmpty(warehouses)) {
            throw new ServiceException("未维护仓库");
        }

        List<WarehouseArea> warehouseAreas = warehouseAreaBiz.queryList(WarehouseAreaQueryDto.builder().status(Boolean.TRUE).build());
        if (CollUtil.isEmpty(warehouseAreas)) {
            throw new ServiceException("未维护库区");
        }
        Map<String, List<WarehouseArea>> areaGroup = warehouseAreas.stream().collect(Collectors.groupingBy(WarehouseArea::getWarehouseId));


        List<WarehouseLocal> warehouseLocals = biz.queryList(WarehouseLocalQueryDto.builder().status(Boolean.TRUE).build());
        if (CollUtil.isEmpty(warehouseAreas)) {
            throw new ServiceException("未维护库位");
        }
        Map<String, List<WarehouseLocal>> localGroup = warehouseLocals.stream().collect(Collectors.groupingBy(WarehouseLocal::getAreaId));


        //仓库遍历处理
        List<ObjectNode> warehouseNodeArray = new ArrayList<>();
        warehouses.forEach(f -> {
            ObjectNode warehouseNode = JsonUtils.createJson();
            warehouseNodeArray.add(warehouseNode);
            warehouseNode.put("id", f.getId());
            warehouseNode.put("key", f.getId());
            warehouseNode.put("name", f.getWarehouseName());
            warehouseNode.put("code", f.getWarehouseCode());


            List<WarehouseArea> areaList = areaGroup.get(f.getId());
            if (CollUtil.isNotEmpty(areaList)) {
                //库区遍历处理
                List<ObjectNode> warehouseAreaNodeArray = new ArrayList<>();
                areaList.forEach(f1 -> {
                    ObjectNode warehouseAreaNode = JsonUtils.createJson();
                    warehouseAreaNodeArray.add(warehouseAreaNode);
                    warehouseAreaNode.put("id", f1.getId());
                    warehouseAreaNode.put("key", f1.getId());
                    warehouseAreaNode.put("name", f1.getAreaName());
                    warehouseAreaNode.put("code", f1.getAreaCode());

                    List<WarehouseLocal> warehouseLocalList = localGroup.get(f1.getId());
                    if (CollUtil.isNotEmpty(warehouseLocalList)) {
                        //库位遍历处理
                        List<ObjectNode> warehouseLocalNodeArray = new ArrayList<>();
                        warehouseLocalList.forEach(f2 -> {
                            ObjectNode warehouseLocalNode = JsonUtils.createJson();
                            warehouseLocalNodeArray.add(warehouseLocalNode);
                            warehouseLocalNode.put("id", f2.getId());
                            warehouseLocalNode.put("key", f2.getId());
                            warehouseLocalNode.put("name", f2.getLocalName());
                            warehouseLocalNode.put("code", f2.getLocalCode());

                        });
                        warehouseAreaNode.putPOJO("children", warehouseLocalNodeArray);
                    }
                });
                warehouseNode.putPOJO("children", warehouseAreaNodeArray);
            }
        });

        return warehouseNodeArray;
    }

    @Override
    public Boolean update(WarehouseLocalModifyDto modifyDto) {
        if (Boolean.FALSE.equals(modifyDto.getStatus())) {
            long count = sampleClothingLocalBiz.count(new LambdaQueryWrapper<SampleClothingLocal>()
                    .eq(SampleClothingLocal::getLocalCode, modifyDto.getLocalCode())
                    .in(SampleClothingLocal::getStatus, List.of(StockStatus.STOCK.getCode(), StockStatus.RETURN.getCode()))
            );
            if (count > 0) {
                throw new ServiceException("该库位有在库的样衣，不允许关闭");
            }
        }

        String unitCode = modifyDto.getUnitCode();
        if (StrUtil.isNotBlank(unitCode)) {
            List<DataUnitViewDto> unitViewDtos = dataUnitClient.queryUnitList(
                    DataUnitQueryDto.builder().eqCode(unitCode).build()
            );
            if (CollUtil.isNotEmpty(unitViewDtos)) {
                modifyDto.setUnitName(unitViewDtos.get(0).getName());
            } else {
                modifyDto.setUnitName(null); // 明确设为空值
            }
        } else {
            modifyDto.setUnitName(null); // 明确处理空值情况
        }

        return biz.update(modifyDto);
    }


}
