package com.cnatii.mom.data.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.data.dto.add.DataMaterialClassifyAddDto;
import com.cnatii.mom.common.data.dto.modify.DataMaterialClassifyModifyDto;
import com.cnatii.mom.common.data.dto.query.DataMaterialClassifyQueryDto;
import com.cnatii.mom.common.data.dto.view.DataMaterialClassifyViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.data.biz.MaterialClassifyBiz;
import com.cnatii.mom.data.dao.MaterialClassifyDao;
import com.cnatii.mom.data.entity.MaterialClassify;
import com.cnatii.mom.data.mapper.MaterialClassifyMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 面辅料分类 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Service
public class MaterialClassifyBizImpl extends ServiceImpl<MaterialClassifyDao, MaterialClassify> implements MaterialClassifyBiz {

    private final MaterialClassifyDao dao;

    @Autowired(required = false)
    public MaterialClassifyBizImpl(MaterialClassifyDao dao) {
        this.dao = dao;
    }


    /**
     * 新增面辅料分类信息
     *
     * @param addMaterialClassifyDto 新增面辅料分类信息
     * @return 新增面辅料分类信息
     */
    @Override
    public String add(DataMaterialClassifyAddDto addMaterialClassifyDto) {
        MaterialClassify info = MaterialClassifyMapper.INSTANCE.addDto2Entity(addMaterialClassifyDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setName(StringUtils.defaultString(info.getName()));
        info.setCode(StringUtils.defaultString(info.getCode()));
        info.setParentId(StringUtils.defaultString(info.getParentId()));
        info.setWholeCode(StringUtils.defaultString(info.getWholeCode()));
        info.setSource(StringUtils.defaultString(info.getSource()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));
        


        if (dao.insert(info) > 0) {
            return info.getId();
        }
        return null;
    }


    /**
     * 批量新增面辅料分类信息
     *
     * @param addMaterialClassifyDtoList 批量新增面辅料分类信息
     * @return 批量新增面辅料分类信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<DataMaterialClassifyAddDto> addMaterialClassifyDtoList) {
        List<MaterialClassify> infoList = MaterialClassifyMapper.INSTANCE.addDtoList2Entity(addMaterialClassifyDtoList);

        int size = infoList.size();
        int count = 0;
        for (MaterialClassify info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setName(StringUtils.defaultString(info.getName()));
            info.setCode(StringUtils.defaultString(info.getCode()));
            info.setParentId(StringUtils.defaultString(info.getParentId()));
            info.setWholeCode(StringUtils.defaultString(info.getWholeCode()));
            info.setSource(StringUtils.defaultString(info.getSource()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));
            


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新面辅料分类信息
     *
     * @param modifyMaterialClassifyDto 更新面辅料分类信息
     * @return 更新面辅料分类信息
     */
    @Override
    public Boolean update(DataMaterialClassifyModifyDto modifyMaterialClassifyDto) {
        MaterialClassify info = MaterialClassifyMapper.INSTANCE.modifyDto2Entity(modifyMaterialClassifyDto);

        UpdateWrapper<MaterialClassify> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(MaterialClassify::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除面辅料分类信息
     *
     * @param id 面辅料分类Id
     * @return 删除面辅料分类信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<MaterialClassify> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MaterialClassify::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询面辅料分类 信息
     *
     * @param queryMaterialClassifyDto 查询面辅料分类dto
     * @return 面辅料分类 信息
     */
    @Override
    public MaterialClassify queryByModel(DataMaterialClassifyQueryDto queryMaterialClassifyDto) {
        QueryWrapper<MaterialClassify> queryWrapper = buildQueryWrapper(queryMaterialClassifyDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据面辅料分类ID查询面辅料分类信息
     *
     * @param id 面辅料分类ID
     * @return 根据面辅料分类ID查询面辅料分类信息
     */
    @Override
    public MaterialClassify queryById(String id) {
        QueryWrapper<MaterialClassify> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MaterialClassify::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询面辅料分类列表（不分页）
     *
     * @param queryMaterialClassifyDto 查询面辅料分类dto
     * @return 面辅料分类列表
     */
    @Override
    public List<MaterialClassify> queryList(DataMaterialClassifyQueryDto queryMaterialClassifyDto) {

        // 1、查询面辅料分类列表信息
        return dao.selectList(buildQueryWrapper(queryMaterialClassifyDto));
    }


    /**
     * 分页查询面辅料分类列表
     *
     * @param queryMaterialClassifyDto 查询面辅料分类dto
     * @return 面辅料分类列表
     */
    @Override
    public PageInfo<DataMaterialClassifyViewDto> queryMaterialClassifyPage(DataMaterialClassifyQueryDto queryMaterialClassifyDto) {
        if (queryMaterialClassifyDto.getIndex() != null && queryMaterialClassifyDto.getSize() != null) {
            PageHelper.startPage(queryMaterialClassifyDto.getIndex(), queryMaterialClassifyDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询面辅料分类列表信息
        List<MaterialClassify> infoList = dao.selectList(buildQueryWrapper(queryMaterialClassifyDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<MaterialClassify> srcPageInfo = new PageInfo<>(infoList);

        return MaterialClassifyMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询面辅料分类条件信息
     *
     * @param queryMaterialClassifyDto 查询面辅料分类dto
     * @return 查询面辅料分类条件
     */
    private QueryWrapper<MaterialClassify> buildQueryWrapper(DataMaterialClassifyQueryDto queryMaterialClassifyDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryMaterialClassifyDto);
    }
}
