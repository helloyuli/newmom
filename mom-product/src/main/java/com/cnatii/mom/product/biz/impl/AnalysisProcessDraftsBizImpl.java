package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.AnalysisProcessDraftsAddDto;
import com.cnatii.mom.common.product.dto.modify.AnalysisProcessDraftsModifyDto;
import com.cnatii.mom.common.product.dto.query.AnalysisProcessDraftsQueryDto;
import com.cnatii.mom.common.product.dto.view.AnalysisProcessDraftsViewDto;
import com.cnatii.mom.product.biz.AnalysisProcessDraftsBiz;
import com.cnatii.mom.product.dao.AnalysisProcessDraftsDao;
import com.cnatii.mom.product.entity.AnalysisProcessDrafts;
import com.cnatii.mom.product.mapper.AnalysisProcessDraftsMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 工序分析草稿箱表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-05-23
 */
@Service
public class AnalysisProcessDraftsBizImpl extends ServiceImpl<AnalysisProcessDraftsDao, AnalysisProcessDrafts> implements AnalysisProcessDraftsBiz {

    @Resource
    private AnalysisProcessDraftsDao dao;


    /**
     * 新增工序分析草稿箱表信息
     *
     * @param addAnalysisProcessDraftsDto 新增工序分析草稿箱表信息
     * @return 新增工序分析草稿箱表信息
     */
    @Override
    public Boolean add(AnalysisProcessDraftsAddDto addAnalysisProcessDraftsDto) {
        AnalysisProcessDrafts info = AnalysisProcessDraftsMapper.INSTANCE.addDto2Entity(addAnalysisProcessDraftsDto);
        if (addAnalysisProcessDraftsDto.getIsAutoFillSpecial() != null && addAnalysisProcessDraftsDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addAnalysisProcessDraftsDto.getIsAutoFill() != null && addAnalysisProcessDraftsDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setAnalysisId(StringUtils.defaultString(info.getAnalysisId()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setProcessCode(StringUtils.defaultString(info.getProcessCode()));
        info.setProcessName(StringUtils.defaultString(info.getProcessName()));
        info.setComponentCode(StringUtils.defaultString(info.getComponentCode()));
        info.setComponentName(StringUtils.defaultString(info.getComponentName()));
        info.setWorkshopCode(StringUtils.defaultString(info.getWorkshopCode()));
        info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));
        info.setClothingTypeCode(StringUtils.defaultString(info.getClothingTypeCode()));
        info.setClothingTypeName(StringUtils.defaultString(info.getClothingTypeName()));
        info.setMachineType(StringUtils.defaultString(info.getMachineType()));
        info.setMachineTypeName(StringUtils.defaultString(info.getMachineTypeName()));
        info.setProcessLevel(StringUtils.defaultString(info.getProcessLevel()));
        info.setProcessLevelName(StringUtils.defaultString(info.getProcessLevelName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增工序分析草稿箱表信息
     *
     * @param addAnalysisProcessDraftsDtoList 批量新增工序分析草稿箱表信息
     * @return 批量新增工序分析草稿箱表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<AnalysisProcessDraftsAddDto> addAnalysisProcessDraftsDtoList) {
        List<AnalysisProcessDrafts> infoList = AnalysisProcessDraftsMapper.INSTANCE.addDtoList2Entity(addAnalysisProcessDraftsDtoList);
        if (addAnalysisProcessDraftsDtoList.get(0).getIsAutoFill() != null && addAnalysisProcessDraftsDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addAnalysisProcessDraftsDtoList.get(0).getIsAutoFillSpecial() != null && addAnalysisProcessDraftsDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (AnalysisProcessDrafts info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setAnalysisId(StringUtils.defaultString(info.getAnalysisId()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setProcessCode(StringUtils.defaultString(info.getProcessCode()));
            info.setProcessName(StringUtils.defaultString(info.getProcessName()));
            info.setComponentCode(StringUtils.defaultString(info.getComponentCode()));
            info.setComponentName(StringUtils.defaultString(info.getComponentName()));
            info.setWorkshopCode(StringUtils.defaultString(info.getWorkshopCode()));
            info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));
            info.setClothingTypeCode(StringUtils.defaultString(info.getClothingTypeCode()));
            info.setClothingTypeName(StringUtils.defaultString(info.getClothingTypeName()));
            info.setMachineType(StringUtils.defaultString(info.getMachineType()));
            info.setMachineTypeName(StringUtils.defaultString(info.getMachineTypeName()));
            info.setProcessLevel(StringUtils.defaultString(info.getProcessLevel()));
            info.setProcessLevelName(StringUtils.defaultString(info.getProcessLevelName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新工序分析草稿箱表信息
     *
     * @param modifyAnalysisProcessDraftsDto 更新工序分析草稿箱表信息
     * @return 更新工序分析草稿箱表信息
     */
    @Override
    public Boolean update(AnalysisProcessDraftsModifyDto modifyAnalysisProcessDraftsDto) {
        AnalysisProcessDrafts info = AnalysisProcessDraftsMapper.INSTANCE.modifyDto2Entity(modifyAnalysisProcessDraftsDto);
        if (modifyAnalysisProcessDraftsDto.getIsAutoFillSpecial() != null && modifyAnalysisProcessDraftsDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyAnalysisProcessDraftsDto.getIsAutoFill() != null && modifyAnalysisProcessDraftsDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<AnalysisProcessDrafts> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(AnalysisProcessDrafts::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除工序分析草稿箱表信息
     *
     * @param id 工序分析草稿箱表Id
     * @return 删除工序分析草稿箱表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<AnalysisProcessDrafts> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(AnalysisProcessDrafts::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询工序分析草稿箱表 信息
     *
     * @param queryAnalysisProcessDraftsDto 查询工序分析草稿箱表dto
     * @return 工序分析草稿箱表 信息
     */
    @Override
    public AnalysisProcessDrafts queryByModel(AnalysisProcessDraftsQueryDto queryAnalysisProcessDraftsDto) {
        QueryWrapper<AnalysisProcessDrafts> queryWrapper = buildQueryWrapper(queryAnalysisProcessDraftsDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据工序分析草稿箱表ID查询工序分析草稿箱表信息
     *
     * @param id 工序分析草稿箱表ID
     * @return 根据工序分析草稿箱表ID查询工序分析草稿箱表信息
     */
    @Override
    public AnalysisProcessDrafts queryById(String id) {
        QueryWrapper<AnalysisProcessDrafts> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(AnalysisProcessDrafts::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询工序分析草稿箱表列表（不分页）
     *
     * @param queryAnalysisProcessDraftsDto 查询工序分析草稿箱表dto
     * @return 工序分析草稿箱表列表
     */
    @Override
    public List<AnalysisProcessDrafts> queryList(AnalysisProcessDraftsQueryDto queryAnalysisProcessDraftsDto) {

        // 1、查询工序分析草稿箱表列表信息
        return dao.selectList(buildQueryWrapper(queryAnalysisProcessDraftsDto));
    }


    /**
     * 分页查询工序分析草稿箱表列表
     *
     * @param queryAnalysisProcessDraftsDto 查询工序分析草稿箱表dto
     * @return 工序分析草稿箱表列表
     */
    @Override
    public PageInfo<AnalysisProcessDraftsViewDto> queryAnalysisProcessDraftsPage(AnalysisProcessDraftsQueryDto queryAnalysisProcessDraftsDto) {
        if (queryAnalysisProcessDraftsDto.getIndex() != null && queryAnalysisProcessDraftsDto.getSize() != null) {
            PageHelper.startPage(queryAnalysisProcessDraftsDto.getIndex(), queryAnalysisProcessDraftsDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询工序分析草稿箱表列表信息
        List<AnalysisProcessDrafts> infoList = dao.selectList(buildQueryWrapper(queryAnalysisProcessDraftsDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<AnalysisProcessDrafts> srcPageInfo = new PageInfo<>(infoList);

        return AnalysisProcessDraftsMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询工序分析草稿箱表条件信息
     *
     * @param queryAnalysisProcessDraftsDto 查询工序分析草稿箱表dto
     * @return 查询工序分析草稿箱表条件
     */
    private QueryWrapper<AnalysisProcessDrafts> buildQueryWrapper(AnalysisProcessDraftsQueryDto queryAnalysisProcessDraftsDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryAnalysisProcessDraftsDto);
    }
}
