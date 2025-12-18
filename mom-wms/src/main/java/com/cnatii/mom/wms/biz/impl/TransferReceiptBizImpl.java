package com.cnatii.mom.wms.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.wms.dto.add.TransferReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.TransferReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.InReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.query.TransferReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.TransferReceiptViewDto;
import com.cnatii.mom.wms.biz.TransferReceiptBiz;
import com.cnatii.mom.wms.dao.TransferReceiptDao;
import com.cnatii.mom.wms.entity.InReceipt;
import com.cnatii.mom.wms.entity.TransferReceipt;
import com.cnatii.mom.wms.mapper.TransferReceiptMapper;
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
 * 物料调拨单 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-07-08
 */
@Service
public class TransferReceiptBizImpl extends ServiceImpl<TransferReceiptDao, TransferReceipt> implements TransferReceiptBiz {

    private final TransferReceiptDao dao;

    @Autowired(required = false)
    public TransferReceiptBizImpl(TransferReceiptDao dao) {
        this.dao = dao;
    }


    /**
     * 新增物料调拨单信息
     *
     * @param addTransferReceiptDto 新增物料调拨单信息
     * @return 新增物料调拨单信息
     */
    @Override
    public Boolean add(TransferReceiptAddDto addTransferReceiptDto) {
        TransferReceipt info = TransferReceiptMapper.INSTANCE.addDto2Entity(addTransferReceiptDto);
        if (addTransferReceiptDto.getIsAutoFillSpecial() != null && addTransferReceiptDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addTransferReceiptDto.getIsAutoFill() != null && addTransferReceiptDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setTransferOrderNumber(StringUtils.defaultString(info.getTransferOrderNumber()));
        info.setMaterialCode(StringUtils.defaultString(info.getMaterialCode()));
        info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
        info.setMaterialType(StringUtils.defaultString(info.getMaterialType()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setColor(StringUtils.defaultString(info.getColor()));
        info.setTransferArticleNo(StringUtils.defaultString(info.getTransferArticleNo()));
        info.setReviewedBy(StringUtils.defaultString(info.getReviewedBy()));
        info.setRemarks(StringUtils.defaultString(info.getRemarks()));

        return dao.insert(info) > 0;
    }

    @Override
    public TransferReceipt addDto(TransferReceiptAddDto addTransferReceiptDto) {
        TransferReceipt info = TransferReceiptMapper.INSTANCE.addDto2Entity(addTransferReceiptDto);
        if (addTransferReceiptDto.getIsAutoFillSpecial() != null && addTransferReceiptDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addTransferReceiptDto.getIsAutoFill() != null && addTransferReceiptDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setTransferOrderNumber(StringUtils.defaultString(info.getTransferOrderNumber()));
        info.setMaterialCode(StringUtils.defaultString(info.getMaterialCode()));
        info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
        info.setMaterialType(StringUtils.defaultString(info.getMaterialType()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setColor(StringUtils.defaultString(info.getColor()));
        info.setTransferArticleNo(StringUtils.defaultString(info.getTransferArticleNo()));
        info.setReviewedBy(StringUtils.defaultString(info.getReviewedBy()));
        info.setRemarks(StringUtils.defaultString(info.getRemarks()));
        dao.insert(info);

        return info;
    }


    /**
     * 批量新增物料调拨单信息
     *
     * @param addTransferReceiptDtoList 批量新增物料调拨单信息
     * @return 批量新增物料调拨单信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<TransferReceiptAddDto> addTransferReceiptDtoList) {
        List<TransferReceipt> infoList = TransferReceiptMapper.INSTANCE.addDtoList2Entity(addTransferReceiptDtoList);
        if (addTransferReceiptDtoList.get(0).getIsAutoFill() != null && addTransferReceiptDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addTransferReceiptDtoList.get(0).getIsAutoFillSpecial() != null && addTransferReceiptDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (TransferReceipt info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setTransferOrderNumber(StringUtils.defaultString(info.getTransferOrderNumber()));
            info.setMaterialCode(StringUtils.defaultString(info.getMaterialCode()));
            info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
            info.setMaterialType(StringUtils.defaultString(info.getMaterialType()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setColor(StringUtils.defaultString(info.getColor()));
            info.setTransferArticleNo(StringUtils.defaultString(info.getTransferArticleNo()));
            info.setReviewedBy(StringUtils.defaultString(info.getReviewedBy()));
            info.setRemarks(StringUtils.defaultString(info.getRemarks()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新物料调拨单信息
     *
     * @param modifyTransferReceiptDto 更新物料调拨单信息
     * @return 更新物料调拨单信息
     */
    @Override
    public Boolean update(TransferReceiptModifyDto modifyTransferReceiptDto) {
        TransferReceipt info = TransferReceiptMapper.INSTANCE.modifyDto2Entity(modifyTransferReceiptDto);
        if (modifyTransferReceiptDto.getIsAutoFillSpecial() != null && modifyTransferReceiptDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyTransferReceiptDto.getIsAutoFill() != null && modifyTransferReceiptDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<TransferReceipt> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(TransferReceipt::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除物料调拨单信息
     *
     * @param id 物料调拨单Id
     * @return 删除物料调拨单信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<TransferReceipt> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TransferReceipt::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询物料调拨单 信息
     *
     * @param queryTransferReceiptDto 查询物料调拨单dto
     * @return 物料调拨单 信息
     */
    @Override
    public TransferReceipt queryByModel(TransferReceiptQueryDto queryTransferReceiptDto) {
        QueryWrapper<TransferReceipt> queryWrapper = buildQueryWrapper(queryTransferReceiptDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据物料调拨单ID查询物料调拨单信息
     *
     * @param id 物料调拨单ID
     * @return 根据物料调拨单ID查询物料调拨单信息
     */
    @Override
    public TransferReceipt queryById(String id) {
        QueryWrapper<TransferReceipt> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TransferReceipt::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询物料调拨单列表（不分页）
     *
     * @param queryTransferReceiptDto 查询物料调拨单dto
     * @return 物料调拨单列表
     */
    @Override
    public List<TransferReceipt> queryList(TransferReceiptQueryDto queryTransferReceiptDto) {

        // 1、查询物料调拨单列表信息
        return dao.selectList(buildQueryWrapper(queryTransferReceiptDto));
    }


    /**
     * 分页查询物料调拨单列表
     *
     * @param queryTransferReceiptDto 查询物料调拨单dto
     * @return 物料调拨单列表
     */
    @Override
    public PageInfo<TransferReceiptViewDto> queryTransferReceiptPage(TransferReceiptQueryDto queryTransferReceiptDto) {
        if (queryTransferReceiptDto.getIndex() != null && queryTransferReceiptDto.getSize() != null) {
            PageHelper.startPage(queryTransferReceiptDto.getIndex(), queryTransferReceiptDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询物料调拨单列表信息
        List<TransferReceipt> infoList = dao.selectList(buildQueryWrapper(queryTransferReceiptDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<TransferReceipt> srcPageInfo = new PageInfo<>(infoList);

        return TransferReceiptMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<TransferReceipt> buildQueryWrapper(TransferReceiptQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
