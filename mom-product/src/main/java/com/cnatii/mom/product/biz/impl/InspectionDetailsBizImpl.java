package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.InspectionDetailsAddDto;
import com.cnatii.mom.common.product.dto.modify.InspectionDetailsModifyDto;
import com.cnatii.mom.common.product.dto.query.InspectionDetailsQueryDto;
import com.cnatii.mom.common.product.dto.view.InspectionDetailsViewDto;
import com.cnatii.mom.product.biz.InspectionDetailsBiz;
import com.cnatii.mom.product.dao.InspectionDetailsDao;
import com.cnatii.mom.product.entity.InspectionDetails;
import com.cnatii.mom.product.mapper.InspectionDetailsMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 巡检管理明细表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-09-12
 */
@Service
public class InspectionDetailsBizImpl extends ServiceImpl<InspectionDetailsDao, InspectionDetails> implements InspectionDetailsBiz {

    private final InspectionDetailsDao dao;

    @Autowired(required = false)
    public InspectionDetailsBizImpl(InspectionDetailsDao dao) {
        this.dao = dao;
    }


    /**
     * 新增巡检管理明细表信息
     *
     * @param addInspectionDetailsDto 新增巡检管理明细表信息
     * @return 新增巡检管理明细表信息
     */
    @Override
    public Boolean add(InspectionDetailsAddDto addInspectionDetailsDto) {
        InspectionDetails info = InspectionDetailsMapper.INSTANCE.addDto2Entity(addInspectionDetailsDto);
        if (addInspectionDetailsDto.getIsAutoFillSpecial() != null && addInspectionDetailsDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addInspectionDetailsDto.getIsAutoFill() != null && addInspectionDetailsDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setProductInspectionId(StringUtils.defaultString(info.getProductInspectionId()));
        info.setPartName(StringUtils.defaultString(info.getPartName()));
        info.setCustomerSuppliedSize(StringUtils.defaultString(info.getCustomerSuppliedSize()));
        info.setFirstPieceSize(StringUtils.defaultString(info.getFirstPieceSize()));
        info.setFirstPieceTolerance(StringUtils.defaultString(info.getFirstPieceTolerance()));
        info.setQualityDescription(StringUtils.defaultString(info.getQualityDescription()));
        info.setRemark(StringUtils.defaultString(info.getRemark()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增巡检管理明细表信息
     *
     * @param addInspectionDetailsDtoList 批量新增巡检管理明细表信息
     * @return 批量新增巡检管理明细表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<InspectionDetailsAddDto> addInspectionDetailsDtoList) {
        List<InspectionDetails> infoList = InspectionDetailsMapper.INSTANCE.addDtoList2Entity(addInspectionDetailsDtoList);
        if (addInspectionDetailsDtoList.get(0).getIsAutoFill() != null && addInspectionDetailsDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addInspectionDetailsDtoList.get(0).getIsAutoFillSpecial() != null && addInspectionDetailsDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (InspectionDetails info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setProductInspectionId(StringUtils.defaultString(info.getProductInspectionId()));
            info.setPartName(StringUtils.defaultString(info.getPartName()));
            info.setCustomerSuppliedSize(StringUtils.defaultString(info.getCustomerSuppliedSize()));
            info.setFirstPieceSize(StringUtils.defaultString(info.getFirstPieceSize()));
            info.setFirstPieceTolerance(StringUtils.defaultString(info.getFirstPieceTolerance()));
            info.setQualityDescription(StringUtils.defaultString(info.getQualityDescription()));
            info.setRemark(StringUtils.defaultString(info.getRemark()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新巡检管理明细表信息
     *
     * @param modifyInspectionDetailsDto 更新巡检管理明细表信息
     * @return 更新巡检管理明细表信息
     */
    @Override
    public Boolean update(InspectionDetailsModifyDto modifyInspectionDetailsDto) {
        InspectionDetails info = InspectionDetailsMapper.INSTANCE.modifyDto2Entity(modifyInspectionDetailsDto);
        if (modifyInspectionDetailsDto.getIsAutoFillSpecial() != null && modifyInspectionDetailsDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyInspectionDetailsDto.getIsAutoFill() != null && modifyInspectionDetailsDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<InspectionDetails> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(InspectionDetails::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除巡检管理明细表信息
     *
     * @param id 巡检管理明细表Id
     * @return 删除巡检管理明细表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<InspectionDetails> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InspectionDetails::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询巡检管理明细表 信息
     *
     * @param queryInspectionDetailsDto 查询巡检管理明细表dto
     * @return 巡检管理明细表 信息
     */
    @Override
    public InspectionDetails queryByModel(InspectionDetailsQueryDto queryInspectionDetailsDto) {
        QueryWrapper<InspectionDetails> queryWrapper = buildQueryWrapper(queryInspectionDetailsDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据巡检管理明细表ID查询巡检管理明细表信息
     *
     * @param id 巡检管理明细表ID
     * @return 根据巡检管理明细表ID查询巡检管理明细表信息
     */
    @Override
    public InspectionDetails queryById(String id) {
        QueryWrapper<InspectionDetails> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InspectionDetails::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询巡检管理明细表列表（不分页）
     *
     * @param queryInspectionDetailsDto 查询巡检管理明细表dto
     * @return 巡检管理明细表列表
     */
    @Override
    public List<InspectionDetails> queryList(InspectionDetailsQueryDto queryInspectionDetailsDto) {

        // 1、查询巡检管理明细表列表信息
        return dao.selectList(buildQueryWrapper(queryInspectionDetailsDto));
    }


    /**
     * 分页查询巡检管理明细表列表
     *
     * @param queryInspectionDetailsDto 查询巡检管理明细表dto
     * @return 巡检管理明细表列表
     */
    @Override
    public PageInfo<InspectionDetailsViewDto> queryInspectionDetailsPage(InspectionDetailsQueryDto queryInspectionDetailsDto) {
        if (queryInspectionDetailsDto.getIndex() != null && queryInspectionDetailsDto.getSize() != null) {
            PageHelper.startPage(queryInspectionDetailsDto.getIndex(), queryInspectionDetailsDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询巡检管理明细表列表信息
        List<InspectionDetails> infoList = dao.selectList(buildQueryWrapper(queryInspectionDetailsDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<InspectionDetails> srcPageInfo = new PageInfo<>(infoList);

        return InspectionDetailsMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询巡检管理明细表条件信息
     *
     * @param queryInspectionDetailsDto 查询巡检管理明细表dto
     * @return 查询巡检管理明细表条件
     */
    private QueryWrapper<InspectionDetails> buildQueryWrapper(InspectionDetailsQueryDto queryInspectionDetailsDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryInspectionDetailsDto);
    }
}
