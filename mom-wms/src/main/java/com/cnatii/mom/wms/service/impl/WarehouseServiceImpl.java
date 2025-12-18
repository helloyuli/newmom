package com.cnatii.mom.wms.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.data.ScanCodeType;
import com.cnatii.mom.common.enums.wms.WarehouseStatus;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.wms.dto.add.WarehouseAddDto;
import com.cnatii.mom.common.wms.dto.modify.WarehouseModifyDto;
import com.cnatii.mom.common.wms.dto.query.WarehouseAreaQueryDto;
import com.cnatii.mom.common.wms.dto.query.WarehouseQueryDto;
import com.cnatii.mom.common.wms.dto.view.WarehouseViewDto;
import com.cnatii.mom.wms.biz.WarehouseAreaBiz;
import com.cnatii.mom.wms.biz.WarehouseBiz;
import com.cnatii.mom.wms.entity.Warehouse;
import com.cnatii.mom.wms.entity.WarehouseArea;
import com.cnatii.mom.wms.service.WarehouseService;
import com.cnatii.mom.wms.vo.output.WarehouseExportVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * WMS仓库表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-04-10
 */
@Service
public class WarehouseServiceImpl implements WarehouseService {

    @Resource
    private WarehouseBiz biz;

    @Resource
    private WarehouseAreaBiz warehouseAreaBiz;

    // 仓储编码标识
    String WAREHOUSE_CODE = "ATCK";

    /**
     * 仓库信息新增
     *
     * @param addDto
     * @return
     */
    @Override
    public Boolean add(WarehouseAddDto addDto) {

        //数据校验
        List<Warehouse> warehousesName = biz.queryList(WarehouseQueryDto.builder()
                .eqWarehouseName(addDto.getWarehouseName())
                .build());

        if (CollUtil.isNotEmpty(warehousesName)){
            throw new ServiceException("该仓库名称已存在");
        }
        // 获取系统当前最大的仓库编码
        String code = biz.queryMaxCode();

        if (!Objects.isNull(code) && code.contains(WAREHOUSE_CODE)){
            Integer intsize = Integer.valueOf(code.split(WAREHOUSE_CODE)[1]);

            // 系统自动生成仓储编码
            addDto.setWarehouseCode(generateWarehouseCode(intsize));
        }else {
            // 系统自动生成仓储编码
            addDto.setWarehouseCode(generateWarehouseCode(0));
        }
        addDto.setTenantId(TenantEnum.CHANGTING.getCode());

        return biz.add(addDto);

    }


    /**
     *  根据条件分页查询WMS仓库表列表
     * @param queryWarehouseDto
     * @return
     */
    @Override
    public PageInfo<WarehouseViewDto> queryWarehousePage(WarehouseQueryDto queryWarehouseDto) {

        PageInfo<WarehouseViewDto> warehouseViewDtoPageInfo = biz.queryWarehousePage(queryWarehouseDto);

        if (warehouseViewDtoPageInfo == null){
            return null;
        }

        // 仓库类型Name值赋值
        for (WarehouseViewDto warehouseViewDto : warehouseViewDtoPageInfo.getList()) {
            warehouseViewDto.setWarehouseTypeName(WarehouseStatus.getNameByCode(warehouseViewDto.getWarehouseType()));
            warehouseViewDto.setQrCode(ScanCodeType.CK.getCode()+warehouseViewDto.getId());
        }

        return warehouseViewDtoPageInfo;
    }

    /**
     *  导出仓库详情数据
     * @param queryVo2Dto
     * @param response
     */
    @Override
    public void export(WarehouseQueryDto queryVo2Dto, HttpServletResponse response) {

        List<Warehouse> entityList = biz.queryList(queryVo2Dto);
        if (CollUtil.isEmpty(entityList)) {
            throw new CheckedException("无数据导出");
        }

        List<WarehouseExportVo> list = new ArrayList<>();
        // 封装要导出的数据
        for (Warehouse warehouse : entityList) {

            WarehouseExportVo warehouseExportVo = WarehouseExportVo
                    .builder()
                    .warehouseCode(warehouse.getWarehouseCode())
                    .warehouseName(warehouse.getWarehouseName())
                    .warehouseTypeName(WarehouseStatus.getNameByCode(warehouse.getWarehouseType()))
                    .warehouseSum(warehouse.getWarehouseSum())
                    .warehouseUsesum(warehouse.getWarehouseUsesum())
                    .warehouseUnit(warehouse.getWarehouseUnit())
                    .warehouseStatus(warehouse.getWarehouseStatus()?"启用":"禁用")
                    .warehouseAddres(warehouse.getWarehouseAddres())
                    .contacter(warehouse.getContacter())
                    .contacterPhone(warehouse.getContacterPhone())
                    .remarks(warehouse.getRemarks())
                    .createTime(warehouse.getCreateTime())
                    .createName(warehouse.getCreateName())
                    .updateTime(warehouse.getUpdateTime())
                    .updateName(warehouse.getUpdateName())
                    .build();

            list.add(warehouseExportVo);

        }

        //导出数据
        ExcelUtil.exportExcel(list, "仓库信息导出", WarehouseExportVo.class, response);

    }

    /**
     * 批量删除仓库信息
     *
     * @param idList
     * @param userId
     * @return
     */
    @Override
    public Boolean removeBatchByIds(List idList, String userId) {

        // 校验是否存在库区
        List<WarehouseArea> warehouseAreas = warehouseAreaBiz.queryList(WarehouseAreaQueryDto.builder().warehouseIdList(idList).build());

        Map<String, String> warehouseName = biz.queryList(new WarehouseQueryDto())
                .stream()
                .collect(Collectors.toMap(Warehouse::getId, Warehouse::getWarehouseName));

        List<String> warehouseNameList = warehouseAreas.stream().map(warehouseArea -> warehouseName.get(warehouseArea.getWarehouseId())).distinct().collect(Collectors.toList());

        if (CollUtil.isNotEmpty(warehouseAreas)){

            throw new ServiceException("当前勾选的仓库名称:"+ CommonStringUtils.join(warehouseNameList,",")+"存在库区 无法删除");
        }

        boolean flag = biz.update(new UpdateWrapper<Warehouse>().lambda().set(Warehouse::getDelFlag, 1).set(Warehouse::getUpdater, userId)
                .set(Warehouse::getUpdateTime, LocalDateTime.now())
                .in(Warehouse::getId, idList));
        if (!flag) {
            return false;
        }
        return true;
    }

    /**
     * 删除仓库信息
     *
     * @param id
     * @param userId
     * @return
     */
    @Override
    public Boolean delete(String id, String userId) {
        // 校验是否存在库区
        List<WarehouseArea> warehouseAreas = warehouseAreaBiz.queryList(WarehouseAreaQueryDto.builder().warehouseId(id).build());

        Warehouse warehouse = biz.queryById(id);

        if (CollUtil.isNotEmpty(warehouseAreas)){

            throw new ServiceException("当前勾选的仓库名称:"+ warehouse.getWarehouseName()+"存在库区 无法删除");
        }
        //删除用户表信息
        boolean flag = biz.update(new UpdateWrapper<Warehouse>().lambda().set(Warehouse::getDelFlag, 1).set(Warehouse::getUpdater, userId)
                .set(Warehouse::getUpdateTime, LocalDateTime.now())
                .eq(Warehouse::getId, id));
        if (!flag) {
            return false;
        }
        return true;
    }

    /**
     * 修改仓库信息
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean update(WarehouseModifyDto modifyDto) {
        //数据校验
        List<Warehouse> warehousesName = biz.queryList(WarehouseQueryDto.builder()
                .eqWarehouseName(modifyDto.getWarehouseName())
                .build())
                .stream()
                .filter(warehouse -> !warehouse.getId().equals(modifyDto.getId())).collect(Collectors.toList());

        if (CollUtil.isNotEmpty(warehousesName)){
            throw new ServiceException("该仓库名称已存在");
        }

        return biz.update(modifyDto);
    }

    /**
     *  系统自动生成仓库编码，（规则：ATCK+四位流水号，例如，ATCK0001）
     * @return
     */
    public String generateWarehouseCode(Integer currentSerialNumber) {
        int serialNumber = currentSerialNumber+1;
        return WAREHOUSE_CODE + String.format("%04d", serialNumber);  // 根据规则生成仓库编码
    }

}
