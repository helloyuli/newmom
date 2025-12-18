package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.OperationRecordsAddDto;
import com.cnatii.mom.common.product.dto.modify.OperationRecordsModifyDto;
import com.cnatii.mom.common.product.dto.query.OperationRecordsQueryDto;
import com.cnatii.mom.common.product.dto.view.OperationRecordsViewDto;
import com.cnatii.mom.product.biz.OperationRecordsBiz;
import com.cnatii.mom.product.dao.OperationRecordsDao;
import com.cnatii.mom.product.entity.OperationRecords;
import com.cnatii.mom.product.mapper.OperationRecordsMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 采购销售订单操作记录 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-05-10
 */
@Service
public class OperationRecordsBizImpl extends ServiceImpl<OperationRecordsDao, OperationRecords> implements OperationRecordsBiz {

    private final OperationRecordsDao dao;

    @Autowired(required = false)
    public OperationRecordsBizImpl(OperationRecordsDao dao) {
        this.dao = dao;
    }


    /**
     * 新增采购销售订单操作记录信息
     *
     * @param addOperationRecordsDto 新增采购销售订单操作记录信息
     * @return 新增采购销售订单操作记录信息
     */
    @Override
    public Boolean add(OperationRecordsAddDto addOperationRecordsDto) {
        OperationRecords info = OperationRecordsMapper.INSTANCE.addDto2Entity(addOperationRecordsDto);
        if (addOperationRecordsDto.getIsAutoFillSpecial() != null && addOperationRecordsDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addOperationRecordsDto.getIsAutoFill() != null && addOperationRecordsDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setProcurementOrderId(StringUtils.defaultString(info.getProcurementOrderId()));
        info.setHandlingPersonnel(StringUtils.defaultString(info.getHandlingPersonnel()));
        info.setRemark(StringUtils.defaultString(info.getRemark()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增采购销售订单操作记录信息
     *
     * @param addOperationRecordsDtoList 批量新增采购销售订单操作记录信息
     * @return 批量新增采购销售订单操作记录信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<OperationRecordsAddDto> addOperationRecordsDtoList) {
        List<OperationRecords> infoList = OperationRecordsMapper.INSTANCE.addDtoList2Entity(addOperationRecordsDtoList);
        if (addOperationRecordsDtoList.get(0).getIsAutoFill() != null && addOperationRecordsDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        for (OperationRecords info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setProcurementOrderId(StringUtils.defaultString(info.getProcurementOrderId()));
            info.setHandlingPersonnel(StringUtils.defaultString(info.getHandlingPersonnel()));
            info.setRemark(StringUtils.defaultString(info.getRemark()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新采购销售订单操作记录信息
     *
     * @param modifyOperationRecordsDto 更新采购销售订单操作记录信息
     * @return 更新采购销售订单操作记录信息
     */
    @Override
    public Boolean update(OperationRecordsModifyDto modifyOperationRecordsDto) {
        OperationRecords info = OperationRecordsMapper.INSTANCE.modifyDto2Entity(modifyOperationRecordsDto);
        if (modifyOperationRecordsDto.getIsAutoFillSpecial() != null && modifyOperationRecordsDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyOperationRecordsDto.getIsAutoFill() != null && modifyOperationRecordsDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<OperationRecords> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(OperationRecords::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除采购销售订单操作记录信息
     *
     * @param id 采购销售订单操作记录Id
     * @return 删除采购销售订单操作记录信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<OperationRecords> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(OperationRecords::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询采购销售订单操作记录 信息
     *
     * @param queryOperationRecordsDto 查询采购销售订单操作记录dto
     * @return 采购销售订单操作记录 信息
     */
    @Override
    public OperationRecords queryByModel(OperationRecordsQueryDto queryOperationRecordsDto) {
        QueryWrapper<OperationRecords> queryWrapper = buildQueryWrapper(queryOperationRecordsDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据采购销售订单操作记录ID查询采购销售订单操作记录信息
     *
     * @param id 采购销售订单操作记录ID
     * @return 根据采购销售订单操作记录ID查询采购销售订单操作记录信息
     */
    @Override
    public OperationRecords queryById(String id) {
        QueryWrapper<OperationRecords> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(OperationRecords::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询采购销售订单操作记录列表（不分页）
     *
     * @param queryOperationRecordsDto 查询采购销售订单操作记录dto
     * @return 采购销售订单操作记录列表
     */
    @Override
    public List<OperationRecords> queryList(OperationRecordsQueryDto queryOperationRecordsDto) {

        // 1、查询采购销售订单操作记录列表信息
        return dao.selectList(buildQueryWrapper(queryOperationRecordsDto));
    }


    /**
     * 分页查询采购销售订单操作记录列表
     *
     * @param queryOperationRecordsDto 查询采购销售订单操作记录dto
     * @return 采购销售订单操作记录列表
     */
    @Override
    public PageInfo<OperationRecordsViewDto> queryOperationRecordsPage(OperationRecordsQueryDto queryOperationRecordsDto) {
        if (queryOperationRecordsDto.getIndex() != null && queryOperationRecordsDto.getSize() != null) {
            PageHelper.startPage(queryOperationRecordsDto.getIndex(), queryOperationRecordsDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询采购销售订单操作记录列表信息
        List<OperationRecords> infoList = dao.selectList(buildQueryWrapper(queryOperationRecordsDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<OperationRecords> srcPageInfo = new PageInfo<>(infoList);

        return OperationRecordsMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询采购销售订单操作记录条件信息
     *
     * @param queryOperationRecordsDto 查询采购销售订单操作记录dto
     * @return 查询采购销售订单操作记录条件
     */
    private QueryWrapper<OperationRecords> buildQueryWrapper(OperationRecordsQueryDto queryOperationRecordsDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryOperationRecordsDto);
    }
}
