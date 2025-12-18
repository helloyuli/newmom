package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.product.dto.add.MarkerPropBedNumAddDto;
import com.cnatii.mom.common.product.dto.modify.MarkerPropBedNumModifyDto;
import com.cnatii.mom.common.product.dto.query.MarkerPropBedNumQueryDto;
import com.cnatii.mom.common.product.dto.query.MarkerPropBedQueryDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropBedNumAlreadyViewDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropBedNumViewDto;
import com.cnatii.mom.product.biz.MarkerPropBedNumBiz;
import com.cnatii.mom.product.dao.MarkerPropBedNumDao;
import com.cnatii.mom.product.entity.MarkerPropBed;
import com.cnatii.mom.product.entity.MarkerPropBedNum;
import com.cnatii.mom.product.mapper.MarkerPropBedNumMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 唛架配比床次尺码数量表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Service
public class MarkerPropBedNumBizImpl extends ServiceImpl<MarkerPropBedNumDao, MarkerPropBedNum> implements MarkerPropBedNumBiz {

    private final MarkerPropBedNumDao dao;

    @Autowired(required = false)
    public MarkerPropBedNumBizImpl(MarkerPropBedNumDao dao) {
        this.dao = dao;
    }


    /**
     * 新增唛架配比床次尺码数量表信息
     *
     * @param addMarkerPropBedNumDto 新增唛架配比床次尺码数量表信息
     * @return 新增唛架配比床次尺码数量表信息
     */
    @Override
    public Boolean add(MarkerPropBedNumAddDto addMarkerPropBedNumDto) {
        MarkerPropBedNum info = MarkerPropBedNumMapper.INSTANCE.addDto2Entity(addMarkerPropBedNumDto);

        info.setId(StringUtils.defaultString(info.getId()));
        
        info.setStyleId(StringUtils.defaultString(info.getStyleId()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setPropId(StringUtils.defaultString(info.getPropId()));
        info.setPropBedId(StringUtils.defaultString(info.getPropBedId()));
        info.setMeasures(StringUtils.defaultString(info.getMeasures()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增唛架配比床次尺码数量表信息
     *
     * @param addMarkerPropBedNumDtoList 批量新增唛架配比床次尺码数量表信息
     * @return 批量新增唛架配比床次尺码数量表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<MarkerPropBedNumAddDto> addMarkerPropBedNumDtoList) {
        List<MarkerPropBedNum> infoList = MarkerPropBedNumMapper.INSTANCE.addDtoList2Entity(addMarkerPropBedNumDtoList);

        int size = infoList.size();
        int count = 0;
        for (MarkerPropBedNum info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            
            info.setStyleId(StringUtils.defaultString(info.getStyleId()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setPropId(StringUtils.defaultString(info.getPropId()));
            info.setPropBedId(StringUtils.defaultString(info.getPropBedId()));
            info.setMeasures(StringUtils.defaultString(info.getMeasures()));

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新唛架配比床次尺码数量表信息
     *
     * @param modifyMarkerPropBedNumDto 更新唛架配比床次尺码数量表信息
     * @return 更新唛架配比床次尺码数量表信息
     */
    @Override
    public Boolean update(MarkerPropBedNumModifyDto modifyMarkerPropBedNumDto) {
        MarkerPropBedNum info = MarkerPropBedNumMapper.INSTANCE.modifyDto2Entity(modifyMarkerPropBedNumDto);

        UpdateWrapper<MarkerPropBedNum> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(MarkerPropBedNum::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除唛架配比床次尺码数量表信息
     *
     * @param id 唛架配比床次尺码数量表Id
     * @return 删除唛架配比床次尺码数量表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<MarkerPropBedNum> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MarkerPropBedNum::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询唛架配比床次尺码数量表 信息
     *
     * @param queryMarkerPropBedNumDto 查询唛架配比床次尺码数量表dto
     * @return 唛架配比床次尺码数量表 信息
     */
    @Override
    public MarkerPropBedNum queryByModel(MarkerPropBedNumQueryDto queryMarkerPropBedNumDto) {
        QueryWrapper<MarkerPropBedNum> queryWrapper = buildQueryWrapper(queryMarkerPropBedNumDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据唛架配比床次尺码数量表ID查询唛架配比床次尺码数量表信息
     *
     * @param id 唛架配比床次尺码数量表ID
     * @return 根据唛架配比床次尺码数量表ID查询唛架配比床次尺码数量表信息
     */
    @Override
    public MarkerPropBedNum queryById(String id) {
        QueryWrapper<MarkerPropBedNum> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MarkerPropBedNum::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询唛架配比床次尺码数量表列表（不分页）
     *
     * @param queryMarkerPropBedNumDto 查询唛架配比床次尺码数量表dto
     * @return 唛架配比床次尺码数量表列表
     */
    @Override
    public List<MarkerPropBedNum> queryList(MarkerPropBedNumQueryDto queryMarkerPropBedNumDto) {

        // 1、查询唛架配比床次尺码数量表列表信息
        return dao.selectList(buildQueryWrapper(queryMarkerPropBedNumDto));
    }


    /**
     * 分页查询唛架配比床次尺码数量表列表
     *
     * @param queryMarkerPropBedNumDto 查询唛架配比床次尺码数量表dto
     * @return 唛架配比床次尺码数量表列表
     */
    @Override
    public PageInfo<MarkerPropBedNumViewDto> queryMarkerPropBedNumPage(MarkerPropBedNumQueryDto queryMarkerPropBedNumDto) {
        if (queryMarkerPropBedNumDto.getIndex() != null && queryMarkerPropBedNumDto.getSize() != null) {
            PageHelper.startPage(queryMarkerPropBedNumDto.getIndex(), queryMarkerPropBedNumDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询唛架配比床次尺码数量表列表信息
        List<MarkerPropBedNum> infoList = dao.selectList(buildQueryWrapper(queryMarkerPropBedNumDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<MarkerPropBedNum> srcPageInfo = new PageInfo<>(infoList);

        return MarkerPropBedNumMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public List<MarkerPropBedNumViewDto> selectBedNum(String productInstructCropId,String batchId, String oldArticleNo, String partCode,String selectPartCode) {
        return dao.selectBedNum(productInstructCropId,batchId, oldArticleNo, partCode,selectPartCode);
    }

    @Override
    public List<MarkerPropBedNumAlreadyViewDto> selectAlreadyMeasureAmount(String styleId) {
        return dao.selectAlreadyMeasureAmount(styleId);
    }
    @Override
    public List<MarkerPropBedNumAlreadyViewDto> selectAlreadyMeasureAmountByInstructCropId(String productInstructCropId) {
        return dao.selectAlreadyMeasureAmountByInstructCropId(productInstructCropId);
    }



    /**
     * 组装查询明细条件信息
     * @param queryDto
     * @return
     */
    private QueryWrapper<MarkerPropBedNum> buildQueryWrapper(MarkerPropBedNumQueryDto queryDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
