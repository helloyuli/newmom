package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.PreProductionSampleAddDto;
import com.cnatii.mom.common.product.dto.modify.PreProductionSampleModifyDto;
import com.cnatii.mom.common.product.dto.query.PreProductionSampleQueryDto;
import com.cnatii.mom.common.product.dto.view.PreProductionSampleViewDto;
import com.cnatii.mom.product.biz.PreProductionSampleBiz;
import com.cnatii.mom.product.dao.PreProductionSampleDao;
import com.cnatii.mom.product.entity.PreProductionSample;
import com.cnatii.mom.product.mapper.PreProductionSampleMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import cn.hutool.core.collection.CollUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 产前样技术 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2025-10-14
 */
@Service
public class PreProductionSampleBizImpl extends ServiceImpl<PreProductionSampleDao, PreProductionSample> implements PreProductionSampleBiz {

    private final PreProductionSampleDao dao;

    @Autowired(required = false)
    public PreProductionSampleBizImpl(PreProductionSampleDao dao) {
        this.dao = dao;
    }


    /**
     * 新增产前样技术信息
     *
     * @param addPreProductionSampleDto 新增产前样技术信息
     * @return 新增产前样技术信息
     */
    @Override
    public Boolean add(PreProductionSampleAddDto addPreProductionSampleDto) {
        PreProductionSample info = PreProductionSampleMapper.INSTANCE.addDto2Entity(addPreProductionSampleDto);
        if (addPreProductionSampleDto.getIsAutoFillSpecial() != null && addPreProductionSampleDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setPreJobId(StringUtils.defaultString(info.getPreJobId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setAssigneePeoples(StringUtils.defaultString(info.getAssigneePeoples()));
        info.setCompletePeople(StringUtils.defaultString(info.getCompletePeople()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增产前样技术信息
     *
     * @param addPreProductionSampleDtoList 批量新增产前样技术信息
     * @return 批量新增产前样技术信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<PreProductionSampleAddDto> addPreProductionSampleDtoList) {
        List<PreProductionSample> infoList = PreProductionSampleMapper.INSTANCE.addDtoList2Entity(addPreProductionSampleDtoList);
        if (addPreProductionSampleDtoList.get(0).getIsAutoFillSpecial() != null && addPreProductionSampleDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (PreProductionSample info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setPreJobId(StringUtils.defaultString(info.getPreJobId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setAssigneePeoples(StringUtils.defaultString(info.getAssigneePeoples()));
            info.setCompletePeople(StringUtils.defaultString(info.getCompletePeople()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新产前样技术信息
     *
     * @param modifyPreProductionSampleDto 更新产前样技术信息
     * @return 更新产前样技术信息
     */
    @Override
    public Boolean update(PreProductionSampleModifyDto modifyPreProductionSampleDto) {
        PreProductionSample info = PreProductionSampleMapper.INSTANCE.modifyDto2Entity(modifyPreProductionSampleDto);
        if (modifyPreProductionSampleDto.getIsAutoFillSpecial() != null && modifyPreProductionSampleDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<PreProductionSample> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(PreProductionSample::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除产前样技术信息
     *
     * @param id 产前样技术Id
     * @return 删除产前样技术信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<PreProductionSample> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PreProductionSample::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询产前样技术 信息
     *
     * @param queryPreProductionSampleDto 查询产前样技术dto
     * @return 产前样技术 信息
     */
    @Override
    public PreProductionSample queryByModel(PreProductionSampleQueryDto queryPreProductionSampleDto) {
        QueryWrapper<PreProductionSample> queryWrapper = buildQueryWrapper(queryPreProductionSampleDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据产前样技术ID查询产前样技术信息
     *
     * @param id 产前样技术ID
     * @return 根据产前样技术ID查询产前样技术信息
     */
    @Override
    public PreProductionSample queryById(String id) {
        QueryWrapper<PreProductionSample> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PreProductionSample::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询产前样技术列表（不分页）
     *
     * @param queryPreProductionSampleDto 查询产前样技术dto
     * @return 产前样技术列表
     */
    @Override
    public List<PreProductionSample> queryList(PreProductionSampleQueryDto queryPreProductionSampleDto) {

        // 1、查询产前样技术列表信息
        return dao.selectList(buildQueryWrapper(queryPreProductionSampleDto));
    }


    /**
     * 分页查询产前样技术列表
     *
     * @param queryPreProductionSampleDto 查询产前样技术dto
     * @return 产前样技术列表
     */
    @Override
    public PageInfo<PreProductionSampleViewDto> queryPreProductionSamplePage(PreProductionSampleQueryDto queryPreProductionSampleDto) {
        if (queryPreProductionSampleDto.getIndex() != null && queryPreProductionSampleDto.getSize() != null) {
            PageHelper.startPage(queryPreProductionSampleDto.getIndex(), queryPreProductionSampleDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询产前样技术列表信息
        List<PreProductionSample> infoList = dao.selectList(buildQueryWrapper(queryPreProductionSampleDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<PreProductionSample> srcPageInfo = new PageInfo<>(infoList);

        return PreProductionSampleMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询产前样技术条件信息
     *
     * @param queryPreProductionSampleDto 查询产前样技术dto
     * @return 查询产前样技术条件
     */
    private QueryWrapper<PreProductionSample> buildQueryWrapper(PreProductionSampleQueryDto queryPreProductionSampleDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryPreProductionSampleDto);
    }
}