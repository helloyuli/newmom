package com.cnatii.mom.wms.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.wms.dto.add.StockReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.StockReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.InReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.query.StockReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.StockReceiptViewDto;
import com.cnatii.mom.wms.biz.StockReceiptBiz;
import com.cnatii.mom.wms.dao.StockReceiptDao;
import com.cnatii.mom.wms.entity.InReceipt;
import com.cnatii.mom.wms.entity.StockReceipt;
import com.cnatii.mom.wms.mapper.StockReceiptMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * WMS库存表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-04-20
 */
@Service
public class StockReceiptBizImpl extends ServiceImpl<StockReceiptDao, StockReceipt> implements StockReceiptBiz {

    private final StockReceiptDao dao;

    @Autowired(required = false)
    public StockReceiptBizImpl(StockReceiptDao dao) {
        this.dao = dao;
    }


    /**
     * 新增WMS库存表信息
     *
     * @param addStockReceiptDto 新增WMS库存表信息
     * @return 新增WMS库存表信息
     */
    @Override
    public StockReceipt add(StockReceiptAddDto addStockReceiptDto) {
        StockReceipt info = StockReceiptMapper.INSTANCE.addDto2Entity(addStockReceiptDto);
        if (addStockReceiptDto.getIsAutoFillSpecial() != null && addStockReceiptDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addStockReceiptDto.getIsAutoFill() != null && addStockReceiptDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setWarehouseId(StringUtils.defaultString(info.getWarehouseId()));
        info.setAreaId(StringUtils.defaultString(info.getAreaId()));
        info.setLocationId(StringUtils.defaultString(info.getLocationId()));
        info.setInputUserName(StringUtils.defaultString(info.getInputUserName()));
        info.setInputUserId(StringUtils.defaultString(info.getInputUserId()));
        info.setMaterialCode(StringUtils.defaultString(info.getMaterialCode()));
        info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
        info.setRemarks(StringUtils.defaultString(info.getRemarks()));

        dao.insert(info);

        return info;
    }


    /**
     * 批量新增WMS库存表信息
     *
     * @param addStockReceiptDtoList 批量新增WMS库存表信息
     * @return 批量新增WMS库存表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<StockReceiptAddDto> addStockReceiptDtoList) {
        List<StockReceipt> infoList = StockReceiptMapper.INSTANCE.addDtoList2Entity(addStockReceiptDtoList);
        if (addStockReceiptDtoList.get(0).getIsAutoFill() != null && addStockReceiptDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        for (StockReceipt info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setWarehouseId(StringUtils.defaultString(info.getWarehouseId()));
            info.setAreaId(StringUtils.defaultString(info.getAreaId()));
            info.setLocationId(StringUtils.defaultString(info.getLocationId()));
            info.setInputUserName(StringUtils.defaultString(info.getInputUserName()));
            info.setInputUserId(StringUtils.defaultString(info.getInputUserId()));
            info.setMaterialCode(StringUtils.defaultString(info.getMaterialCode()));
            info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
            info.setRemarks(StringUtils.defaultString(info.getRemarks()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新WMS库存表信息
     *
     * @param modifyStockReceiptDto 更新WMS库存表信息
     * @return 更新WMS库存表信息
     */
    @Override
    public Boolean update(StockReceiptModifyDto modifyStockReceiptDto) {
        StockReceipt info = StockReceiptMapper.INSTANCE.modifyDto2Entity(modifyStockReceiptDto);
        if (modifyStockReceiptDto.getIsAutoFillSpecial() != null && modifyStockReceiptDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyStockReceiptDto.getIsAutoFill() != null && modifyStockReceiptDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<StockReceipt> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(StockReceipt::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除WMS库存表信息
     *
     * @param id WMS库存表Id
     * @return 删除WMS库存表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<StockReceipt> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(StockReceipt::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询WMS库存表 信息
     *
     * @param queryStockReceiptDto 查询WMS库存表dto
     * @return WMS库存表 信息
     */
    @Override
    public StockReceipt queryByModel(StockReceiptQueryDto queryStockReceiptDto) {
        QueryWrapper<StockReceipt> queryWrapper = buildQueryWrapper(queryStockReceiptDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据WMS库存表ID查询WMS库存表信息
     *
     * @param id WMS库存表ID
     * @return 根据WMS库存表ID查询WMS库存表信息
     */
    @Override
    public StockReceipt queryById(String id) {
        QueryWrapper<StockReceipt> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(StockReceipt::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询WMS库存表列表（不分页）
     *
     * @param queryStockReceiptDto 查询WMS库存表dto
     * @return WMS库存表列表
     */
    @Override
    public List<StockReceipt> queryList(StockReceiptQueryDto queryStockReceiptDto) {

        // 1、查询WMS库存表列表信息
        return dao.selectList(buildQueryWrapper(queryStockReceiptDto));
    }


    /**
     * 分页查询WMS库存表列表
     *
     * @param queryStockReceiptDto 查询WMS库存表dto
     * @return WMS库存表列表
     */
    @Override
    public PageInfo<StockReceiptViewDto> queryStockReceiptPage(StockReceiptQueryDto queryStockReceiptDto) {
        if (queryStockReceiptDto.getIndex() != null && queryStockReceiptDto.getSize() != null) {
            PageHelper.startPage(queryStockReceiptDto.getIndex(), queryStockReceiptDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询WMS库存表列表信息
        List<StockReceipt> infoList = dao.selectList(buildQueryWrapper(queryStockReceiptDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<StockReceipt> srcPageInfo = new PageInfo<>(infoList);

        return StockReceiptMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<StockReceipt> buildQueryWrapper(StockReceiptQueryDto queryDto) {
        QueryWrapper<StockReceipt> queryWrapper = QueryWrapperUtil.buildQueryWrapper(queryDto);
        if (CollUtil.isNotEmpty(queryDto.getSelectColumns())) {
            queryWrapper.select(queryDto.getSelectColumns());
        }

        if (queryDto.getIsItNull()!= null){
            queryWrapper.eq("area_id", queryDto.getEqAreaId()==null?"":queryDto.getEqAreaId());
            queryWrapper.eq("location_id", queryDto.getEqLocationId()==null?"":queryDto.getEqLocationId());
        }
        if (CollUtil.isNotEmpty(queryDto.getGroupByColumns())) {
            queryWrapper.groupBy(queryDto.getGroupByColumns());
        }

        return queryWrapper;
    }
}
