package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.ModelTemplateLendAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelTemplateLendModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelTemplateLendQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelTemplateLendViewDto;
import com.cnatii.mom.product.biz.ModelTemplateLendBiz;
import com.cnatii.mom.product.dao.ModelTemplateLendDao;
import com.cnatii.mom.product.entity.ModelTemplateLend;
import com.cnatii.mom.product.mapper.ModelTemplateLendMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 模板管理出借记录表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-08-27
 */
@Service
public class ModelTemplateLendBizImpl extends ServiceImpl<ModelTemplateLendDao, ModelTemplateLend> implements ModelTemplateLendBiz {

    private final ModelTemplateLendDao dao;

    @Autowired(required = false)
    public ModelTemplateLendBizImpl(ModelTemplateLendDao dao) {
        this.dao = dao;
    }


    /**
     * 新增模板管理出借记录表信息
     *
     * @param addModelTemplateLendDto 新增模板管理出借记录表信息
     * @return 新增模板管理出借记录表信息
     */
    @Override
    public Boolean add(ModelTemplateLendAddDto addModelTemplateLendDto) {
        ModelTemplateLend info = ModelTemplateLendMapper.INSTANCE.addDto2Entity(addModelTemplateLendDto);
        if (addModelTemplateLendDto.getIsAutoFillSpecial() != null && addModelTemplateLendDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addModelTemplateLendDto.getIsAutoFill() != null && addModelTemplateLendDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setTemplateId(StringUtils.defaultString(info.getTemplateId()));
        info.setLendPerson(StringUtils.defaultString(info.getLendPerson()));
        info.setLendPersonName(StringUtils.defaultString(info.getLendPersonName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增模板管理出借记录表信息
     *
     * @param addModelTemplateLendDtoList 批量新增模板管理出借记录表信息
     * @return 批量新增模板管理出借记录表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelTemplateLendAddDto> addModelTemplateLendDtoList) {
        List<ModelTemplateLend> infoList = ModelTemplateLendMapper.INSTANCE.addDtoList2Entity(addModelTemplateLendDtoList);
        if (addModelTemplateLendDtoList.get(0).getIsAutoFill() != null && addModelTemplateLendDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addModelTemplateLendDtoList.get(0).getIsAutoFillSpecial() != null && addModelTemplateLendDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (ModelTemplateLend info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setTemplateId(StringUtils.defaultString(info.getTemplateId()));
            info.setLendPerson(StringUtils.defaultString(info.getLendPerson()));
            info.setLendPersonName(StringUtils.defaultString(info.getLendPersonName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新模板管理出借记录表信息
     *
     * @param modifyModelTemplateLendDto 更新模板管理出借记录表信息
     * @return 更新模板管理出借记录表信息
     */
    @Override
    public Boolean update(ModelTemplateLendModifyDto modifyModelTemplateLendDto) {
        ModelTemplateLend info = ModelTemplateLendMapper.INSTANCE.modifyDto2Entity(modifyModelTemplateLendDto);
        if (modifyModelTemplateLendDto.getIsAutoFillSpecial() != null && modifyModelTemplateLendDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyModelTemplateLendDto.getIsAutoFill() != null && modifyModelTemplateLendDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ModelTemplateLend> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelTemplateLend::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除模板管理出借记录表信息
     *
     * @param id 模板管理出借记录表Id
     * @return 删除模板管理出借记录表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelTemplateLend> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelTemplateLend::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询模板管理出借记录表 信息
     *
     * @param queryModelTemplateLendDto 查询模板管理出借记录表dto
     * @return 模板管理出借记录表 信息
     */
    @Override
    public ModelTemplateLend queryByModel(ModelTemplateLendQueryDto queryModelTemplateLendDto) {
        QueryWrapper<ModelTemplateLend> queryWrapper = buildQueryWrapper(queryModelTemplateLendDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据模板管理出借记录表ID查询模板管理出借记录表信息
     *
     * @param id 模板管理出借记录表ID
     * @return 根据模板管理出借记录表ID查询模板管理出借记录表信息
     */
    @Override
    public ModelTemplateLend queryById(String id) {
        QueryWrapper<ModelTemplateLend> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelTemplateLend::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询模板管理出借记录表列表（不分页）
     *
     * @param queryModelTemplateLendDto 查询模板管理出借记录表dto
     * @return 模板管理出借记录表列表
     */
    @Override
    public List<ModelTemplateLend> queryList(ModelTemplateLendQueryDto queryModelTemplateLendDto) {

        // 1、查询模板管理出借记录表列表信息
        return dao.selectList(buildQueryWrapper(queryModelTemplateLendDto));
    }


    /**
     * 分页查询模板管理出借记录表列表
     *
     * @param queryModelTemplateLendDto 查询模板管理出借记录表dto
     * @return 模板管理出借记录表列表
     */
    @Override
    public PageInfo<ModelTemplateLendViewDto> queryModelTemplateLendPage(ModelTemplateLendQueryDto queryModelTemplateLendDto) {
        if (queryModelTemplateLendDto.getIndex() != null && queryModelTemplateLendDto.getSize() != null) {
            PageHelper.startPage(queryModelTemplateLendDto.getIndex(), queryModelTemplateLendDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询模板管理出借记录表列表信息
        List<ModelTemplateLend> infoList = dao.selectList(buildQueryWrapper(queryModelTemplateLendDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelTemplateLend> srcPageInfo = new PageInfo<>(infoList);

        return ModelTemplateLendMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询模板管理出借记录表条件信息
     *
     * @param queryModelTemplateLendDto 查询模板管理出借记录表dto
     * @return 查询模板管理出借记录表条件
     */
    private QueryWrapper<ModelTemplateLend> buildQueryWrapper(ModelTemplateLendQueryDto queryModelTemplateLendDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryModelTemplateLendDto);
    }
}
