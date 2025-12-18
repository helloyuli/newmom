package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskBomAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskBomModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskBomQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskBomViewDto;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskBomBiz;
import com.cnatii.mom.pdm.dao.ModelSamplingTaskBomDao;
import com.cnatii.mom.pdm.entity.ModelSamplingTaskBom;
import com.cnatii.mom.pdm.mapper.ModelSamplingTaskBomMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 开发订单打样物料数据 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-06-08
 */
@Service
public class ModelSamplingTaskBomBizImpl extends ServiceImpl<ModelSamplingTaskBomDao, ModelSamplingTaskBom> implements ModelSamplingTaskBomBiz {

    private final ModelSamplingTaskBomDao dao;

    @Autowired(required = false)
    public ModelSamplingTaskBomBizImpl(ModelSamplingTaskBomDao dao) {
        this.dao = dao;
    }


    /**
     * 新增开发订单打样物料数据信息
     *
     * @param addModelSamplingTaskBomDto 新增开发订单打样物料数据信息
     * @return 新增开发订单打样物料数据信息
     */
    @Override
    public Boolean add(ModelSamplingTaskBomAddDto addModelSamplingTaskBomDto) {
        ModelSamplingTaskBom info = ModelSamplingTaskBomMapper.INSTANCE.addDto2Entity(addModelSamplingTaskBomDto);
        if (addModelSamplingTaskBomDto.getIsAutoFillSpecial() != null && addModelSamplingTaskBomDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addModelSamplingTaskBomDto.getIsAutoFill() != null && addModelSamplingTaskBomDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setSampleingTaskId(StringUtils.defaultString(info.getSampleingTaskId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setColorGroupId(StringUtils.defaultString(info.getColorGroupId()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setColorName(StringUtils.defaultString(info.getColorName()));
        info.setMaterialId(StringUtils.defaultString(info.getMaterialId()));
        info.setMaterialCode(StringUtils.defaultString(info.getMaterialCode()));
        info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
        info.setCustomerId(StringUtils.defaultString(info.getCustomerId()));
        info.setCustomerName(StringUtils.defaultString(info.getCustomerName()));
        info.setPartCode(StringUtils.defaultString(info.getPartCode()));
        info.setBigCategoryCode(StringUtils.defaultString(info.getBigCategoryCode()));
        info.setBigCategoryName(StringUtils.defaultString(info.getBigCategoryName()));
        info.setEscmPartCode(StringUtils.defaultString(info.getEscmPartCode()));
        info.setUsedPart(StringUtils.defaultString(info.getUsedPart()));
        info.setUnit(StringUtils.defaultString(info.getUnit()));
        info.setItemColor(StringUtils.defaultString(info.getItemColor()));
        info.setSuitTypeName(StringUtils.defaultString(info.getSuitTypeName()));
        info.setFabricFunctionality(StringUtils.defaultString(info.getFabricFunctionality()));
        info.setMaterialsDesc(StringUtils.defaultString(info.getMaterialsDesc()));
        info.setStageDetailCode(StringUtils.defaultString(info.getStageDetailCode()));
        info.setPurchaseUnit(StringUtils.defaultString(info.getPurchaseUnit()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增开发订单打样物料数据信息
     *
     * @param addModelSamplingTaskBomDtoList 批量新增开发订单打样物料数据信息
     * @return 批量新增开发订单打样物料数据信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelSamplingTaskBomAddDto> addModelSamplingTaskBomDtoList) {
        List<ModelSamplingTaskBom> infoList = ModelSamplingTaskBomMapper.INSTANCE.addDtoList2Entity(addModelSamplingTaskBomDtoList);
        if (addModelSamplingTaskBomDtoList.get(0).getIsAutoFill() != null && addModelSamplingTaskBomDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addModelSamplingTaskBomDtoList.get(0).getIsAutoFillSpecial() != null && addModelSamplingTaskBomDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (ModelSamplingTaskBom info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setSampleingTaskId(StringUtils.defaultString(info.getSampleingTaskId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setColorGroupId(StringUtils.defaultString(info.getColorGroupId()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setColorName(StringUtils.defaultString(info.getColorName()));
            info.setMaterialId(StringUtils.defaultString(info.getMaterialId()));
            info.setMaterialCode(StringUtils.defaultString(info.getMaterialCode()));
            info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
            info.setCustomerId(StringUtils.defaultString(info.getCustomerId()));
            info.setCustomerName(StringUtils.defaultString(info.getCustomerName()));
            info.setPartCode(StringUtils.defaultString(info.getPartCode()));
            info.setBigCategoryCode(StringUtils.defaultString(info.getBigCategoryCode()));
            info.setBigCategoryName(StringUtils.defaultString(info.getBigCategoryName()));
            info.setEscmPartCode(StringUtils.defaultString(info.getEscmPartCode()));
            info.setUsedPart(StringUtils.defaultString(info.getUsedPart()));
            info.setUnit(StringUtils.defaultString(info.getUnit()));
            info.setItemColor(StringUtils.defaultString(info.getItemColor()));
            info.setSuitTypeName(StringUtils.defaultString(info.getSuitTypeName()));
            info.setFabricFunctionality(StringUtils.defaultString(info.getFabricFunctionality()));
            info.setMaterialsDesc(StringUtils.defaultString(info.getMaterialsDesc()));
            info.setStageDetailCode(StringUtils.defaultString(info.getStageDetailCode()));
            info.setPurchaseUnit(StringUtils.defaultString(info.getPurchaseUnit()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新开发订单打样物料数据信息
     *
     * @param modifyModelSamplingTaskBomDto 更新开发订单打样物料数据信息
     * @return 更新开发订单打样物料数据信息
     */
    @Override
    public Boolean update(ModelSamplingTaskBomModifyDto modifyModelSamplingTaskBomDto) {
        ModelSamplingTaskBom info = ModelSamplingTaskBomMapper.INSTANCE.modifyDto2Entity(modifyModelSamplingTaskBomDto);
        if (modifyModelSamplingTaskBomDto.getIsAutoFillSpecial() != null && modifyModelSamplingTaskBomDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyModelSamplingTaskBomDto.getIsAutoFill() != null && modifyModelSamplingTaskBomDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ModelSamplingTaskBom> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelSamplingTaskBom::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除开发订单打样物料数据信息
     *
     * @param id 开发订单打样物料数据Id
     * @return 删除开发订单打样物料数据信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelSamplingTaskBom> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelSamplingTaskBom::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询开发订单打样物料数据 信息
     *
     * @param queryModelSamplingTaskBomDto 查询开发订单打样物料数据dto
     * @return 开发订单打样物料数据 信息
     */
    @Override
    public ModelSamplingTaskBom queryByModel(ModelSamplingTaskBomQueryDto queryModelSamplingTaskBomDto) {
        QueryWrapper<ModelSamplingTaskBom> queryWrapper = buildQueryWrapper(queryModelSamplingTaskBomDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据开发订单打样物料数据ID查询开发订单打样物料数据信息
     *
     * @param id 开发订单打样物料数据ID
     * @return 根据开发订单打样物料数据ID查询开发订单打样物料数据信息
     */
    @Override
    public ModelSamplingTaskBom queryById(String id) {
        QueryWrapper<ModelSamplingTaskBom> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelSamplingTaskBom::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询开发订单打样物料数据列表（不分页）
     *
     * @param queryModelSamplingTaskBomDto 查询开发订单打样物料数据dto
     * @return 开发订单打样物料数据列表
     */
    @Override
    public List<ModelSamplingTaskBom> queryList(ModelSamplingTaskBomQueryDto queryModelSamplingTaskBomDto) {

        // 1、查询开发订单打样物料数据列表信息
        return dao.selectList(buildQueryWrapper(queryModelSamplingTaskBomDto));
    }



    /**
     * 查询开发订单打样物料数据列表（不分页）
     *
     * @param queryModelSamplingTaskBomDto 查询开发订单打样物料数据dto
     * @return 开发订单打样物料数据列表
     */
    @Override
    public List<ModelSamplingTaskBom> queryBomList(ModelSamplingTaskBomQueryDto queryModelSamplingTaskBomDto) {
        QueryWrapper<ModelSamplingTaskBom> taskBomQueryWrapper = buildQueryWrapper(queryModelSamplingTaskBomDto);
        if (queryModelSamplingTaskBomDto.getPartCodeFlag() != null && queryModelSamplingTaskBomDto.getPartCodeFlag()) {
            taskBomQueryWrapper.isNotNull("part_code");
            taskBomQueryWrapper.ne("part_code", "");
        }
        // 1、查询开发订单打样物料数据列表信息
        return dao.selectList(taskBomQueryWrapper);
    }


    /**
     * 分页查询开发订单打样物料数据列表
     *
     * @param queryModelSamplingTaskBomDto 查询开发订单打样物料数据dto
     * @return 开发订单打样物料数据列表
     */
    @Override
    public PageInfo<ModelSamplingTaskBomViewDto> queryModelSamplingTaskBomPage(ModelSamplingTaskBomQueryDto queryModelSamplingTaskBomDto) {
        if (queryModelSamplingTaskBomDto.getIndex() != null && queryModelSamplingTaskBomDto.getSize() != null) {
            PageHelper.startPage(queryModelSamplingTaskBomDto.getIndex(), queryModelSamplingTaskBomDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询开发订单打样物料数据列表信息
        List<ModelSamplingTaskBom> infoList = dao.selectList(buildQueryWrapper(queryModelSamplingTaskBomDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelSamplingTaskBom> srcPageInfo = new PageInfo<>(infoList);

        return ModelSamplingTaskBomMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询开发订单打样物料数据条件信息
     *
     * @param queryModelSamplingTaskBomDto 查询开发订单打样物料数据dto
     * @return 查询开发订单打样物料数据条件
     */
    private QueryWrapper<ModelSamplingTaskBom> buildQueryWrapper(ModelSamplingTaskBomQueryDto queryModelSamplingTaskBomDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryModelSamplingTaskBomDto);
    }
}
