package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.ModelPrintEmbroideryAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelPrintEmbroideryModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelPrintEmbroideryQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelPrintEmbroideryViewDto;
import com.cnatii.mom.pdm.biz.ModelPrintEmbroideryBiz;
import com.cnatii.mom.pdm.dao.ModelPrintEmbroideryDao;
import com.cnatii.mom.pdm.entity.ModelPrintEmbroidery;
import com.cnatii.mom.pdm.mapper.ModelPrintEmbroideryMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 款式印绣花表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Service
public class ModelPrintEmbroideryBizImpl extends ServiceImpl<ModelPrintEmbroideryDao, ModelPrintEmbroidery> implements ModelPrintEmbroideryBiz {

    private final ModelPrintEmbroideryDao dao;

    @Autowired(required = false)
    public ModelPrintEmbroideryBizImpl(ModelPrintEmbroideryDao dao) {
        this.dao = dao;
    }


    /**
     * 新增款式印绣花表信息
     *
     * @param addModelPrintEmbroideryDto 新增款式印绣花表信息
     * @return 新增款式印绣花表信息
     */
    @Override
    public Boolean add(ModelPrintEmbroideryAddDto addModelPrintEmbroideryDto) {
        ModelPrintEmbroidery info = ModelPrintEmbroideryMapper.INSTANCE.addDto2Entity(addModelPrintEmbroideryDto);
        if (addModelPrintEmbroideryDto.getIsAutoFillSpecial() != null && addModelPrintEmbroideryDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addModelPrintEmbroideryDto.getIsAutoFill() != null && addModelPrintEmbroideryDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setPrintEmbroideryType(StringUtils.defaultString(info.getPrintEmbroideryType()));
        info.setPrintEmbroideryNo(StringUtils.defaultString(info.getPrintEmbroideryNo()));
        info.setPrintEmbroiderySpecification(StringUtils.defaultString(info.getPrintEmbroiderySpecification()));
        info.setPrintEmbroiderySize(StringUtils.defaultString(info.getPrintEmbroiderySize()));
        info.setUsePart(StringUtils.defaultString(info.getUsePart()));
        info.setPrintEmbroideryJumpYardSpecification(StringUtils.defaultString(info.getPrintEmbroideryJumpYardSpecification()));
        info.setBelongColorGroup(StringUtils.defaultString(info.getBelongColorGroup()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增款式印绣花表信息
     *
     * @param addModelPrintEmbroideryDtoList 批量新增款式印绣花表信息
     * @return 批量新增款式印绣花表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelPrintEmbroideryAddDto> addModelPrintEmbroideryDtoList) {
        List<ModelPrintEmbroidery> infoList = ModelPrintEmbroideryMapper.INSTANCE.addDtoList2Entity(addModelPrintEmbroideryDtoList);
        if (addModelPrintEmbroideryDtoList.get(0).getIsAutoFill() != null && addModelPrintEmbroideryDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addModelPrintEmbroideryDtoList.get(0).getIsAutoFillSpecial() != null && addModelPrintEmbroideryDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (ModelPrintEmbroidery info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setPrintEmbroideryType(StringUtils.defaultString(info.getPrintEmbroideryType()));
            info.setPrintEmbroideryNo(StringUtils.defaultString(info.getPrintEmbroideryNo()));
            info.setPrintEmbroiderySpecification(StringUtils.defaultString(info.getPrintEmbroiderySpecification()));
            info.setPrintEmbroiderySize(StringUtils.defaultString(info.getPrintEmbroiderySize()));
            info.setUsePart(StringUtils.defaultString(info.getUsePart()));
            info.setPrintEmbroideryJumpYardSpecification(StringUtils.defaultString(info.getPrintEmbroideryJumpYardSpecification()));
            info.setBelongColorGroup(StringUtils.defaultString(info.getBelongColorGroup()));

        }
        return this.saveBatch(infoList);
    }

    @Override
    public Boolean batchUpdate(List<ModelPrintEmbroideryModifyDto> modifyDtoList) {
        List<ModelPrintEmbroidery> infoList = ModelPrintEmbroideryMapper.INSTANCE.modifyDtoList2Entity(modifyDtoList);
        return this.updateBatchById(infoList);
    }


    /**
     * 更新款式印绣花表信息
     *
     * @param modifyModelPrintEmbroideryDto 更新款式印绣花表信息
     * @return 更新款式印绣花表信息
     */
    @Override
    public Boolean update(ModelPrintEmbroideryModifyDto modifyModelPrintEmbroideryDto) {
        ModelPrintEmbroidery info = ModelPrintEmbroideryMapper.INSTANCE.modifyDto2Entity(modifyModelPrintEmbroideryDto);
        if (modifyModelPrintEmbroideryDto.getIsAutoFillSpecial() != null && modifyModelPrintEmbroideryDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyModelPrintEmbroideryDto.getIsAutoFill() != null && modifyModelPrintEmbroideryDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ModelPrintEmbroidery> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelPrintEmbroidery::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除款式印绣花表信息
     *
     * @param id 款式印绣花表Id
     * @return 删除款式印绣花表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelPrintEmbroidery> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelPrintEmbroidery::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询款式印绣花表 信息
     *
     * @param queryModelPrintEmbroideryDto 查询款式印绣花表dto
     * @return 款式印绣花表 信息
     */
    @Override
    public ModelPrintEmbroidery queryByModel(ModelPrintEmbroideryQueryDto queryModelPrintEmbroideryDto) {
        QueryWrapper<ModelPrintEmbroidery> queryWrapper = buildQueryWrapper(queryModelPrintEmbroideryDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据款式印绣花表ID查询款式印绣花表信息
     *
     * @param id 款式印绣花表ID
     * @return 根据款式印绣花表ID查询款式印绣花表信息
     */
    @Override
    public ModelPrintEmbroidery queryById(String id) {
        QueryWrapper<ModelPrintEmbroidery> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelPrintEmbroidery::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询款式印绣花表列表（不分页）
     *
     * @param queryModelPrintEmbroideryDto 查询款式印绣花表dto
     * @return 款式印绣花表列表
     */
    @Override
    public List<ModelPrintEmbroidery> queryList(ModelPrintEmbroideryQueryDto queryModelPrintEmbroideryDto) {

        // 1、查询款式印绣花表列表信息
        return dao.selectList(buildQueryWrapper(queryModelPrintEmbroideryDto));
    }


    /**
     * 分页查询款式印绣花表列表
     *
     * @param queryModelPrintEmbroideryDto 查询款式印绣花表dto
     * @return 款式印绣花表列表
     */
    @Override
    public PageInfo<ModelPrintEmbroideryViewDto> queryModelPrintEmbroideryPage(ModelPrintEmbroideryQueryDto queryModelPrintEmbroideryDto) {
        if (queryModelPrintEmbroideryDto.getIndex() != null && queryModelPrintEmbroideryDto.getSize() != null) {
            PageHelper.startPage(queryModelPrintEmbroideryDto.getIndex(), queryModelPrintEmbroideryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款式印绣花表列表信息
        List<ModelPrintEmbroidery> infoList = dao.selectList(buildQueryWrapper(queryModelPrintEmbroideryDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelPrintEmbroidery> srcPageInfo = new PageInfo<>(infoList);

        return ModelPrintEmbroideryMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询款式印绣花表条件信息
     *
     * @param queryModelPrintEmbroideryDto 查询款式印绣花表dto
     * @return 查询款式印绣花表条件
     */
    private QueryWrapper<ModelPrintEmbroidery> buildQueryWrapper(ModelPrintEmbroideryQueryDto queryModelPrintEmbroideryDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryModelPrintEmbroideryDto);
    }
}
