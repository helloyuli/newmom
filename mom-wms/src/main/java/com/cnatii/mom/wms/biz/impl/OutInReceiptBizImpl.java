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
import com.cnatii.mom.common.wms.dto.add.OutInReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.OutInReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.InReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.query.OutInReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.OutInReceiptViewDto;
import com.cnatii.mom.wms.biz.OutInReceiptBiz;
import com.cnatii.mom.wms.dao.OutInReceiptDao;
import com.cnatii.mom.wms.entity.InReceipt;
import com.cnatii.mom.wms.entity.OutInReceipt;
import com.cnatii.mom.wms.mapper.OutInReceiptMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * WMS出入库汇总 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-06-12
 */
@Service
public class OutInReceiptBizImpl extends ServiceImpl<OutInReceiptDao, OutInReceipt> implements OutInReceiptBiz {

    private final OutInReceiptDao dao;

    @Autowired(required = false)
    public OutInReceiptBizImpl(OutInReceiptDao dao) {
        this.dao = dao;
    }


    /**
     * 新增WMS出入库汇总信息
     *
     * @param addOutInReceiptDto 新增WMS出入库汇总信息
     * @return 新增WMS出入库汇总信息
     */
    @Override
    public Boolean add(OutInReceiptAddDto addOutInReceiptDto) {
        OutInReceipt info = OutInReceiptMapper.INSTANCE.addDto2Entity(addOutInReceiptDto);
        if (addOutInReceiptDto.getIsAutoFillSpecial() != null && addOutInReceiptDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addOutInReceiptDto.getIsAutoFill() != null && addOutInReceiptDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setWarehouseId(StringUtils.defaultString(info.getWarehouseId()));
        info.setWarehouseAreaId(StringUtils.defaultString(info.getWarehouseAreaId()));
        info.setWarehouseLocationId(StringUtils.defaultString(info.getWarehouseLocationId()));
        info.setDyelot(StringUtils.defaultString(info.getDyelot()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setColor(StringUtils.defaultString(info.getColor()));
        info.setWidth(StringUtils.defaultString(info.getWidth()));
        info.setPackaging(StringUtils.defaultString(info.getPackaging()));
        info.setGrade(StringUtils.defaultString(info.getGrade()));
        info.setUnit(StringUtils.defaultString(info.getUnit()));
        info.setMaterialType(StringUtils.defaultString(info.getMaterialType()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
        info.setCustomer(StringUtils.defaultString(info.getCustomer()));
        info.setRemarks(StringUtils.defaultString(info.getRemarks()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增WMS出入库汇总信息
     *
     * @param addOutInReceiptDtoList 批量新增WMS出入库汇总信息
     * @return 批量新增WMS出入库汇总信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<OutInReceiptAddDto> addOutInReceiptDtoList) {
        List<OutInReceipt> infoList = OutInReceiptMapper.INSTANCE.addDtoList2Entity(addOutInReceiptDtoList);
        if (addOutInReceiptDtoList.get(0).getIsAutoFill() != null && addOutInReceiptDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        for (OutInReceipt info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setWarehouseId(StringUtils.defaultString(info.getWarehouseId()));
            info.setWarehouseAreaId(StringUtils.defaultString(info.getWarehouseAreaId()));
            info.setWarehouseLocationId(StringUtils.defaultString(info.getWarehouseLocationId()));
            info.setDyelot(StringUtils.defaultString(info.getDyelot()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setColor(StringUtils.defaultString(info.getColor()));
            info.setWidth(StringUtils.defaultString(info.getWidth()));
            info.setPackaging(StringUtils.defaultString(info.getPackaging()));
            info.setGrade(StringUtils.defaultString(info.getGrade()));
            info.setUnit(StringUtils.defaultString(info.getUnit()));
            info.setMaterialType(StringUtils.defaultString(info.getMaterialType()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
            info.setCustomer(StringUtils.defaultString(info.getCustomer()));
            info.setRemarks(StringUtils.defaultString(info.getRemarks()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新WMS出入库汇总信息
     *
     * @param modifyOutInReceiptDto 更新WMS出入库汇总信息
     * @return 更新WMS出入库汇总信息
     */
    @Override
    public Boolean update(OutInReceiptModifyDto modifyOutInReceiptDto) {
        OutInReceipt info = OutInReceiptMapper.INSTANCE.modifyDto2Entity(modifyOutInReceiptDto);
        if (modifyOutInReceiptDto.getIsAutoFillSpecial() != null && modifyOutInReceiptDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyOutInReceiptDto.getIsAutoFill() != null && modifyOutInReceiptDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<OutInReceipt> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(OutInReceipt::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除WMS出入库汇总信息
     *
     * @param id WMS出入库汇总Id
     * @return 删除WMS出入库汇总信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<OutInReceipt> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(OutInReceipt::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询WMS出入库汇总 信息
     *
     * @param queryOutInReceiptDto 查询WMS出入库汇总dto
     * @return WMS出入库汇总 信息
     */
    @Override
    public OutInReceipt queryByModel(OutInReceiptQueryDto queryOutInReceiptDto) {
        QueryWrapper<OutInReceipt> queryWrapper = buildQueryWrapper(queryOutInReceiptDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据WMS出入库汇总ID查询WMS出入库汇总信息
     *
     * @param id WMS出入库汇总ID
     * @return 根据WMS出入库汇总ID查询WMS出入库汇总信息
     */
    @Override
    public OutInReceipt queryById(String id) {
        QueryWrapper<OutInReceipt> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(OutInReceipt::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询WMS出入库汇总列表（不分页）
     *
     * @param queryOutInReceiptDto 查询WMS出入库汇总dto
     * @return WMS出入库汇总列表
     */
    @Override
    public List<OutInReceipt> queryList(OutInReceiptQueryDto queryOutInReceiptDto) {

        // 1、查询WMS出入库汇总列表信息
        return dao.selectList(buildQueryWrapper(queryOutInReceiptDto));
    }


    /**
     * 分页查询WMS出入库汇总列表
     *
     * @param queryOutInReceiptDto 查询WMS出入库汇总dto
     * @return WMS出入库汇总列表
     */
    @Override
    public PageInfo<OutInReceiptViewDto> queryOutInReceiptPage(OutInReceiptQueryDto queryOutInReceiptDto) {
        if (queryOutInReceiptDto.getIndex() != null && queryOutInReceiptDto.getSize() != null) {
            PageHelper.startPage(queryOutInReceiptDto.getIndex(), queryOutInReceiptDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询WMS出入库汇总列表信息
        List<OutInReceipt> infoList = dao.selectList(buildQueryWrapper(queryOutInReceiptDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<OutInReceipt> srcPageInfo = new PageInfo<>(infoList);

        return OutInReceiptMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<OutInReceipt> buildQueryWrapper(OutInReceiptQueryDto queryDto) {
        QueryWrapper<OutInReceipt> queryWrapper = QueryWrapperUtil.buildQueryWrapper(queryDto);

        if (queryDto.getIsItNull() != null){
            queryWrapper.eq("warehouse_area_id", queryDto.getEqWarehouseAreaId());
            queryWrapper.eq("warehouse_location_id", queryDto.getEqWarehouseLocationId());
        }

        return queryWrapper;
    }

}
