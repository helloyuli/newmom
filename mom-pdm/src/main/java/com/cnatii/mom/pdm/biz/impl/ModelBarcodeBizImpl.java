package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.ModelBarcodeAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelBarcodeModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelBarcodeQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelBarcodeViewDto;
import com.cnatii.mom.pdm.biz.ModelBarcodeBiz;
import com.cnatii.mom.pdm.dao.ModelBarcodeDao;
import com.cnatii.mom.pdm.entity.ModelBarcode;
import com.cnatii.mom.pdm.mapper.ModelBarcodeMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 款条码码表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Service
public class ModelBarcodeBizImpl extends ServiceImpl<ModelBarcodeDao, ModelBarcode> implements ModelBarcodeBiz {

    private final ModelBarcodeDao dao;

    @Autowired(required = false)
    public ModelBarcodeBizImpl(ModelBarcodeDao dao) {
        this.dao = dao;
    }


    /**
     * 新增款条码码表信息
     *
     * @param addModelBarcodeDto 新增款条码码表信息
     * @return 新增款条码码表信息
     */
    @Override
    public Boolean add(ModelBarcodeAddDto addModelBarcodeDto) {
        ModelBarcode info = ModelBarcodeMapper.INSTANCE.addDto2Entity(addModelBarcodeDto);
        if (addModelBarcodeDto.getIsAutoFillSpecial() != null && addModelBarcodeDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addModelBarcodeDto.getIsAutoFill() != null && addModelBarcodeDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setColorGroupId(StringUtils.defaultString(info.getColorGroupId()));
        info.setColorName(StringUtils.defaultString(info.getColorName()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增款条码码表信息
     *
     * @param addModelBarcodeDtoList 批量新增款条码码表信息
     * @return 批量新增款条码码表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelBarcodeAddDto> addModelBarcodeDtoList) {
        List<ModelBarcode> infoList = ModelBarcodeMapper.INSTANCE.addDtoList2Entity(addModelBarcodeDtoList);
        if (addModelBarcodeDtoList.get(0).getIsAutoFill() != null && addModelBarcodeDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addModelBarcodeDtoList.get(0).getIsAutoFillSpecial() != null && addModelBarcodeDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (ModelBarcode info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setColorGroupId(StringUtils.defaultString(info.getColorGroupId()));
            info.setColorName(StringUtils.defaultString(info.getColorName()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新款条码码表信息
     *
     * @param modifyModelBarcodeDto 更新款条码码表信息
     * @return 更新款条码码表信息
     */
    @Override
    public Boolean update(ModelBarcodeModifyDto modifyModelBarcodeDto) {
        ModelBarcode info = ModelBarcodeMapper.INSTANCE.modifyDto2Entity(modifyModelBarcodeDto);
        if (modifyModelBarcodeDto.getIsAutoFillSpecial() != null && modifyModelBarcodeDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyModelBarcodeDto.getIsAutoFill() != null && modifyModelBarcodeDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ModelBarcode> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelBarcode::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除款条码码表信息
     *
     * @param id 款条码码表Id
     * @return 删除款条码码表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelBarcode> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelBarcode::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    @Override
    public Boolean batchDelete(List<String> idList) {
        QueryWrapper<ModelBarcode> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().in(ModelBarcode::getId, idList);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询款条码码表 信息
     *
     * @param queryModelBarcodeDto 查询款条码码表dto
     * @return 款条码码表 信息
     */
    @Override
    public ModelBarcode queryByModel(ModelBarcodeQueryDto queryModelBarcodeDto) {
        QueryWrapper<ModelBarcode> queryWrapper = buildQueryWrapper(queryModelBarcodeDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据款条码码表ID查询款条码码表信息
     *
     * @param id 款条码码表ID
     * @return 根据款条码码表ID查询款条码码表信息
     */
    @Override
    public ModelBarcode queryById(String id) {
        QueryWrapper<ModelBarcode> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelBarcode::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询款条码码表列表（不分页）
     *
     * @param queryModelBarcodeDto 查询款条码码表dto
     * @return 款条码码表列表
     */
    @Override
    public List<ModelBarcode> queryList(ModelBarcodeQueryDto queryModelBarcodeDto) {

        // 1、查询款条码码表列表信息
        return dao.selectList(buildQueryWrapper(queryModelBarcodeDto));
    }


    /**
     * 分页查询款条码码表列表
     *
     * @param queryModelBarcodeDto 查询款条码码表dto
     * @return 款条码码表列表
     */
    @Override
    public PageInfo<ModelBarcodeViewDto> queryModelBarcodePage(ModelBarcodeQueryDto queryModelBarcodeDto) {
        if (queryModelBarcodeDto.getIndex() != null && queryModelBarcodeDto.getSize() != null) {
            PageHelper.startPage(queryModelBarcodeDto.getIndex(), queryModelBarcodeDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款条码码表列表信息
        List<ModelBarcode> infoList = dao.selectList(buildQueryWrapper(queryModelBarcodeDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelBarcode> srcPageInfo = new PageInfo<>(infoList);

        return ModelBarcodeMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询款条码码表条件信息
     *
     * @param queryModelBarcodeDto 查询款条码码表dto
     * @return 查询款条码码表条件
     */
    private QueryWrapper<ModelBarcode> buildQueryWrapper(ModelBarcodeQueryDto queryModelBarcodeDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryModelBarcodeDto);
    }
}
