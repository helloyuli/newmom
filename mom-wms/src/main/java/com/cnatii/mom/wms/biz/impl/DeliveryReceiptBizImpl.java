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
import com.cnatii.mom.common.product.dto.query.BiweeklyPlanItemSnapshotQueryDto;
import com.cnatii.mom.common.wms.dto.add.DeliveryReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.DeliveryReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.DeliveryReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.DeliveryReceiptViewDto;
import com.cnatii.mom.wms.biz.DeliveryReceiptBiz;
import com.cnatii.mom.wms.dao.DeliveryReceiptDao;
import com.cnatii.mom.wms.entity.DeliveryReceipt;
import com.cnatii.mom.wms.mapper.DeliveryReceiptMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

/**
 * <p>
 * WMS收货单主表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-04-12
 */
@Service
public class DeliveryReceiptBizImpl extends ServiceImpl<DeliveryReceiptDao, DeliveryReceipt> implements DeliveryReceiptBiz {

    private final DeliveryReceiptDao dao;

    @Autowired(required = false)
    public DeliveryReceiptBizImpl(DeliveryReceiptDao dao) {
        this.dao = dao;
    }


    /**
     * 新增WMS收货单主表信息
     *
     * @param addDeliveryReceiptDto 新增WMS收货单主表信息
     * @return 新增WMS收货单主表信息
     */
    @Override
    public Boolean add(DeliveryReceiptAddDto addDeliveryReceiptDto) {
        DeliveryReceipt info = DeliveryReceiptMapper.INSTANCE.addDto2Entity(addDeliveryReceiptDto);
        if (addDeliveryReceiptDto.getIsAutoFillSpecial() != null && addDeliveryReceiptDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addDeliveryReceiptDto.getIsAutoFill() != null && addDeliveryReceiptDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setDeliveryNo(StringUtils.defaultString(info.getDeliveryNo()));
        info.setProcureCode(StringUtils.defaultString(info.getProcureCode()));
        info.setProcureBatchCode(StringUtils.defaultString(info.getProcureBatchCode()));
        info.setDeliveryDyelot(StringUtils.defaultString(info.getDeliveryDyelot()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setColor(StringUtils.defaultString(info.getColor()));
        info.setWidth(StringUtils.defaultString(info.getWidth()));
        info.setGram(StringUtils.defaultString(info.getGram()));
        info.setPackaging(StringUtils.defaultString(info.getPackaging()));
        info.setGrade(StringUtils.defaultString(info.getGrade()));
        info.setUnit(StringUtils.defaultString(info.getUnit()));
        info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
        info.setMaterialCode(StringUtils.defaultString(info.getMaterialCode()));
        info.setMaterialType(StringUtils.defaultString(info.getMaterialType()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
        info.setCustomer(StringUtils.defaultString(info.getCustomer()));
        info.setQualityDispose(StringUtils.defaultString(info.getQualityDispose()));
        info.setDeliveryUser(StringUtils.defaultString(info.getDeliveryUser()));
        info.setRemarks(StringUtils.defaultString(info.getRemarks()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增WMS收货单主表信息
     *
     * @param addDeliveryReceiptDtoList 批量新增WMS收货单主表信息
     * @return 批量新增WMS收货单主表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<DeliveryReceipt> batchAdd(List<DeliveryReceiptAddDto> addDeliveryReceiptDtoList) {

        List<DeliveryReceipt> infoList = DeliveryReceiptMapper.INSTANCE.addDtoList2Entity(addDeliveryReceiptDtoList);
        if (addDeliveryReceiptDtoList.get(0).getIsAutoFill() != null && addDeliveryReceiptDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        for (DeliveryReceipt info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setDeliveryNo(StringUtils.defaultString(info.getDeliveryNo()));
            info.setProcureCode(StringUtils.defaultString(info.getProcureCode()));
            info.setProcureBatchCode(StringUtils.defaultString(info.getProcureBatchCode()));
            info.setDeliveryDyelot(StringUtils.defaultString(info.getDeliveryDyelot()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setColor(StringUtils.defaultString(info.getColor()));
            info.setWidth(StringUtils.defaultString(info.getWidth()));
            info.setGram(StringUtils.defaultString(info.getGram()));
            info.setPackaging(StringUtils.defaultString(info.getPackaging()));
            info.setGrade(StringUtils.defaultString(info.getGrade()));
            info.setUnit(StringUtils.defaultString(info.getUnit()));
            info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
            info.setMaterialCode(StringUtils.defaultString(info.getMaterialCode()));
            info.setMaterialType(StringUtils.defaultString(info.getMaterialType()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
            info.setCustomer(StringUtils.defaultString(info.getCustomer()));
            info.setQualityDispose(StringUtils.defaultString(info.getQualityDispose()));
            info.setDeliveryUser(StringUtils.defaultString(info.getDeliveryUser()));
            info.setRemarks(StringUtils.defaultString(info.getRemarks()));
        }
        this.saveBatch(infoList);
        return infoList;
    }

    /**
     * 更新WMS收货单主表信息
     *
     * @param modifyDeliveryReceiptDto 更新WMS收货单主表信息
     * @return 更新WMS收货单主表信息
     */
    @Override
    public Boolean update(DeliveryReceiptModifyDto modifyDeliveryReceiptDto) {
        DeliveryReceipt info = DeliveryReceiptMapper.INSTANCE.modifyDto2Entity(modifyDeliveryReceiptDto);
        if (modifyDeliveryReceiptDto.getIsAutoFillSpecial() != null && modifyDeliveryReceiptDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyDeliveryReceiptDto.getIsAutoFill() != null && modifyDeliveryReceiptDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<DeliveryReceipt> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(DeliveryReceipt::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除WMS收货单主表信息
     *
     * @param id WMS收货单主表Id
     * @return 删除WMS收货单主表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<DeliveryReceipt> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(DeliveryReceipt::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询WMS收货单主表 信息
     *
     * @param queryDeliveryReceiptDto 查询WMS收货单主表dto
     * @return WMS收货单主表 信息
     */
    @Override
    public DeliveryReceipt queryByModel(DeliveryReceiptQueryDto queryDeliveryReceiptDto) {
        QueryWrapper<DeliveryReceipt> queryWrapper = buildQueryWrapper(queryDeliveryReceiptDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据WMS收货单主表ID查询WMS收货单主表信息
     *
     * @param id WMS收货单主表ID
     * @return 根据WMS收货单主表ID查询WMS收货单主表信息
     */
    @Override
    public DeliveryReceipt queryById(String id) {
        QueryWrapper<DeliveryReceipt> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(DeliveryReceipt::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询WMS收货单主表列表（不分页）
     *
     * @param queryDeliveryReceiptDto 查询WMS收货单主表dto
     * @return WMS收货单主表列表
     */
    @Override
    public List<DeliveryReceipt> queryList(DeliveryReceiptQueryDto queryDeliveryReceiptDto) {

        // 1、查询WMS收货单主表列表信息
        return dao.selectList(buildQueryWrapper(queryDeliveryReceiptDto));
    }

    /**
     * 获取收货单统计信息
     *
     * @param queryDto 查询参数
     * @return 收货单统计信息
     */
    @Override
    public List<DeliveryReceiptViewDto> getReceiptStatistics(DeliveryReceiptQueryDto queryDto){
        List<DeliveryReceiptViewDto> receiptStatistics = dao.getReceiptStatistics(queryDto);
        if (CollUtil.isEmpty(receiptStatistics)) {
            return null;
        }

        return receiptStatistics;
    }


    /**
     * 分页查询WMS收货单主表列表
     *
     * @param queryDeliveryReceiptDto 查询WMS收货单主表dto
     * @return WMS收货单主表列表
     */
    @Override
    public PageInfo<DeliveryReceiptViewDto> queryDeliveryReceiptPage(DeliveryReceiptQueryDto queryDeliveryReceiptDto) {
        if (queryDeliveryReceiptDto.getIndex() != null && queryDeliveryReceiptDto.getSize() != null) {
            PageHelper.startPage(queryDeliveryReceiptDto.getIndex(), queryDeliveryReceiptDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询WMS收货单主表列表信息
        List<DeliveryReceipt> infoList = dao.selectList(buildQueryWrapper(queryDeliveryReceiptDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<DeliveryReceipt> srcPageInfo = new PageInfo<>(infoList);

        return DeliveryReceiptMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }



    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<DeliveryReceipt> buildQueryWrapper(DeliveryReceiptQueryDto queryDto) {



        QueryWrapper<DeliveryReceipt> queryWrapper = QueryWrapperUtil.buildQueryWrapperNoSort(queryDto);

        if (CollUtil.isNotEmpty(queryDto.getSelectColumns())){
            queryWrapper.select(queryDto.getSelectColumns());
        }

        if (CollUtil.isNotEmpty(queryDto.getGroupByColumns())){
            queryWrapper.groupBy(queryDto.getGroupByColumns());
        }

        if (CollUtil.isEmpty(queryDto.getSelectColumns()) && StrUtil.isBlank(queryDto.getSortColumn())) {
            queryWrapper.orderByDesc("create_time");
        } else {
            List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryDto.getSortColumn());
            if (CollUtil.isNotEmpty(commonSortDtoList)) {
                for (CommonSortDto sortDto : commonSortDtoList) {
                    queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                }
            }
        }

        return queryWrapper;
    }

}
