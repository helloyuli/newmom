package com.cnatii.mom.crop.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.crop.dto.add.SupermarketStockAddDto;
import com.cnatii.mom.common.crop.dto.modify.SupermarketStockModifyDto;
import com.cnatii.mom.common.crop.dto.query.SupermarketStockQueryDto;
import com.cnatii.mom.common.crop.dto.view.SupermarketStockViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.crop.biz.SupermarketStockBiz;
import com.cnatii.mom.crop.dao.SupermarketStockDao;
import com.cnatii.mom.crop.entity.SupermarketStock;
import com.cnatii.mom.crop.mapper.SupermarketStockMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 裁片库存表 服务实现类
 * </p>
 *
 * @author csy
 * @since 2023-11-11
 */
@Service
public class SupermarketStockBizImpl extends ServiceImpl<SupermarketStockDao, SupermarketStock> implements SupermarketStockBiz {

    private final SupermarketStockDao dao;

    @Autowired(required = false)
    public SupermarketStockBizImpl(SupermarketStockDao dao) {
        this.dao = dao;
    }


    /**
     * 新增裁片库存表信息
     *
     * @param addSupermarketStockDto 新增裁片库存表信息
     * @return 新增裁片库存表信息
     */
    @Override
    public Boolean add(SupermarketStockAddDto addSupermarketStockDto) {
        SupermarketStock info = SupermarketStockMapper.INSTANCE.addDto2Entity(addSupermarketStockDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelPartId(StringUtils.defaultString(info.getModelPartId()));
        info.setModelPartCode(StringUtils.defaultString(info.getModelPartCode()));
        info.setModelPartName(StringUtils.defaultString(info.getModelPartName()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setPartCode(StringUtils.defaultString(info.getPartCode()));
        info.setMaterialCode(StringUtils.defaultString(info.getMaterialCode()));
        info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增裁片库存表信息
     *
     * @param addSupermarketStockDtoList 批量新增裁片库存表信息
     * @return 批量新增裁片库存表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<SupermarketStockAddDto> addSupermarketStockDtoList) {
        List<SupermarketStock> infoList = SupermarketStockMapper.INSTANCE.addDtoList2Entity(addSupermarketStockDtoList);

        int size = infoList.size();
        int count = 0;
        for (SupermarketStock info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelPartId(StringUtils.defaultString(info.getModelPartId()));
            info.setModelPartCode(StringUtils.defaultString(info.getModelPartCode()));
            info.setModelPartName(StringUtils.defaultString(info.getModelPartName()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setPartCode(StringUtils.defaultString(info.getPartCode()));
            info.setMaterialCode(StringUtils.defaultString(info.getMaterialCode()));
            info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新裁片库存表信息
     *
     * @param modifySupermarketStockDto 更新裁片库存表信息
     * @return 更新裁片库存表信息
     */
    @Override
    public Boolean update(SupermarketStockModifyDto modifySupermarketStockDto) {
        SupermarketStock info = SupermarketStockMapper.INSTANCE.modifyDto2Entity(modifySupermarketStockDto);

        UpdateWrapper<SupermarketStock> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(SupermarketStock::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }

    /**
     * 批量变更裁片库存表信息
     *
     * @param updateStockDtoList 批量变更裁片库存表信息
     * @return 批量变更裁片库存表信息
     */
    @Override
    public Boolean batchUpdate(List<SupermarketStockModifyDto> updateStockDtoList) {
        List<SupermarketStock> infoList = SupermarketStockMapper.INSTANCE.modifyDtoList2Entity(updateStockDtoList);

        int size = infoList.size();
        int count = 0;
        for (SupermarketStock info : infoList) {
            UpdateWrapper<SupermarketStock> updateWrapper = new UpdateWrapper<>();
            updateWrapper.lambda().eq(SupermarketStock::getId, info.getId());

            count += dao.update(info, updateWrapper);
        }

        return size == count;
    }

    /**
     * 删除裁片库存表信息
     *
     * @param id 裁片库存表Id
     * @return 删除裁片库存表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<SupermarketStock> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SupermarketStock::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询裁片库存表 信息
     *
     * @param querySupermarketStockDto 查询裁片库存表dto
     * @return 裁片库存表 信息
     */
    @Override
    public SupermarketStock queryByModel(SupermarketStockQueryDto querySupermarketStockDto) {
        QueryWrapper<SupermarketStock> queryWrapper = buildQueryWrapper(querySupermarketStockDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据裁片库存表ID查询裁片库存表信息
     *
     * @param id 裁片库存表ID
     * @return 根据裁片库存表ID查询裁片库存表信息
     */
    @Override
    public SupermarketStock queryById(String id) {
        QueryWrapper<SupermarketStock> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SupermarketStock::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询裁片库存表列表（不分页）
     *
     * @param querySupermarketStockDto 查询裁片库存表dto
     * @return 裁片库存表列表
     */
    @Override
    public List<SupermarketStock> queryList(SupermarketStockQueryDto querySupermarketStockDto) {

        // 1、查询裁片库存表列表信息
        return dao.selectList(buildQueryWrapper(querySupermarketStockDto));
    }


    /**
     * 分页查询裁片库存表列表
     *
     * @param querySupermarketStockDto 查询裁片库存表dto
     * @return 裁片库存表列表
     */
    @Override
    public PageInfo<SupermarketStockViewDto> querySupermarketStockPage(SupermarketStockQueryDto querySupermarketStockDto) {
        if (querySupermarketStockDto.getIndex() != null && querySupermarketStockDto.getSize() != null) {
            PageHelper.startPage(querySupermarketStockDto.getIndex(), querySupermarketStockDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询裁片库存表列表信息
        List<SupermarketStock> infoList = dao.selectList(buildQueryWrapper(querySupermarketStockDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<SupermarketStock> srcPageInfo = new PageInfo<>(infoList);

        return SupermarketStockMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 组装查询裁片库存表条件信息
     *
     * @param querySupermarketStockDto 查询裁片库存表dto
     * @return 查询裁片库存表条件
     */
    private QueryWrapper<SupermarketStock> buildQueryWrapper(SupermarketStockQueryDto querySupermarketStockDto) {
        QueryWrapper<SupermarketStock> queryWrapper = QueryWrapperUtil.buildQueryWrapper(querySupermarketStockDto);

        // 组合查询(裁片名称、裁片编码、对应布料、款号)
        if (StrUtil.isNotBlank(querySupermarketStockDto.getComposeQuery())) {
            queryWrapper.apply("1 = 1");
            queryWrapper.and(wrapper -> wrapper.like("model_part_code", querySupermarketStockDto.getComposeQuery())
                    .or().like("model_part_name", querySupermarketStockDto.getComposeQuery())
                    .or().like("material_name", querySupermarketStockDto.getComposeQuery())
                    .or().like("model_code", querySupermarketStockDto.getComposeQuery()));
        }

        return queryWrapper;
    }
}
