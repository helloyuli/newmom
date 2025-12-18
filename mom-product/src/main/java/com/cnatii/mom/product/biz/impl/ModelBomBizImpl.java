package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskBomQueryDto;
import com.cnatii.mom.common.product.dto.add.ModelBomAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelBomModifyDto;
import com.cnatii.mom.common.product.dto.query.MarkerPropBedQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelBomQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelBomViewDto;
import com.cnatii.mom.product.biz.ModelBomBiz;
import com.cnatii.mom.product.dao.ModelBomDao;
import com.cnatii.mom.product.entity.MarkerPropBed;
import com.cnatii.mom.product.entity.ModelBom;
import com.cnatii.mom.product.mapper.ModelBomMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 款式基础信息-BOM表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@Service
public class ModelBomBizImpl extends ServiceImpl<ModelBomDao, ModelBom> implements ModelBomBiz {

    private final ModelBomDao dao;

    @Autowired(required = false)
    public ModelBomBizImpl(ModelBomDao dao) {
        this.dao = dao;
    }


    /**
     * 新增款式基础信息-BOM表信息
     *
     * @param addModelBomDto 新增款式基础信息-BOM表信息
     * @return 新增款式基础信息-BOM表信息
     */
    @Override
    public Boolean add(ModelBomAddDto addModelBomDto) {
        ModelBom info = ModelBomMapper.INSTANCE.addDto2Entity(addModelBomDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setMaterialId(StringUtils.defaultString(info.getMaterialId()));
        info.setMaterialCode(StringUtils.defaultString(info.getMaterialCode()));
        info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
        info.setWeight(StringUtils.defaultString(info.getWeight()));
        info.setWidth(StringUtils.defaultString(info.getWidth()));
//        info.setPositionDictionaryCode(StringUtils.defaultString(info.getPositionDictionaryCode()));
//        info.setPositionDictionaryDetailCode(StringUtils.defaultString(info.getPositionDictionaryDetailCode()));
        info.setPartCode(StringUtils.defaultString(info.getPartCode()));
        info.setEscmPartCode(StringUtils.defaultString(info.getEscmPartCode()));
        info.setUsedPart(StringUtils.defaultString(info.getUsedPart()));
        info.setCustomerId(StringUtils.defaultString(info.getCustomerId()));


        return dao.insert(info) > 0;
    }


    /**
     * 批量新增款式基础信息-BOM表信息
     *
     * @param addModelBomDtoList 批量新增款式基础信息-BOM表信息
     * @return 批量新增款式基础信息-BOM表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelBomAddDto> addModelBomDtoList) {
        List<ModelBom> infoList = ModelBomMapper.INSTANCE.addDtoList2Entity(addModelBomDtoList);
        for (ModelBom info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setPartCode(StringUtils.defaultString(info.getPartCode()));
            info.setEscmPartCode(StringUtils.defaultString(info.getEscmPartCode()));
            info.setMaterialId(StringUtils.defaultString(info.getMaterialId()));
            info.setMaterialCode(StringUtils.defaultString(info.getMaterialCode()));
            info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
            info.setUsedPart(StringUtils.defaultString(info.getUsedPart()));
            info.setCustomerId(StringUtils.defaultString(info.getCustomerId()));
            info.setWeight(StringUtils.defaultString(info.getWeight()));
            info.setWidth(StringUtils.defaultString(info.getWidth()));
        }
        VOUtil.fillCreateList(infoList);
        this.saveBatch(infoList);
        return true;
    }


    /**
     * 更新款式基础信息-BOM表信息
     *
     * @param modifyModelBomDto 更新款式基础信息-BOM表信息
     * @return 更新款式基础信息-BOM表信息
     */
    @Override
    public Boolean update(ModelBomModifyDto modifyModelBomDto) {
        ModelBom info = ModelBomMapper.INSTANCE.modifyDto2Entity(modifyModelBomDto);


        UpdateWrapper<ModelBom> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelBom::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除款式基础信息-BOM表信息
     *
     * @param id 款式基础信息-BOM表Id
     * @return 删除款式基础信息-BOM表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelBom> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelBom::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 自定义构造器删除
     *
     * @param queryWrapper 查询包装器
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/12/09 09:32:26
     */
    @Override
    public Boolean deleteByQueryWrapper(QueryWrapper<ModelBom> queryWrapper) {
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询款式基础信息-BOM表 信息
     *
     * @param queryModelBomDto 查询款式基础信息-BOM表dto
     * @return 款式基础信息-BOM表 信息
     */
    @Override
    public ModelBom queryByModel(ModelBomQueryDto queryModelBomDto) {
        QueryWrapper<ModelBom> queryWrapper = buildQueryWrapper(queryModelBomDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据款式基础信息-BOM表ID查询款式基础信息-BOM表信息
     *
     * @param id 款式基础信息-BOM表ID
     * @return 根据款式基础信息-BOM表ID查询款式基础信息-BOM表信息
     */
    @Override
    public ModelBom queryById(String id) {
        QueryWrapper<ModelBom> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelBom::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询款式基础信息-BOM表列表（不分页）
     *
     * @param queryModelBomDto 查询款式基础信息-BOM表dto
     * @return 款式基础信息-BOM表列表
     */
    @Override
    public List<ModelBom> queryList(ModelBomQueryDto queryModelBomDto) {

        // 1、查询款式基础信息-BOM表列表信息
        return dao.selectList(buildQueryWrapper(queryModelBomDto));
    }


    /**
     * 分页查询款式基础信息-BOM表列表
     *
     * @param queryModelBomDto 查询款式基础信息-BOM表dto
     * @return 款式基础信息-BOM表列表
     */
    @Override
    public PageInfo<ModelBomViewDto> queryModelBomPage(ModelBomQueryDto queryModelBomDto) {
        if (queryModelBomDto.getIndex() != null && queryModelBomDto.getSize() != null) {
            PageHelper.startPage(queryModelBomDto.getIndex(), queryModelBomDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款式基础信息-BOM表列表信息
        List<ModelBom> infoList = dao.selectList(buildQueryWrapper(queryModelBomDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelBom> srcPageInfo = new PageInfo<>(infoList);

        return ModelBomMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 分页查询款式基础信息-BOM表列表(不做转换)
     *
     * @param queryModelBomDto – 查询款式基础信息-BOM表dto
     * @return 款式基础信息-BOM表列表
     */
    @Override
    public PageInfo<ModelBom> queryModelBomEntityPage(ModelBomQueryDto queryModelBomDto) {
        if (queryModelBomDto.getIndex() != null && queryModelBomDto.getSize() != null) {
            PageHelper.startPage(queryModelBomDto.getIndex(), queryModelBomDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款式基础信息-BOM表列表信息
        List<ModelBom> infoList = dao.selectList(buildQueryWrapper(queryModelBomDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        return new PageInfo<>(infoList);
    }

    @Override
    public List<ModelBomViewDto> selectByPartCode(List<String> partCodeList, String articleNo,String modelId) {
        return dao.selectByPartCode(partCodeList, articleNo,modelId);
    }

    /**
     * 根据货号和款式主键查询记录
     *
     * @param modelId   型号id
     * @param articleNo 文章编号
     * @return {@link List}<{@link ModelBomViewDto}>
     */
    @Override
    public List<ModelBomViewDto> selectByArticleNo(String modelId, String articleNo) {
        if (StrUtil.isBlank(modelId) && StrUtil.isBlank(articleNo)) {
            return null;
        }
        return dao.selectByArticleNo(modelId, articleNo, null, null);
    }

    /**
     * 根据主键列表查询款式BOM信息列表
     *
     * @param modelIdList 型号id列表
     * @return {@link List}<{@link ModelBomViewDto}>
     */
    @Override
    public List<ModelBomViewDto> selectFabricByModelIdList(List<String> modelIdList, String materialCode) {
        if (CollUtil.isEmpty(modelIdList)) {
            return null;
        }
        return dao.selectByArticleNo(null, null, modelIdList, materialCode);
    }

    @Override
    public List<ModelBomViewDto> selectByArticleNoList(String modelId, List<String> articleNoList) {
        if (StrUtil.isBlank(modelId) && CollUtil.isNotEmpty(articleNoList)) {
            return null;
        }
        return dao.selectByArticleNoList(modelId, articleNoList);
    }


    @Override
    public List<ModelBomViewDto> selectByCombination(String modelId, String materialId,String escmPartCode,String oldArticleNo) {
        if (StrUtil.isBlank(modelId)) {
            return null;
        }
        return dao.selectByCombination(modelId, materialId,escmPartCode,oldArticleNo);
    }


    @Override
    public List<ModelBomViewDto> selectByPrePlanModel(String modelId, List<String> materialName, List<String> partCode, List<String> usedPart, List<String> oldArticleNo) {
        if (StrUtil.isBlank(modelId)) {
            return null;
        }
        return dao.selectByPrePlanModel(modelId, materialName,partCode,usedPart,oldArticleNo);
    }


    /**
     *  查询BOM表列表
     *
     * @param queryDto 查询参数
     * @return {@link List }<{@link ModelBom }>
     */
    @Override
    public List<ModelBom> queryBomPartCode(ModelBomQueryDto queryDto) {
        QueryWrapper<ModelBom> buildQueryWrapper = buildQueryWrapper(queryDto);
        if (queryDto.getPartCodeFlag() != null && queryDto.getPartCodeFlag()) {
            buildQueryWrapper.isNotNull("part_code");
            buildQueryWrapper.ne("part_code", "");
        }
        // 1、查询开发订单打样物料数据列表信息
        return dao.selectList(buildQueryWrapper);
    }


    /**
     * 组装查询明细条件信息
     * @param queryDto
     * @return
     */
    private QueryWrapper<ModelBom> buildQueryWrapper(ModelBomQueryDto queryDto) {

        QueryWrapper<ModelBom> buildQueryWrapper = QueryWrapperUtil.buildQueryWrapper(queryDto);

        if (queryDto.getPartCodeFlag() != null && queryDto.getPartCodeFlag()) {
            buildQueryWrapper.isNotNull("part_code");
            buildQueryWrapper.ne("part_code", "");
        }
        return buildQueryWrapper;
    }

}
