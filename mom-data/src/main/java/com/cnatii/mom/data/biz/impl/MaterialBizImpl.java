package com.cnatii.mom.data.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.data.dto.add.DataMaterialAddDto;
import com.cnatii.mom.common.data.dto.modify.DataMaterialModifyDto;
import com.cnatii.mom.common.data.dto.query.DataMaterialQueryDto;
import com.cnatii.mom.common.data.dto.view.DataMaterialViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.data.biz.MaterialBiz;
import com.cnatii.mom.data.dao.MaterialDao;
import com.cnatii.mom.data.entity.Material;
import com.cnatii.mom.data.mapper.MaterialMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 物料档案 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Service
public class MaterialBizImpl extends ServiceImpl<MaterialDao, Material> implements MaterialBiz {

    private final MaterialDao dao;

    @Autowired(required = false)
    public MaterialBizImpl(MaterialDao dao) {
        this.dao = dao;
    }


    /**
     * 新增物料档案信息
     *
     * @param addMaterialDto 新增物料档案信息
     * @return 新增物料档案信息
     */
    @Override
    public Boolean add(DataMaterialAddDto addMaterialDto) {
        Material info = MaterialMapper.INSTANCE.addDto2Entity(addMaterialDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setCode(StringUtils.defaultString(info.getCode()));
        info.setName(StringUtils.defaultString(info.getName()));
        info.setMaterialDescribe(StringUtils.defaultString(info.getMaterialDescribe()));
        info.setUnit(StringUtils.defaultString(info.getUnit()));
        info.setBigCategory(StringUtils.defaultString(info.getBigCategory()));
        info.setMidCategory(StringUtils.defaultString(info.getMidCategory()));
        info.setSmallCategory(StringUtils.defaultString(info.getSmallCategory()));
        info.setOldMaterialCode(StringUtils.defaultString(info.getOldMaterialCode()));
        info.setColor(StringUtils.defaultString(info.getColor()));
        info.setBrand(StringUtils.defaultString(info.getBrand()));
        info.setSeason(StringUtils.defaultString(info.getSeason()));
        info.setComponent(StringUtils.defaultString(info.getComponent()));
        info.setWeight(StringUtils.defaultString(info.getWeight()));
        info.setWidth(StringUtils.defaultString(info.getWidth()));
        info.setFunctionDescribe(StringUtils.defaultString(info.getFunctionDescribe()));
        info.setArrangeDescribe(StringUtils.defaultString(info.getArrangeDescribe()));
        info.setYarnCount(StringUtils.defaultString(info.getYarnCount()));
        info.setDensity(StringUtils.defaultString(info.getDensity()));
        info.setPositionCode(StringUtils.defaultString(info.getPositionCode()));
        info.setBomSite(StringUtils.defaultString(info.getBomSite()));
        info.setZipperClose(StringUtils.defaultString(info.getZipperClose()));
        info.setZipperModel(StringUtils.defaultString(info.getZipperModel()));
        info.setAccessoriesMaterial(StringUtils.defaultString(info.getAccessoriesMaterial()));
        info.setSource(StringUtils.defaultString(info.getSource()));


        return dao.insert(info) > 0;
    }


    /**
     * 批量新增物料档案信息
     *
     * @param addMaterialDtoList 批量新增物料档案信息
     * @return 批量新增物料档案信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<DataMaterialAddDto> addMaterialDtoList) {
        List<Material> infoList = MaterialMapper.INSTANCE.addDtoList2Entity(addMaterialDtoList);

        int size = infoList.size();
        int count = 0;
        for (Material info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setCode(StringUtils.defaultString(info.getCode()));
            info.setName(StringUtils.defaultString(info.getName()));
            info.setMaterialDescribe(StringUtils.defaultString(info.getMaterialDescribe()));
            info.setUnit(StringUtils.defaultString(info.getUnit()));
            info.setBigCategory(StringUtils.defaultString(info.getBigCategory()));
            info.setMidCategory(StringUtils.defaultString(info.getMidCategory()));
            info.setSmallCategory(StringUtils.defaultString(info.getSmallCategory()));
            info.setOldMaterialCode(StringUtils.defaultString(info.getOldMaterialCode()));
            info.setColor(StringUtils.defaultString(info.getColor()));
            info.setBrand(StringUtils.defaultString(info.getBrand()));
            info.setSeason(StringUtils.defaultString(info.getSeason()));
            info.setComponent(StringUtils.defaultString(info.getComponent()));
            info.setWeight(StringUtils.defaultString(info.getWeight()));
            info.setWidth(StringUtils.defaultString(info.getWidth()));
            info.setFunctionDescribe(StringUtils.defaultString(info.getFunctionDescribe()));
            info.setArrangeDescribe(StringUtils.defaultString(info.getArrangeDescribe()));
            info.setYarnCount(StringUtils.defaultString(info.getYarnCount()));
            info.setDensity(StringUtils.defaultString(info.getDensity()));
            info.setPositionCode(StringUtils.defaultString(info.getPositionCode()));
            info.setBomSite(StringUtils.defaultString(info.getBomSite()));
            info.setZipperClose(StringUtils.defaultString(info.getZipperClose()));
            info.setZipperModel(StringUtils.defaultString(info.getZipperModel()));
            info.setAccessoriesMaterial(StringUtils.defaultString(info.getAccessoriesMaterial()));
            info.setSource(StringUtils.defaultString(info.getSource()));


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新物料档案信息
     *
     * @param modifyMaterialDto 更新物料档案信息
     * @return 更新物料档案信息
     */
    @Override
    public Boolean update(DataMaterialModifyDto modifyMaterialDto) {
        Material info = MaterialMapper.INSTANCE.modifyDto2Entity(modifyMaterialDto);


        UpdateWrapper<Material> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(Material::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除物料档案信息
     *
     * @param id 物料档案Id
     * @return 删除物料档案信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<Material> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Material::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询物料档案 信息
     *
     * @param queryMaterialDto 查询物料档案dto
     * @return 物料档案 信息
     */
    @Override
    public Material queryByModel(DataMaterialQueryDto queryMaterialDto) {
        QueryWrapper<Material> queryWrapper = buildQueryWrapper(queryMaterialDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据物料档案ID查询物料档案信息
     *
     * @param id 物料档案ID
     * @return 根据物料档案ID查询物料档案信息
     */
    @Override
    public Material queryById(String id) {
        QueryWrapper<Material> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Material::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询物料档案列表（不分页）
     *
     * @param queryMaterialDto 查询物料档案dto
     * @return 物料档案列表
     */
    @Override
    public List<Material> queryList(DataMaterialQueryDto queryMaterialDto) {

        // 1、查询物料档案列表信息
        return dao.selectList(buildQueryWrapper(queryMaterialDto));
    }


    /**
     * 分页查询物料档案列表
     *
     * @param queryMaterialDto 查询物料档案dto
     * @return 物料档案列表
     */
    @Override
    public PageInfo<DataMaterialViewDto> queryMaterialPage(DataMaterialQueryDto queryMaterialDto) {
        if (queryMaterialDto.getIndex() != null && queryMaterialDto.getSize() != null) {
            PageHelper.startPage(queryMaterialDto.getIndex(), queryMaterialDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询物料档案列表信息
        List<Material> infoList = dao.selectList(buildQueryWrapper(queryMaterialDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<Material> srcPageInfo = new PageInfo<>(infoList);

        return MaterialMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询物料档案条件信息
     *
     * @param queryMaterialDto 查询物料档案dto
     * @return 查询物料档案条件
     */
    private QueryWrapper<Material> buildQueryWrapper(DataMaterialQueryDto queryMaterialDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryMaterialDto);
    }
}
