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
import com.cnatii.mom.common.wms.dto.add.OutReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.OutReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.InReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.query.OutReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.OutReceiptViewDto;
import com.cnatii.mom.wms.biz.OutReceiptBiz;
import com.cnatii.mom.wms.dao.OutReceiptDao;
import com.cnatii.mom.wms.entity.InReceipt;
import com.cnatii.mom.wms.entity.OutReceipt;
import com.cnatii.mom.wms.mapper.OutReceiptMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * WMS出库单 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-04-20
 */
@Service
public class OutReceiptBizImpl extends ServiceImpl<OutReceiptDao, OutReceipt> implements OutReceiptBiz {

    private final OutReceiptDao dao;

    @Autowired(required = false)
    public OutReceiptBizImpl(OutReceiptDao dao) {
        this.dao = dao;
    }


    /**
     * 新增WMS出库单信息
     *
     * @param addOutReceiptDto 新增WMS出库单信息
     * @return 新增WMS出库单信息
     */
    @Override
    public Boolean add(OutReceiptAddDto addOutReceiptDto) {
        OutReceipt info = OutReceiptMapper.INSTANCE.addDto2Entity(addOutReceiptDto);
        if (addOutReceiptDto.getIsAutoFillSpecial() != null && addOutReceiptDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addOutReceiptDto.getIsAutoFill() != null && addOutReceiptDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setOutReceiptCode(StringUtils.defaultString(info.getOutReceiptCode()));
        info.setOutReceiptType(StringUtils.defaultString(info.getOutReceiptType()));
        info.setWarehouseId(StringUtils.defaultString(info.getWarehouseId()));
        info.setAreaId(StringUtils.defaultString(info.getAreaId()));
        info.setLocationId(StringUtils.defaultString(info.getLocationId()));
        info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
        info.setMaterialCode(StringUtils.defaultString(info.getMaterialCode()));
        info.setOutUser(StringUtils.defaultString(info.getOutUser()));
        info.setOutUserId(StringUtils.defaultString(info.getOutUserId()));
        info.setRemarks(StringUtils.defaultString(info.getRemarks()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增WMS出库单信息
     *
     * @param addOutReceiptDtoList 批量新增WMS出库单信息
     * @return 批量新增WMS出库单信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<OutReceiptViewDto> batchAdd(List<OutReceiptAddDto> addOutReceiptDtoList) {
        List<OutReceipt> infoList = OutReceiptMapper.INSTANCE.addDtoList2Entity(addOutReceiptDtoList);
        if (addOutReceiptDtoList.get(0).getIsAutoFill() != null && addOutReceiptDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        for (OutReceipt info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setOutReceiptCode(StringUtils.defaultString(info.getOutReceiptCode()));
            info.setOutReceiptType(StringUtils.defaultString(info.getOutReceiptType()));
            info.setWarehouseId(StringUtils.defaultString(info.getWarehouseId()));
            info.setAreaId(StringUtils.defaultString(info.getAreaId()));
            info.setLocationId(StringUtils.defaultString(info.getLocationId()));
            info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
            info.setMaterialCode(StringUtils.defaultString(info.getMaterialCode()));
            info.setOutUser(StringUtils.defaultString(info.getOutUser()));
            info.setOutUserId(StringUtils.defaultString(info.getOutUserId()));
            info.setRemarks(StringUtils.defaultString(info.getRemarks()));
        }
        this.saveBatch(infoList);

        List<OutReceiptViewDto> outReceiptViewDtos = OutReceiptMapper.INSTANCE.entityList2ViewDtoList(infoList);

        return outReceiptViewDtos;
    }


    /**
     * 更新WMS出库单信息
     *
     * @param modifyOutReceiptDto 更新WMS出库单信息
     * @return 更新WMS出库单信息
     */
    @Override
    public Boolean update(OutReceiptModifyDto modifyOutReceiptDto) {
        OutReceipt info = OutReceiptMapper.INSTANCE.modifyDto2Entity(modifyOutReceiptDto);
        if (modifyOutReceiptDto.getIsAutoFillSpecial() != null && modifyOutReceiptDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyOutReceiptDto.getIsAutoFill() != null && modifyOutReceiptDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<OutReceipt> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(OutReceipt::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除WMS出库单信息
     *
     * @param id WMS出库单Id
     * @return 删除WMS出库单信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<OutReceipt> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(OutReceipt::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询WMS出库单 信息
     *
     * @param queryOutReceiptDto 查询WMS出库单dto
     * @return WMS出库单 信息
     */
    @Override
    public OutReceipt queryByModel(OutReceiptQueryDto queryOutReceiptDto) {
        QueryWrapper<OutReceipt> queryWrapper = buildQueryWrapper(queryOutReceiptDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据WMS出库单ID查询WMS出库单信息
     *
     * @param id WMS出库单ID
     * @return 根据WMS出库单ID查询WMS出库单信息
     */
    @Override
    public OutReceipt queryById(String id) {
        QueryWrapper<OutReceipt> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(OutReceipt::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询WMS出库单列表（不分页）
     *
     * @param queryOutReceiptDto 查询WMS出库单dto
     * @return WMS出库单列表
     */
    @Override
    public List<OutReceipt> queryList(OutReceiptQueryDto queryOutReceiptDto) {

        // 1、查询WMS出库单列表信息
        return dao.selectList(buildQueryWrapper(queryOutReceiptDto));
    }


    /**
     * 分页查询WMS出库单列表
     *
     * @param queryOutReceiptDto 查询WMS出库单dto
     * @return WMS出库单列表
     */
    @Override
    public PageInfo<OutReceiptViewDto> queryOutReceiptPage(OutReceiptQueryDto queryOutReceiptDto) {
        if (queryOutReceiptDto.getIndex() != null && queryOutReceiptDto.getSize() != null) {
            PageHelper.startPage(queryOutReceiptDto.getIndex(), queryOutReceiptDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询WMS出库单列表信息
        List<OutReceipt> infoList = dao.selectList(buildQueryWrapper(queryOutReceiptDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<OutReceipt> srcPageInfo = new PageInfo<>(infoList);

        return OutReceiptMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<OutReceipt> buildQueryWrapper(OutReceiptQueryDto queryDto) {

        if (queryDto.getSortStatus() == null){
            queryDto.setSortStatus(true);
        }

        QueryWrapper<OutReceipt> queryWrapper = QueryWrapperUtil.buildQueryWrapper(queryDto,queryDto.getSortStatus());
        //查询指定字段
        if (CollUtil.isNotEmpty(queryDto.getSelectColumns())){
            queryWrapper.select(queryDto.getSelectColumns());
        }

        //分组
        if (CollUtil.isNotEmpty(queryDto.getGroupByColumns())){
            queryWrapper.groupBy(queryDto.getGroupByColumns());
        }

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
