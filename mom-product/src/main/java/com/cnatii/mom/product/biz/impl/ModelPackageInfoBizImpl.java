package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.ModelPackageInfoAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelPackageInfoModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelPackageInfoQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelPackageInfoViewDto;
import com.cnatii.mom.product.biz.ModelPackageInfoBiz;
import com.cnatii.mom.product.dao.ModelPackageInfoDao;
import com.cnatii.mom.product.entity.ModelPackageInfo;
import com.cnatii.mom.product.mapper.ModelPackageInfoMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 款式包装表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2025-01-07
 */
@Service
public class ModelPackageInfoBizImpl extends ServiceImpl<ModelPackageInfoDao, ModelPackageInfo> implements ModelPackageInfoBiz {

    private final ModelPackageInfoDao dao;

    @Autowired(required = false)
    public ModelPackageInfoBizImpl(ModelPackageInfoDao dao) {
        this.dao = dao;
    }


    /**
     * 新增款式包装表信息
     *
     * @param addModelPackageInfoDto 新增款式包装表信息
     * @return 新增款式包装表信息
     */
    @Override
    public Boolean add(ModelPackageInfoAddDto addModelPackageInfoDto) {
        ModelPackageInfo info = ModelPackageInfoMapper.INSTANCE.addDto2Entity(addModelPackageInfoDto);
        if (addModelPackageInfoDto.getIsAutoFillSpecial() != null && addModelPackageInfoDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addModelPackageInfoDto.getIsAutoFill() != null && addModelPackageInfoDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setPackageDesign(StringUtils.defaultString(info.getPackageDesign()));
        info.setPackageType(StringUtils.defaultString(info.getPackageType()));
        info.setPackageNo(StringUtils.defaultString(info.getPackageNo()));
        info.setPackageName(StringUtils.defaultString(info.getPackageName()));
        info.setPackageMemo(StringUtils.defaultString(info.getPackageMemo()));
        info.setCustomer(StringUtils.defaultString(info.getCustomer()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增款式包装表信息
     *
     * @param addModelPackageInfoDtoList 批量新增款式包装表信息
     * @return 批量新增款式包装表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelPackageInfoAddDto> addModelPackageInfoDtoList) {
        List<ModelPackageInfo> infoList = ModelPackageInfoMapper.INSTANCE.addDtoList2Entity(addModelPackageInfoDtoList);
        if (addModelPackageInfoDtoList.get(0).getIsAutoFill() != null && addModelPackageInfoDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addModelPackageInfoDtoList.get(0).getIsAutoFillSpecial() != null && addModelPackageInfoDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (ModelPackageInfo info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setPackageDesign(StringUtils.defaultString(info.getPackageDesign()));
            info.setPackageType(StringUtils.defaultString(info.getPackageType()));
            info.setPackageNo(StringUtils.defaultString(info.getPackageNo()));
            info.setPackageName(StringUtils.defaultString(info.getPackageName()));
            info.setPackageMemo(StringUtils.defaultString(info.getPackageMemo()));
            info.setCustomer(StringUtils.defaultString(info.getCustomer()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新款式包装表信息
     *
     * @param modifyModelPackageInfoDto 更新款式包装表信息
     * @return 更新款式包装表信息
     */
    @Override
    public Boolean update(ModelPackageInfoModifyDto modifyModelPackageInfoDto) {
        ModelPackageInfo info = ModelPackageInfoMapper.INSTANCE.modifyDto2Entity(modifyModelPackageInfoDto);
        if (modifyModelPackageInfoDto.getIsAutoFillSpecial() != null && modifyModelPackageInfoDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyModelPackageInfoDto.getIsAutoFill() != null && modifyModelPackageInfoDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ModelPackageInfo> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelPackageInfo::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除款式包装表信息
     *
     * @param id 款式包装表Id
     * @return 删除款式包装表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelPackageInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelPackageInfo::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询款式包装表 信息
     *
     * @param queryModelPackageInfoDto 查询款式包装表dto
     * @return 款式包装表 信息
     */
    @Override
    public ModelPackageInfo queryByModel(ModelPackageInfoQueryDto queryModelPackageInfoDto) {
        QueryWrapper<ModelPackageInfo> queryWrapper = buildQueryWrapper(queryModelPackageInfoDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据款式包装表ID查询款式包装表信息
     *
     * @param id 款式包装表ID
     * @return 根据款式包装表ID查询款式包装表信息
     */
    @Override
    public ModelPackageInfo queryById(String id) {
        QueryWrapper<ModelPackageInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelPackageInfo::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询款式包装表列表（不分页）
     *
     * @param queryModelPackageInfoDto 查询款式包装表dto
     * @return 款式包装表列表
     */
    @Override
    public List<ModelPackageInfo> queryList(ModelPackageInfoQueryDto queryModelPackageInfoDto) {

        // 1、查询款式包装表列表信息
        return dao.selectList(buildQueryWrapper(queryModelPackageInfoDto));
    }


    /**
     * 分页查询款式包装表列表
     *
     * @param queryModelPackageInfoDto 查询款式包装表dto
     * @return 款式包装表列表
     */
    @Override
    public PageInfo<ModelPackageInfoViewDto> queryModelPackageInfoPage(ModelPackageInfoQueryDto queryModelPackageInfoDto) {
        if (queryModelPackageInfoDto.getIndex() != null && queryModelPackageInfoDto.getSize() != null) {
            PageHelper.startPage(queryModelPackageInfoDto.getIndex(), queryModelPackageInfoDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款式包装表列表信息
        if (queryModelPackageInfoDto.getId()!= null){
            queryModelPackageInfoDto.setId(null);
        }
        List<ModelPackageInfo> infoList = dao.selectList(buildQueryWrapper(queryModelPackageInfoDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelPackageInfo> srcPageInfo = new PageInfo<>(infoList);

        return ModelPackageInfoMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询款式包装表条件信息
     *
     * @param queryModelPackageInfoDto 查询款式包装表dto
     * @return 查询款式包装表条件
     */
    private QueryWrapper<ModelPackageInfo> buildQueryWrapper(ModelPackageInfoQueryDto queryModelPackageInfoDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryModelPackageInfoDto);
    }
}
