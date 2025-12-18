package com.cnatii.mom.data.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.dto.add.DataUnitAddDto;
import com.cnatii.mom.common.data.dto.add.PurchaseUnitAddDto;
import com.cnatii.mom.common.data.dto.modify.DataUnitModifyDto;
import com.cnatii.mom.common.data.dto.modify.PurchaseUnitModifyDto;
import com.cnatii.mom.common.data.dto.query.DataUnitQueryDto;
import com.cnatii.mom.common.data.dto.query.PurchaseUnitQueryDto;
import com.cnatii.mom.common.data.dto.view.DataUnitViewDto;
import com.cnatii.mom.common.enums.data.Source;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.common.third.client.ThirdSapClient;
import com.cnatii.mom.common.third.dto.sap.ThirdSapDictionaryDto;
import com.cnatii.mom.data.biz.PurchaseUnitBiz;
import com.cnatii.mom.data.biz.UnitBiz;
import com.cnatii.mom.data.entity.PurchaseUnit;
import com.cnatii.mom.data.entity.Unit;
import com.cnatii.mom.data.mapper.PurchaseUnitMapper;
import com.cnatii.mom.data.mapper.UnitMapper;
import com.cnatii.mom.data.service.UnitService;
import com.cnatii.mom.data.vo.input.UnitPostVo;
import com.cnatii.mom.data.vo.input.UnitPutVo;
import com.cnatii.mom.data.vo.query.UnitQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 计量单位 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Component
public class UnitServiceImpl implements UnitService {


    private final UnitBiz unitBiz;
    private final ThirdSapClient thirdSapClient;

    @Resource
    private PurchaseUnitBiz purchaseUnitBiz;

    @Autowired
    public UnitServiceImpl(UnitBiz unitBiz, ThirdSapClient thirdSapClient) {
        this.unitBiz = unitBiz;
        this.thirdSapClient = thirdSapClient;
    }


    @Override
    public void syncSap() {
        List<ThirdSapDictionaryDto> sapList = thirdSapClient.getUnit();
        if (sapList.isEmpty()) {
            return;
        }
        syncSapData(LoginHelper.getTenantId(), sapList);
    }

    private void syncSapData(String tenantId, List<ThirdSapDictionaryDto> sapList) {
        List<Unit> list = unitBiz.list(new LambdaQueryWrapper<Unit>()
                .eq(Unit::getTenantId, tenantId));
        List<Unit> addList = new ArrayList<>();
        List<Unit> updateList = new ArrayList<>();

        List<PurchaseUnit> purchaseUnitList = purchaseUnitBiz.list(new LambdaQueryWrapper<PurchaseUnit>()
                .eq(PurchaseUnit::getTenantId, tenantId));
        List<PurchaseUnit> updatePurchaseList = new ArrayList<>();
        List<PurchaseUnit> addPurchaseList = new ArrayList<>();

        LocalDateTime now = LocalDateTime.now();
        for (ThirdSapDictionaryDto data : sapList) {
            Unit oldData = list.stream().filter(s -> s.getCode().equals(data.getValue01())
                            && tenantId.equals(s.getTenantId()))
                    .findFirst().orElse(null);
            if (oldData == null) {
                String idStr = IdUtil.getSnowflakeNextIdStr();
                Unit add = Unit.builder()
                        .id(idStr)
                        .code(data.getValue01())
                        .name(data.getValue02())
                        .source(Source.SAP.getCode())
                        .delFlag(false)
                        .build();
                add.setTenantId(tenantId);
                addList.add(add);
                // 采购单位
                PurchaseUnit addPurchase = PurchaseUnit.builder()
                        .unitId(idStr)
                        .unitCode(add.getCode())
                        .unitName(add.getName())
                        .purchaseUnit(add.getName())
                        .build();
                addPurchase.setTenantId(tenantId);
                addPurchaseList.add(addPurchase);
            } else {
                oldData.setName(data.getValue02());
                oldData.setUpdateTime(now);
                updateList.add(oldData);

                // 采购单位
                PurchaseUnit oldPurchase = purchaseUnitList.stream()
                        .filter(s -> Objects.equals(s.getUnitId(), oldData.getId())
                                && Objects.equals(s.getPurchaseUnit(), oldData.getName()))
                        .findFirst()
                        .orElse(null);
                if (oldPurchase != null) {
                    oldPurchase.setUnitName(oldData.getName());
                    oldPurchase.setPurchaseUnit(data.getValue02());
                    oldPurchase.setUpdateTime(now);
                    updatePurchaseList.add(oldPurchase);
                }

            }
        }

        if (addList.isEmpty() && updateList.isEmpty()) {
        } else {
            if (!addList.isEmpty()) {
                VOUtil.fillCreateListSpecial(addList);
                unitBiz.saveBatch(addList);
            }

            if (!updateList.isEmpty()) {
                VOUtil.fillUpdateListSpecial(updateList);
                unitBiz.updateBatchById(updateList);
            }
        }

        if (addPurchaseList.isEmpty() && updatePurchaseList.isEmpty()) {
        } else {
            if (!addPurchaseList.isEmpty()) {
                VOUtil.fillCreateListSpecial(addPurchaseList);
                purchaseUnitBiz.saveBatch(addPurchaseList);
            }

            if (!updatePurchaseList.isEmpty()) {
                VOUtil.fillUpdateListSpecial(updatePurchaseList);
                purchaseUnitBiz.updateBatchById(updatePurchaseList);
            }
        }
    }

    /**
     * 列表查询计量单位   实现方法
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link DataUnitViewDto}>
     */
    @Override
    public List<DataUnitViewDto> queryList(DataUnitQueryDto queryDto) {

        List<Unit> unitList = unitBiz.queryList(queryDto);
        if (CollUtil.isEmpty(unitList)) {
            return null;
        }
        List<DataUnitViewDto> viewDtoList = UnitMapper.INSTANCE.entityList2ViewDtoList(unitList);
        initListResult(viewDtoList);
        return viewDtoList;
    }


    /**
     * 分页查询计量单位    实现方法
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link DataUnitViewDto}>
     */
    @Override
    public PageInfo<DataUnitViewDto> queryPage(DataUnitQueryDto queryDto) {

        PageInfo<DataUnitViewDto> pageInfo = unitBiz.queryUnitPage(queryDto);
        if (pageInfo == null) {
            return null;
        }
        initListResult(pageInfo.getList());
        return pageInfo;
    }

    /**
     * 创建计量单位
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean createUnit(DataUnitAddDto addDto) {
        List<String> purchaseUnitList = addDto.getPurchaseUnitList();
        if (CollUtil.isNotEmpty(purchaseUnitList)) {
            // 去重
            addDto.setPurchaseUnitList(purchaseUnitList.stream().distinct().toList());
        }
        checkCode(addDto.getCode(), null, addDto.getPurchaseUnitList());
        String id = unitBiz.add(addDto);
        // 新增对应的采购单位
        addPurchaseUnit(addDto, id);
        return StrUtil.isNotBlank(id);
    }

    /**
     * 新增采购单位
     *
     * @param addDto 新增dto
     * @param id 身份
     */
    private void addPurchaseUnit(DataUnitAddDto addDto, String id) {
        List<PurchaseUnitAddDto> addDtoList = new ArrayList<>();
        if (CollUtil.isNotEmpty(addDto.getPurchaseUnitList())) {
            for (String purchaseUnit : addDto.getPurchaseUnitList()) {
                PurchaseUnitAddDto unit = PurchaseUnitAddDto.builder()
                        .unitId(id)
                        .unitCode(addDto.getCode())
                        .unitName(addDto.getName())
                        .purchaseUnit(purchaseUnit)
                        .build();
                addDtoList.add(unit);
            }
        } else {
            PurchaseUnitAddDto unit = PurchaseUnitAddDto.builder()
                    .unitId(id)
                    .unitCode(addDto.getCode())
                    .unitName(addDto.getName())
                    .purchaseUnit(addDto.getName())
                    .build();
            addDtoList.add(unit);
        }
        purchaseUnitBiz.batchAdd(addDtoList);
    }

    /**
     * 修改计量单位
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean modifyUnit(DataUnitModifyDto modifyDto) {
        List<String> purchaseUnitList = modifyDto.getPurchaseUnitList();
        if (CollUtil.isNotEmpty(purchaseUnitList)) {
            // 去重
            modifyDto.setPurchaseUnitList(purchaseUnitList.stream().distinct().toList());
        }

        if (StrUtil.isNotBlank(modifyDto.getMemo())) {
            modifyDto.setMemo("");
        }
        checkCode(modifyDto.getCode(), modifyDto.getId(), modifyDto.getPurchaseUnitList());

        // 更新采购单位
        updatePurchaseUnit(modifyDto);

        return unitBiz.update(modifyDto);
    }

    /**
     *  修改采购单位
     *
     * @param modifyDto 修改dto
     */
    private void updatePurchaseUnit(DataUnitModifyDto modifyDto) {
        // 查询采购单位
        List<PurchaseUnit> purchaseUnitList = purchaseUnitBiz.queryList(PurchaseUnitQueryDto.builder().unitId(modifyDto.getId()).build());
        if (CollUtil.isEmpty(purchaseUnitList)) {
            return;
        }
        purchaseUnitBiz.removeBatchByIds(purchaseUnitList);
        addPurchaseUnit(UnitMapper.INSTANCE.modifyDto2addDto(modifyDto), modifyDto.getId());
    }

    /**
     * 根据主键查询计量单位
     *
     * @param id 主键
     * @return {@link DataUnitViewDto }
     */
    @Override
    public DataUnitViewDto queryById(String id) {
        Unit unit = unitBiz.queryById(id);
        if (unit == null) {
            return null;
        }
        DataUnitViewDto viewDto = UnitMapper.INSTANCE.entity2ViewDto(unit);
        initListResult(Collections.singletonList(viewDto));
        return viewDto;
    }

    /**
     *  修改计量单位状态
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean }
     */
    @Override
    public Boolean updateStatus(DataUnitModifyDto modifyDto) {
        // 1. 获取计量单位
        Unit unit = unitBiz.queryById(modifyDto.getId());
        if (unit == null) {
            return false;
        }
        unit.setDisableStatus(modifyDto.getDisableStatus());

        List<PurchaseUnit> purchaseUnitList = purchaseUnitBiz.queryList(PurchaseUnitQueryDto.builder().unitId(modifyDto.getId()).build());
        if (CollUtil.isNotEmpty(purchaseUnitList)) {
            for (PurchaseUnit purchaseUnit : purchaseUnitList) {
                purchaseUnit.setDisableStatus(modifyDto.getDisableStatus());
            }
            purchaseUnitBiz.updateBatchById(purchaseUnitList);
        }

        return unitBiz.updateById(unit);
    }



    /**
     * 校验代码
     *
     * @param code 密码
     * @param neId ne id
     */
    private void checkCode(String code, String neId, List<String> purchaseUnitList) {
        List<Unit> unitList = unitBiz.queryList(DataUnitQueryDto.builder().eqCode(code).neId(neId).build());
        if (CollUtil.isNotEmpty(unitList)) {
            throw new ServiceException("计量单位代码重复");
        }

        if (CollUtil.isEmpty(purchaseUnitList)) {
            return;
        }
        List<PurchaseUnit> purchaseUnits = purchaseUnitBiz.queryList(PurchaseUnitQueryDto
                .builder().neUnitId(neId).purchaseUnitList(purchaseUnitList).build());
        if (CollUtil.isNotEmpty(purchaseUnits)) {
            List<String> purchaseUnitNameList = purchaseUnits.stream().map(PurchaseUnit::getPurchaseUnit).toList();
            throw new ServiceException(String.join(",", purchaseUnitNameList) + " ,采购单位重复, 请检查！");
        }

    }

    /**
     * 初始化列表查询结果
     *
     * @param viewDtoList 查看dto列表
     */
    private void initListResult(List<DataUnitViewDto> viewDtoList) {
        if (CollUtil.isNotEmpty(viewDtoList)) {
            List<String> idList = viewDtoList.stream().map(DataUnitViewDto::getId).toList();
            List<PurchaseUnit> purchaseUnitList = purchaseUnitBiz.queryList(PurchaseUnitQueryDto.builder().unitIdList(idList).build());
            Map<String, List<String>> purchaseUnitMap = new HashMap<>();
            if (CollUtil.isNotEmpty(purchaseUnitList)) {
                purchaseUnitMap = purchaseUnitList.stream().collect(Collectors.groupingBy(PurchaseUnit::getUnitId, Collectors.mapping(PurchaseUnit::getPurchaseUnit, Collectors.toList())));
            }

            for (DataUnitViewDto viewDto : viewDtoList) {
                viewDto.setSourceName(Source.getNameByCode(viewDto.getSource()));

                // 排序逻辑
                List<String> purchaseUnitName = purchaseUnitMap.get(viewDto.getId());
                if (purchaseUnitName != null && !purchaseUnitName.isEmpty()) {
                    String unitName = viewDto.getName();
                    List<String> sortedList = new ArrayList<>(purchaseUnitName);

                    // 如果存在与unitName相同的值，将其移到第一位
                    if (sortedList.remove(unitName)) {
                        sortedList.add(0, unitName);
                    }

                    viewDto.setPurchaseUnitList(sortedList);
                } else {
                    viewDto.setPurchaseUnitList(purchaseUnitName);
                }

                if (Source.INSERT.getCode().equals(viewDto.getSource())) {
                    //手动新增显示 编辑、删除按钮
                    viewDto.setBtnsStatus(2);
                } else {
                    //sap新增显示 更新备注
                    viewDto.setBtnsStatus(1);
                }
            }
        }
    }


    /**
     *  添加采购单位
     *
     * @param queryVo 查询vo
     * @return {@link Boolean }
     */
    @Override
    public Boolean addPurchase(UnitQueryVo queryVo) {
        // 初始化采购单位
        List<PurchaseUnit> purchaseUnits = purchaseUnitBiz.queryList(PurchaseUnitQueryDto.builder().build());
        if (CollUtil.isNotEmpty(purchaseUnits)) {
            return true;
        }

        // 查询计量单位
        List<Unit> units = unitBiz.queryList(DataUnitQueryDto.builder().build());

        List<PurchaseUnit> purchaseUnitSave = new ArrayList<>();
        for (Unit unit : units) {
            PurchaseUnit purchaseUnit = PurchaseUnit
                    .builder()
                    .unitId(unit.getId())
                    .unitCode(unit.getCode())
                    .unitName(unit.getName())
                    .disableStatus(unit.getDisableStatus())
                    .purchaseUnit(unit.getName())
                    .build();

            purchaseUnitSave.add(purchaseUnit);

        }
        return purchaseUnitBiz.saveBatch(purchaseUnitSave);
    }

    /**
     *  删除
     *
     * @param id  id
     * @return {@link Boolean }
     */
    @Override
    public Boolean delete(String id) {
        List<PurchaseUnit> purchaseUnits = purchaseUnitBiz.queryList(PurchaseUnitQueryDto.builder().unitId(id).build());
        if (CollUtil.isNotEmpty(purchaseUnits)) {
            purchaseUnitBiz.removeBatchByIds(purchaseUnits);
        }
        return unitBiz.delete(id);
    }
}
