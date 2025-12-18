package com.cnatii.mom.wms.service.impl;


import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.data.ScanCodeType;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.wms.dto.add.WarehouseLocationAddDto;
import com.cnatii.mom.common.wms.dto.modify.WarehouseLocationModifyDto;
import com.cnatii.mom.common.wms.dto.query.WarehouseAreaQueryDto;
import com.cnatii.mom.common.wms.dto.query.WarehouseLocationQueryDto;
import com.cnatii.mom.common.wms.dto.query.WarehouseQueryDto;
import com.cnatii.mom.common.wms.dto.view.WarehouseLocationViewDto;
import com.cnatii.mom.wms.biz.WarehouseAreaBiz;
import com.cnatii.mom.wms.biz.WarehouseBiz;
import com.cnatii.mom.wms.biz.WarehouseLocationBiz;
import com.cnatii.mom.wms.entity.Warehouse;
import com.cnatii.mom.wms.entity.WarehouseArea;
import com.cnatii.mom.wms.entity.WarehouseLocation;
import com.cnatii.mom.wms.mapper.WarehouseLocationMapper;
import com.cnatii.mom.wms.service.WarehouseLocationService;
import com.cnatii.mom.wms.vo.input.EasyPoiWarehouseLocationVo;
import com.cnatii.mom.wms.vo.output.WarehouseLocationExportVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

import static com.cnatii.mom.common.mybatis.core.mapper.BaseMapperPlus.log;

/**
 * <p>
 * WMS仓储库位表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-04-10
 */
@Service
public class WarehouseLocationServiceImpl implements WarehouseLocationService {

    @Resource
    private WarehouseBiz warehouseBiz;

    @Resource
    private WarehouseAreaBiz warehouseAreaBiz;

    @Resource
    private WarehouseLocationBiz biz;

    // 库位编码标识
    String WAREHOUSE_CODE = "ATCK-KQ";

    /**
     * 分页查询WMS仓储库位表列表
     *
     * @param queryWarehouseLocationDto
     * @return
     */
    @Override
    public PageInfo<WarehouseLocationViewDto> queryWarehouseLocationPage(WarehouseLocationQueryDto queryWarehouseLocationDto) {

        PageInfo<WarehouseLocationViewDto> warehouseLocationViewDtoPageInfo = biz.queryWarehouseLocationPage(queryWarehouseLocationDto.setDelFlag(false));

        if (warehouseLocationViewDtoPageInfo == null) {
            return null;
        }

        // 查询仓库信息表
        List<Warehouse> warehouses = warehouseBiz.queryList(new WarehouseQueryDto());

        Map<String, String> warehouseNameMap = warehouses
                .stream()
                .collect(Collectors.toMap(warehouse -> warehouse.getId(), warehouse -> warehouse.getWarehouseName()));

        // 查询库区信息表
        List<WarehouseArea> warehouseAreas = warehouseAreaBiz.queryList(new WarehouseAreaQueryDto());

        Map<String, String> warehouseAreaNameMap = warehouseAreas
                .stream()
                .collect(Collectors.toMap(warehouseArea -> warehouseArea.getId(), warehouseArea -> warehouseArea.getAreaName()));


        for (WarehouseLocationViewDto warehouseLocationViewDto : warehouseLocationViewDtoPageInfo.getList()) {
            if (warehouseNameMap.containsKey(warehouseLocationViewDto.getWarehouseId())) {
                warehouseLocationViewDto.setWarehouseName(warehouseNameMap.get(warehouseLocationViewDto.getWarehouseId()));
            }
            if (warehouseAreaNameMap.containsKey(warehouseLocationViewDto.getAreaId())) {
                warehouseLocationViewDto.setAreaName(warehouseAreaNameMap.get(warehouseLocationViewDto.getAreaId()));
            }
            warehouseLocationViewDto.setQrCode(ScanCodeType.KW.getCode()+warehouseLocationViewDto.getId());
        }

        return warehouseLocationViewDtoPageInfo;
    }

    /**
     * 生成WMS仓储库位表
     *
     * @param addDto
     * @return
     */
    @Override
    public Boolean add(WarehouseLocationAddDto addDto) {

        //数据校验
        List<WarehouseLocation> warehouseLocationsName = biz.queryList(WarehouseLocationQueryDto
                .builder()
                .eqLocationName(addDto.getLocationName())
                .build());

        if (CollUtil.isNotEmpty(warehouseLocationsName)){
            throw new ServiceException("该库位名称已存在");
        }
        WarehouseArea warehouseArea = warehouseAreaBiz
                .queryById(addDto.getAreaId());

        if (!Objects.equals(warehouseArea.getWarehouseId(), addDto.getWarehouseId())){
            throw new ServiceException("库区和仓库不匹配");
        }

        if (addDto.getMaxStock()!= null && addDto.getMinStock() !=null && addDto.getMaxStock().compareTo(addDto.getMinStock())<0){
            throw new ServiceException("最小库存不能大于最大库存");
        }

//        Warehouse warehouse = warehouseBiz.queryById(addDto.getWarehouseId());
//        List<WarehouseLocation> warehouseLocations = biz.queryList(WarehouseLocationQueryDto.builder().eqWarehouseId(warehouse.getId()).build());
//        if (CollUtil.isNotEmpty(warehouseLocations)){
//            BigDecimal minSum = warehouseLocations.stream()
//                    .filter(w -> w.getMinStock() != null)
//                    .map(WarehouseLocation::getMinStock)
//                    .reduce(BigDecimal.ZERO, BigDecimal::add);
//
//            BigDecimal maxSum = warehouseLocations.stream()
//                    .filter(w -> w.getMaxStock() != null)
//                    .map(WarehouseLocation::getMaxStock)
//                    .reduce(BigDecimal.ZERO, BigDecimal::add);
//
////            if (addDto.getMinStock()!=null && addDto.getMinStock().add(minSum).compareTo(warehouse.getWarehouseSum())){
////
////            }
//        }


        // 获取系统自动生成的最大库位编码
        String code = biz.selectMaxLoactionCode();

        if (!Objects.isNull(code) && code.contains(WAREHOUSE_CODE)){
            Integer intsize = Integer.valueOf(code.split(WAREHOUSE_CODE)[1]);

            // 系统自动生成仓储编码
            addDto.setLocationCode(generateWarehouseCode(intsize));
        }else {
            // 系统自动生成仓储编码
            addDto.setLocationCode(generateWarehouseCode(0));
        }
        addDto.setTenantId(TenantEnum.CHANGTING.getCode());

        return biz.add(addDto);

    }

    /**
     *  库位信息导出
     * @param queryVo2Dto
     * @param response
     */
    @Override
    public void export(WarehouseLocationQueryDto queryVo2Dto, HttpServletResponse response) {

        List<WarehouseLocation> entityList = biz.queryList(queryVo2Dto);
        if (CollUtil.isEmpty(entityList)) {
            throw new CheckedException("无数据导出");
        }
        // 查询仓库信息表
        List<Warehouse> warehouses = warehouseBiz.queryList(new WarehouseQueryDto());

        Map<String, String> warehouseNameMap = warehouses
                .stream()
                .collect(Collectors.toMap(warehouse -> warehouse.getId(), warehouse -> warehouse.getWarehouseName()));

        // 查询库区信息表
        List<WarehouseArea> warehouseAreas = warehouseAreaBiz.queryList(new WarehouseAreaQueryDto());

        Map<String, String> warehouseAreaNameMap = warehouseAreas
                .stream()
                .collect(Collectors.toMap(warehouseArea -> warehouseArea.getId(), warehouseArea -> warehouseArea.getAreaName()));

        List<WarehouseLocationExportVo> list = new ArrayList<>();
        // 封装要导出的数据
        for (WarehouseLocation warehouseLocation : entityList) {

            WarehouseLocationExportVo warehouseAreaExportVo = WarehouseLocationExportVo
                    .builder()
                    .locationCode(warehouseLocation.getLocationCode())
                    .locationName(warehouseLocation.getLocationName())
                    .areaName(warehouseAreaNameMap.get(warehouseLocation.getAreaId()))
                    .warehouseName(warehouseNameMap.get(warehouseLocation.getWarehouseId()))
                    .minStock(warehouseLocation.getMinStock())
                    .maxStock(warehouseLocation.getMaxStock())
                    .locationUnit(warehouseLocation.getLocationUnit())
                    .locationStatus(warehouseLocation.getLocationStatus()?"启用":"禁用")
                    .remarks(warehouseLocation.getRemarks())
                    .createTime(warehouseLocation.getCreateTime())
                    .createName(warehouseLocation.getCreateName())
                    .updateTime(warehouseLocation.getUpdateTime())
                    .updateName(warehouseLocation.getUpdateName())
                    .build();

            list.add(warehouseAreaExportVo);

        }

        //导出数据
        ExcelUtil.exportExcel(list, "库位信息导出", WarehouseLocationExportVo.class, response);

    }

    /**
     *  库位信息通过excel批量导入
     * @param file
     * @return
     */
    @Override
    public RestResult<String> importExcel(MultipartFile file) {
        InputStream fileStream;

        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new ServiceException("文件损坏，无法导入");
        }
        ImportParams params = new ImportParams();
        List<EasyPoiWarehouseLocationVo> importList;
        try {
            importList = ExcelImportUtil.importExcel(fileStream, EasyPoiWarehouseLocationVo.class, params);
        } catch (Exception e) {
            log.error("库位导入失败：" + e.getMessage());
            return RestResult.fail("导入Excel出错");
        }
        importList.remove(0);
        saveImportData(importList);
        return RestResult.success("导入成功");
    }

    /**
     *  删除库位信息
     * @param id
     * @param userId
     * @return
     */
    @Override
    public Boolean delete(String id, String userId) {
        boolean flag = biz.update(new UpdateWrapper<WarehouseLocation>().lambda().set(WarehouseLocation::getDelFlag, 1).set(WarehouseLocation::getUpdater, userId)
                .set(WarehouseLocation::getUpdateTime, LocalDateTime.now())
                .eq(WarehouseLocation::getId, id));
        if (!flag) {
            return false;
        }
        return true;
    }

    /**
     * 批量删除库位信息
     *
     * @param idList
     * @param userId
     * @return
     */
    @Override
    public Boolean removeBatchByIds(List idList, String userId) {
        boolean flag = biz.update(new UpdateWrapper<WarehouseLocation>().lambda().set(WarehouseLocation::getDelFlag, 1).set(WarehouseLocation::getUpdater, userId)
                .set(WarehouseLocation::getUpdateTime, LocalDateTime.now())
                .in(WarehouseLocation::getId, idList));
        if (!flag) {
            return false;
        }
        return true;
    }

    /**
     * 修改WMS仓储库位表
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean update(WarehouseLocationModifyDto modifyDto) {

        if (modifyDto.getMaxStock()!= null && modifyDto.getMinStock() !=null && modifyDto.getMaxStock().compareTo(modifyDto.getMinStock())<0){
            throw new ServiceException("最小库存不能大于最大库存");
        }

        //数据校验
        List<WarehouseLocation> warehouseLocationsName = biz.queryList(WarehouseLocationQueryDto
                .builder()
                .eqLocationName(modifyDto.getLocationName())
                .build())
                .stream()
                .filter(warehouseLocation -> !warehouseLocation.getId().equals(modifyDto.getId())).collect(Collectors.toList());

        if (CollUtil.isNotEmpty(warehouseLocationsName)){
            throw new ServiceException("该库位名称已存在");
        }

        return biz.update(modifyDto);
    }

    /**
     * 扫描码查询仓库
     *
     * @param queryWarehouseLocationDto 查询仓库位置dto
     * @return {@link List }<{@link WarehouseLocationViewDto }>
     * @author lifuhao
     * @date 2024/07/22 19:39:27
     */
    @Override
    public List<WarehouseLocationViewDto> scanCodeQueryWarehouse(WarehouseLocationQueryDto queryWarehouseLocationDto) {
        if (StrUtil.isEmpty(queryWarehouseLocationDto.getQrCode())){
            throw new ServiceException("请核对，无法扫码");
        }

        WarehouseLocationViewDto warehouseLocationViewDto = new WarehouseLocationViewDto();
        WarehouseLocation warehouseLocation = biz.queryById(queryWarehouseLocationDto.getQrCode());
        WarehouseArea warehouseArea = warehouseAreaBiz.queryById(queryWarehouseLocationDto.getQrCode());
        Warehouse warehouse = warehouseBiz.queryById(queryWarehouseLocationDto.getQrCode());
        if (warehouseLocation != null){
            // 扫码的是库位
            warehouseLocationViewDto = WarehouseLocationMapper.INSTANCE.entity2ViewDto(warehouseLocation);
            warehouseArea = warehouseAreaBiz.queryById(warehouseLocation.getAreaId());
            if(warehouseArea!= null){
                warehouseLocationViewDto.setAreaName(warehouseArea.getAreaName());
                warehouse = warehouseBiz.queryById(warehouseArea.getWarehouseId());
                if (warehouse!= null){
                    warehouseLocationViewDto.setWarehouseName(warehouse.getWarehouseName());
                }
            }
            return Arrays.asList(warehouseLocationViewDto);
        }
        if (warehouseArea != null){
            // 扫码的是库区
            warehouseLocationViewDto.setAreaName(warehouseArea.getAreaName());
            warehouseLocationViewDto.setAreaId(warehouseArea.getId());
            warehouse = warehouseBiz.queryById(warehouseArea.getWarehouseId());
            if (warehouse!= null){
                warehouseLocationViewDto.setWarehouseName(warehouse.getWarehouseName());
                warehouseLocationViewDto.setWarehouseId(warehouse.getId());
            }
            return Arrays.asList(warehouseLocationViewDto);
        }
        if (warehouse != null){
            // 扫码的是仓库
            warehouseLocationViewDto = new WarehouseLocationViewDto();
            warehouseLocationViewDto.setWarehouseName(warehouse.getWarehouseName());
            warehouseLocationViewDto.setWarehouseId(warehouse.getId());
            return Arrays.asList(warehouseLocationViewDto);
        }
        return Arrays.asList(warehouseLocationViewDto);
    }


    /**
     * 保存导入数据
     *
     * @param importList 导入列表
     */
    private void saveImportData(List<EasyPoiWarehouseLocationVo> importList) {
        if (CollUtil.isNotEmpty(importList)) {
//            if (Boolean.FALSE.equals(addFlag)) {
//                throw new ServiceException("导入失败");
//            }
        }
    }



    /**
     * 系统自动生成库位编码，（规则：仓库编号+库区编号+库位四位流水号，例如，ATCK-KQ-0001）
     *
     * @return
     */
    public String generateWarehouseCode(int currentSerialNumber) {
        // 初始化流水号为 1
        int serialNumber = currentSerialNumber + 1;
        return WAREHOUSE_CODE + String.format("%04d", serialNumber);  // 根据规则生成仓库编码
    }

}
