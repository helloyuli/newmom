package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.hanger.dto.add.BirdStorageDetailsAddDto;
import com.cnatii.mom.common.hanger.dto.modify.BirdStorageDetailsModifyDto;
import com.cnatii.mom.common.hanger.dto.query.BirdStorageDetailsQueryDto;
import com.cnatii.mom.common.hanger.dto.view.BirdStorageDetailsViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.hanger.biz.BirdStorageDetailsBiz;
import com.cnatii.mom.hanger.dao.BirdStorageDetailsDao;
import com.cnatii.mom.hanger.entity.BirdStorageDetails;
import com.cnatii.mom.hanger.mapper.BirdStorageDetailsMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 鸟勾存储站位库存明细(衣架级别) 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-03-28
 */
@Service
public class BirdStorageDetailsBizImpl extends ServiceImpl<BirdStorageDetailsDao, BirdStorageDetails> implements BirdStorageDetailsBiz {

    private final BirdStorageDetailsDao dao;

    @Autowired(required = false)
    public BirdStorageDetailsBizImpl(BirdStorageDetailsDao dao) {
        this.dao = dao;
    }


    /**
     * 新增鸟勾存储站位库存明细(衣架级别)信息
     *
     * @param addBirdStorageDetailsDto 新增鸟勾存储站位库存明细(衣架级别)信息
     * @return 新增鸟勾存储站位库存明细(衣架级别)信息
     */
    @Override
    public String add(BirdStorageDetailsAddDto addBirdStorageDetailsDto) {
        BirdStorageDetails info = BirdStorageDetailsMapper.INSTANCE.addDto2Entity(addBirdStorageDetailsDto);
        if (addBirdStorageDetailsDto.getIsAutoFillSpecial() != null && addBirdStorageDetailsDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addBirdStorageDetailsDto.getIsAutoFill() != null && addBirdStorageDetailsDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setBirdStorageId(StringUtils.defaultString(info.getBirdStorageId()));
        info.setCarrierId(StringUtils.defaultString(info.getCarrierId()));
        info.setCarrierCode(StringUtils.defaultString(info.getCarrierCode()));
        info.setStationId(StringUtils.defaultString(info.getStationId()));
        info.setStationCode(StringUtils.defaultString(info.getStationCode()));
        info.setStationName(StringUtils.defaultString(info.getStationName()));
        info.setLineId(StringUtils.defaultString(info.getLineId()));
        info.setLineName(StringUtils.defaultString(info.getLineName()));
        info.setLineCode(StringUtils.defaultString(info.getLineCode()));
        info.setStyle(StringUtils.defaultString(info.getStyle()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setColor(StringUtils.defaultString(info.getColor()));
        info.setMeasures(StringUtils.defaultString(info.getMeasures()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
        info.setCountryName(StringUtils.defaultString(info.getCountryName()));
        info.setCountryCode(StringUtils.defaultString(info.getCountryCode()));
        info.setSingleFlowId(StringUtils.defaultString(info.getSingleFlowId()));
        info.setSingleFlowCode(StringUtils.defaultString(info.getSingleFlowCode()));
        info.setRemarks(StringUtils.defaultString(info.getRemarks()));

        if (dao.insert(info) > 0) {
            return info.getId();
        }
        return null;
    }


    /**
     * 批量新增鸟勾存储站位库存明细(衣架级别)信息
     *
     * @param addBirdStorageDetailsDtoList 批量新增鸟勾存储站位库存明细(衣架级别)信息
     * @return 批量新增鸟勾存储站位库存明细(衣架级别)信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<BirdStorageDetailsAddDto> addBirdStorageDetailsDtoList) {
        List<BirdStorageDetails> infoList = BirdStorageDetailsMapper.INSTANCE.addDtoList2Entity(addBirdStorageDetailsDtoList);
        if (addBirdStorageDetailsDtoList.get(0).getIsAutoFill() != null && addBirdStorageDetailsDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        for (BirdStorageDetails info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setBirdStorageId(StringUtils.defaultString(info.getBirdStorageId()));
            info.setCarrierId(StringUtils.defaultString(info.getCarrierId()));
            info.setCarrierCode(StringUtils.defaultString(info.getCarrierCode()));
            info.setStationId(StringUtils.defaultString(info.getStationId()));
            info.setStationCode(StringUtils.defaultString(info.getStationCode()));
            info.setStationName(StringUtils.defaultString(info.getStationName()));
            info.setLineId(StringUtils.defaultString(info.getLineId()));
            info.setLineName(StringUtils.defaultString(info.getLineName()));
            info.setLineCode(StringUtils.defaultString(info.getLineCode()));
            info.setStyle(StringUtils.defaultString(info.getStyle()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setColor(StringUtils.defaultString(info.getColor()));
            info.setMeasures(StringUtils.defaultString(info.getMeasures()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
            info.setCountryName(StringUtils.defaultString(info.getCountryName()));
            info.setCountryCode(StringUtils.defaultString(info.getCountryCode()));
            info.setSingleFlowId(StringUtils.defaultString(info.getSingleFlowId()));
            info.setSingleFlowCode(StringUtils.defaultString(info.getSingleFlowCode()));
            info.setRemarks(StringUtils.defaultString(info.getRemarks()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新鸟勾存储站位库存明细(衣架级别)信息
     *
     * @param modifyBirdStorageDetailsDto 更新鸟勾存储站位库存明细(衣架级别)信息
     * @return 更新鸟勾存储站位库存明细(衣架级别)信息
     */
    @Override
    public Boolean update(BirdStorageDetailsModifyDto modifyBirdStorageDetailsDto) {
        BirdStorageDetails info = BirdStorageDetailsMapper.INSTANCE.modifyDto2Entity(modifyBirdStorageDetailsDto);
        if (modifyBirdStorageDetailsDto.getIsAutoFillSpecial() != null && modifyBirdStorageDetailsDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyBirdStorageDetailsDto.getIsAutoFill() != null && modifyBirdStorageDetailsDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<BirdStorageDetails> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(BirdStorageDetails::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除鸟勾存储站位库存明细(衣架级别)信息
     *
     * @param id 鸟勾存储站位库存明细(衣架级别)Id
     * @return 删除鸟勾存储站位库存明细(衣架级别)信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<BirdStorageDetails> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(BirdStorageDetails::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询鸟勾存储站位库存明细(衣架级别) 信息
     *
     * @param queryBirdStorageDetailsDto 查询鸟勾存储站位库存明细(衣架级别)dto
     * @return 鸟勾存储站位库存明细(衣架级别) 信息
     */
    @Override
    public BirdStorageDetails queryByModel(BirdStorageDetailsQueryDto queryBirdStorageDetailsDto) {
        QueryWrapper<BirdStorageDetails> queryWrapper = buildQueryWrapper(queryBirdStorageDetailsDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据鸟勾存储站位库存明细(衣架级别)ID查询鸟勾存储站位库存明细(衣架级别)信息
     *
     * @param id 鸟勾存储站位库存明细(衣架级别)ID
     * @return 根据鸟勾存储站位库存明细(衣架级别)ID查询鸟勾存储站位库存明细(衣架级别)信息
     */
    @Override
    public BirdStorageDetails queryById(String id) {
        QueryWrapper<BirdStorageDetails> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(BirdStorageDetails::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询鸟勾存储站位库存明细(衣架级别)列表（不分页）
     *
     * @param queryBirdStorageDetailsDto 查询鸟勾存储站位库存明细(衣架级别)dto
     * @return 鸟勾存储站位库存明细(衣架级别)列表
     */
    @Override
    public List<BirdStorageDetails> queryList(BirdStorageDetailsQueryDto queryBirdStorageDetailsDto) {

        // 1、查询鸟勾存储站位库存明细(衣架级别)列表信息
        return dao.selectList(buildQueryWrapper(queryBirdStorageDetailsDto));
    }


    /**
     * 分页查询鸟勾存储站位库存明细(衣架级别)列表
     *
     * @param queryBirdStorageDetailsDto 查询鸟勾存储站位库存明细(衣架级别)dto
     * @return 鸟勾存储站位库存明细(衣架级别)列表
     */
    @Override
    public PageInfo<BirdStorageDetailsViewDto> queryBirdStorageDetailsPage(BirdStorageDetailsQueryDto queryBirdStorageDetailsDto) {
        if (queryBirdStorageDetailsDto.getIndex() != null && queryBirdStorageDetailsDto.getSize() != null) {
            PageHelper.startPage(queryBirdStorageDetailsDto.getIndex(), queryBirdStorageDetailsDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询鸟勾存储站位库存明细(衣架级别)列表信息
        List<BirdStorageDetails> infoList = dao.selectList(buildQueryWrapper(queryBirdStorageDetailsDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<BirdStorageDetails> srcPageInfo = new PageInfo<>(infoList);

        return BirdStorageDetailsMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询鸟勾存储站位库存明细(衣架级别)条件信息
     *
     * @param queryBirdStorageDetailsDto 查询鸟勾存储站位库存明细(衣架级别)dto
     * @return 查询鸟勾存储站位库存明细(衣架级别)条件
     */
    private QueryWrapper<BirdStorageDetails> buildQueryWrapper(BirdStorageDetailsQueryDto queryBirdStorageDetailsDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryBirdStorageDetailsDto);
    }
}
