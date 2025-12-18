package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.ModelTemplateLendDetailAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelTemplateLendDetailModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelTemplateLendDetailQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelTemplateLendDetailViewDto;
import com.cnatii.mom.product.biz.ModelTemplateLendDetailBiz;
import com.cnatii.mom.product.dao.ModelTemplateLendDetailDao;
import com.cnatii.mom.product.entity.ModelTemplateLendDetail;
import com.cnatii.mom.product.mapper.ModelTemplateLendDetailMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 模板管理出借记录详情表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-08-27
 */
@Service
public class ModelTemplateLendDetailBizImpl extends ServiceImpl<ModelTemplateLendDetailDao, ModelTemplateLendDetail> implements ModelTemplateLendDetailBiz {

    private final ModelTemplateLendDetailDao dao;

    @Autowired(required = false)
    public ModelTemplateLendDetailBizImpl(ModelTemplateLendDetailDao dao) {
        this.dao = dao;
    }


    /**
     * 新增模板管理出借记录详情表信息
     *
     * @param addModelTemplateLendDetailDto 新增模板管理出借记录详情表信息
     * @return 新增模板管理出借记录详情表信息
     */
    @Override
    public Boolean add(ModelTemplateLendDetailAddDto addModelTemplateLendDetailDto) {
        ModelTemplateLendDetail info = ModelTemplateLendDetailMapper.INSTANCE.addDto2Entity(addModelTemplateLendDetailDto);
        if (addModelTemplateLendDetailDto.getIsAutoFillSpecial() != null && addModelTemplateLendDetailDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addModelTemplateLendDetailDto.getIsAutoFill() != null && addModelTemplateLendDetailDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setTemplateId(StringUtils.defaultString(info.getTemplateId()));
        info.setTemplateDetailId(StringUtils.defaultString(info.getTemplateDetailId()));
        info.setLendId(StringUtils.defaultString(info.getLendId()));
        info.setReceiveType(StringUtils.defaultString(info.getReceiveType()));
        info.setPartCode(StringUtils.defaultString(info.getPartCode()));
        info.setPartName(StringUtils.defaultString(info.getPartName()));
        info.setMeasure(StringUtils.defaultString(info.getMeasure()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增模板管理出借记录详情表信息
     *
     * @param addModelTemplateLendDetailDtoList 批量新增模板管理出借记录详情表信息
     * @return 批量新增模板管理出借记录详情表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelTemplateLendDetailAddDto> addModelTemplateLendDetailDtoList) {
        List<ModelTemplateLendDetail> infoList = ModelTemplateLendDetailMapper.INSTANCE.addDtoList2Entity(addModelTemplateLendDetailDtoList);
        if (addModelTemplateLendDetailDtoList.get(0).getIsAutoFill() != null && addModelTemplateLendDetailDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addModelTemplateLendDetailDtoList.get(0).getIsAutoFillSpecial() != null && addModelTemplateLendDetailDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (ModelTemplateLendDetail info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setTemplateId(StringUtils.defaultString(info.getTemplateId()));
            info.setTemplateDetailId(StringUtils.defaultString(info.getTemplateDetailId()));
            info.setLendId(StringUtils.defaultString(info.getLendId()));
            info.setReceiveType(StringUtils.defaultString(info.getReceiveType()));
            info.setPartCode(StringUtils.defaultString(info.getPartCode()));
            info.setPartName(StringUtils.defaultString(info.getPartName()));
            info.setMeasure(StringUtils.defaultString(info.getMeasure()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新模板管理出借记录详情表信息
     *
     * @param modifyModelTemplateLendDetailDto 更新模板管理出借记录详情表信息
     * @return 更新模板管理出借记录详情表信息
     */
    @Override
    public Boolean update(ModelTemplateLendDetailModifyDto modifyModelTemplateLendDetailDto) {
        ModelTemplateLendDetail info = ModelTemplateLendDetailMapper.INSTANCE.modifyDto2Entity(modifyModelTemplateLendDetailDto);
        if (modifyModelTemplateLendDetailDto.getIsAutoFillSpecial() != null && modifyModelTemplateLendDetailDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyModelTemplateLendDetailDto.getIsAutoFill() != null && modifyModelTemplateLendDetailDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ModelTemplateLendDetail> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelTemplateLendDetail::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除模板管理出借记录详情表信息
     *
     * @param id 模板管理出借记录详情表Id
     * @return 删除模板管理出借记录详情表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelTemplateLendDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelTemplateLendDetail::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询模板管理出借记录详情表 信息
     *
     * @param queryModelTemplateLendDetailDto 查询模板管理出借记录详情表dto
     * @return 模板管理出借记录详情表 信息
     */
    @Override
    public ModelTemplateLendDetail queryByModel(ModelTemplateLendDetailQueryDto queryModelTemplateLendDetailDto) {
        QueryWrapper<ModelTemplateLendDetail> queryWrapper = buildQueryWrapper(queryModelTemplateLendDetailDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据模板管理出借记录详情表ID查询模板管理出借记录详情表信息
     *
     * @param id 模板管理出借记录详情表ID
     * @return 根据模板管理出借记录详情表ID查询模板管理出借记录详情表信息
     */
    @Override
    public ModelTemplateLendDetail queryById(String id) {
        QueryWrapper<ModelTemplateLendDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelTemplateLendDetail::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询模板管理出借记录详情表列表（不分页）
     *
     * @param queryModelTemplateLendDetailDto 查询模板管理出借记录详情表dto
     * @return 模板管理出借记录详情表列表
     */
    @Override
    public List<ModelTemplateLendDetail> queryList(ModelTemplateLendDetailQueryDto queryModelTemplateLendDetailDto) {

        // 1、查询模板管理出借记录详情表列表信息
        return dao.selectList(buildQueryWrapper(queryModelTemplateLendDetailDto));
    }


    /**
     * 分页查询模板管理出借记录详情表列表
     *
     * @param queryModelTemplateLendDetailDto 查询模板管理出借记录详情表dto
     * @return 模板管理出借记录详情表列表
     */
    @Override
    public PageInfo<ModelTemplateLendDetailViewDto> queryModelTemplateLendDetailPage(ModelTemplateLendDetailQueryDto queryModelTemplateLendDetailDto) {
        if (queryModelTemplateLendDetailDto.getIndex() != null && queryModelTemplateLendDetailDto.getSize() != null) {
            PageHelper.startPage(queryModelTemplateLendDetailDto.getIndex(), queryModelTemplateLendDetailDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询模板管理出借记录详情表列表信息
        List<ModelTemplateLendDetail> infoList = dao.selectList(buildQueryWrapper(queryModelTemplateLendDetailDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelTemplateLendDetail> srcPageInfo = new PageInfo<>(infoList);

        return ModelTemplateLendDetailMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询模板管理出借记录详情表条件信息
     *
     * @param queryModelTemplateLendDetailDto 查询模板管理出借记录详情表dto
     * @return 查询模板管理出借记录详情表条件
     */
    private QueryWrapper<ModelTemplateLendDetail> buildQueryWrapper(ModelTemplateLendDetailQueryDto queryModelTemplateLendDetailDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryModelTemplateLendDetailDto);
    }
}
