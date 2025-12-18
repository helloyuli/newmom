package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.product.dto.add.ModelWorkshopCourseAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelWorkshopCourseModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelWorkshopCourseQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelWorkshopCourseViewDto;
import com.cnatii.mom.product.biz.ModelWorkshopCourseBiz;
import com.cnatii.mom.product.dao.ModelWorkshopCourseDao;
import com.cnatii.mom.product.entity.ModelWorkshopCourse;
import com.cnatii.mom.product.mapper.ModelWorkshopCourseMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 款式-加工方案-裁片流向状态表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2023-11-15
 */
@Service
public class ModelWorkshopCourseBizImpl extends ServiceImpl<ModelWorkshopCourseDao, ModelWorkshopCourse> implements ModelWorkshopCourseBiz {

    private final ModelWorkshopCourseDao dao;

    @Autowired(required = false)
    public ModelWorkshopCourseBizImpl(ModelWorkshopCourseDao dao) {
        this.dao = dao;
    }


    /**
     * 新增款式-加工方案-裁片流向状态表信息
     *
     * @param addModelWorkshopCourseDto 新增款式-加工方案-裁片流向状态表信息
     * @return 新增款式-加工方案-裁片流向状态表信息
     */
    @Override
    public Boolean add(ModelWorkshopCourseAddDto addModelWorkshopCourseDto) {
        ModelWorkshopCourse info = ModelWorkshopCourseMapper.INSTANCE.addDto2Entity(addModelWorkshopCourseDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setWorkSchemeId(StringUtils.defaultString(info.getWorkSchemeId()));
        info.setPartCode(StringUtils.defaultString(info.getPartCode()));
        info.setPartName(StringUtils.defaultString(info.getPartName()));
        info.setPackageMemo(StringUtils.defaultString(info.getPackageMemo()));
        info.setDataWorkshopId(StringUtils.defaultString(info.getDataWorkshopId()));
        info.setDataWorkshopName(StringUtils.defaultString(info.getDataWorkshopName()));
        info.setDataWorkshopAbbreviation(StringUtils.defaultString(info.getDataWorkshopAbbreviation()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增款式-加工方案-裁片流向状态表信息
     *
     * @param addModelWorkshopCourseDtoList 批量新增款式-加工方案-裁片流向状态表信息
     * @return 批量新增款式-加工方案-裁片流向状态表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelWorkshopCourseAddDto> addModelWorkshopCourseDtoList) {
        List<ModelWorkshopCourse> infoList = ModelWorkshopCourseMapper.INSTANCE.addDtoList2Entity(addModelWorkshopCourseDtoList);

        int size = infoList.size();
        int count = 0;
        for (ModelWorkshopCourse info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setWorkSchemeId(StringUtils.defaultString(info.getWorkSchemeId()));
            info.setPartCode(StringUtils.defaultString(info.getPartCode()));
            info.setPartName(StringUtils.defaultString(info.getPartName()));
            info.setPackageMemo(StringUtils.defaultString(info.getPackageMemo()));
            info.setDataWorkshopId(StringUtils.defaultString(info.getDataWorkshopId()));
            info.setDataWorkshopName(StringUtils.defaultString(info.getDataWorkshopName()));
            info.setDataWorkshopAbbreviation(StringUtils.defaultString(info.getDataWorkshopAbbreviation()));

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新款式-加工方案-裁片流向状态表信息
     *
     * @param modifyModelWorkshopCourseDto 更新款式-加工方案-裁片流向状态表信息
     * @return 更新款式-加工方案-裁片流向状态表信息
     */
    @Override
    public Boolean update(ModelWorkshopCourseModifyDto modifyModelWorkshopCourseDto) {
        ModelWorkshopCourse info = ModelWorkshopCourseMapper.INSTANCE.modifyDto2Entity(modifyModelWorkshopCourseDto);

        UpdateWrapper<ModelWorkshopCourse> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelWorkshopCourse::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除款式-加工方案-裁片流向状态表信息
     *
     * @param id 款式-加工方案-裁片流向状态表Id
     * @return 删除款式-加工方案-裁片流向状态表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelWorkshopCourse> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelWorkshopCourse::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询款式-加工方案-裁片流向状态表 信息
     *
     * @param queryModelWorkshopCourseDto 查询款式-加工方案-裁片流向状态表dto
     * @return 款式-加工方案-裁片流向状态表 信息
     */
    @Override
    public ModelWorkshopCourse queryByModel(ModelWorkshopCourseQueryDto queryModelWorkshopCourseDto) {
        QueryWrapper<ModelWorkshopCourse> queryWrapper = buildQueryWrapper(queryModelWorkshopCourseDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据款式-加工方案-裁片流向状态表ID查询款式-加工方案-裁片流向状态表信息
     *
     * @param id 款式-加工方案-裁片流向状态表ID
     * @return 根据款式-加工方案-裁片流向状态表ID查询款式-加工方案-裁片流向状态表信息
     */
    @Override
    public ModelWorkshopCourse queryById(String id) {
        QueryWrapper<ModelWorkshopCourse> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelWorkshopCourse::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询款式-加工方案-裁片流向状态表列表（不分页）
     *
     * @param queryModelWorkshopCourseDto 查询款式-加工方案-裁片流向状态表dto
     * @return 款式-加工方案-裁片流向状态表列表
     */
    @Override
    public List<ModelWorkshopCourse> queryList(ModelWorkshopCourseQueryDto queryModelWorkshopCourseDto) {

        // 1、查询款式-加工方案-裁片流向状态表列表信息
        return dao.selectList(buildQueryWrapper(queryModelWorkshopCourseDto));
    }


    /**
     * 分页查询款式-加工方案-裁片流向状态表列表
     *
     * @param queryModelWorkshopCourseDto 查询款式-加工方案-裁片流向状态表dto
     * @return 款式-加工方案-裁片流向状态表列表
     */
    @Override
    public PageInfo<ModelWorkshopCourseViewDto> queryModelWorkshopCoursePage(ModelWorkshopCourseQueryDto queryModelWorkshopCourseDto) {
        if (queryModelWorkshopCourseDto.getIndex() != null && queryModelWorkshopCourseDto.getSize() != null) {
            PageHelper.startPage(queryModelWorkshopCourseDto.getIndex(), queryModelWorkshopCourseDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款式-加工方案-裁片流向状态表列表信息
        List<ModelWorkshopCourse> infoList = dao.selectList(buildQueryWrapper(queryModelWorkshopCourseDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelWorkshopCourse> srcPageInfo = new PageInfo<>(infoList);

        return ModelWorkshopCourseMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public Boolean deleteBatch(List<String> modelWorkShopCoursesIdList) {
        QueryWrapper<ModelWorkshopCourse> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().in(ModelWorkshopCourse::getId, modelWorkShopCoursesIdList);
        return dao.delete(queryWrapper) > 0;
    }


    /**
     * 组装查询款式-加工方案-裁片流向状态表条件信息
     *
     * @param queryModelWorkshopCourseDto 查询款式-加工方案-裁片流向状态表dto
     * @return 查询款式-加工方案-裁片流向状态表条件
     */
    private QueryWrapper<ModelWorkshopCourse> buildQueryWrapper(ModelWorkshopCourseQueryDto queryModelWorkshopCourseDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryModelWorkshopCourseDto);
    }
}
