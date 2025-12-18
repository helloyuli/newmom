package com.cnatii.mom.wms.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.wms.dto.add.FabricAdjustmentAddDto;
import com.cnatii.mom.common.wms.dto.modify.FabricAdjustmentModifyDto;
import com.cnatii.mom.common.wms.dto.query.DeliveryReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.query.FabricAdjustmentQueryDto;
import com.cnatii.mom.common.wms.dto.view.FabricAdjustmentViewDto;
import com.cnatii.mom.wms.biz.FabricAdjustmentBiz;
import com.cnatii.mom.wms.dao.FabricAdjustmentDao;
import com.cnatii.mom.wms.entity.DeliveryReceipt;
import com.cnatii.mom.wms.entity.FabricAdjustment;
import com.cnatii.mom.wms.mapper.FabricAdjustmentMapper;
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
 * 面料调整单 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-10-14
 */
@Service
public class FabricAdjustmentBizImpl extends ServiceImpl<FabricAdjustmentDao, FabricAdjustment> implements FabricAdjustmentBiz {

    private final FabricAdjustmentDao dao;

    @Autowired(required = false)
    public FabricAdjustmentBizImpl(FabricAdjustmentDao dao) {
        this.dao = dao;
    }


    /**
     * 新增面料调整单信息
     *
     * @param addFabricAdjustmentDto 新增面料调整单信息
     * @return 新增面料调整单信息
     */
    @Override
    public Boolean add(FabricAdjustmentAddDto addFabricAdjustmentDto) {
        FabricAdjustment info = FabricAdjustmentMapper.INSTANCE.addDto2Entity(addFabricAdjustmentDto);
        if (addFabricAdjustmentDto.getIsAutoFillSpecial() != null && addFabricAdjustmentDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addFabricAdjustmentDto.getIsAutoFill() != null && addFabricAdjustmentDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setAdjustNumber (StringUtils.defaultString(info.getAdjustNumber()));
        info.setProductCode(StringUtils.defaultString(info.getProductCode()));
        info.setMaterialCode(StringUtils.defaultString(info.getMaterialCode()));
        info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
        info.setColor(StringUtils.defaultString(info.getColor()));
        info.setMaterialType(StringUtils.defaultString(info.getMaterialType()));
        info.setCustomer(StringUtils.defaultString(info.getCustomer()));
        info.setDeliveryDyelot(StringUtils.defaultString(info.getDeliveryDyelot()));
        info.setVolumeNumber(StringUtils.defaultString(info.getVolumeNumber()));
        info.setOldModelCode(StringUtils.defaultString(info.getOldModelCode()));
        info.setNewModelCode(StringUtils.defaultString(info.getNewModelCode()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增面料调整单信息
     *
     * @param addFabricAdjustmentDtoList 批量新增面料调整单信息
     * @return 批量新增面料调整单信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<FabricAdjustmentAddDto> addFabricAdjustmentDtoList) {
        List<FabricAdjustment> infoList = FabricAdjustmentMapper.INSTANCE.addDtoList2Entity(addFabricAdjustmentDtoList);
        if (addFabricAdjustmentDtoList.get(0).getIsAutoFill() != null && addFabricAdjustmentDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addFabricAdjustmentDtoList.get(0).getIsAutoFillSpecial() != null && addFabricAdjustmentDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (FabricAdjustment info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setAdjustNumber (StringUtils.defaultString(info.getAdjustNumber()));
            info.setProductCode(StringUtils.defaultString(info.getProductCode()));
            info.setMaterialCode(StringUtils.defaultString(info.getMaterialCode()));
            info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
            info.setColor(StringUtils.defaultString(info.getColor()));
            info.setMaterialType(StringUtils.defaultString(info.getMaterialType()));
            info.setCustomer(StringUtils.defaultString(info.getCustomer()));
            info.setDeliveryDyelot(StringUtils.defaultString(info.getDeliveryDyelot()));
            info.setVolumeNumber(StringUtils.defaultString(info.getVolumeNumber()));
            info.setOldModelCode(StringUtils.defaultString(info.getOldModelCode()));
            info.setNewModelCode(StringUtils.defaultString(info.getNewModelCode()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新面料调整单信息
     *
     * @param modifyFabricAdjustmentDto 更新面料调整单信息
     * @return 更新面料调整单信息
     */
    @Override
    public Boolean update(FabricAdjustmentModifyDto modifyFabricAdjustmentDto) {
        FabricAdjustment info = FabricAdjustmentMapper.INSTANCE.modifyDto2Entity(modifyFabricAdjustmentDto);
        if (modifyFabricAdjustmentDto.getIsAutoFillSpecial() != null && modifyFabricAdjustmentDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyFabricAdjustmentDto.getIsAutoFill() != null && modifyFabricAdjustmentDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<FabricAdjustment> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(FabricAdjustment::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除面料调整单信息
     *
     * @param id 面料调整单Id
     * @return 删除面料调整单信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<FabricAdjustment> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(FabricAdjustment::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询面料调整单 信息
     *
     * @param queryFabricAdjustmentDto 查询面料调整单dto
     * @return 面料调整单 信息
     */
    @Override
    public FabricAdjustment queryByModel(FabricAdjustmentQueryDto queryFabricAdjustmentDto) {
        QueryWrapper<FabricAdjustment> queryWrapper = buildQueryWrapper(queryFabricAdjustmentDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据面料调整单ID查询面料调整单信息
     *
     * @param id 面料调整单ID
     * @return 根据面料调整单ID查询面料调整单信息
     */
    @Override
    public FabricAdjustment queryById(String id) {
        QueryWrapper<FabricAdjustment> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(FabricAdjustment::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询面料调整单列表（不分页）
     *
     * @param queryFabricAdjustmentDto 查询面料调整单dto
     * @return 面料调整单列表
     */
    @Override
    public List<FabricAdjustment> queryList(FabricAdjustmentQueryDto queryFabricAdjustmentDto) {

        // 1、查询面料调整单列表信息
        return dao.selectList(buildQueryWrapper(queryFabricAdjustmentDto));
    }


    /**
     * 分页查询面料调整单列表
     *
     * @param queryFabricAdjustmentDto 查询面料调整单dto
     * @return 面料调整单列表
     */
    @Override
    public PageInfo<FabricAdjustmentViewDto> queryFabricAdjustmentPage(FabricAdjustmentQueryDto queryFabricAdjustmentDto) {
        if (queryFabricAdjustmentDto.getIndex() != null && queryFabricAdjustmentDto.getSize() != null) {
            PageHelper.startPage(queryFabricAdjustmentDto.getIndex(), queryFabricAdjustmentDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询面料调整单列表信息
        List<FabricAdjustment> infoList = dao.selectList(buildQueryWrapper(queryFabricAdjustmentDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<FabricAdjustment> srcPageInfo = new PageInfo<>(infoList);

        return FabricAdjustmentMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<FabricAdjustment> buildQueryWrapper(FabricAdjustmentQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
