package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.PatchManageAddDto;
import com.cnatii.mom.common.product.dto.modify.PatchManageModifyDto;
import com.cnatii.mom.common.product.dto.query.PatchManageQueryDto;
import com.cnatii.mom.common.product.dto.view.PatchManageViewDto;
import com.cnatii.mom.product.biz.PatchManageBiz;
import com.cnatii.mom.product.dao.PatchManageDao;
import com.cnatii.mom.product.entity.PatchManage;
import com.cnatii.mom.product.mapper.PatchManageMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 补片管理表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-09-13
 */
@Service
public class PatchManageBizImpl extends ServiceImpl<PatchManageDao, PatchManage> implements PatchManageBiz {

    private final PatchManageDao dao;

    @Autowired(required = false)
    public PatchManageBizImpl(PatchManageDao dao) {
        this.dao = dao;
    }


    /**
     * 新增补片管理表信息
     *
     * @param addPatchManageDto 新增补片管理表信息
     * @return 新增补片管理表信息
     */
    @Override
    public Boolean add(PatchManageAddDto addPatchManageDto) {
        PatchManage info = PatchManageMapper.INSTANCE.addDto2Entity(addPatchManageDto);
        if (addPatchManageDto.getIsAutoFillSpecial() != null && addPatchManageDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addPatchManageDto.getIsAutoFill() != null && addPatchManageDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setLineId(StringUtils.defaultString(info.getLineId()));
        info.setApplicant(StringUtils.defaultString(info.getApplicant()));
        info.setModelAnalysisProcessId(StringUtils.defaultString(info.getModelAnalysisProcessId()));
        info.setPatchTypeValues(StringUtils.defaultString(info.getPatchTypeValues()));
        info.setPatchTypeCodes(StringUtils.defaultString(info.getPatchTypeCodes()));
        info.setRemark(StringUtils.defaultString(info.getRemark()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增补片管理表信息
     *
     * @param addPatchManageDtoList 批量新增补片管理表信息
     * @return 批量新增补片管理表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<PatchManageAddDto> addPatchManageDtoList) {
        List<PatchManage> infoList = PatchManageMapper.INSTANCE.addDtoList2Entity(addPatchManageDtoList);
        if (addPatchManageDtoList.get(0).getIsAutoFill() != null && addPatchManageDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addPatchManageDtoList.get(0).getIsAutoFillSpecial() != null && addPatchManageDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (PatchManage info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setLineId(StringUtils.defaultString(info.getLineId()));
            info.setApplicant(StringUtils.defaultString(info.getApplicant()));
            info.setModelAnalysisProcessId(StringUtils.defaultString(info.getModelAnalysisProcessId()));
            info.setPatchTypeValues(StringUtils.defaultString(info.getPatchTypeValues()));
            info.setPatchTypeCodes(StringUtils.defaultString(info.getPatchTypeCodes()));
            info.setRemark(StringUtils.defaultString(info.getRemark()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新补片管理表信息
     *
     * @param modifyPatchManageDto 更新补片管理表信息
     * @return 更新补片管理表信息
     */
    @Override
    public Boolean update(PatchManageModifyDto modifyPatchManageDto) {
        PatchManage info = PatchManageMapper.INSTANCE.modifyDto2Entity(modifyPatchManageDto);
        if (modifyPatchManageDto.getIsAutoFillSpecial() != null && modifyPatchManageDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyPatchManageDto.getIsAutoFill() != null && modifyPatchManageDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<PatchManage> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(PatchManage::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除补片管理表信息
     *
     * @param id 补片管理表Id
     * @return 删除补片管理表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<PatchManage> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PatchManage::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询补片管理表 信息
     *
     * @param queryPatchManageDto 查询补片管理表dto
     * @return 补片管理表 信息
     */
    @Override
    public PatchManage queryByModel(PatchManageQueryDto queryPatchManageDto) {
        QueryWrapper<PatchManage> queryWrapper = buildQueryWrapper(queryPatchManageDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据补片管理表ID查询补片管理表信息
     *
     * @param id 补片管理表ID
     * @return 根据补片管理表ID查询补片管理表信息
     */
    @Override
    public PatchManage queryById(String id) {
        QueryWrapper<PatchManage> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PatchManage::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询补片管理表列表（不分页）
     *
     * @param queryPatchManageDto 查询补片管理表dto
     * @return 补片管理表列表
     */
    @Override
    public List<PatchManage> queryList(PatchManageQueryDto queryPatchManageDto) {

        // 1、查询补片管理表列表信息
        return dao.selectList(buildQueryWrapper(queryPatchManageDto));
    }


    /**
     * 分页查询补片管理表列表
     *
     * @param queryPatchManageDto 查询补片管理表dto
     * @return 补片管理表列表
     */
    @Override
    public PageInfo<PatchManageViewDto> queryPatchManagePage(PatchManageQueryDto queryPatchManageDto) {
        if (queryPatchManageDto.getIndex() != null && queryPatchManageDto.getSize() != null) {
            PageHelper.startPage(queryPatchManageDto.getIndex(), queryPatchManageDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询补片管理表列表信息
        List<PatchManage> infoList = dao.selectList(buildQueryWrapper(queryPatchManageDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<PatchManage> srcPageInfo = new PageInfo<>(infoList);

        return PatchManageMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询补片管理表条件信息
     *
     * @param queryPatchManageDto 查询补片管理表dto
     * @return 查询补片管理表条件
     */
    private QueryWrapper<PatchManage> buildQueryWrapper(PatchManageQueryDto queryPatchManageDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryPatchManageDto);
    }
}
