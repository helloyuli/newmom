package com.cnatii.mom.pdm.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.segments.MergeSegments;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataUnitClient;
import com.cnatii.mom.common.data.dto.query.DataUnitQueryDto;
import com.cnatii.mom.common.data.dto.view.DataUnitViewDto;
import com.cnatii.mom.common.enums.pdm.StockStatus;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.pdm.dto.add.WarehouseAddDto;
import com.cnatii.mom.common.pdm.dto.modify.WarehouseModifyDto;
import com.cnatii.mom.common.pdm.dto.query.WarehouseAreaQueryDto;
import com.cnatii.mom.common.pdm.dto.query.WarehouseQueryDto;
import com.cnatii.mom.pdm.biz.WarehouseAreaBiz;
import com.cnatii.mom.pdm.biz.WarehouseBiz;
import com.cnatii.mom.pdm.entity.SampleClothingLocal;
import com.cnatii.mom.pdm.entity.Warehouse;
import com.cnatii.mom.pdm.entity.WarehouseArea;
import com.cnatii.mom.pdm.mapper.WarehouseMapper;
import com.cnatii.mom.pdm.service.WarehouseService;
import com.cnatii.mom.pdm.vo.output.WarehouseGetVo;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 仓库维护表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Service
@RequiredArgsConstructor
public class WarehouseServiceImpl implements WarehouseService {

    private final WarehouseBiz biz;
    private final WarehouseAreaBiz warehouseAreaBiz;
    private final DataUnitClient dataUnitClient;


    @Override
    public Boolean add(WarehouseAddDto addDto) {

        //统计数量
        long count = biz.totoalCount() + 1;
        //仓库编号生成
        addDto.setWarehouseCode("ATCK"+ String.format("%04d", count));

        String unitCode = addDto.getUnitCode();
        if (StrUtil.isNotBlank(unitCode)) {
            List<DataUnitViewDto> unitViewDtos = dataUnitClient.queryUnitList(
                    DataUnitQueryDto.builder().eqCode(unitCode).build()
            );
            if (CollUtil.isNotEmpty(unitViewDtos)) {
                addDto.setUnitName(unitViewDtos.get(0).getName());
            } else {
                addDto.setUnitName(null); // 明确设为空值
            }
        } else {
            addDto.setUnitName(null); // 明确处理空值情况
        }
        return biz.add(addDto);
    }

    @Override
    public Boolean delete(String id) {

        List<WarehouseArea> warehouseAreas = warehouseAreaBiz.queryList(WarehouseAreaQueryDto.builder().warehouseId(id).build());
        if (CollUtil.isNotEmpty(warehouseAreas)){
            throw new ServiceException("仓库已关联库区不可删除,库区:"+ warehouseAreas.stream().map(WarehouseArea::getAreaCode).collect(Collectors.joining(",")));
        }

        return biz.delete(id);
    }

    @Override
    public Boolean batchDelete(List<String> idList) {
        List<WarehouseArea> warehouseAreas = warehouseAreaBiz.queryList(WarehouseAreaQueryDto.builder().warehouseIdList(idList).build());
        if (CollUtil.isNotEmpty(warehouseAreas)){
            throw new ServiceException("仓库已关联库区不可删除,库区:"+ warehouseAreas.stream().map(WarehouseArea::getAreaCode).collect(Collectors.joining(",")));
        }
        return biz.removeBatchByIds(idList);
    }

    @Override
    public void exportXls(HttpServletResponse response, WarehouseQueryDto queryWarehouseDto) {
        List<Warehouse> warehouses = biz.queryList(queryWarehouseDto);
        if (CollUtil.isEmpty(warehouses)){
            throw new ServiceException("查询不到数据");
        }

        List<WarehouseGetVo> list = WarehouseMapper.INSTANCE.entityList2VoList(warehouses);

        for (WarehouseGetVo i : list) {
            i.setStatusName(i.getStatus() ? "启用" : "禁用");
        }
        ExcelUtil.exportExcel(list, "warehouse", WarehouseGetVo.class, response);

    }

    @Override
    public Boolean update(WarehouseModifyDto modifyDto) {
        if (Boolean.FALSE.equals(modifyDto.getStatus())) {
            long count = warehouseAreaBiz.count(new LambdaQueryWrapper<WarehouseArea>()
                    .eq(WarehouseArea::getWarehouseId, modifyDto.getId())
                    .eq(WarehouseArea::getStatus, Boolean.TRUE)
            );
            if (count > 0) {
                throw new ServiceException("该仓库关联了启用中的库区，不允许关闭");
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
