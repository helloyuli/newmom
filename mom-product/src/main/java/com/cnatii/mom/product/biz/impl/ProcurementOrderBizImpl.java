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
import com.cnatii.mom.common.product.dto.add.ProcurementOrderAddDto;
import com.cnatii.mom.common.product.dto.modify.ProcurementOrderModifyDto;
import com.cnatii.mom.common.product.dto.query.ProcurementOrderQueryDto;
import com.cnatii.mom.common.product.dto.view.ProcurementOrderViewDto;
import com.cnatii.mom.product.biz.ProcurementOrderBiz;
import com.cnatii.mom.product.dao.ProcurementOrderDao;
import com.cnatii.mom.product.entity.ProcurementOrder;
import com.cnatii.mom.product.mapper.ProcurementOrderMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 采购销售订单 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-05-10
 */
@Service
public class ProcurementOrderBizImpl extends ServiceImpl<ProcurementOrderDao, ProcurementOrder> implements ProcurementOrderBiz {

    private final ProcurementOrderDao dao;

    @Autowired(required = false)
    public ProcurementOrderBizImpl(ProcurementOrderDao dao) {
        this.dao = dao;
    }


    /**
     * 新增采购销售订单信息
     *
     * @param addProcurementOrderDto 新增采购销售订单信息
     * @return 新增采购销售订单信息
     */
    @Override
    public ProcurementOrder add(ProcurementOrderAddDto addProcurementOrderDto) {
        ProcurementOrder info = ProcurementOrderMapper.INSTANCE.addDto2Entity(addProcurementOrderDto);
        if (addProcurementOrderDto.getIsAutoFillSpecial() != null && addProcurementOrderDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addProcurementOrderDto.getIsAutoFill() != null && addProcurementOrderDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));

        if (dao.insert(info) > 0) {
            return info;
        }
        return null;
    }


    /**
     * 批量新增采购销售订单信息
     *
     * @param addProcurementOrderDtoList 批量新增采购销售订单信息
     * @return 批量新增采购销售订单信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<ProcurementOrder> batchAdd(List<ProcurementOrderAddDto> addProcurementOrderDtoList) {
        List<ProcurementOrder> infoList = ProcurementOrderMapper.INSTANCE.addDtoList2Entity(addProcurementOrderDtoList);
        if (addProcurementOrderDtoList.get(0).getIsAutoFill() != null && addProcurementOrderDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        for (ProcurementOrder info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));

        }
        if (this.saveBatch(infoList)) {
            return infoList;
        }
        return null;
    }


    /**
     * 更新采购销售订单信息
     *
     * @param modifyProcurementOrderDto 更新采购销售订单信息
     * @return 更新采购销售订单信息
     */
    @Override
    public Boolean update(ProcurementOrderModifyDto modifyProcurementOrderDto) {
        ProcurementOrder info = ProcurementOrderMapper.INSTANCE.modifyDto2Entity(modifyProcurementOrderDto);
        if (modifyProcurementOrderDto.getIsAutoFillSpecial() != null && modifyProcurementOrderDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyProcurementOrderDto.getIsAutoFill() != null && modifyProcurementOrderDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ProcurementOrder> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ProcurementOrder::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除采购销售订单信息
     *
     * @param id 采购销售订单Id
     * @return 删除采购销售订单信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ProcurementOrder> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ProcurementOrder::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询采购销售订单 信息
     *
     * @param queryProcurementOrderDto 查询采购销售订单dto
     * @return 采购销售订单 信息
     */
    @Override
    public ProcurementOrder queryByModel(ProcurementOrderQueryDto queryProcurementOrderDto) {
        QueryWrapper<ProcurementOrder> queryWrapper = buildQueryWrapper(queryProcurementOrderDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据采购销售订单ID查询采购销售订单信息
     *
     * @param id 采购销售订单ID
     * @return 根据采购销售订单ID查询采购销售订单信息
     */
    @Override
    public ProcurementOrder queryById(String id) {
        QueryWrapper<ProcurementOrder> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ProcurementOrder::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询采购销售订单列表（不分页）
     *
     * @param queryProcurementOrderDto 查询采购销售订单dto
     * @return 采购销售订单列表
     */
    @Override
    public List<ProcurementOrder> queryList(ProcurementOrderQueryDto queryProcurementOrderDto) {

        // 1、查询采购销售订单列表信息
        return dao.selectList(buildQueryWrapper(queryProcurementOrderDto));
    }


    /**
     * 分页查询采购销售订单列表
     *
     * @param queryProcurementOrderDto 查询采购销售订单dto
     * @return 采购销售订单列表
     */
    @Override
    public PageInfo<ProcurementOrderViewDto> queryProcurementOrderPage(ProcurementOrderQueryDto queryProcurementOrderDto) {
        getPageInfo(queryProcurementOrderDto);

        // 1、查询采购销售订单列表信息
        List<ProcurementOrder> infoList = dao.selectList(buildQueryWrapper(queryProcurementOrderDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ProcurementOrder> srcPageInfo = new PageInfo<>(infoList);

        return ProcurementOrderMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public PageInfo<ProcurementOrderViewDto> queryOrderPage(ProcurementOrderQueryDto queryDto) {
        getPageInfo(queryDto);

        // 1、查询采购销售订单列表信息
        List<ProcurementOrderViewDto> infoList = dao.queryOrderList(buildOrderQueryWrapper(queryDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        return new PageInfo<>(infoList);
    }

    /**
     * 获取分页信息公共方法提取
     *
     * @param queryDto 查询dto
     */
    private void getPageInfo(ProcurementOrderQueryDto queryDto) {
        if (queryDto.getIndex() != null && queryDto.getSize() != null) {
            PageHelper.startPage(queryDto.getIndex(), queryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }
    }

    /**
     * 采购销售订单组合查询条件拼装
     *
     * @param queryDto 查询采购订单dto
     * @return {@link QueryWrapper}<{@link ProcurementOrder}>
     */
    private QueryWrapper<ProcurementOrder> buildOrderQueryWrapper(ProcurementOrderQueryDto queryDto) {
        QueryWrapper<ProcurementOrder> queryWrapper = new QueryWrapper<>();
        if (StrUtil.isNotBlank(queryDto.getId())) {
            queryWrapper.eq("a.id", queryDto.getId());
        }
        if (StrUtil.isNotBlank(queryDto.getBrandId())) {
            queryWrapper.eq("c.brand_id", queryDto.getBrandId());
        }
        if (StrUtil.isNotBlank(queryDto.getStageDictionaryDetailCode())) {
            queryWrapper.eq("c.stage_dictionary_detail_code", queryDto.getStageDictionaryDetailCode());
        }
        if (StrUtil.isNotBlank(queryDto.getQuarterDictionaryDetailCode())) {
            queryWrapper.eq("c.quarter_dictionary_detail_code", queryDto.getQuarterDictionaryDetailCode());
        }
        if (StrUtil.isNotBlank(queryDto.getCountryCode())) {
            queryWrapper.eq("a.country_code", queryDto.getCountryCode());
        }
        if (queryDto.getApprovalStatus() != null) {
            queryWrapper.eq("a.approval_status", queryDto.getApprovalStatus());
        }
        if (StrUtil.isNotBlank(queryDto.getOrderNumber())) {
            queryWrapper.like("a.order_number", queryDto.getOrderNumber());
        }
        if (StrUtil.isNotBlank(queryDto.getModelCode())) {
            queryWrapper.like("a.model_code", queryDto.getModelCode());
        }
        if (StrUtil.isNotBlank(queryDto.getStyleClassifyName())) {
            queryWrapper.like("c.style_classify_name", queryDto.getStyleClassifyName());
        }

        // 查询参数拼装(复杂逻辑抽离方法)
        queryWrapperComplex(queryDto, queryWrapper);

        // 排序
        getSortInfo(queryDto, queryWrapper);
        return queryWrapper;
    }

    /**
     * 采购销售订单组合查询条件拼装
     *
     * @param queryDto 采购销售订单查询dto
     * @return {@link QueryWrapper}<{@link ProcurementOrder}>
     */
    private void queryWrapperComplex(ProcurementOrderQueryDto queryDto, QueryWrapper<ProcurementOrder> queryWrapper) {
        if (StrUtil.isNotBlank(queryDto.getSelectParam())) {
            queryWrapper.like("a.select_param", queryDto.getSelectParam());
        }
        if (CollUtil.isNotEmpty(queryDto.getBrandIdList())) {
            queryWrapper.in("c.brand_id", queryDto.getBrandIdList());
        }
        if (CollUtil.isNotEmpty(queryDto.getStageList())) {
            queryWrapper.in("c.stage_dictionary_detail_code", queryDto.getStageList());
        }
        if (CollUtil.isNotEmpty(queryDto.getCountryCodeList())) {
            queryWrapper.in("a.country_code", queryDto.getCountryCodeList());
        }
        if (CollUtil.isNotEmpty(queryDto.getQuarterCodeList())) {
            queryWrapper.in("c.quarter_dictionary_detail_code", queryDto.getQuarterCodeList());
        }
        if (CollUtil.isNotEmpty(queryDto.getApprovalStatusList())) {
            queryWrapper.in("a.approval_status", queryDto.getApprovalStatusList());
        }
        if (StrUtil.isNotBlank(queryDto.getOrderBatch())) {
            queryWrapper.like("b.order_batch", queryDto.getOrderBatch());
        }
    }

    /**
     * 组装查询采购销售订单条件信息
     *
     * @param queryProcurementOrderDto 查询采购销售订单dto
     * @return 查询采购销售订单条件
     */
    private QueryWrapper<ProcurementOrder> buildQueryWrapper(ProcurementOrderQueryDto queryProcurementOrderDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryProcurementOrderDto);
    }

    /**
     * 获取排序信息
     *
     * @param queryProcurementOrderDto 查询采购订单dto
     * @param queryWrapper             查询包装器
     */
    private void getSortInfo(ProcurementOrderQueryDto queryProcurementOrderDto, QueryWrapper<ProcurementOrder> queryWrapper) {
        if (StrUtil.isBlank(queryProcurementOrderDto.getSortColumn())) {
            queryWrapper.orderByDesc("create_time");
        } else {
            List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryProcurementOrderDto.getSortColumn());
            if (CollUtil.isNotEmpty(commonSortDtoList)) {
                for (CommonSortDto sortDto : commonSortDtoList) {
                    queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                }
            }
        }
    }
}
