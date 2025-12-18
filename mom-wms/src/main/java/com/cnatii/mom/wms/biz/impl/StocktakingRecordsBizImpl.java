package com.cnatii.mom.wms.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.wms.dto.add.StocktakingRecordsAddDto;
import com.cnatii.mom.common.wms.dto.modify.StocktakingRecordsModifyDto;
import com.cnatii.mom.common.wms.dto.query.InReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.query.StocktakingRecordsQueryDto;
import com.cnatii.mom.common.wms.dto.view.StocktakingRecordsViewDto;
import com.cnatii.mom.wms.biz.StocktakingRecordsBiz;
import com.cnatii.mom.wms.dao.StocktakingRecordsDao;
import com.cnatii.mom.wms.entity.InReceipt;
import com.cnatii.mom.wms.entity.StocktakingRecords;
import com.cnatii.mom.wms.mapper.StocktakingRecordsMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import cn.hutool.core.collection.CollUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 盘点记录 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-10-14
 */
@Service
public class StocktakingRecordsBizImpl extends ServiceImpl<StocktakingRecordsDao, StocktakingRecords> implements StocktakingRecordsBiz {

    private final StocktakingRecordsDao dao;

    @Autowired(required = false)
    public StocktakingRecordsBizImpl(StocktakingRecordsDao dao) {
        this.dao = dao;
    }


    /**
     * 新增盘点记录信息
     *
     * @param addStocktakingRecordsDto 新增盘点记录信息
     * @return 新增盘点记录信息
     */
    @Override
    public Boolean add(StocktakingRecordsAddDto addStocktakingRecordsDto) {
        StocktakingRecords info = StocktakingRecordsMapper.INSTANCE.addDto2Entity(addStocktakingRecordsDto);
        if (addStocktakingRecordsDto.getIsAutoFillSpecial() != null && addStocktakingRecordsDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addStocktakingRecordsDto.getIsAutoFill() != null && addStocktakingRecordsDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setStockReceiptId(StringUtils.defaultString(info.getStockReceiptId()));
        info.setCreateTime(LocalDateTime.now());
        info.setUpdateTime(LocalDateTime.now());

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增盘点记录信息
     *
     * @param addStocktakingRecordsDtoList 批量新增盘点记录信息
     * @return 批量新增盘点记录信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<StocktakingRecordsAddDto> addStocktakingRecordsDtoList) {
        List<StocktakingRecords> infoList = StocktakingRecordsMapper.INSTANCE.addDtoList2Entity(addStocktakingRecordsDtoList);
        if (addStocktakingRecordsDtoList.get(0).getIsAutoFill() != null && addStocktakingRecordsDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addStocktakingRecordsDtoList.get(0).getIsAutoFillSpecial() != null && addStocktakingRecordsDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (StocktakingRecords info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setStockReceiptId(StringUtils.defaultString(info.getStockReceiptId()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新盘点记录信息
     *
     * @param modifyStocktakingRecordsDto 更新盘点记录信息
     * @return 更新盘点记录信息
     */
    @Override
    public Boolean update(StocktakingRecordsModifyDto modifyStocktakingRecordsDto) {
        StocktakingRecords info = StocktakingRecordsMapper.INSTANCE.modifyDto2Entity(modifyStocktakingRecordsDto);
        if (modifyStocktakingRecordsDto.getIsAutoFillSpecial() != null && modifyStocktakingRecordsDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyStocktakingRecordsDto.getIsAutoFill() != null && modifyStocktakingRecordsDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<StocktakingRecords> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(StocktakingRecords::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除盘点记录信息
     *
     * @param id 盘点记录Id
     * @return 删除盘点记录信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<StocktakingRecords> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(StocktakingRecords::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询盘点记录 信息
     *
     * @param queryStocktakingRecordsDto 查询盘点记录dto
     * @return 盘点记录 信息
     */
    @Override
    public StocktakingRecords queryByModel(StocktakingRecordsQueryDto queryStocktakingRecordsDto) {
        QueryWrapper<StocktakingRecords> queryWrapper = buildQueryWrapper(queryStocktakingRecordsDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据盘点记录ID查询盘点记录信息
     *
     * @param id 盘点记录ID
     * @return 根据盘点记录ID查询盘点记录信息
     */
    @Override
    public StocktakingRecords queryById(String id) {
        QueryWrapper<StocktakingRecords> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(StocktakingRecords::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询盘点记录列表（不分页）
     *
     * @param queryStocktakingRecordsDto 查询盘点记录dto
     * @return 盘点记录列表
     */
    @Override
    public List<StocktakingRecords> queryList(StocktakingRecordsQueryDto queryStocktakingRecordsDto) {

        // 1、查询盘点记录列表信息
        return dao.selectList(buildQueryWrapper(queryStocktakingRecordsDto));
    }


    /**
     * 分页查询盘点记录列表
     *
     * @param queryStocktakingRecordsDto 查询盘点记录dto
     * @return 盘点记录列表
     */
    @Override
    public PageInfo<StocktakingRecordsViewDto> queryStocktakingRecordsPage(StocktakingRecordsQueryDto queryStocktakingRecordsDto) {
        if (queryStocktakingRecordsDto.getIndex() != null && queryStocktakingRecordsDto.getSize() != null) {
            PageHelper.startPage(queryStocktakingRecordsDto.getIndex(), queryStocktakingRecordsDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询盘点记录列表信息
        List<StocktakingRecords> infoList = dao.selectList(buildQueryWrapper(queryStocktakingRecordsDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<StocktakingRecords> srcPageInfo = new PageInfo<>(infoList);

        return StocktakingRecordsMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<StocktakingRecords> buildQueryWrapper(StocktakingRecordsQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
