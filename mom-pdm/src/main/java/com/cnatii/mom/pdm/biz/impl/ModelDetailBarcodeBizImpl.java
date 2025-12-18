package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.ModelDetailBarcodeAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelDetailBarcodeModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelDetailBarcodeQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelDetailBarcodeViewDto;
import com.cnatii.mom.pdm.biz.ModelDetailBarcodeBiz;
import com.cnatii.mom.pdm.dao.ModelDetailBarcodeDao;
import com.cnatii.mom.pdm.entity.ModelDetailBarcode;
import com.cnatii.mom.pdm.mapper.ModelDetailBarcodeMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 款详情条码详情表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Service
public class ModelDetailBarcodeBizImpl extends ServiceImpl<ModelDetailBarcodeDao, ModelDetailBarcode> implements ModelDetailBarcodeBiz {

    private final ModelDetailBarcodeDao dao;

    @Autowired(required = false)
    public ModelDetailBarcodeBizImpl(ModelDetailBarcodeDao dao) {
        this.dao = dao;
    }


    /**
     * 新增款详情条码详情表信息
     *
     * @param addModelDetailBarcodeDto 新增款详情条码详情表信息
     * @return 新增款详情条码详情表信息
     */
    @Override
    public Boolean add(ModelDetailBarcodeAddDto addModelDetailBarcodeDto) {
        ModelDetailBarcode info = ModelDetailBarcodeMapper.INSTANCE.addDto2Entity(addModelDetailBarcodeDto);
        if (addModelDetailBarcodeDto.getIsAutoFillSpecial() != null && addModelDetailBarcodeDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addModelDetailBarcodeDto.getIsAutoFill() != null && addModelDetailBarcodeDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setModelBarcodeId(StringUtils.defaultString(info.getModelBarcodeId()));
        info.setSampleNo(StringUtils.defaultString(info.getSampleNo()));
        info.setColorGroupId(StringUtils.defaultString(info.getColorGroupId()));
        info.setColorName(StringUtils.defaultString(info.getColorName()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setMeasure(StringUtils.defaultString(info.getMeasure()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增款详情条码详情表信息
     *
     * @param addModelDetailBarcodeDtoList 批量新增款详情条码详情表信息
     * @return 批量新增款详情条码详情表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelDetailBarcodeAddDto> addModelDetailBarcodeDtoList) {
        List<ModelDetailBarcode> infoList = ModelDetailBarcodeMapper.INSTANCE.addDtoList2Entity(addModelDetailBarcodeDtoList);
        if (addModelDetailBarcodeDtoList.get(0).getIsAutoFill() != null && addModelDetailBarcodeDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addModelDetailBarcodeDtoList.get(0).getIsAutoFillSpecial() != null && addModelDetailBarcodeDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (ModelDetailBarcode info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setModelBarcodeId(StringUtils.defaultString(info.getModelBarcodeId()));
            info.setSampleNo(StringUtils.defaultString(info.getSampleNo()));
            info.setColorGroupId(StringUtils.defaultString(info.getColorGroupId()));
            info.setColorName(StringUtils.defaultString(info.getColorName()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setMeasure(StringUtils.defaultString(info.getMeasure()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新款详情条码详情表信息
     *
     * @param modifyModelDetailBarcodeDto 更新款详情条码详情表信息
     * @return 更新款详情条码详情表信息
     */
    @Override
    public Boolean update(ModelDetailBarcodeModifyDto modifyModelDetailBarcodeDto) {
        ModelDetailBarcode info = ModelDetailBarcodeMapper.INSTANCE.modifyDto2Entity(modifyModelDetailBarcodeDto);
        if (modifyModelDetailBarcodeDto.getIsAutoFillSpecial() != null && modifyModelDetailBarcodeDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyModelDetailBarcodeDto.getIsAutoFill() != null && modifyModelDetailBarcodeDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ModelDetailBarcode> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelDetailBarcode::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除款详情条码详情表信息
     *
     * @param id 款详情条码详情表Id
     * @return 删除款详情条码详情表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelDetailBarcode> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelDetailBarcode::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询款详情条码详情表 信息
     *
     * @param queryModelDetailBarcodeDto 查询款详情条码详情表dto
     * @return 款详情条码详情表 信息
     */
    @Override
    public ModelDetailBarcode queryByModel(ModelDetailBarcodeQueryDto queryModelDetailBarcodeDto) {
        QueryWrapper<ModelDetailBarcode> queryWrapper = buildQueryWrapper(queryModelDetailBarcodeDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据款详情条码详情表ID查询款详情条码详情表信息
     *
     * @param id 款详情条码详情表ID
     * @return 根据款详情条码详情表ID查询款详情条码详情表信息
     */
    @Override
    public ModelDetailBarcode queryById(String id) {
        QueryWrapper<ModelDetailBarcode> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelDetailBarcode::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询款详情条码详情表列表（不分页）
     *
     * @param queryModelDetailBarcodeDto 查询款详情条码详情表dto
     * @return 款详情条码详情表列表
     */
    @Override
    public List<ModelDetailBarcode> queryList(ModelDetailBarcodeQueryDto queryModelDetailBarcodeDto) {

        // 1、查询款详情条码详情表列表信息
        return dao.selectList(buildQueryWrapper(queryModelDetailBarcodeDto));
    }


    /**
     * 分页查询款详情条码详情表列表
     *
     * @param queryModelDetailBarcodeDto 查询款详情条码详情表dto
     * @return 款详情条码详情表列表
     */
    @Override
    public PageInfo<ModelDetailBarcodeViewDto> queryModelDetailBarcodePage(ModelDetailBarcodeQueryDto queryModelDetailBarcodeDto) {
        if (queryModelDetailBarcodeDto.getIndex() != null && queryModelDetailBarcodeDto.getSize() != null) {
            PageHelper.startPage(queryModelDetailBarcodeDto.getIndex(), queryModelDetailBarcodeDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款详情条码详情表列表信息
        List<ModelDetailBarcode> infoList = dao.selectList(buildQueryWrapper(queryModelDetailBarcodeDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelDetailBarcode> srcPageInfo = new PageInfo<>(infoList);

        return ModelDetailBarcodeMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public int totoalCount(ModelDetailBarcodeQueryDto queryDto) {

        return dao.totoalCount(queryDto);
    }

    @Override
    public Boolean batchDelete(List<String> idList) {
        QueryWrapper<ModelDetailBarcode> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().in(ModelDetailBarcode::getId, idList);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 组装查询款详情条码详情表条件信息
     *
     * @param queryModelDetailBarcodeDto 查询款详情条码详情表dto
     * @return 查询款详情条码详情表条件
     */
    private QueryWrapper<ModelDetailBarcode> buildQueryWrapper(ModelDetailBarcodeQueryDto queryModelDetailBarcodeDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryModelDetailBarcodeDto);
    }
}
