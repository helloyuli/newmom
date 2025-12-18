package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.MakingOrderDetailsAddDto;
import com.cnatii.mom.common.product.dto.modify.MakingOrderDetailsModifyDto;
import com.cnatii.mom.common.product.dto.query.MakingOrderDetailsQueryDto;
import com.cnatii.mom.common.product.dto.view.MakingOrderDetailsViewDto;
import com.cnatii.mom.product.biz.MakingOrderDetailsBiz;
import com.cnatii.mom.product.dao.MakingOrderDetailsDao;
import com.cnatii.mom.product.entity.MakingOrderDetails;
import com.cnatii.mom.product.mapper.MakingOrderDetailsMapper;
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
 * 生产制单详情表 服务实现类
 * </p>
 *
 * @author zyj
 * @since 2025-12-17
 */
@Service
public class MakingOrderDetailsBizImpl extends ServiceImpl<MakingOrderDetailsDao, MakingOrderDetails> implements MakingOrderDetailsBiz {

    private final MakingOrderDetailsDao dao;

    @Autowired(required = false)
    public MakingOrderDetailsBizImpl(MakingOrderDetailsDao dao) {
        this.dao = dao;
    }


    /**
     * 新增生产制单详情表信息
     *
     * @param addMakingOrderDetailsDto 新增生产制单详情表信息
     * @return 新增生产制单详情表信息
     */
    @Override
    public Boolean add(MakingOrderDetailsAddDto addMakingOrderDetailsDto) {
        MakingOrderDetails info = MakingOrderDetailsMapper.INSTANCE.addDto2Entity(addMakingOrderDetailsDto);
        if (addMakingOrderDetailsDto.getIsAutoFillSpecial() != null && addMakingOrderDetailsDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setProductionOrderId(StringUtils.defaultString(info.getProductionOrderId()));
        info.setMakingOrderId(StringUtils.defaultString(info.getMakingOrderId()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setColour(StringUtils.defaultString(info.getColour()));
        info.setMeasures(StringUtils.defaultString(info.getMeasures()));
        info.setCountryCode(StringUtils.defaultString(info.getCountryCode()));
        info.setCountryName(StringUtils.defaultString(info.getCountryName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增生产制单详情表信息
     *
     * @param addMakingOrderDetailsDtoList 批量新增生产制单详情表信息
     * @return 批量新增生产制单详情表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<MakingOrderDetailsAddDto> addMakingOrderDetailsDtoList) {
        List<MakingOrderDetails> infoList = MakingOrderDetailsMapper.INSTANCE.addDtoList2Entity(addMakingOrderDetailsDtoList);
        if (addMakingOrderDetailsDtoList.get(0).getIsAutoFillSpecial() != null && addMakingOrderDetailsDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (MakingOrderDetails info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setProductionOrderId(StringUtils.defaultString(info.getProductionOrderId()));
            info.setMakingOrderId(StringUtils.defaultString(info.getMakingOrderId()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setColour(StringUtils.defaultString(info.getColour()));
            info.setMeasures(StringUtils.defaultString(info.getMeasures()));
            info.setCountryCode(StringUtils.defaultString(info.getCountryCode()));
            info.setCountryName(StringUtils.defaultString(info.getCountryName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新生产制单详情表信息
     *
     * @param modifyMakingOrderDetailsDto 更新生产制单详情表信息
     * @return 更新生产制单详情表信息
     */
    @Override
    public Boolean update(MakingOrderDetailsModifyDto modifyMakingOrderDetailsDto) {
        MakingOrderDetails info = MakingOrderDetailsMapper.INSTANCE.modifyDto2Entity(modifyMakingOrderDetailsDto);
        if (modifyMakingOrderDetailsDto.getIsAutoFillSpecial() != null && modifyMakingOrderDetailsDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<MakingOrderDetails> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(MakingOrderDetails::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除生产制单详情表信息
     *
     * @param id 生产制单详情表Id
     * @return 删除生产制单详情表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<MakingOrderDetails> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MakingOrderDetails::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询生产制单详情表 信息
     *
     * @param queryMakingOrderDetailsDto 查询生产制单详情表dto
     * @return 生产制单详情表 信息
     */
    @Override
    public MakingOrderDetails queryByModel(MakingOrderDetailsQueryDto queryMakingOrderDetailsDto) {
        QueryWrapper<MakingOrderDetails> queryWrapper = buildQueryWrapper(queryMakingOrderDetailsDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据生产制单详情表ID查询生产制单详情表信息
     *
     * @param id 生产制单详情表ID
     * @return 根据生产制单详情表ID查询生产制单详情表信息
     */
    @Override
    public MakingOrderDetails queryById(String id) {
        QueryWrapper<MakingOrderDetails> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MakingOrderDetails::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询生产制单详情表列表（不分页）
     *
     * @param queryMakingOrderDetailsDto 查询生产制单详情表dto
     * @return 生产制单详情表列表
     */
    @Override
    public List<MakingOrderDetails> queryList(MakingOrderDetailsQueryDto queryMakingOrderDetailsDto) {

        // 1、查询生产制单详情表列表信息
        return dao.selectList(buildQueryWrapper(queryMakingOrderDetailsDto));
    }


    /**
     * 分页查询生产制单详情表列表
     *
     * @param queryMakingOrderDetailsDto 查询生产制单详情表dto
     * @return 生产制单详情表列表
     */
    @Override
    public PageInfo<MakingOrderDetailsViewDto> queryMakingOrderDetailsPage(MakingOrderDetailsQueryDto queryMakingOrderDetailsDto) {
        if (queryMakingOrderDetailsDto.getIndex() != null && queryMakingOrderDetailsDto.getSize() != null) {
            PageHelper.startPage(queryMakingOrderDetailsDto.getIndex(), queryMakingOrderDetailsDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询生产制单详情表列表信息
        List<MakingOrderDetails> infoList = dao.selectList(buildQueryWrapper(queryMakingOrderDetailsDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<MakingOrderDetails> srcPageInfo = new PageInfo<>(infoList);

        return MakingOrderDetailsMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询生产制单详情表条件信息
     *
     * @param queryMakingOrderDetailsDto 查询生产制单详情表dto
     * @return 查询生产制单详情表条件
     */
    private QueryWrapper<MakingOrderDetails> buildQueryWrapper(MakingOrderDetailsQueryDto queryMakingOrderDetailsDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryMakingOrderDetailsDto);
    }
}
