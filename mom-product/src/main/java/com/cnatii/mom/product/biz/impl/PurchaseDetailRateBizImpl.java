package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.PurchaseDetailRateAddDto;
import com.cnatii.mom.common.product.dto.modify.PurchaseDetailRateModifyDto;
import com.cnatii.mom.common.product.dto.query.PurchaseDetailRateQueryDto;
import com.cnatii.mom.common.product.dto.view.PurchaseDetailRateViewDto;
import com.cnatii.mom.product.biz.PurchaseDetailRateBiz;
import com.cnatii.mom.product.dao.PurchaseDetailRateDao;
import com.cnatii.mom.product.entity.PurchaseDetailRate;
import com.cnatii.mom.product.mapper.PurchaseDetailRateMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 采购订单详情料率表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-05-16
 */
@Service
public class PurchaseDetailRateBizImpl extends ServiceImpl<PurchaseDetailRateDao, PurchaseDetailRate> implements PurchaseDetailRateBiz {

    private final PurchaseDetailRateDao dao;

    @Autowired(required = false)
    public PurchaseDetailRateBizImpl(PurchaseDetailRateDao dao) {
        this.dao = dao;
    }


    /**
     * 新增采购订单详情料率表信息
     *
     * @param addPurchaseDetailRateDto 新增采购订单详情料率表信息
     * @return 新增采购订单详情料率表信息
     */
    @Override
    public Boolean add(PurchaseDetailRateAddDto addPurchaseDetailRateDto) {
        PurchaseDetailRate info = PurchaseDetailRateMapper.INSTANCE.addDto2Entity(addPurchaseDetailRateDto);
        if (addPurchaseDetailRateDto.getIsAutoFillSpecial() != null && addPurchaseDetailRateDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addPurchaseDetailRateDto.getIsAutoFill() != null && addPurchaseDetailRateDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setPurchaseDetailId(StringUtils.defaultString(info.getPurchaseDetailId()));
        info.setPassRateName(StringUtils.defaultString(info.getPassRateName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增采购订单详情料率表信息
     *
     * @param addPurchaseDetailRateDtoList 批量新增采购订单详情料率表信息
     * @return 批量新增采购订单详情料率表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<PurchaseDetailRateAddDto> addPurchaseDetailRateDtoList) {
        List<PurchaseDetailRate> infoList = PurchaseDetailRateMapper.INSTANCE.addDtoList2Entity(addPurchaseDetailRateDtoList);
        if (addPurchaseDetailRateDtoList.get(0).getIsAutoFill() != null && addPurchaseDetailRateDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addPurchaseDetailRateDtoList.get(0).getIsAutoFillSpecial() != null && addPurchaseDetailRateDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (PurchaseDetailRate info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setPurchaseDetailId(StringUtils.defaultString(info.getPurchaseDetailId()));
            info.setPassRateName(StringUtils.defaultString(info.getPassRateName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新采购订单详情料率表信息
     *
     * @param modifyPurchaseDetailRateDto 更新采购订单详情料率表信息
     * @return 更新采购订单详情料率表信息
     */
    @Override
    public Boolean update(PurchaseDetailRateModifyDto modifyPurchaseDetailRateDto) {
        PurchaseDetailRate info = PurchaseDetailRateMapper.INSTANCE.modifyDto2Entity(modifyPurchaseDetailRateDto);
        if (modifyPurchaseDetailRateDto.getIsAutoFillSpecial() != null && modifyPurchaseDetailRateDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyPurchaseDetailRateDto.getIsAutoFill() != null && modifyPurchaseDetailRateDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<PurchaseDetailRate> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(PurchaseDetailRate::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除采购订单详情料率表信息
     *
     * @param id 采购订单详情料率表Id
     * @return 删除采购订单详情料率表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<PurchaseDetailRate> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PurchaseDetailRate::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 删除采购订单详情料率表信息
     *
     * @param idList 采购订单详情料率表Id
     * @return 删除采购订单详情料率表信息
     */
    @Override
    public Boolean deleteBatch(List<String> idList) {
        QueryWrapper<PurchaseDetailRate> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().in(PurchaseDetailRate::getId, idList);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询采购订单详情料率表 信息
     *
     * @param queryPurchaseDetailRateDto 查询采购订单详情料率表dto
     * @return 采购订单详情料率表 信息
     */
    @Override
    public PurchaseDetailRate queryByModel(PurchaseDetailRateQueryDto queryPurchaseDetailRateDto) {
        QueryWrapper<PurchaseDetailRate> queryWrapper = buildQueryWrapper(queryPurchaseDetailRateDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据采购订单详情料率表ID查询采购订单详情料率表信息
     *
     * @param id 采购订单详情料率表ID
     * @return 根据采购订单详情料率表ID查询采购订单详情料率表信息
     */
    @Override
    public PurchaseDetailRate queryById(String id) {
        QueryWrapper<PurchaseDetailRate> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PurchaseDetailRate::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询采购订单详情料率表列表（不分页）
     *
     * @param queryPurchaseDetailRateDto 查询采购订单详情料率表dto
     * @return 采购订单详情料率表列表
     */
    @Override
    public List<PurchaseDetailRate> queryList(PurchaseDetailRateQueryDto queryPurchaseDetailRateDto) {

        // 1、查询采购订单详情料率表列表信息
        return dao.selectList(buildQueryWrapper(queryPurchaseDetailRateDto));
    }


    /**
     * 分页查询采购订单详情料率表列表
     *
     * @param queryPurchaseDetailRateDto 查询采购订单详情料率表dto
     * @return 采购订单详情料率表列表
     */
    @Override
    public PageInfo<PurchaseDetailRateViewDto> queryPurchaseDetailRatePage(PurchaseDetailRateQueryDto queryPurchaseDetailRateDto) {
        if (queryPurchaseDetailRateDto.getIndex() != null && queryPurchaseDetailRateDto.getSize() != null) {
            PageHelper.startPage(queryPurchaseDetailRateDto.getIndex(), queryPurchaseDetailRateDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询采购订单详情料率表列表信息
        List<PurchaseDetailRate> infoList = dao.selectList(buildQueryWrapper(queryPurchaseDetailRateDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<PurchaseDetailRate> srcPageInfo = new PageInfo<>(infoList);

        return PurchaseDetailRateMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询采购订单详情料率表条件信息
     *
     * @param queryPurchaseDetailRateDto 查询采购订单详情料率表dto
     * @return 查询采购订单详情料率表条件
     */
    private QueryWrapper<PurchaseDetailRate> buildQueryWrapper(PurchaseDetailRateQueryDto queryPurchaseDetailRateDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryPurchaseDetailRateDto);
    }
}
