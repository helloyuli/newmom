package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.product.dto.add.MarkerPropBedAddDto;
import com.cnatii.mom.common.product.dto.modify.MarkerPropBedModifyDto;
import com.cnatii.mom.common.product.dto.query.InstructSettingOrderQueryDto;
import com.cnatii.mom.common.product.dto.query.MarkerPropBedQueryDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropBedViewDto;
import com.cnatii.mom.product.biz.MarkerPropBedBiz;
import com.cnatii.mom.product.dao.MarkerPropBedDao;
import com.cnatii.mom.product.entity.InstructSettingOrder;
import com.cnatii.mom.product.entity.MarkerPropBed;
import com.cnatii.mom.product.mapper.MarkerPropBedMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 唛架床次表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Service
public class MarkerPropBedBizImpl extends ServiceImpl<MarkerPropBedDao, MarkerPropBed> implements MarkerPropBedBiz {

    private final MarkerPropBedDao dao;

    @Autowired(required = false)
    public MarkerPropBedBizImpl(MarkerPropBedDao dao) {
        this.dao = dao;
    }


    /**
     * 新增唛架床次表信息
     *
     * @param addMarkerPropBedDto 新增唛架床次表信息
     * @return 新增唛架床次表信息
     */
    @Override
    public String add(MarkerPropBedAddDto addMarkerPropBedDto) {
        MarkerPropBed info = MarkerPropBedMapper.INSTANCE.addDto2Entity(addMarkerPropBedDto);

        info.setId(StringUtils.defaultString(info.getId()));
        
        info.setStyleId(StringUtils.defaultString(info.getStyleId()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setPropId(StringUtils.defaultString(info.getPropId()));

        if (dao.insert(info) > 0) {
            return info.getId();
        }
        return null;
    }


    /**
     * 批量新增唛架床次表信息
     *
     * @param addMarkerPropBedDtoList 批量新增唛架床次表信息
     * @return 批量新增唛架床次表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<MarkerPropBedAddDto> addMarkerPropBedDtoList) {
        List<MarkerPropBed> infoList = MarkerPropBedMapper.INSTANCE.addDtoList2Entity(addMarkerPropBedDtoList);

        int size = infoList.size();
        int count = 0;
        for (MarkerPropBed info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            
            info.setStyleId(StringUtils.defaultString(info.getStyleId()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setPropId(StringUtils.defaultString(info.getPropId()));

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新唛架床次表信息
     *
     * @param modifyMarkerPropBedDto 更新唛架床次表信息
     * @return 更新唛架床次表信息
     */
    @Override
    public Boolean update(MarkerPropBedModifyDto modifyMarkerPropBedDto) {
        MarkerPropBed info = MarkerPropBedMapper.INSTANCE.modifyDto2Entity(modifyMarkerPropBedDto);

        UpdateWrapper<MarkerPropBed> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(MarkerPropBed::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除唛架床次表信息
     *
     * @param id 唛架床次表Id
     * @return 删除唛架床次表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<MarkerPropBed> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MarkerPropBed::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询唛架床次表 信息
     *
     * @param queryMarkerPropBedDto 查询唛架床次表dto
     * @return 唛架床次表 信息
     */
    @Override
    public MarkerPropBed queryByModel(MarkerPropBedQueryDto queryMarkerPropBedDto) {
        QueryWrapper<MarkerPropBed> queryWrapper = buildQueryWrapper(queryMarkerPropBedDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据唛架床次表ID查询唛架床次表信息
     *
     * @param id 唛架床次表ID
     * @return 根据唛架床次表ID查询唛架床次表信息
     */
    @Override
    public MarkerPropBed queryById(String id) {
        QueryWrapper<MarkerPropBed> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MarkerPropBed::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询唛架床次表列表（不分页）
     *
     * @param queryMarkerPropBedDto 查询唛架床次表dto
     * @return 唛架床次表列表
     */
    @Override
    public List<MarkerPropBed> queryList(MarkerPropBedQueryDto queryMarkerPropBedDto) {

        // 1、查询唛架床次表列表信息
        return dao.selectList(buildQueryWrapper(queryMarkerPropBedDto));
    }

    @Override
    public List<MarkerPropBed> queryBatchList(List<MarkerPropBedQueryDto> markerPropBedQueryDtoList) {
        return dao.selectBatchIds(markerPropBedQueryDtoList);
    }


    /**
     * 分页查询唛架床次表列表
     *
     * @param queryMarkerPropBedDto 查询唛架床次表dto
     * @return 唛架床次表列表
     */
    @Override
    public PageInfo<MarkerPropBedViewDto> queryMarkerPropBedPage(MarkerPropBedQueryDto queryMarkerPropBedDto) {
        if (queryMarkerPropBedDto.getIndex() != null && queryMarkerPropBedDto.getSize() != null) {
            PageHelper.startPage(queryMarkerPropBedDto.getIndex(), queryMarkerPropBedDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询唛架床次表列表信息
        List<MarkerPropBed> infoList = dao.selectList(buildQueryWrapper(queryMarkerPropBedDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<MarkerPropBed> srcPageInfo = new PageInfo<>(infoList);

        return MarkerPropBedMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public List<MarkerPropBedViewDto> selectBed(String productInstructCropId,String batchId, String oldArticleNo, String partCode,String selectPartCode) {
        return dao.selectBed(productInstructCropId,batchId, oldArticleNo, partCode,selectPartCode);
    }

    /**
     * 获取总数
     *
     * @param queryDto 查询参数
     * @return 总数
     */
    @Override
    public long totalCount(MarkerPropBedQueryDto queryDto) {

        QueryWrapper<MarkerPropBed> queryWrapper = buildQueryWrapper(queryDto);

        return dao.totalCount(queryWrapper);
    }


    /**
     * 获取对应条件的所有床次
     * @param queryDto
     * @return
     */
    @Override
    public List<Integer> allBedCode(MarkerPropBedQueryDto queryDto) {
//        QueryWrapper<MarkerPropBed> queryWrapper = buildQueryWrapper(queryDto);

        QueryWrapper<MarkerPropBed> queryWrapper = new QueryWrapper<>();
        if (CollUtil.isNotEmpty(queryDto.getPropIdList())){
            queryWrapper.in("b.prop_id", queryDto.getPropIdList());
        }

        if (StrUtil.isNotBlank(queryDto.getLikeSelectPartCode())){
            queryWrapper.like("a.select_part_code", queryDto.getLikeSelectPartCode());
        }
        if (CollUtil.isNotEmpty(queryDto.getProductInstructCropIdList())){
            queryWrapper.in("b.product_instruct_crop_id", queryDto.getProductInstructCropIdList());
        }
        if (CollUtil.isNotEmpty(queryDto.getNePropIdList())){
            queryWrapper.notIn("b.prop_id", queryDto.getNePropIdList());
        }
        return dao.allBedCode(queryWrapper);
    }

    /**
     * 获取所有MarkerPropBed
     * @param propBedQueryDto
     * @return
     */
    @Override
    public List<MarkerPropBed> getAllMarkerPropBed(MarkerPropBedQueryDto queryDto) {



        QueryWrapper<MarkerPropBed> queryWrapper = new QueryWrapper<>();
        if (CollUtil.isNotEmpty(queryDto.getPropIdList())){
            queryWrapper.in("b.prop_id", queryDto.getPropIdList());
        }

        if (StrUtil.isNotBlank(queryDto.getLikeSelectPartCode())){
            queryWrapper.like("a.select_part_code", queryDto.getLikeSelectPartCode());
        }
        if (CollUtil.isNotEmpty(queryDto.getProductInstructCropIdList())){
            queryWrapper.in("b.product_instruct_crop_id", queryDto.getProductInstructCropIdList());
        }

        return dao.getAllMarkerPropBed(queryWrapper);
    }


    /**
     * 组装查询明细条件信息
     * @param queryDto
     * @return
     */
    private QueryWrapper<MarkerPropBed> buildQueryWrapper(MarkerPropBedQueryDto queryDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
