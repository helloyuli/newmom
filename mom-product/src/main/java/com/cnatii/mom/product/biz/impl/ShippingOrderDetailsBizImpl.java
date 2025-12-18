package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.ShippingOrderDetailsAddDto;
import com.cnatii.mom.common.product.dto.modify.ShippingOrderDetailsModifyDto;
import com.cnatii.mom.common.product.dto.query.ShippingOrderDetailsQueryDto;
import com.cnatii.mom.common.product.dto.view.ShippingOrderDetailsViewDto;
import com.cnatii.mom.product.biz.ShippingOrderDetailsBiz;
import com.cnatii.mom.product.dao.ShippingOrderDetailsDao;
import com.cnatii.mom.product.entity.ShippingOrderDetails;
import com.cnatii.mom.product.mapper.ShippingOrderDetailsMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 发货单详情 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-05-13
 */
@Service
public class ShippingOrderDetailsBizImpl extends ServiceImpl<ShippingOrderDetailsDao, ShippingOrderDetails> implements ShippingOrderDetailsBiz {

    private final ShippingOrderDetailsDao dao;

    @Autowired(required = false)
    public ShippingOrderDetailsBizImpl(ShippingOrderDetailsDao dao) {
        this.dao = dao;
    }


    /**
     * 新增发货单详情信息
     *
     * @param addShippingOrderDetailsDto 新增发货单详情信息
     * @return 新增发货单详情信息
     */
    @Override
    public Boolean add(ShippingOrderDetailsAddDto addShippingOrderDetailsDto) {
        ShippingOrderDetails info = ShippingOrderDetailsMapper.INSTANCE.addDto2Entity(addShippingOrderDetailsDto);
        if (addShippingOrderDetailsDto.getIsAutoFillSpecial() != null && addShippingOrderDetailsDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addShippingOrderDetailsDto.getIsAutoFill() != null && addShippingOrderDetailsDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setDeliveryDyelot(StringUtils.defaultString(info.getDeliveryDyelot()));
        info.setMaterialType(StringUtils.defaultString(info.getMaterialType()));
        info.setProductCode(StringUtils.defaultString(info.getProductCode()));
        info.setMaterialCode(StringUtils.defaultString(info.getMaterialCode()));
        info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
        info.setColor(StringUtils.defaultString(info.getColor()));
        info.setUsePart(StringUtils.defaultString(info.getUsePart()));
        info.setPartCode(StringUtils.defaultString(info.getPartCode()));
        info.setColorComparisonStandard(StringUtils.defaultString(info.getColorComparisonStandard()));
        info.setClashingColorInformation(StringUtils.defaultString(info.getClashingColorInformation()));
        info.setUnit(StringUtils.defaultString(info.getUnit()));
        info.setRemark(StringUtils.defaultString(info.getRemark()));
        info.setIngredient(StringUtils.defaultString(info.getIngredient()));
        info.setYarnCount(StringUtils.defaultString(info.getYarnCount()));
        info.setFabricFunctionality(StringUtils.defaultString(info.getFabricFunctionality()));
        info.setFabricFinish(StringUtils.defaultString(info.getFabricFinish()));
        info.setPrintProperties(StringUtils.defaultString(info.getPrintProperties()));
        info.setFabricCheckMemo(StringUtils.defaultString(info.getFabricCheckMemo()));
        info.setFabricColorMatch(StringUtils.defaultString(info.getFabricColorMatch()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增发货单详情信息
     *
     * @param addShippingOrderDetailsDtoList 批量新增发货单详情信息
     * @return 批量新增发货单详情信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ShippingOrderDetailsAddDto> addShippingOrderDetailsDtoList) {
        List<ShippingOrderDetails> infoList = ShippingOrderDetailsMapper.INSTANCE.addDtoList2Entity(addShippingOrderDetailsDtoList);
        if (addShippingOrderDetailsDtoList.get(0).getIsAutoFill() != null && addShippingOrderDetailsDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        for (ShippingOrderDetails info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setDeliveryDyelot(StringUtils.defaultString(info.getDeliveryDyelot()));
            info.setMaterialType(StringUtils.defaultString(info.getMaterialType()));
            info.setProductCode(StringUtils.defaultString(info.getProductCode()));
            info.setMaterialCode(StringUtils.defaultString(info.getMaterialCode()));
            info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
            info.setColor(StringUtils.defaultString(info.getColor()));
            info.setUsePart(StringUtils.defaultString(info.getUsePart()));
            info.setPartCode(StringUtils.defaultString(info.getPartCode()));
            info.setColorComparisonStandard(StringUtils.defaultString(info.getColorComparisonStandard()));
            info.setClashingColorInformation(StringUtils.defaultString(info.getClashingColorInformation()));
            info.setUnit(StringUtils.defaultString(info.getUnit()));
            info.setRemark(StringUtils.defaultString(info.getRemark()));
            info.setIngredient(StringUtils.defaultString(info.getIngredient()));
            info.setYarnCount(StringUtils.defaultString(info.getYarnCount()));
            info.setFabricFunctionality(StringUtils.defaultString(info.getFabricFunctionality()));
            info.setFabricFinish(StringUtils.defaultString(info.getFabricFinish()));
            info.setPrintProperties(StringUtils.defaultString(info.getPrintProperties()));
            info.setFabricCheckMemo(StringUtils.defaultString(info.getFabricCheckMemo()));
            info.setFabricColorMatch(StringUtils.defaultString(info.getFabricColorMatch()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新发货单详情信息
     *
     * @param modifyShippingOrderDetailsDto 更新发货单详情信息
     * @return 更新发货单详情信息
     */
    @Override
    public Boolean update(ShippingOrderDetailsModifyDto modifyShippingOrderDetailsDto) {
        ShippingOrderDetails info = ShippingOrderDetailsMapper.INSTANCE.modifyDto2Entity(modifyShippingOrderDetailsDto);
        if (modifyShippingOrderDetailsDto.getIsAutoFillSpecial() != null && modifyShippingOrderDetailsDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyShippingOrderDetailsDto.getIsAutoFill() != null && modifyShippingOrderDetailsDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ShippingOrderDetails> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ShippingOrderDetails::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除发货单详情信息
     *
     * @param id 发货单详情Id
     * @return 删除发货单详情信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ShippingOrderDetails> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ShippingOrderDetails::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询发货单详情 信息
     *
     * @param queryShippingOrderDetailsDto 查询发货单详情dto
     * @return 发货单详情 信息
     */
    @Override
    public ShippingOrderDetails queryByModel(ShippingOrderDetailsQueryDto queryShippingOrderDetailsDto) {
        QueryWrapper<ShippingOrderDetails> queryWrapper = buildQueryWrapper(queryShippingOrderDetailsDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据发货单详情ID查询发货单详情信息
     *
     * @param id 发货单详情ID
     * @return 根据发货单详情ID查询发货单详情信息
     */
    @Override
    public ShippingOrderDetails queryById(String id) {
        QueryWrapper<ShippingOrderDetails> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ShippingOrderDetails::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询发货单详情列表（不分页）
     *
     * @param queryShippingOrderDetailsDto 查询发货单详情dto
     * @return 发货单详情列表
     */
    @Override
    public List<ShippingOrderDetails> queryList(ShippingOrderDetailsQueryDto queryShippingOrderDetailsDto) {

        // 1、查询发货单详情列表信息
        return dao.selectList(buildQueryWrapper(queryShippingOrderDetailsDto));
    }


    /**
     * 分页查询发货单详情列表
     *
     * @param queryShippingOrderDetailsDto 查询发货单详情dto
     * @return 发货单详情列表
     */
    @Override
    public PageInfo<ShippingOrderDetailsViewDto> queryShippingOrderDetailsPage(ShippingOrderDetailsQueryDto queryShippingOrderDetailsDto) {
        if (queryShippingOrderDetailsDto.getIndex() != null && queryShippingOrderDetailsDto.getSize() != null) {
            PageHelper.startPage(queryShippingOrderDetailsDto.getIndex(), queryShippingOrderDetailsDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询发货单详情列表信息
        List<ShippingOrderDetails> infoList = dao.selectList(buildQueryWrapper(queryShippingOrderDetailsDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ShippingOrderDetails> srcPageInfo = new PageInfo<>(infoList);

        return ShippingOrderDetailsMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询发货单详情条件信息
     *
     * @param queryShippingOrderDetailsDto 查询发货单详情dto
     * @return 查询发货单详情条件
     */
    private QueryWrapper<ShippingOrderDetails> buildQueryWrapper(ShippingOrderDetailsQueryDto queryShippingOrderDetailsDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryShippingOrderDetailsDto);
    }
}
