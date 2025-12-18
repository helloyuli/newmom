package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.MaterialAddDto;
import com.cnatii.mom.common.pdm.dto.modify.MaterialModifyDto;
import com.cnatii.mom.common.pdm.dto.query.MaterialQueryDto;
import com.cnatii.mom.common.pdm.dto.view.MaterialViewDto;
import com.cnatii.mom.pdm.biz.MaterialBiz;
import com.cnatii.mom.pdm.dao.MaterialDao;
import com.cnatii.mom.pdm.entity.Material;
import com.cnatii.mom.pdm.mapper.MaterialMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * pdm物料档案 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-07-01
 */
@Service
public class MaterialBizImpl extends ServiceImpl<MaterialDao, Material> implements MaterialBiz {

    private final MaterialDao dao;

    @Autowired(required = false)
    public MaterialBizImpl(MaterialDao dao) {
        this.dao = dao;
    }


    /**
     * 新增pdm物料档案信息
     *
     * @param addMaterialDto 新增pdm物料档案信息
     * @return 新增pdm物料档案信息
     */
    @Override
    public Boolean add(MaterialAddDto addMaterialDto) {
        Material info = MaterialMapper.INSTANCE.addDto2Entity(addMaterialDto);
        if (addMaterialDto.getIsAutoFillSpecial() != null && addMaterialDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addMaterialDto.getIsAutoFill() != null && addMaterialDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setDataMaterialId(StringUtils.defaultString(info.getDataMaterialId()));
        info.setMaterialCode(StringUtils.defaultString(info.getMaterialCode()));
        info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
        info.setCustomerId(StringUtils.defaultString(info.getCustomerId()));
        info.setCustomerName(StringUtils.defaultString(info.getCustomerName()));
        info.setColor(StringUtils.defaultString(info.getColor()));
        info.setUnit(StringUtils.defaultString(info.getUnit()));
        info.setUnitName(StringUtils.defaultString(info.getUnitName()));
        info.setSpecs(StringUtils.defaultString(info.getSpecs()));
        info.setBigCategoryName(StringUtils.defaultString(info.getBigCategoryName()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));
        info.setPurchaseUnit(StringUtils.defaultString(info.getPurchaseUnit()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增pdm物料档案信息
     *
     * @param addMaterialDtoList 批量新增pdm物料档案信息
     * @return 批量新增pdm物料档案信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<MaterialAddDto> addMaterialDtoList) {
        List<Material> infoList = MaterialMapper.INSTANCE.addDtoList2Entity(addMaterialDtoList);
        if (addMaterialDtoList.get(0).getIsAutoFill() != null && addMaterialDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addMaterialDtoList.get(0).getIsAutoFillSpecial() != null && addMaterialDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (Material info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setDataMaterialId(StringUtils.defaultString(info.getDataMaterialId()));
            info.setMaterialCode(StringUtils.defaultString(info.getMaterialCode()));
            info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
            info.setCustomerId(StringUtils.defaultString(info.getCustomerId()));
            info.setCustomerName(StringUtils.defaultString(info.getCustomerName()));
            info.setColor(StringUtils.defaultString(info.getColor()));
            info.setUnit(StringUtils.defaultString(info.getUnit()));
            info.setUnitName(StringUtils.defaultString(info.getUnitName()));
            info.setSpecs(StringUtils.defaultString(info.getSpecs()));
            info.setBigCategoryName(StringUtils.defaultString(info.getBigCategoryName()));
            info.setPurchaseUnit(StringUtils.defaultString(info.getPurchaseUnit()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));
            info.setPurchaseUnit(StringUtils.defaultString(info.getPurchaseUnit()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新pdm物料档案信息
     *
     * @param modifyMaterialDto 更新pdm物料档案信息
     * @return 更新pdm物料档案信息
     */
    @Override
    public Boolean update(MaterialModifyDto modifyMaterialDto) {
        Material info = MaterialMapper.INSTANCE.modifyDto2Entity(modifyMaterialDto);
        if (modifyMaterialDto.getIsAutoFillSpecial() != null && modifyMaterialDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyMaterialDto.getIsAutoFill() != null && modifyMaterialDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<Material> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(Material::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除pdm物料档案信息
     *
     * @param id pdm物料档案Id
     * @return 删除pdm物料档案信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<Material> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Material::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询pdm物料档案 信息
     *
     * @param queryMaterialDto 查询pdm物料档案dto
     * @return pdm物料档案 信息
     */
    @Override
    public Material queryByModel(MaterialQueryDto queryMaterialDto) {
        QueryWrapper<Material> queryWrapper = buildQueryWrapper(queryMaterialDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据pdm物料档案ID查询pdm物料档案信息
     *
     * @param id pdm物料档案ID
     * @return 根据pdm物料档案ID查询pdm物料档案信息
     */
    @Override
    public Material queryById(String id) {
        QueryWrapper<Material> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Material::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询pdm物料档案列表（不分页）
     *
     * @param queryMaterialDto 查询pdm物料档案dto
     * @return pdm物料档案列表
     */
    @Override
    public List<Material> queryList(MaterialQueryDto queryMaterialDto) {

        // 1、查询pdm物料档案列表信息
        return dao.selectList(buildQueryWrapper(queryMaterialDto));
    }


    /**
     * 分页查询pdm物料档案列表
     *
     * @param queryMaterialDto 查询pdm物料档案dto
     * @return pdm物料档案列表
     */
    @Override
    public PageInfo<MaterialViewDto> queryMaterialPage(MaterialQueryDto queryMaterialDto) {
        if (queryMaterialDto.getIndex() != null && queryMaterialDto.getSize() != null) {
            PageHelper.startPage(queryMaterialDto.getIndex(), queryMaterialDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询pdm物料档案列表信息
        List<Material> infoList = dao.selectList(buildQueryWrapper(queryMaterialDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<Material> srcPageInfo = new PageInfo<>(infoList);

        return MaterialMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询pdm物料档案条件信息
     *
     * @param queryMaterialDto 查询pdm物料档案dto
     * @return 查询pdm物料档案条件
     */
    private QueryWrapper<Material> buildQueryWrapper(MaterialQueryDto queryMaterialDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryMaterialDto);
    }
}
