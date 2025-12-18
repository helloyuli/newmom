package com.cnatii.mom.crop.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.crop.dto.add.BedDetailAddDto;
import com.cnatii.mom.common.crop.dto.modify.BedDetailModifyDto;
import com.cnatii.mom.common.crop.dto.query.BedDetailQueryDto;
import com.cnatii.mom.common.crop.dto.view.BedDetailViewDto;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.crop.biz.BedDetailBiz;
import com.cnatii.mom.crop.dao.BedDetailDao;
import com.cnatii.mom.crop.entity.BedDetail;
import com.cnatii.mom.crop.mapper.BedDetailMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 裁剪指令床次表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-11-04
 */
@Service
public class BedDetailBizImpl extends ServiceImpl<BedDetailDao, BedDetail> implements BedDetailBiz {

    private final BedDetailDao dao;

    @Autowired(required = false)
    public BedDetailBizImpl(BedDetailDao dao) {
        this.dao = dao;
    }


    /**
     * 新增裁剪指令床次表信息
     *
     * @param addBedDetailDto 新增裁剪指令床次表信息
     * @return 新增裁剪指令床次表信息
     */
    @Override
    public Boolean add(BedDetailAddDto addBedDetailDto) {
        BedDetail info = BedDetailMapper.INSTANCE.addDto2Entity(addBedDetailDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setInstructFormId(StringUtils.defaultString(info.getInstructFormId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setCropCode(StringUtils.defaultString(info.getCropCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setPartCode(StringUtils.defaultString(info.getPartCode()));


        return dao.insert(info) > 0;
    }


    /**
     * 批量新增裁剪指令床次表信息
     *
     * @param addBedDetailDtoList 批量新增裁剪指令床次表信息
     * @return 批量新增裁剪指令床次表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<BedDetailAddDto> addBedDetailDtoList) {
        List<BedDetail> infoList = BedDetailMapper.INSTANCE.addDtoList2Entity(addBedDetailDtoList);

        int size = infoList.size();
        int count = 0;
        for (BedDetail info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setInstructFormId(StringUtils.defaultString(info.getInstructFormId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setCropCode(StringUtils.defaultString(info.getCropCode()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setPartCode(StringUtils.defaultString(info.getPartCode()));
            info.setCreator(StringUtils.defaultString(info.getCreator()));
            info.setCreateName(StringUtils.defaultString(info.getCreateName()));
            info.setUpdater(StringUtils.defaultString(info.getUpdater()));
            info.setUpdateName(StringUtils.defaultString(info.getUpdateName()));


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新裁剪指令床次表信息
     *
     * @param modifyBedDetailDto 更新裁剪指令床次表信息
     * @return 更新裁剪指令床次表信息
     */
    @Override
    public Boolean update(BedDetailModifyDto modifyBedDetailDto) {
        BedDetail info = BedDetailMapper.INSTANCE.modifyDto2Entity(modifyBedDetailDto);

        UpdateWrapper<BedDetail> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(BedDetail::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除裁剪指令床次表信息
     *
     * @param id 裁剪指令床次表Id
     * @return 删除裁剪指令床次表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<BedDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(BedDetail::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询裁剪指令床次表 信息
     *
     * @param queryBedDetailDto 查询裁剪指令床次表dto
     * @return 裁剪指令床次表 信息
     */
    @Override
    public BedDetail queryByModel(BedDetailQueryDto queryBedDetailDto) {
        QueryWrapper<BedDetail> queryWrapper = buildQueryWrapper(queryBedDetailDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据裁剪指令床次表ID查询裁剪指令床次表信息
     *
     * @param id 裁剪指令床次表ID
     * @return 根据裁剪指令床次表ID查询裁剪指令床次表信息
     */
    @Override
    public BedDetail queryById(String id) {
        QueryWrapper<BedDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(BedDetail::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询裁剪指令床次表列表（不分页）
     *
     * @param queryBedDetailDto 查询裁剪指令床次表dto
     * @return 裁剪指令床次表列表
     */
    @Override
    public List<BedDetail> queryList(BedDetailQueryDto queryBedDetailDto) {

        // 1、查询裁剪指令床次表列表信息
        return dao.selectList(buildQueryWrapper(queryBedDetailDto));
    }


    /**
     * 分页查询裁剪指令床次表列表
     *
     * @param queryBedDetailDto 查询裁剪指令床次表dto
     * @return 裁剪指令床次表列表
     */
    @Override
    public PageInfo<BedDetailViewDto> queryBedDetailPage(BedDetailQueryDto queryBedDetailDto) {
        if (queryBedDetailDto.getIndex() != null && queryBedDetailDto.getSize() != null) {
            PageHelper.startPage(queryBedDetailDto.getIndex(), queryBedDetailDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询裁剪指令床次表列表信息
        List<BedDetail> infoList = dao.selectList(buildQueryWrapper(queryBedDetailDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<BedDetail> srcPageInfo = new PageInfo<>(infoList);

        return BedDetailMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询裁剪指令床次表条件信息
     *
     * @param queryBedDetailDto 查询裁剪指令床次表dto
     * @return 查询裁剪指令床次表条件
     */
    private QueryWrapper<BedDetail> buildQueryWrapper(BedDetailQueryDto queryBedDetailDto) {
        QueryWrapper<BedDetail> queryWrapper = QueryWrapperUtil.buildQueryWrapper(queryBedDetailDto);
        if (queryBedDetailDto.getStartCropTime() != null) {
            queryWrapper.le("crop_begin_time", queryBedDetailDto.getStartCropTime());
        }
        if (queryBedDetailDto.getEndCropTime() != null) {
            queryWrapper.ge("crop_end_time", queryBedDetailDto.getEndCropTime());
        }
        return queryWrapper;
    }
}
