package com.cnatii.mom.wms.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.data.ScanCodeType;
import com.cnatii.mom.common.enums.wms.WarehouseAreaStatus;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.wms.dto.add.WarehouseAreaAddDto;
import com.cnatii.mom.common.wms.dto.modify.WarehouseAreaModifyDto;
import com.cnatii.mom.common.wms.dto.query.WarehouseAreaQueryDto;
import com.cnatii.mom.common.wms.dto.query.WarehouseLocationQueryDto;
import com.cnatii.mom.common.wms.dto.query.WarehouseQueryDto;
import com.cnatii.mom.common.wms.dto.view.WarehouseAreaViewDto;
import com.cnatii.mom.wms.biz.WarehouseAreaBiz;
import com.cnatii.mom.wms.biz.WarehouseBiz;
import com.cnatii.mom.wms.biz.WarehouseLocationBiz;
import com.cnatii.mom.wms.entity.Warehouse;
import com.cnatii.mom.wms.entity.WarehouseArea;
import com.cnatii.mom.wms.entity.WarehouseLocation;
import com.cnatii.mom.wms.service.WarehouseAreaService;
import com.cnatii.mom.wms.vo.output.WarehouseAreaExportVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * WMS仓储库区表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-04-10
 */
@Service
public class WarehouseAreaServiceImpl implements WarehouseAreaService {

    @Resource
    private WarehouseAreaBiz biz;

    @Resource
    private WarehouseBiz warehouseBiz;

    @Resource
    private WarehouseLocationBiz warehouseLocationBiz;

    // 库位编码标识
    String WAREHOUSE_AREA_CODE = "ATKQ";

    /**
     *  生成WMS仓储库区表vo
     * @param addDto
     * @return
     */
    @Override
    public Boolean add(WarehouseAreaAddDto addDto) {

        //数据校验
        List<WarehouseArea> warehouseAreasName = biz.queryList(WarehouseAreaQueryDto
                .builder()
                .eqAreaName(addDto.getAreaName())
                .build());

        if (CollUtil.isNotEmpty(warehouseAreasName)){
            throw new ServiceException("该库区名称已存在");
        }


        // 获取系统自动生成的最大库区编码
        String code = biz.selectMaxAreaCode();

        if (!Objects.isNull(code) && code.contains(WAREHOUSE_AREA_CODE)){
            Integer intsize = Integer.valueOf(code.split(WAREHOUSE_AREA_CODE)[1]);

            // 系统自动生成仓储编码
            addDto.setAreaCode(generateWarehouseCode(intsize));
        }else {
            // 系统自动生成仓储编码
            addDto.setAreaCode(generateWarehouseCode(0));
        }
        addDto.setTenantId(TenantEnum.CHANGTING.getCode());

        return biz.add(addDto);
    }

    /**
     *  查询WMS仓储库区表 分页
     * @param queryWarehouseAreaDto
     * @return
     */
    @Override
    public PageInfo<WarehouseAreaViewDto> queryWarehouseAreaPage(WarehouseAreaQueryDto queryWarehouseAreaDto) {

        PageInfo<WarehouseAreaViewDto> warehouseAreaViewDtoPageInfo = biz.queryWarehouseAreaPage(queryWarehouseAreaDto);

        if (warehouseAreaViewDtoPageInfo == null){
            return null;

        }

        // 查询仓库信息表
        List<Warehouse> warehouses = warehouseBiz.queryList(new WarehouseQueryDto());

        Map<String, String> warehouseNameMap = warehouses
                .stream()
                .collect(Collectors.toMap(warehouse -> warehouse.getId(), warehouse -> warehouse.getWarehouseName()));


        // 库区类型name转换
        for (WarehouseAreaViewDto warehouseAreaViewDto : warehouseAreaViewDtoPageInfo.getList()) {
            warehouseAreaViewDto.setAreaTypeName(WarehouseAreaStatus.getNameByCode(warehouseAreaViewDto.getAreaType()));

            if (warehouseNameMap.containsKey(warehouseAreaViewDto.getWarehouseId())){
                warehouseAreaViewDto.setWarehouseName(warehouseNameMap.get(warehouseAreaViewDto.getWarehouseId()));
                warehouseAreaViewDto.setQrCode(ScanCodeType.KQ.getCode()+warehouseAreaViewDto.getId());
            }

        }

        return warehouseAreaViewDtoPageInfo;
    }

    /**
     *  库区信息导出
     * @param queryVo2Dto
     * @param response
     */
    @Override
    public void export(WarehouseAreaQueryDto queryVo2Dto, HttpServletResponse response) {
        List<WarehouseArea> entityList = biz.queryList(queryVo2Dto);
        if (CollUtil.isEmpty(entityList)) {
            throw new CheckedException("无数据导出");
        }
        // 查询仓库信息表
        List<Warehouse> warehouses = warehouseBiz.queryList(new WarehouseQueryDto());

        Map<String, String> warehouseNameMap = warehouses
                .stream()
                .collect(Collectors.toMap(warehouse -> warehouse.getId(), warehouse -> warehouse.getWarehouseName()));

        List<WarehouseAreaExportVo> list = new ArrayList<>();
        // 封装要导出的数据
        for (WarehouseArea warehouseArea : entityList) {

            WarehouseAreaExportVo warehouseAreaExportVo = WarehouseAreaExportVo
                    .builder()
                    .areaCode(warehouseArea.getAreaCode())
                    .areaName(warehouseArea.getAreaName())
                    .areaTypeName(WarehouseAreaStatus.getNameByCode(warehouseArea.getAreaType()))
                    .warehouseName(warehouseNameMap.get(warehouseArea.getWarehouseId()))
                    .areaStatusName(warehouseArea.getAreaStatus()?"启用":"禁用")
                    .remarks(warehouseArea.getRemarks())
                    .createTime(warehouseArea.getCreateTime())
                    .createName(warehouseArea.getCreateName())
                    .updateTime(warehouseArea.getUpdateTime())
                    .updateName(warehouseArea.getUpdateName())
                    .build();

            list.add(warehouseAreaExportVo);

        }

        //导出数据
        ExcelUtil.exportExcel(list, "库区信息导出", WarehouseAreaExportVo.class, response);

    }

    /**
     * 批量删除库区信息
     *
     * @param idList
     * @param userId
     * @return
     */
    @Override
    public Boolean removeBatchByIds(List<String> idList, String userId) {

        // 校验是否存在库位
        List<WarehouseLocation> warehouseLocations = warehouseLocationBiz.queryList(WarehouseLocationQueryDto.builder().areaIdList(idList).build());

        Map<String, String> areaName = biz.queryList(new WarehouseAreaQueryDto())
                .stream()
                .collect(Collectors.toMap(WarehouseArea::getId, WarehouseArea::getAreaName));

        List<String> areaNameList = warehouseLocations.stream().map(warehouseLocation -> areaName.get(warehouseLocation.getAreaId())).distinct().collect(Collectors.toList());

        if (CollUtil.isNotEmpty(warehouseLocations)){

            throw new ServiceException("当前勾选的库区名称:"+ CommonStringUtils.join(areaNameList,",")+"存在库位 无法删除");
        }

        boolean flag = biz.update(new UpdateWrapper<WarehouseArea>().lambda().set(WarehouseArea::getDelFlag, 1).set(WarehouseArea::getUpdater, userId)
                .set(WarehouseArea::getUpdateTime, LocalDateTime.now())
                .in(WarehouseArea::getId, idList));
        if (!flag) {
            return false;
        }
        return true;

    }

    /**
     * 删除库区信息
     *
     * @param id
     * @param userId
     * @return
     */
    @Override
    public Boolean delete(String id, String userId) {
        // 校验是否存在库区
        List<WarehouseLocation> warehouseLocations = warehouseLocationBiz.queryList(WarehouseLocationQueryDto.builder().eqAreaId(id).build());

        WarehouseArea warehouseArea = biz.queryById(id);

        if (CollUtil.isNotEmpty(warehouseLocations)){

            throw new ServiceException("当前勾选的仓库名称:"+ warehouseArea.getAreaName()+"存在库位 无法删除");
        }
        boolean flag = biz.update(new UpdateWrapper<WarehouseArea>().lambda().set(WarehouseArea::getDelFlag, 1).set(WarehouseArea::getUpdater, userId)
                .set(WarehouseArea::getUpdateTime, LocalDateTime.now())
                .eq(WarehouseArea::getId, id));
        if (!flag) {
            return false;
        }
        return true;
    }

    @Override
    public Boolean update(WarehouseAreaModifyDto modifyDto) {
        //数据校验
        List<WarehouseArea> warehouseAreasName = biz.queryList(WarehouseAreaQueryDto
                .builder()
                .eqAreaName(modifyDto.getAreaName())
                .build())
                .stream()
                .filter(warehouseArea -> !warehouseArea.getId().equals(modifyDto.getId())).collect(Collectors.toList());

        if (CollUtil.isNotEmpty(warehouseAreasName)){
            throw new ServiceException("该库区名称已存在");
        }

        return biz.update(modifyDto);
    }

    /**
     *  查询库区信息
     *
     * @param queryWarehouseAreaDto 查询参数
     * @return {@link List }<{@link WarehouseArea }>
     */
    @Override
    public List<WarehouseArea> queryAreaList(WarehouseAreaQueryDto queryWarehouseAreaDto) {
        if (StrUtil.isNotBlank(queryWarehouseAreaDto.getWarehouseName())) {
            List<Warehouse> warehouseList = warehouseBiz.queryList(WarehouseQueryDto.builder().warehouseName(queryWarehouseAreaDto.getWarehouseName()).build());
            if (CollUtil.isNotEmpty(warehouseList)) {
                List<String> warehouseIdList = warehouseList.stream().map(Warehouse::getId).toList();
                queryWarehouseAreaDto.setWarehouseIdList(warehouseIdList);
            }
        }
        return biz.queryList(queryWarehouseAreaDto);
    }


    /**
     *  系统自动生成仓库编码，（规则：ATCK+四位流水号，例如，ATCK0001）
     * @return
     */
    public String generateWarehouseCode(int currentSerialNumber) {
        // 初始化流水号为 1
        int serialNumber = currentSerialNumber+1;
        return WAREHOUSE_AREA_CODE + String.format("%04d", serialNumber);  // 根据规则生成仓库编码
    }

}
