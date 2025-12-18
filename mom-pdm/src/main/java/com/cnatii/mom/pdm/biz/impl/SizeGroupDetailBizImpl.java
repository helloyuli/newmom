package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.SizeGroupDetailAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SizeGroupDetailModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SizeGroupDetailQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SizeGroupDetailViewDto;
import com.cnatii.mom.pdm.biz.SizeGroupDetailBiz;
import com.cnatii.mom.pdm.dao.SizeGroupDetailDao;
import com.cnatii.mom.pdm.entity.SizeGroupDetail;
import com.cnatii.mom.pdm.mapper.SizeGroupDetailMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 款式尺寸库详情表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Service
public class SizeGroupDetailBizImpl extends ServiceImpl<SizeGroupDetailDao, SizeGroupDetail> implements SizeGroupDetailBiz {

    private final SizeGroupDetailDao dao;

    @Autowired(required = false)
    public SizeGroupDetailBizImpl(SizeGroupDetailDao dao) {
        this.dao = dao;
    }


    /**
     * 新增款式尺寸库详情表信息
     *
     * @param addSizeGroupDetailDto 新增款式尺寸库详情表信息
     * @return 新增款式尺寸库详情表信息
     */
    @Override
    public Boolean add(SizeGroupDetailAddDto addSizeGroupDetailDto) {
        SizeGroupDetail info = SizeGroupDetailMapper.INSTANCE.addDto2Entity(addSizeGroupDetailDto);
        if (addSizeGroupDetailDto.getIsAutoFillSpecial() != null && addSizeGroupDetailDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addSizeGroupDetailDto.getIsAutoFill() != null && addSizeGroupDetailDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setSizeGroupId(StringUtils.defaultString(info.getSizeGroupId()));
        info.setDetailNo(StringUtils.defaultString(info.getDetailNo()));
        info.setPartName(StringUtils.defaultString(info.getPartName()));
        info.setMeasurementMethhod(StringUtils.defaultString(info.getMeasurementMethhod()));
        info.setSpecificationUnit(StringUtils.defaultString(info.getSpecificationUnit()));
        info.setTolerance(StringUtils.defaultString(info.getTolerance()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增款式尺寸库详情表信息
     *
     * @param addSizeGroupDetailDtoList 批量新增款式尺寸库详情表信息
     * @return 批量新增款式尺寸库详情表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<SizeGroupDetailAddDto> addSizeGroupDetailDtoList) {
        List<SizeGroupDetail> infoList = SizeGroupDetailMapper.INSTANCE.addDtoList2Entity(addSizeGroupDetailDtoList);
        if (addSizeGroupDetailDtoList.get(0).getIsAutoFill() != null && addSizeGroupDetailDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addSizeGroupDetailDtoList.get(0).getIsAutoFillSpecial() != null && addSizeGroupDetailDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (SizeGroupDetail info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setSizeGroupId(StringUtils.defaultString(info.getSizeGroupId()));
            info.setDetailNo(StringUtils.defaultString(info.getDetailNo()));
            info.setPartName(StringUtils.defaultString(info.getPartName()));
            info.setMeasurementMethhod(StringUtils.defaultString(info.getMeasurementMethhod()));
            info.setSpecificationUnit(StringUtils.defaultString(info.getSpecificationUnit()));
            info.setTolerance(StringUtils.defaultString(info.getTolerance()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新款式尺寸库详情表信息
     *
     * @param modifySizeGroupDetailDto 更新款式尺寸库详情表信息
     * @return 更新款式尺寸库详情表信息
     */
    @Override
    public Boolean update(SizeGroupDetailModifyDto modifySizeGroupDetailDto) {
        SizeGroupDetail info = SizeGroupDetailMapper.INSTANCE.modifyDto2Entity(modifySizeGroupDetailDto);
        if (modifySizeGroupDetailDto.getIsAutoFillSpecial() != null && modifySizeGroupDetailDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifySizeGroupDetailDto.getIsAutoFill() != null && modifySizeGroupDetailDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<SizeGroupDetail> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(SizeGroupDetail::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除款式尺寸库详情表信息
     *
     * @param id 款式尺寸库详情表Id
     * @return 删除款式尺寸库详情表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<SizeGroupDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SizeGroupDetail::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询款式尺寸库详情表 信息
     *
     * @param querySizeGroupDetailDto 查询款式尺寸库详情表dto
     * @return 款式尺寸库详情表 信息
     */
    @Override
    public SizeGroupDetail queryByModel(SizeGroupDetailQueryDto querySizeGroupDetailDto) {
        QueryWrapper<SizeGroupDetail> queryWrapper = buildQueryWrapper(querySizeGroupDetailDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据款式尺寸库详情表ID查询款式尺寸库详情表信息
     *
     * @param id 款式尺寸库详情表ID
     * @return 根据款式尺寸库详情表ID查询款式尺寸库详情表信息
     */
    @Override
    public SizeGroupDetail queryById(String id) {
        QueryWrapper<SizeGroupDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SizeGroupDetail::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询款式尺寸库详情表列表（不分页）
     *
     * @param querySizeGroupDetailDto 查询款式尺寸库详情表dto
     * @return 款式尺寸库详情表列表
     */
    @Override
    public List<SizeGroupDetail> queryList(SizeGroupDetailQueryDto querySizeGroupDetailDto) {

        // 1、查询款式尺寸库详情表列表信息
        return dao.selectList(buildQueryWrapper(querySizeGroupDetailDto));
    }


    /**
     * 分页查询款式尺寸库详情表列表
     *
     * @param querySizeGroupDetailDto 查询款式尺寸库详情表dto
     * @return 款式尺寸库详情表列表
     */
    @Override
    public PageInfo<SizeGroupDetailViewDto> querySizeGroupDetailPage(SizeGroupDetailQueryDto querySizeGroupDetailDto) {
        if (querySizeGroupDetailDto.getIndex() != null && querySizeGroupDetailDto.getSize() != null) {
            PageHelper.startPage(querySizeGroupDetailDto.getIndex(), querySizeGroupDetailDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款式尺寸库详情表列表信息
        List<SizeGroupDetail> infoList = dao.selectList(buildQueryWrapper(querySizeGroupDetailDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<SizeGroupDetail> srcPageInfo = new PageInfo<>(infoList);

        return SizeGroupDetailMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }




    /**
     * 组装查询款式尺寸库详情表条件信息
     *
     * @param querySizeGroupDetailDto 查询款式尺寸库详情表dto
     * @return 查询款式尺寸库详情表条件
     */
    private QueryWrapper<SizeGroupDetail> buildQueryWrapper(SizeGroupDetailQueryDto querySizeGroupDetailDto) {


        return QueryWrapperUtil.buildQueryWrapper(querySizeGroupDetailDto);
    }
}
