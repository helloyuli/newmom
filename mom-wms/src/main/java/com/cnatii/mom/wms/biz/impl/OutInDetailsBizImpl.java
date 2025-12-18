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
import com.cnatii.mom.common.wms.dto.add.OutInDetailsAddDto;
import com.cnatii.mom.common.wms.dto.modify.OutInDetailsModifyDto;
import com.cnatii.mom.common.wms.dto.query.InReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.query.OutInDetailsQueryDto;
import com.cnatii.mom.common.wms.dto.view.OutInDetailsViewDto;
import com.cnatii.mom.wms.biz.OutInDetailsBiz;
import com.cnatii.mom.wms.dao.OutInDetailsDao;
import com.cnatii.mom.wms.entity.InReceipt;
import com.cnatii.mom.wms.entity.OutInDetails;
import com.cnatii.mom.wms.mapper.OutInDetailsMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 出入库明细 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-06-13
 */
@Service
public class OutInDetailsBizImpl extends ServiceImpl<OutInDetailsDao, OutInDetails> implements OutInDetailsBiz {

    private final OutInDetailsDao dao;

    @Autowired(required = false)
    public OutInDetailsBizImpl(OutInDetailsDao dao) {
        this.dao = dao;
    }


    /**
     * 新增出入库明细信息
     *
     * @param addOutInDetailsDto 新增出入库明细信息
     * @return 新增出入库明细信息
     */
    @Override
    public Boolean add(OutInDetailsAddDto addOutInDetailsDto) {
        OutInDetails info = OutInDetailsMapper.INSTANCE.addDto2Entity(addOutInDetailsDto);
        if (addOutInDetailsDto.getIsAutoFillSpecial() != null && addOutInDetailsDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addOutInDetailsDto.getIsAutoFill() != null && addOutInDetailsDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setWarehouseId(StringUtils.defaultString(info.getWarehouseId()));
        info.setWarehouseAreaId(StringUtils.defaultString(info.getWarehouseAreaId()));
        info.setWarehouseLocationId(StringUtils.defaultString(info.getWarehouseLocationId()));
        info.setInoutReceiptType(StringUtils.defaultString(info.getInoutReceiptType()));
        info.setMaterialCode(StringUtils.defaultString(info.getMaterialCode()));
        info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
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
     * 批量新增出入库明细信息
     *
     * @param addOutInDetailsDtoList 批量新增出入库明细信息
     * @return 批量新增出入库明细信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<OutInDetailsAddDto> addOutInDetailsDtoList) {
        List<OutInDetails> infoList = OutInDetailsMapper.INSTANCE.addDtoList2Entity(addOutInDetailsDtoList);
        if (addOutInDetailsDtoList.get(0).getIsAutoFill() != null && addOutInDetailsDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        for (OutInDetails info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setWarehouseId(StringUtils.defaultString(info.getWarehouseId()));
            info.setWarehouseAreaId(StringUtils.defaultString(info.getWarehouseAreaId()));
            info.setWarehouseLocationId(StringUtils.defaultString(info.getWarehouseLocationId()));
            info.setInoutReceiptType(StringUtils.defaultString(info.getInoutReceiptType()));
            info.setMaterialCode(StringUtils.defaultString(info.getMaterialCode()));
            info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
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
     * 更新出入库明细信息
     *
     * @param modifyOutInDetailsDto 更新出入库明细信息
     * @return 更新出入库明细信息
     */
    @Override
    public Boolean update(OutInDetailsModifyDto modifyOutInDetailsDto) {
        OutInDetails info = OutInDetailsMapper.INSTANCE.modifyDto2Entity(modifyOutInDetailsDto);
        if (modifyOutInDetailsDto.getIsAutoFillSpecial() != null && modifyOutInDetailsDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyOutInDetailsDto.getIsAutoFill() != null && modifyOutInDetailsDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<OutInDetails> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(OutInDetails::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除出入库明细信息
     *
     * @param id 出入库明细Id
     * @return 删除出入库明细信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<OutInDetails> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(OutInDetails::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询出入库明细 信息
     *
     * @param queryOutInDetailsDto 查询出入库明细dto
     * @return 出入库明细 信息
     */
    @Override
    public OutInDetails queryByModel(OutInDetailsQueryDto queryOutInDetailsDto) {
        QueryWrapper<OutInDetails> queryWrapper = buildQueryWrapper(queryOutInDetailsDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据出入库明细ID查询出入库明细信息
     *
     * @param id 出入库明细ID
     * @return 根据出入库明细ID查询出入库明细信息
     */
    @Override
    public OutInDetails queryById(String id) {
        QueryWrapper<OutInDetails> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(OutInDetails::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询出入库明细列表（不分页）
     *
     * @param queryOutInDetailsDto 查询出入库明细dto
     * @return 出入库明细列表
     */
    @Override
    public List<OutInDetails> queryList(OutInDetailsQueryDto queryOutInDetailsDto) {

        // 1、查询出入库明细列表信息
        return dao.selectList(buildQueryWrapper(queryOutInDetailsDto));
    }


    /**
     * 分页查询出入库明细列表
     *
     * @param queryOutInDetailsDto 查询出入库明细dto
     * @return 出入库明细列表
     */
    @Override
    public PageInfo<OutInDetailsViewDto> queryOutInDetailsPage(OutInDetailsQueryDto queryOutInDetailsDto) {
        if (queryOutInDetailsDto.getIndex() != null && queryOutInDetailsDto.getSize() != null) {
            PageHelper.startPage(queryOutInDetailsDto.getIndex(), queryOutInDetailsDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询出入库明细列表信息
        List<OutInDetails> infoList = dao.selectList(buildQueryWrapper(queryOutInDetailsDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<OutInDetails> srcPageInfo = new PageInfo<>(infoList);

        return OutInDetailsMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<OutInDetails> buildQueryWrapper(OutInDetailsQueryDto queryDto) {

        QueryWrapper<OutInDetails> queryWrapper = QueryWrapperUtil.buildQueryWrapper(queryDto);
        if (queryDto.getIsItNull()!= null){
            queryWrapper.eq("warehouse_area_id", queryDto.getEqWarehouseAreaId());
            queryWrapper.eq("warehouse_location_id", queryDto.getEqWarehouseLocationId());
        }
        return queryWrapper;
    }
}
