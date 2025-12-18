package com.cnatii.mom.wms.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.wms.dto.add.ReturnTaskDetailsReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.ReturnTaskDetailsReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.InReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.query.ReturnTaskDetailsReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.ReturnTaskDetailsReceiptViewDto;
import com.cnatii.mom.wms.biz.ReturnTaskDetailsReceiptBiz;
import com.cnatii.mom.wms.dao.ReturnTaskDetailsReceiptDao;
import com.cnatii.mom.wms.entity.InReceipt;
import com.cnatii.mom.wms.entity.ReturnTaskDetailsReceipt;
import com.cnatii.mom.wms.mapper.ReturnTaskDetailsReceiptMapper;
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
 * 退货任务明细(退货单) 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-12-27
 */
@Service
public class ReturnTaskDetailsReceiptBizImpl extends ServiceImpl<ReturnTaskDetailsReceiptDao, ReturnTaskDetailsReceipt> implements ReturnTaskDetailsReceiptBiz {

    private final ReturnTaskDetailsReceiptDao dao;

    @Autowired(required = false)
    public ReturnTaskDetailsReceiptBizImpl(ReturnTaskDetailsReceiptDao dao) {
        this.dao = dao;
    }


    /**
     * 新增退货任务明细(退货单)信息
     *
     * @param addReturnTaskDetailsReceiptDto 新增退货任务明细(退货单)信息
     * @return 新增退货任务明细(退货单)信息
     */
    @Override
    public Boolean add(ReturnTaskDetailsReceiptAddDto addReturnTaskDetailsReceiptDto) {
        ReturnTaskDetailsReceipt info = ReturnTaskDetailsReceiptMapper.INSTANCE.addDto2Entity(addReturnTaskDetailsReceiptDto);
        if (addReturnTaskDetailsReceiptDto.getIsAutoFillSpecial() != null && addReturnTaskDetailsReceiptDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addReturnTaskDetailsReceiptDto.getIsAutoFill() != null && addReturnTaskDetailsReceiptDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setReturnDetailNumber(StringUtils.defaultString(info.getReturnDetailNumber()));
        info.setStockDetailsReceiptId(StringUtils.defaultString(info.getStockDetailsReceiptId()));
        info.setShippingOrderDetailsId(StringUtils.defaultString(info.getShippingOrderDetailsId()));
        info.setRemark(StringUtils.defaultString(info.getRemark()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增退货任务明细(退货单)信息
     *
     * @param addReturnTaskDetailsReceiptDtoList 批量新增退货任务明细(退货单)信息
     * @return 批量新增退货任务明细(退货单)信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ReturnTaskDetailsReceiptAddDto> addReturnTaskDetailsReceiptDtoList) {
        List<ReturnTaskDetailsReceipt> infoList = ReturnTaskDetailsReceiptMapper.INSTANCE.addDtoList2Entity(addReturnTaskDetailsReceiptDtoList);
        if (addReturnTaskDetailsReceiptDtoList.get(0).getIsAutoFill() != null && addReturnTaskDetailsReceiptDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addReturnTaskDetailsReceiptDtoList.get(0).getIsAutoFillSpecial() != null && addReturnTaskDetailsReceiptDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (ReturnTaskDetailsReceipt info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setReturnDetailNumber(StringUtils.defaultString(info.getReturnDetailNumber()));
            info.setStockDetailsReceiptId(StringUtils.defaultString(info.getStockDetailsReceiptId()));
            info.setShippingOrderDetailsId(StringUtils.defaultString(info.getShippingOrderDetailsId()));
            info.setRemark(StringUtils.defaultString(info.getRemark()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新退货任务明细(退货单)信息
     *
     * @param modifyReturnTaskDetailsReceiptDto 更新退货任务明细(退货单)信息
     * @return 更新退货任务明细(退货单)信息
     */
    @Override
    public Boolean update(ReturnTaskDetailsReceiptModifyDto modifyReturnTaskDetailsReceiptDto) {
        ReturnTaskDetailsReceipt info = ReturnTaskDetailsReceiptMapper.INSTANCE.modifyDto2Entity(modifyReturnTaskDetailsReceiptDto);
        if (modifyReturnTaskDetailsReceiptDto.getIsAutoFillSpecial() != null && modifyReturnTaskDetailsReceiptDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyReturnTaskDetailsReceiptDto.getIsAutoFill() != null && modifyReturnTaskDetailsReceiptDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ReturnTaskDetailsReceipt> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ReturnTaskDetailsReceipt::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除退货任务明细(退货单)信息
     *
     * @param id 退货任务明细(退货单)Id
     * @return 删除退货任务明细(退货单)信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ReturnTaskDetailsReceipt> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ReturnTaskDetailsReceipt::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询退货任务明细(退货单) 信息
     *
     * @param queryReturnTaskDetailsReceiptDto 查询退货任务明细(退货单)dto
     * @return 退货任务明细(退货单) 信息
     */
    @Override
    public ReturnTaskDetailsReceipt queryByModel(ReturnTaskDetailsReceiptQueryDto queryReturnTaskDetailsReceiptDto) {
        QueryWrapper<ReturnTaskDetailsReceipt> queryWrapper = buildQueryWrapper(queryReturnTaskDetailsReceiptDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据退货任务明细(退货单)ID查询退货任务明细(退货单)信息
     *
     * @param id 退货任务明细(退货单)ID
     * @return 根据退货任务明细(退货单)ID查询退货任务明细(退货单)信息
     */
    @Override
    public ReturnTaskDetailsReceipt queryById(String id) {
        QueryWrapper<ReturnTaskDetailsReceipt> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ReturnTaskDetailsReceipt::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询退货任务明细(退货单)列表（不分页）
     *
     * @param queryReturnTaskDetailsReceiptDto 查询退货任务明细(退货单)dto
     * @return 退货任务明细(退货单)列表
     */
    @Override
    public List<ReturnTaskDetailsReceipt> queryList(ReturnTaskDetailsReceiptQueryDto queryReturnTaskDetailsReceiptDto) {

        // 1、查询退货任务明细(退货单)列表信息
        return dao.selectList(buildQueryWrapper(queryReturnTaskDetailsReceiptDto.setDelFlag(Boolean.FALSE)));
    }


    /**
     * 分页查询退货任务明细(退货单)列表
     *
     * @param queryReturnTaskDetailsReceiptDto 查询退货任务明细(退货单)dto
     * @return 退货任务明细(退货单)列表
     */
    @Override
    public PageInfo<ReturnTaskDetailsReceiptViewDto> queryReturnTaskDetailsReceiptPage(ReturnTaskDetailsReceiptQueryDto queryReturnTaskDetailsReceiptDto) {
        if (queryReturnTaskDetailsReceiptDto.getIndex() != null && queryReturnTaskDetailsReceiptDto.getSize() != null) {
            PageHelper.startPage(queryReturnTaskDetailsReceiptDto.getIndex(), queryReturnTaskDetailsReceiptDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询退货任务明细(退货单)列表信息
        List<ReturnTaskDetailsReceipt> infoList = dao.selectList(buildQueryWrapper(queryReturnTaskDetailsReceiptDto.setDelFlag(Boolean.FALSE)));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ReturnTaskDetailsReceipt> srcPageInfo = new PageInfo<>(infoList);

        return ReturnTaskDetailsReceiptMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<ReturnTaskDetailsReceipt> buildQueryWrapper(ReturnTaskDetailsReceiptQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
