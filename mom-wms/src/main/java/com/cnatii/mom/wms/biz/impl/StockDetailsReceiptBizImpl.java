package com.cnatii.mom.wms.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.wms.dto.add.StockDetailsReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.StockDetailsReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.InReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.query.StockDetailsReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.StockDetailsReceiptViewDto;
import com.cnatii.mom.wms.biz.StockDetailsReceiptBiz;
import com.cnatii.mom.wms.dao.StockDetailsReceiptDao;
import com.cnatii.mom.wms.entity.InReceipt;
import com.cnatii.mom.wms.entity.StockDetailsReceipt;
import com.cnatii.mom.wms.mapper.StockDetailsReceiptMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import cn.hutool.core.collection.CollUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

/**
 * <p>
 * 库存详情表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-07-24
 */
@Service
public class StockDetailsReceiptBizImpl extends ServiceImpl<StockDetailsReceiptDao, StockDetailsReceipt> implements StockDetailsReceiptBiz {

    private final StockDetailsReceiptDao dao;

    @Autowired(required = false)
    public StockDetailsReceiptBizImpl(StockDetailsReceiptDao dao) {
        this.dao = dao;
    }


    /**
     * 新增库存详情表信息
     *
     * @param addStockDetailsReceiptDto 新增库存详情表信息
     * @return 新增库存详情表信息
     */
    @Override
    public StockDetailsReceipt add(StockDetailsReceiptAddDto addStockDetailsReceiptDto) {
        StockDetailsReceipt info = StockDetailsReceiptMapper.INSTANCE.addDto2Entity(addStockDetailsReceiptDto);
        if (addStockDetailsReceiptDto.getIsAutoFillSpecial() != null && addStockDetailsReceiptDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addStockDetailsReceiptDto.getIsAutoFill() != null && addStockDetailsReceiptDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setStockReceiptId(StringUtils.defaultString(info.getStockReceiptId()));
        info.setDeliveryDyelot(StringUtils.defaultString(info.getDeliveryDyelot()));
        info.setColor(StringUtils.defaultString(info.getColor()));
        info.setWidth(StringUtils.defaultString(info.getWidth()));
        info.setGram(StringUtils.defaultString(info.getGram()));
        info.setUnit(StringUtils.defaultString(info.getUnit()));
        info.setMaterialType(StringUtils.defaultString(info.getMaterialType()));
        info.setVolumeNumber(StringUtils.defaultString(info.getVolumeNumber()));
        info.setInReceiptId(StringUtils.defaultString(info.getInReceiptId()));
        info.setRemarks(StringUtils.defaultString(info.getRemarks()));
        dao.insert(info);
        return info;
    }


    /**
     * 批量新增库存详情表信息
     *
     * @param addStockDetailsReceiptDtoList 批量新增库存详情表信息
     * @return 批量新增库存详情表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<StockDetailsReceiptAddDto> addStockDetailsReceiptDtoList) {
        List<StockDetailsReceipt> infoList = StockDetailsReceiptMapper.INSTANCE.addDtoList2Entity(addStockDetailsReceiptDtoList);
        if (addStockDetailsReceiptDtoList.get(0).getIsAutoFill() != null && addStockDetailsReceiptDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addStockDetailsReceiptDtoList.get(0).getIsAutoFillSpecial() != null && addStockDetailsReceiptDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (StockDetailsReceipt info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setStockReceiptId(StringUtils.defaultString(info.getStockReceiptId()));
            info.setDeliveryDyelot(StringUtils.defaultString(info.getDeliveryDyelot()));
            info.setColor(StringUtils.defaultString(info.getColor()));
            info.setWidth(StringUtils.defaultString(info.getWidth()));
            info.setGram(StringUtils.defaultString(info.getGram()));
            info.setUnit(StringUtils.defaultString(info.getUnit()));
            info.setMaterialType(StringUtils.defaultString(info.getMaterialType()));
            info.setVolumeNumber(StringUtils.defaultString(info.getVolumeNumber()));
            info.setInReceiptId(StringUtils.defaultString(info.getInReceiptId()));
            info.setRemarks(StringUtils.defaultString(info.getRemarks()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新库存详情表信息
     *
     * @param modifyStockDetailsReceiptDto 更新库存详情表信息
     * @return 更新库存详情表信息
     */
    @Override
    public Boolean update(StockDetailsReceiptModifyDto modifyStockDetailsReceiptDto) {
        StockDetailsReceipt info = StockDetailsReceiptMapper.INSTANCE.modifyDto2Entity(modifyStockDetailsReceiptDto);
        if (modifyStockDetailsReceiptDto.getIsAutoFillSpecial() != null && modifyStockDetailsReceiptDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyStockDetailsReceiptDto.getIsAutoFill() != null && modifyStockDetailsReceiptDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<StockDetailsReceipt> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(StockDetailsReceipt::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除库存详情表信息
     *
     * @param id 库存详情表Id
     * @return 删除库存详情表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<StockDetailsReceipt> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(StockDetailsReceipt::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询库存详情表 信息
     *
     * @param queryStockDetailsReceiptDto 查询库存详情表dto
     * @return 库存详情表 信息
     */
    @Override
    public StockDetailsReceipt queryByModel(StockDetailsReceiptQueryDto queryStockDetailsReceiptDto) {
        QueryWrapper<StockDetailsReceipt> queryWrapper = buildQueryWrapper(queryStockDetailsReceiptDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据库存详情表ID查询库存详情表信息
     *
     * @param id 库存详情表ID
     * @return 根据库存详情表ID查询库存详情表信息
     */
    @Override
    public StockDetailsReceipt queryById(String id) {
        QueryWrapper<StockDetailsReceipt> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(StockDetailsReceipt::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询库存详情表列表（不分页）
     *
     * @param queryStockDetailsReceiptDto 查询库存详情表dto
     * @return 库存详情表列表
     */
    @Override
    public List<StockDetailsReceipt> queryList(StockDetailsReceiptQueryDto queryStockDetailsReceiptDto) {

        // 1、查询库存详情表列表信息
        return dao.selectList(buildQueryWrapper(queryStockDetailsReceiptDto));
    }


    /**
     * 分页查询库存详情表列表
     *
     * @param queryStockDetailsReceiptDto 查询库存详情表dto
     * @return 库存详情表列表
     */
    @Override
    public PageInfo<StockDetailsReceiptViewDto> queryStockDetailsReceiptPage(StockDetailsReceiptQueryDto queryStockDetailsReceiptDto) {
        if (queryStockDetailsReceiptDto.getIndex() != null && queryStockDetailsReceiptDto.getSize() != null) {
            PageHelper.startPage(queryStockDetailsReceiptDto.getIndex(), queryStockDetailsReceiptDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询库存详情表列表信息
        List<StockDetailsReceipt> infoList = dao.selectList(buildQueryWrapper(queryStockDetailsReceiptDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<StockDetailsReceipt> srcPageInfo = new PageInfo<>(infoList);

        return StockDetailsReceiptMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<StockDetailsReceipt> buildQueryWrapper(StockDetailsReceiptQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
