package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.product.dto.add.InstructSettingOrderAddDto;
import com.cnatii.mom.common.product.dto.modify.InstructSettingOrderModifyDto;
import com.cnatii.mom.common.product.dto.query.InstructCropQueryDto;
import com.cnatii.mom.common.product.dto.query.InstructSettingOrderQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructSettingOrderViewDto;
import com.cnatii.mom.product.biz.InstructSettingOrderBiz;
import com.cnatii.mom.product.dao.InstructSettingOrderDao;
import com.cnatii.mom.product.entity.InstructCrop;
import com.cnatii.mom.product.entity.InstructSettingOrder;
import com.cnatii.mom.product.mapper.InstructSettingOrderMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 工作指令单裁款式国家订单 服务实现类
 * </p>
 *
 * @author fyname
 * @since 2023-11-02
 */
@Service
public class InstructSettingOrderBizImpl extends ServiceImpl<InstructSettingOrderDao, InstructSettingOrder> implements InstructSettingOrderBiz {

    private final InstructSettingOrderDao dao;

    @Autowired(required = false)
    public InstructSettingOrderBizImpl(InstructSettingOrderDao dao) {
        this.dao = dao;
    }


    /**
     * 新增工作指令单裁款式国家订单信息
     *
     * @param addInstructSettingOrderDto 新增工作指令单裁款式国家订单信息
     * @return 新增工作指令单裁款式国家订单信息
     */
    @Override
    public Boolean add(InstructSettingOrderAddDto addInstructSettingOrderDto) {
        InstructSettingOrder info = InstructSettingOrderMapper.INSTANCE.addDto2Entity(addInstructSettingOrderDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setInstructSettingSortId(StringUtils.defaultString(info.getInstructSettingSortId()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setMeasures(StringUtils.defaultString(info.getMeasures()));


        return dao.insert(info) > 0;
    }


    /**
     * 批量新增工作指令单裁款式国家订单信息
     *
     * @param addInstructSettingOrderDtoList 批量新增工作指令单裁款式国家订单信息
     * @return 批量新增工作指令单裁款式国家订单信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<InstructSettingOrderAddDto> addInstructSettingOrderDtoList) {
        List<InstructSettingOrder> infoList = InstructSettingOrderMapper.INSTANCE.addDtoList2Entity(addInstructSettingOrderDtoList);

        int size = infoList.size();
        int count = 0;
        for (InstructSettingOrder info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setInstructSettingSortId(StringUtils.defaultString(info.getInstructSettingSortId()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setMeasures(StringUtils.defaultString(info.getMeasures()));

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新工作指令单裁款式国家订单信息
     *
     * @param modifyInstructSettingOrderDto 更新工作指令单裁款式国家订单信息
     * @return 更新工作指令单裁款式国家订单信息
     */
    @Override
    public Boolean update(InstructSettingOrderModifyDto modifyInstructSettingOrderDto) {
        InstructSettingOrder info = InstructSettingOrderMapper.INSTANCE.modifyDto2Entity(modifyInstructSettingOrderDto);

        UpdateWrapper<InstructSettingOrder> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(InstructSettingOrder::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除工作指令单裁款式国家订单信息
     *
     * @param id 工作指令单裁款式国家订单Id
     * @return 删除工作指令单裁款式国家订单信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<InstructSettingOrder> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InstructSettingOrder::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询工作指令单裁款式国家订单 信息
     *
     * @param queryInstructSettingOrderDto 查询工作指令单裁款式国家订单dto
     * @return 工作指令单裁款式国家订单 信息
     */
    @Override
    public InstructSettingOrder queryByModel(InstructSettingOrderQueryDto queryInstructSettingOrderDto) {
        QueryWrapper<InstructSettingOrder> queryWrapper = buildQueryWrapper(queryInstructSettingOrderDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据工作指令单裁款式国家订单ID查询工作指令单裁款式国家订单信息
     *
     * @param id 工作指令单裁款式国家订单ID
     * @return 根据工作指令单裁款式国家订单ID查询工作指令单裁款式国家订单信息
     */
    @Override
    public InstructSettingOrder queryById(String id) {
        QueryWrapper<InstructSettingOrder> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InstructSettingOrder::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询工作指令单裁款式国家订单列表（不分页）
     *
     * @param queryInstructSettingOrderDto 查询工作指令单裁款式国家订单dto
     * @return 工作指令单裁款式国家订单列表
     */
    @Override
    public List<InstructSettingOrder> queryList(InstructSettingOrderQueryDto queryInstructSettingOrderDto) {

        // 1、查询工作指令单裁款式国家订单列表信息
        return dao.selectList(buildQueryWrapper(queryInstructSettingOrderDto));
    }


    /**
     * 分页查询工作指令单裁款式国家订单列表
     *
     * @param queryInstructSettingOrderDto 查询工作指令单裁款式国家订单dto
     * @return 工作指令单裁款式国家订单列表
     */
    @Override
    public PageInfo<InstructSettingOrderViewDto> queryInstructSettingOrderPage(InstructSettingOrderQueryDto queryInstructSettingOrderDto) {
        if (queryInstructSettingOrderDto.getIndex() != null && queryInstructSettingOrderDto.getSize() != null) {
            PageHelper.startPage(queryInstructSettingOrderDto.getIndex(), queryInstructSettingOrderDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询工作指令单裁款式国家订单列表信息
        List<InstructSettingOrder> infoList = dao.selectList(buildQueryWrapper(queryInstructSettingOrderDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<InstructSettingOrder> srcPageInfo = new PageInfo<>(infoList);

        return InstructSettingOrderMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询明细条件信息
     * @param queryDto
     * @return
     */
    private QueryWrapper<InstructSettingOrder> buildQueryWrapper(InstructSettingOrderQueryDto queryDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
