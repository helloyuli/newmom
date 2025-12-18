package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.OrderColorPriceAddDto;
import com.cnatii.mom.common.product.dto.modify.OrderColorPriceModifyDto;
import com.cnatii.mom.common.product.dto.query.OrderColorPriceQueryDto;
import com.cnatii.mom.common.product.dto.view.OrderColorPriceViewDto;
import com.cnatii.mom.product.biz.OrderColorPriceBiz;
import com.cnatii.mom.product.dao.OrderColorPriceDao;
import com.cnatii.mom.product.entity.OrderColorPrice;
import com.cnatii.mom.product.mapper.OrderColorPriceMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 销售订单颜色金额表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Service
public class OrderColorPriceBizImpl extends ServiceImpl<OrderColorPriceDao, OrderColorPrice> implements OrderColorPriceBiz {

    private final OrderColorPriceDao dao;

    @Autowired(required = false)
    public OrderColorPriceBizImpl(OrderColorPriceDao dao) {
        this.dao = dao;
    }


    /**
     * 新增销售订单颜色金额表信息
     *
     * @param addOrderColorPriceDto 新增销售订单颜色金额表信息
     * @return 新增销售订单颜色金额表信息
     */
    @Override
    public Boolean add(OrderColorPriceAddDto addOrderColorPriceDto) {
        OrderColorPrice info = OrderColorPriceMapper.INSTANCE.addDto2Entity(addOrderColorPriceDto);

        info.setId(StringUtils.defaultString(info.getId()));
        
        info.setOrderId(StringUtils.defaultString(info.getOrderId()));
        info.setStyleId(StringUtils.defaultString(info.getStyleId()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setColour(StringUtils.defaultString(info.getColour()));
        info.setContractNo(StringUtils.defaultString(info.getContractNo()));
        info.setFilasam(StringUtils.defaultString(info.getFilasam()));
        info.setFilaGarmentProductionCycle(StringUtils.defaultString(info.getFilaGarmentProductionCycle()));
        info.setFilaProductionCycle(StringUtils.defaultString(info.getFilaProductionCycle()));
        info.setLineId(StringUtils.defaultString(info.getLineId()));
        info.setLineItem(StringUtils.defaultString(info.getLineItem()));
        info.setVbeln(StringUtils.defaultString(info.getVbeln()));
        info.setPosnr(StringUtils.defaultString(info.getPosnr()));
        info.setOrderAssignedColor(StringUtils.defaultString(info.getOrderAssignedColor()));
        info.setReasonCategory(StringUtils.defaultString(info.getReasonCategory()));
        info.setSecondarySupplier(StringUtils.defaultString(info.getSecondarySupplier()));
        info.setSalesRequirementId(StringUtils.defaultString(info.getSalesRequirementId()));
        info.setSalesRequirementLineNum(StringUtils.defaultString(info.getSalesRequirementLineNum()));
        info.setPoNumber(StringUtils.defaultString(info.getPoNumber()));
        info.setMaterial(StringUtils.defaultString(info.getMaterial()));
        info.setFabricConfirmation(StringUtils.defaultString(info.getFabricConfirmation()));
        info.setMaterialConfirmation(StringUtils.defaultString(info.getMaterialConfirmation()));
        info.setBottleneck(StringUtils.defaultString(info.getBottleneck()));
        info.setSupplierProcurementEntity(StringUtils.defaultString(info.getSupplierProcurementEntity()));
        info.setProcurementEntityCode(StringUtils.defaultString(info.getProcurementEntityCode()));
        info.setProcurementEntity(StringUtils.defaultString(info.getProcurementEntity()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));
        info.setImportPrimaryKey(StringUtils.defaultString(info.getImportPrimaryKey()));
        info.setEscmId(StringUtils.defaultString(info.getEscmId()));
        info.setSpecialProcess(StringUtils.defaultString(info.getSpecialProcess()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增销售订单颜色金额表信息
     *
     * @param addOrderColorPriceDtoList 批量新增销售订单颜色金额表信息
     * @return 批量新增销售订单颜色金额表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<OrderColorPrice> batchAdd(List<OrderColorPriceAddDto> addOrderColorPriceDtoList) {
        List<OrderColorPrice> infoList = OrderColorPriceMapper.INSTANCE.addDtoList2Entity(addOrderColorPriceDtoList);

        for (OrderColorPrice info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setOrderId(StringUtils.defaultString(info.getOrderId()));
            info.setStyleId(StringUtils.defaultString(info.getStyleId()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setColour(StringUtils.defaultString(info.getColour()));
            info.setFilasam(StringUtils.defaultString(info.getFilasam()));
            info.setFilaGarmentProductionCycle(StringUtils.defaultString(info.getFilaGarmentProductionCycle()));
            info.setFilaProductionCycle(StringUtils.defaultString(info.getFilaProductionCycle()));
            info.setLineId(StringUtils.defaultString(info.getLineId()));
            info.setLineItem(StringUtils.defaultString(info.getLineItem()));
            info.setVbeln(StringUtils.defaultString(info.getVbeln()));
            info.setPosnr(StringUtils.defaultString(info.getPosnr()));
            info.setOrderAssignedColor(StringUtils.defaultString(info.getOrderAssignedColor()));
            info.setReasonCategory(StringUtils.defaultString(info.getReasonCategory()));
            info.setSecondarySupplier(StringUtils.defaultString(info.getSecondarySupplier()));
            info.setSalesRequirementId(StringUtils.defaultString(info.getSalesRequirementId()));
            info.setSalesRequirementLineNum(StringUtils.defaultString(info.getSalesRequirementLineNum()));
            info.setPoNumber(StringUtils.defaultString(info.getPoNumber()));
            info.setMaterial(StringUtils.defaultString(info.getMaterial()));
            info.setFabricConfirmation(StringUtils.defaultString(info.getFabricConfirmation()));
            info.setMaterialConfirmation(StringUtils.defaultString(info.getMaterialConfirmation()));
            info.setBottleneck(StringUtils.defaultString(info.getBottleneck()));
            info.setSupplierProcurementEntity(StringUtils.defaultString(info.getSupplierProcurementEntity()));
            info.setProcurementEntityCode(StringUtils.defaultString(info.getProcurementEntityCode()));
            info.setProcurementEntity(StringUtils.defaultString(info.getProcurementEntity()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));
            info.setImportPrimaryKey(StringUtils.defaultString(info.getImportPrimaryKey()));
            info.setEscmId(StringUtils.defaultString(info.getEscmId()));
            info.setSpecialProcess(StringUtils.defaultString(info.getSpecialProcess()));
        }
        VOUtil.fillCreateList(infoList);
        if (saveBatch(infoList)) {
            return infoList;
        }
        return null;
    }


    /**
     * 更新销售订单颜色金额表信息
     *
     * @param modifyOrderColorPriceDto 更新销售订单颜色金额表信息
     * @return 更新销售订单颜色金额表信息
     */
    @Override
    public Boolean update(OrderColorPriceModifyDto modifyOrderColorPriceDto) {
        OrderColorPrice info = OrderColorPriceMapper.INSTANCE.modifyDto2Entity(modifyOrderColorPriceDto);

        UpdateWrapper<OrderColorPrice> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(OrderColorPrice::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除销售订单颜色金额表信息
     *
     * @param id 销售订单颜色金额表Id
     * @return 删除销售订单颜色金额表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<OrderColorPrice> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(OrderColorPrice::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询销售订单颜色金额表 信息
     *
     * @param queryOrderColorPriceDto 查询销售订单颜色金额表dto
     * @return 销售订单颜色金额表 信息
     */
    @Override
    public OrderColorPrice queryByModel(OrderColorPriceQueryDto queryOrderColorPriceDto) {
        QueryWrapper<OrderColorPrice> queryWrapper = buildQueryWrapper(queryOrderColorPriceDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据销售订单颜色金额表ID查询销售订单颜色金额表信息
     *
     * @param id 销售订单颜色金额表ID
     * @return 根据销售订单颜色金额表ID查询销售订单颜色金额表信息
     */
    @Override
    public OrderColorPrice queryById(String id) {
        QueryWrapper<OrderColorPrice> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(OrderColorPrice::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询销售订单颜色金额表列表（不分页）
     *
     * @param queryOrderColorPriceDto 查询销售订单颜色金额表dto
     * @return 销售订单颜色金额表列表
     */
    @Override
    public List<OrderColorPrice> queryList(OrderColorPriceQueryDto queryOrderColorPriceDto) {

        // 1、查询销售订单颜色金额表列表信息
        return dao.selectList(buildQueryWrapper(queryOrderColorPriceDto));
    }


    /**
     * 分页查询销售订单颜色金额表列表
     *
     * @param queryOrderColorPriceDto 查询销售订单颜色金额表dto
     * @return 销售订单颜色金额表列表
     */
    @Override
    public PageInfo<OrderColorPriceViewDto> queryOrderColorPricePage(OrderColorPriceQueryDto queryOrderColorPriceDto) {
        if (queryOrderColorPriceDto.getIndex() != null && queryOrderColorPriceDto.getSize() != null) {
            PageHelper.startPage(queryOrderColorPriceDto.getIndex(), queryOrderColorPriceDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询销售订单颜色金额表列表信息
        List<OrderColorPrice> infoList = dao.selectList(buildQueryWrapper(queryOrderColorPriceDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<OrderColorPrice> srcPageInfo = new PageInfo<>(infoList);

        return OrderColorPriceMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询销售订单颜色金额表条件信息
     *
     * @param queryOrderColorPriceDto 查询销售订单颜色金额表dto
     * @return 查询销售订单颜色金额表条件
     */
    private QueryWrapper<OrderColorPrice> buildQueryWrapper(OrderColorPriceQueryDto queryOrderColorPriceDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryOrderColorPriceDto);
    }
}
