package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.PurchaseOrderDetailAddDto;
import com.cnatii.mom.common.product.dto.modify.PurchaseOrderDetailModifyDto;
import com.cnatii.mom.common.product.dto.query.PurchaseOrderDetailQueryDto;
import com.cnatii.mom.common.product.dto.view.PurchaseOrderDetailViewDto;
import com.cnatii.mom.product.biz.PurchaseOrderDetailBiz;
import com.cnatii.mom.product.dao.PurchaseOrderDetailDao;
import com.cnatii.mom.product.entity.PurchaseOrderDetail;
import com.cnatii.mom.product.mapper.PurchaseOrderDetailMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 采购订单明细表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-05-08
 */
@Service
public class PurchaseOrderDetailBizImpl extends ServiceImpl<PurchaseOrderDetailDao, PurchaseOrderDetail> implements PurchaseOrderDetailBiz {

    private final PurchaseOrderDetailDao dao;

    @Autowired(required = false)
    public PurchaseOrderDetailBizImpl(PurchaseOrderDetailDao dao) {
        this.dao = dao;
    }


    /**
     * 新增采购订单明细表信息
     *
     * @param addPurchaseOrderDetailDto 新增采购订单明细表信息
     * @return 新增采购订单明细表信息
     */
    @Override
    public Boolean add(PurchaseOrderDetailAddDto addPurchaseOrderDetailDto) {
        PurchaseOrderDetail info = PurchaseOrderDetailMapper.INSTANCE.addDto2Entity(addPurchaseOrderDetailDto);
        if (addPurchaseOrderDetailDto.getIsAutoFillSpecial() != null && addPurchaseOrderDetailDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addPurchaseOrderDetailDto.getIsAutoFill() != null && addPurchaseOrderDetailDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setMaterialsFactory(StringUtils.defaultString(info.getMaterialsFactory()));
        info.setProductCode(StringUtils.defaultString(info.getProductCode()));
        info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
        info.setColorPart(StringUtils.defaultString(info.getColorPart()));
        info.setColorComparisonStandard(StringUtils.defaultString(info.getColorComparisonStandard()));
        info.setClashingColorInformation(StringUtils.defaultString(info.getClashingColorInformation()));
        info.setUsePart(StringUtils.defaultString(info.getUsePart()));
        info.setPartCode(StringUtils.defaultString(info.getPartCode()));
        info.setUnit(StringUtils.defaultString(info.getUnit()));
        info.setIngredient(StringUtils.defaultString(info.getIngredient()));
        info.setYarnCount(StringUtils.defaultString(info.getYarnCount()));
        info.setFabricFunctionality(StringUtils.defaultString(info.getFabricFunctionality()));
        info.setFabricFinish(StringUtils.defaultString(info.getFabricFinish()));
        info.setPrintProperties(StringUtils.defaultString(info.getPrintProperties()));
        info.setFabricCheckMemo(StringUtils.defaultString(info.getFabricCheckMemo()));
        info.setFabricColorMatch(StringUtils.defaultString(info.getFabricColorMatch()));
        info.setOriginalModelCode(StringUtils.defaultString(info.getOriginalModelCode()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));
        info.setBatchBoardInformation(StringUtils.defaultString(info.getBatchBoardInformation()));
        info.setOrderCondition(StringUtils.defaultString(info.getOrderCondition()));
        info.setPaymentMethodCode(StringUtils.defaultString(info.getPaymentMethodCode()));
        info.setPaymentMethodStr(StringUtils.defaultString(info.getPaymentMethodStr()));
        info.setPurchasePerson(StringUtils.defaultString(info.getPurchasePerson()));
        info.setPurchasePersonName(StringUtils.defaultString(info.getPurchasePersonName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增采购订单明细表信息
     *
     * @param addPurchaseOrderDetailDtoList 批量新增采购订单明细表信息
     * @return 批量新增采购订单明细表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<PurchaseOrderDetailAddDto> addPurchaseOrderDetailDtoList) {
        List<PurchaseOrderDetail> infoList = PurchaseOrderDetailMapper.INSTANCE.addDtoList2Entity(addPurchaseOrderDetailDtoList);
        if (addPurchaseOrderDetailDtoList.get(0).getIsAutoFill() != null && addPurchaseOrderDetailDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addPurchaseOrderDetailDtoList.get(0).getIsAutoFillSpecial() != null && addPurchaseOrderDetailDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (PurchaseOrderDetail info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setMaterialsFactory(StringUtils.defaultString(info.getMaterialsFactory()));
            info.setProductCode(StringUtils.defaultString(info.getProductCode()));
            info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
            info.setColorPart(StringUtils.defaultString(info.getColorPart()));
            info.setColorComparisonStandard(StringUtils.defaultString(info.getColorComparisonStandard()));
            info.setClashingColorInformation(StringUtils.defaultString(info.getClashingColorInformation()));
            info.setUsePart(StringUtils.defaultString(info.getUsePart()));
            info.setPartCode(StringUtils.defaultString(info.getPartCode()));
            info.setUnit(StringUtils.defaultString(info.getUnit()));
            info.setIngredient(StringUtils.defaultString(info.getIngredient()));
            info.setYarnCount(StringUtils.defaultString(info.getYarnCount()));
            info.setFabricFunctionality(StringUtils.defaultString(info.getFabricFunctionality()));
            info.setFabricFinish(StringUtils.defaultString(info.getFabricFinish()));
            info.setPrintProperties(StringUtils.defaultString(info.getPrintProperties()));
            info.setFabricCheckMemo(StringUtils.defaultString(info.getFabricCheckMemo()));
            info.setFabricColorMatch(StringUtils.defaultString(info.getFabricColorMatch()));
            info.setOriginalModelCode(StringUtils.defaultString(info.getOriginalModelCode()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));
            info.setBatchBoardInformation(StringUtils.defaultString(info.getBatchBoardInformation()));
            info.setOrderCondition(StringUtils.defaultString(info.getOrderCondition()));
            info.setPaymentMethodCode(StringUtils.defaultString(info.getPaymentMethodCode()));
            info.setPaymentMethodStr(StringUtils.defaultString(info.getPaymentMethodStr()));
            info.setPurchasePerson(StringUtils.defaultString(info.getPurchasePerson()));
            info.setPurchasePersonName(StringUtils.defaultString(info.getPurchasePersonName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新采购订单明细表信息
     *
     * @param modifyPurchaseOrderDetailDto 更新采购订单明细表信息
     * @return 更新采购订单明细表信息
     */
    @Override
    public Boolean update(PurchaseOrderDetailModifyDto modifyPurchaseOrderDetailDto) {
        PurchaseOrderDetail info = PurchaseOrderDetailMapper.INSTANCE.modifyDto2Entity(modifyPurchaseOrderDetailDto);
        if (modifyPurchaseOrderDetailDto.getIsAutoFillSpecial() != null && modifyPurchaseOrderDetailDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyPurchaseOrderDetailDto.getIsAutoFill() != null && modifyPurchaseOrderDetailDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<PurchaseOrderDetail> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(PurchaseOrderDetail::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }

    /**
     * 批量更新采购订单明细表信息
     *
     * @param modifyPurchaseOrderDetailDtos 批量更新采购订单明细表信息
     * @return 批量更新采购订单明细表信息
     */
    @Override
    public Boolean batchUpdate(List<PurchaseOrderDetailModifyDto> modifyPurchaseOrderDetailDtos) {
        for (PurchaseOrderDetailModifyDto modifyPurchaseOrderDetailDto : modifyPurchaseOrderDetailDtos) {
            PurchaseOrderDetail info = PurchaseOrderDetailMapper.INSTANCE.modifyDto2Entity(modifyPurchaseOrderDetailDto);
            if (modifyPurchaseOrderDetailDto.getIsAutoFillSpecial() != null && modifyPurchaseOrderDetailDto.getIsAutoFillSpecial()) {
                VOUtil.fillUpdateSpecial(info);
            }
            if (modifyPurchaseOrderDetailDto.getIsAutoFill() != null && modifyPurchaseOrderDetailDto.getIsAutoFill()) {
                VOUtil.fillUpdate(info);
            }

            UpdateWrapper<PurchaseOrderDetail> updateWrapper = new UpdateWrapper<>();
            updateWrapper.lambda().eq(PurchaseOrderDetail::getId, info.getId());
            dao.update(info, updateWrapper);
        }

        return Boolean.TRUE;
    }


    /**
     * 删除采购订单明细表信息
     *
     * @param id 采购订单明细表Id
     * @return 删除采购订单明细表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<PurchaseOrderDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PurchaseOrderDetail::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询采购订单明细表 信息
     *
     * @param queryPurchaseOrderDetailDto 查询采购订单明细表dto
     * @return 采购订单明细表 信息
     */
    @Override
    public PurchaseOrderDetail queryByModel(PurchaseOrderDetailQueryDto queryPurchaseOrderDetailDto) {
        QueryWrapper<PurchaseOrderDetail> queryWrapper = buildQueryWrapper(queryPurchaseOrderDetailDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据采购订单明细表ID查询采购订单明细表信息
     *
     * @param id 采购订单明细表ID
     * @return 根据采购订单明细表ID查询采购订单明细表信息
     */
    @Override
    public PurchaseOrderDetail queryById(String id) {
        QueryWrapper<PurchaseOrderDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PurchaseOrderDetail::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询采购订单明细表列表（不分页）
     *
     * @param queryPurchaseOrderDetailDto 查询采购订单明细表dto
     * @return 采购订单明细表列表
     */
    @Override
    public List<PurchaseOrderDetail> queryList(PurchaseOrderDetailQueryDto queryPurchaseOrderDetailDto) {

        // 1、查询采购订单明细表列表信息
        return dao.selectList(buildQueryWrapper(queryPurchaseOrderDetailDto));
    }


    /**
     * 分页查询采购订单明细表列表
     *
     * @param queryPurchaseOrderDetailDto 查询采购订单明细表dto
     * @return 采购订单明细表列表
     */
    @Override
    public PageInfo<PurchaseOrderDetailViewDto> queryPurchaseOrderDetailPage(PurchaseOrderDetailQueryDto queryPurchaseOrderDetailDto) {
        if (queryPurchaseOrderDetailDto.getIndex() != null && queryPurchaseOrderDetailDto.getSize() != null) {
            PageHelper.startPage(queryPurchaseOrderDetailDto.getIndex(), queryPurchaseOrderDetailDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询采购订单明细表列表信息
        List<PurchaseOrderDetail> infoList = dao.selectList(buildQueryWrapper(queryPurchaseOrderDetailDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<PurchaseOrderDetail> srcPageInfo = new PageInfo<>(infoList);

        return PurchaseOrderDetailMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询采购订单明细表条件信息
     *
     * @param queryPurchaseOrderDetailDto 查询采购订单明细表dto
     * @return 查询采购订单明细表条件
     */
    private QueryWrapper<PurchaseOrderDetail> buildQueryWrapper(PurchaseOrderDetailQueryDto queryPurchaseOrderDetailDto) {
        QueryWrapper<PurchaseOrderDetail> queryWrapper = QueryWrapperUtil.buildQueryWrapper(queryPurchaseOrderDetailDto);

        if (Boolean.TRUE.equals(queryPurchaseOrderDetailDto.getOutOrderInfoFlag())) {
            queryWrapper.isNotNull("purchase_order_number");
        }
        return queryWrapper;
    }
}
