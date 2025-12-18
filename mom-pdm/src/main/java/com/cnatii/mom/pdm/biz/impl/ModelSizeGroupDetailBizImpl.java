package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.ModelSizeGroupDetailAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSizeGroupDetailModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSizeGroupDetailQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSizeGroupDetailViewDto;
import com.cnatii.mom.pdm.biz.ModelSizeGroupDetailBiz;
import com.cnatii.mom.pdm.dao.ModelSizeGroupDetailDao;
import com.cnatii.mom.pdm.entity.ModelSizeGroupDetail;
import com.cnatii.mom.pdm.mapper.ModelSizeGroupDetailMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 款式尺寸详情表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Service
public class ModelSizeGroupDetailBizImpl extends ServiceImpl<ModelSizeGroupDetailDao, ModelSizeGroupDetail> implements ModelSizeGroupDetailBiz {

    private final ModelSizeGroupDetailDao dao;

    @Autowired(required = false)
    public ModelSizeGroupDetailBizImpl(ModelSizeGroupDetailDao dao) {
        this.dao = dao;
    }


    /**
     * 新增款式尺寸详情表信息
     *
     * @param addModelSizeGroupDetailDto 新增款式尺寸详情表信息
     * @return 新增款式尺寸详情表信息
     */
    @Override
    public Boolean add(ModelSizeGroupDetailAddDto addModelSizeGroupDetailDto) {
        ModelSizeGroupDetail info = ModelSizeGroupDetailMapper.INSTANCE.addDto2Entity(addModelSizeGroupDetailDto);
        if (addModelSizeGroupDetailDto.getIsAutoFillSpecial() != null && addModelSizeGroupDetailDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addModelSizeGroupDetailDto.getIsAutoFill() != null && addModelSizeGroupDetailDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setModelSizeGroupId(StringUtils.defaultString(info.getModelSizeGroupId()));
        info.setModelSize(StringUtils.defaultString(info.getModelSize()));
        info.setSizeData(StringUtils.defaultString(info.getSizeData()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增款式尺寸详情表信息
     *
     * @param addModelSizeGroupDetailDtoList 批量新增款式尺寸详情表信息
     * @return 批量新增款式尺寸详情表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelSizeGroupDetailAddDto> addModelSizeGroupDetailDtoList) {
        List<ModelSizeGroupDetail> infoList = ModelSizeGroupDetailMapper.INSTANCE.addDtoList2Entity(addModelSizeGroupDetailDtoList);
        if (addModelSizeGroupDetailDtoList.get(0).getIsAutoFill() != null && addModelSizeGroupDetailDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addModelSizeGroupDetailDtoList.get(0).getIsAutoFillSpecial() != null && addModelSizeGroupDetailDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (ModelSizeGroupDetail info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setModelSizeGroupId(StringUtils.defaultString(info.getModelSizeGroupId()));
            info.setModelSize(StringUtils.defaultString(info.getModelSize()));
            info.setSizeData(StringUtils.defaultString(info.getSizeData()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新款式尺寸详情表信息
     *
     * @param modifyModelSizeGroupDetailDto 更新款式尺寸详情表信息
     * @return 更新款式尺寸详情表信息
     */
    @Override
    public Boolean update(ModelSizeGroupDetailModifyDto modifyModelSizeGroupDetailDto) {
        ModelSizeGroupDetail info = ModelSizeGroupDetailMapper.INSTANCE.modifyDto2Entity(modifyModelSizeGroupDetailDto);
        if (modifyModelSizeGroupDetailDto.getIsAutoFillSpecial() != null && modifyModelSizeGroupDetailDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyModelSizeGroupDetailDto.getIsAutoFill() != null && modifyModelSizeGroupDetailDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ModelSizeGroupDetail> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelSizeGroupDetail::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除款式尺寸详情表信息
     *
     * @param id 款式尺寸详情表Id
     * @return 删除款式尺寸详情表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelSizeGroupDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelSizeGroupDetail::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询款式尺寸详情表 信息
     *
     * @param queryModelSizeGroupDetailDto 查询款式尺寸详情表dto
     * @return 款式尺寸详情表 信息
     */
    @Override
    public ModelSizeGroupDetail queryByModel(ModelSizeGroupDetailQueryDto queryModelSizeGroupDetailDto) {
        QueryWrapper<ModelSizeGroupDetail> queryWrapper = buildQueryWrapper(queryModelSizeGroupDetailDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据款式尺寸详情表ID查询款式尺寸详情表信息
     *
     * @param id 款式尺寸详情表ID
     * @return 根据款式尺寸详情表ID查询款式尺寸详情表信息
     */
    @Override
    public ModelSizeGroupDetail queryById(String id) {
        QueryWrapper<ModelSizeGroupDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelSizeGroupDetail::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询款式尺寸详情表列表（不分页）
     *
     * @param queryModelSizeGroupDetailDto 查询款式尺寸详情表dto
     * @return 款式尺寸详情表列表
     */
    @Override
    public List<ModelSizeGroupDetail> queryList(ModelSizeGroupDetailQueryDto queryModelSizeGroupDetailDto) {

        // 1、查询款式尺寸详情表列表信息
        return dao.selectList(buildQueryWrapper(queryModelSizeGroupDetailDto));
    }


    /**
     * 分页查询款式尺寸详情表列表
     *
     * @param queryModelSizeGroupDetailDto 查询款式尺寸详情表dto
     * @return 款式尺寸详情表列表
     */
    @Override
    public PageInfo<ModelSizeGroupDetailViewDto> queryModelSizeGroupDetailPage(ModelSizeGroupDetailQueryDto queryModelSizeGroupDetailDto) {
        if (queryModelSizeGroupDetailDto.getIndex() != null && queryModelSizeGroupDetailDto.getSize() != null) {
            PageHelper.startPage(queryModelSizeGroupDetailDto.getIndex(), queryModelSizeGroupDetailDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款式尺寸详情表列表信息
        List<ModelSizeGroupDetail> infoList = dao.selectList(buildQueryWrapper(queryModelSizeGroupDetailDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelSizeGroupDetail> srcPageInfo = new PageInfo<>(infoList);

        return ModelSizeGroupDetailMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询款式尺寸详情表条件信息
     *
     * @param queryModelSizeGroupDetailDto 查询款式尺寸详情表dto
     * @return 查询款式尺寸详情表条件
     */
    private QueryWrapper<ModelSizeGroupDetail> buildQueryWrapper(ModelSizeGroupDetailQueryDto queryModelSizeGroupDetailDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryModelSizeGroupDetailDto);
    }
}
