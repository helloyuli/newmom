package com.cnatii.mom.report.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.report.dto.add.PatchworkPriceMaintainAddDto;
import com.cnatii.mom.common.report.dto.modify.PatchworkPriceMaintainModifyDto;
import com.cnatii.mom.common.report.dto.query.PatchworkPriceMaintainQueryDto;
import com.cnatii.mom.common.report.dto.view.PatchworkPriceMaintainViewDto;
import com.cnatii.mom.common.system.dto.query.SystemAppWhiteQueryDto;
import com.cnatii.mom.report.biz.PatchworkPriceMaintainBiz;
import com.cnatii.mom.report.dao.PatchworkPriceMaintainDao;
import com.cnatii.mom.report.entity.PatchworkPriceMaintain;
import com.cnatii.mom.report.mapper.PatchworkPriceMaintainMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 补片单价维护表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
@Service
public class PatchworkPriceMaintainBizImpl extends ServiceImpl<PatchworkPriceMaintainDao, PatchworkPriceMaintain> implements PatchworkPriceMaintainBiz {

    private final PatchworkPriceMaintainDao dao;

    @Autowired(required = false)
    public PatchworkPriceMaintainBizImpl(PatchworkPriceMaintainDao dao) {
        this.dao = dao;
    }


    /**
     * 新增补片单价维护表信息
     *
     * @param addPatchworkPriceMaintainDto 新增补片单价维护表信息
     * @return 新增补片单价维护表信息
     */
    @Override
    public Boolean add(PatchworkPriceMaintainAddDto addPatchworkPriceMaintainDto) {
        PatchworkPriceMaintain info = PatchworkPriceMaintainMapper.INSTANCE.addDto2Entity(addPatchworkPriceMaintainDto);
        if (addPatchworkPriceMaintainDto.getIsAutoFillSpecial() != null && addPatchworkPriceMaintainDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addPatchworkPriceMaintainDto.getIsAutoFill() != null && addPatchworkPriceMaintainDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setMonth(StringUtils.defaultString(info.getMonth()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增补片单价维护表信息
     *
     * @param addPatchworkPriceMaintainDtoList 批量新增补片单价维护表信息
     * @return 批量新增补片单价维护表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<PatchworkPriceMaintainAddDto> addPatchworkPriceMaintainDtoList) {
        List<PatchworkPriceMaintain> infoList = PatchworkPriceMaintainMapper.INSTANCE.addDtoList2Entity(addPatchworkPriceMaintainDtoList);
        if (addPatchworkPriceMaintainDtoList.get(0).getIsAutoFill() != null && addPatchworkPriceMaintainDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addPatchworkPriceMaintainDtoList.get(0).getIsAutoFillSpecial() != null && addPatchworkPriceMaintainDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (PatchworkPriceMaintain info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setMonth(StringUtils.defaultString(info.getMonth()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新补片单价维护表信息
     *
     * @param modifyPatchworkPriceMaintainDto 更新补片单价维护表信息
     * @return 更新补片单价维护表信息
     */
    @Override
    public Boolean update(PatchworkPriceMaintainModifyDto modifyPatchworkPriceMaintainDto) {
        PatchworkPriceMaintain info = PatchworkPriceMaintainMapper.INSTANCE.modifyDto2Entity(modifyPatchworkPriceMaintainDto);
        if (modifyPatchworkPriceMaintainDto.getIsAutoFillSpecial() != null && modifyPatchworkPriceMaintainDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyPatchworkPriceMaintainDto.getIsAutoFill() != null && modifyPatchworkPriceMaintainDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<PatchworkPriceMaintain> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(PatchworkPriceMaintain::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除补片单价维护表信息
     *
     * @param id 补片单价维护表Id
     * @return 删除补片单价维护表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<PatchworkPriceMaintain> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PatchworkPriceMaintain::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询补片单价维护表 信息
     *
     * @param queryPatchworkPriceMaintainDto 查询补片单价维护表dto
     * @return 补片单价维护表 信息
     */
    @Override
    public PatchworkPriceMaintain queryByModel(PatchworkPriceMaintainQueryDto queryPatchworkPriceMaintainDto) {
        QueryWrapper<PatchworkPriceMaintain> queryWrapper = buildQueryWrapper(queryPatchworkPriceMaintainDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据补片单价维护表ID查询补片单价维护表信息
     *
     * @param id 补片单价维护表ID
     * @return 根据补片单价维护表ID查询补片单价维护表信息
     */
    @Override
    public PatchworkPriceMaintain queryById(String id) {
        QueryWrapper<PatchworkPriceMaintain> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PatchworkPriceMaintain::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询补片单价维护表列表（不分页）
     *
     * @param queryPatchworkPriceMaintainDto 查询补片单价维护表dto
     * @return 补片单价维护表列表
     */
    @Override
    public List<PatchworkPriceMaintain> queryList(PatchworkPriceMaintainQueryDto queryPatchworkPriceMaintainDto) {

        // 1、查询补片单价维护表列表信息
        return dao.selectList(buildQueryWrapper(queryPatchworkPriceMaintainDto));
    }


    /**
     * 分页查询补片单价维护表列表
     *
     * @param queryPatchworkPriceMaintainDto 查询补片单价维护表dto
     * @return 补片单价维护表列表
     */
    @Override
    public PageInfo<PatchworkPriceMaintainViewDto> queryPatchworkPriceMaintainPage(PatchworkPriceMaintainQueryDto queryPatchworkPriceMaintainDto) {
        if (queryPatchworkPriceMaintainDto.getIndex() != null && queryPatchworkPriceMaintainDto.getSize() != null) {
            PageHelper.startPage(queryPatchworkPriceMaintainDto.getIndex(), queryPatchworkPriceMaintainDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询补片单价维护表列表信息
        List<PatchworkPriceMaintain> infoList = dao.selectList(buildQueryWrapper(queryPatchworkPriceMaintainDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<PatchworkPriceMaintain> srcPageInfo = new PageInfo<>(infoList);

        return PatchworkPriceMaintainMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<PatchworkPriceMaintain> buildQueryWrapper(PatchworkPriceMaintainQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
