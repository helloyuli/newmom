package com.cnatii.mom.crop.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.crop.dto.add.InstructFromAllAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFromAllModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFromAllQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFromAllViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.crop.biz.InstructFromAllBiz;
import com.cnatii.mom.crop.dao.InstructFromAllDao;
import com.cnatii.mom.crop.entity.InstructFromAll;
import com.cnatii.mom.crop.mapper.InstructFromAllMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 裁剪指令任务表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-11-10
 */
@Service
public class InstructFromAllBizImpl extends ServiceImpl<InstructFromAllDao, InstructFromAll> implements InstructFromAllBiz {

    private final InstructFromAllDao dao;

    @Autowired(required = false)
    public InstructFromAllBizImpl(InstructFromAllDao dao) {
        this.dao = dao;
    }


    /**
     * 新增裁剪指令任务表信息
     *
     * @param addInstructFromAllDto 新增裁剪指令任务表信息
     * @return 新增裁剪指令任务表信息
     */
    @Override
    public InstructFromAll add(InstructFromAllAddDto addInstructFromAllDto) {
        InstructFromAll info = InstructFromAllMapper.INSTANCE.addDto2Entity(addInstructFromAllDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setProductCropPlanId(StringUtils.defaultString(info.getProductCropPlanId()));
        info.setCropInstructFormCode(StringUtils.defaultString(info.getCropInstructFormCode()));
        info.setCropTaskCode(StringUtils.defaultString(info.getCropTaskCode()));
//        info.setCropPlanTimesId(StringUtils.defaultString(info.getCropPlanTimesId()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setPartCode(StringUtils.defaultString(info.getPartCode()));
        info.setTaskNum(StringUtils.defaultString(info.getTaskNum()));
        info.setJobNum(StringUtils.defaultString(info.getJobNum()));
        info.setWorkshopId(StringUtils.defaultString(info.getWorkshopId()));
        info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));
        info.setSpreaderId(StringUtils.defaultString(info.getSpreaderId()));
        info.setSpreaderName(StringUtils.defaultString(info.getSpreaderName()));

        if (dao.insert(info) > 0) {
            return info;
        }
        return null;
    }


    /**
     * 批量新增裁剪指令任务表信息
     *
     * @param addInstructFromAllDtoList 批量新增裁剪指令任务表信息
     * @return 批量新增裁剪指令任务表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<InstructFromAllAddDto> addInstructFromAllDtoList) {
        List<InstructFromAll> infoList = InstructFromAllMapper.INSTANCE.addDtoList2Entity(addInstructFromAllDtoList);

        int size = infoList.size();
        int count = 0;
        for (InstructFromAll info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setProductCropPlanId(StringUtils.defaultString(info.getProductCropPlanId()));
            info.setCropInstructFormCode(StringUtils.defaultString(info.getCropInstructFormCode()));
            info.setCropTaskCode(StringUtils.defaultString(info.getCropTaskCode()));
//            info.setCropPlanTimesId(StringUtils.defaultString(info.getCropPlanTimesId()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setPartCode(StringUtils.defaultString(info.getPartCode()));
            info.setTaskNum(StringUtils.defaultString(info.getTaskNum()));
            info.setJobNum(StringUtils.defaultString(info.getJobNum()));
            info.setWorkshopId(StringUtils.defaultString(info.getWorkshopId()));
            info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));
            info.setSpreaderId(StringUtils.defaultString(info.getSpreaderId()));
            info.setSpreaderName(StringUtils.defaultString(info.getSpreaderName()));
            info.setCreator(StringUtils.defaultString(info.getCreator()));
            info.setCreateName(StringUtils.defaultString(info.getCreateName()));
            info.setUpdater(StringUtils.defaultString(info.getUpdater()));
            info.setUpdateName(StringUtils.defaultString(info.getUpdateName()));


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新裁剪指令任务表信息
     *
     * @param modifyInstructFromAllDto 更新裁剪指令任务表信息
     * @return 更新裁剪指令任务表信息
     */
    @Override
    public Boolean update(InstructFromAllModifyDto modifyInstructFromAllDto) {
        InstructFromAll info = InstructFromAllMapper.INSTANCE.modifyDto2Entity(modifyInstructFromAllDto);

        UpdateWrapper<InstructFromAll> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(InstructFromAll::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除裁剪指令任务表信息
     *
     * @param id 裁剪指令任务表Id
     * @return 删除裁剪指令任务表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<InstructFromAll> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InstructFromAll::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询裁剪指令任务表 信息
     *
     * @param queryInstructFromAllDto 查询裁剪指令任务表dto
     * @return 裁剪指令任务表 信息
     */
    @Override
    public InstructFromAll queryByModel(InstructFromAllQueryDto queryInstructFromAllDto) {
        QueryWrapper<InstructFromAll> queryWrapper = buildQueryWrapper(queryInstructFromAllDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据裁剪指令任务表ID查询裁剪指令任务表信息
     *
     * @param id 裁剪指令任务表ID
     * @return 根据裁剪指令任务表ID查询裁剪指令任务表信息
     */
    @Override
    public InstructFromAll queryById(String id) {
        QueryWrapper<InstructFromAll> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InstructFromAll::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询裁剪指令任务表列表（不分页）
     *
     * @param queryInstructFromAllDto 查询裁剪指令任务表dto
     * @return 裁剪指令任务表列表
     */
    @Override
    public List<InstructFromAll> queryList(InstructFromAllQueryDto queryInstructFromAllDto) {

        // 1、查询裁剪指令任务表列表信息
        return dao.selectList(buildQueryWrapper(queryInstructFromAllDto));
    }


    /**
     * 分页查询裁剪指令任务表列表
     *
     * @param queryInstructFromAllDto 查询裁剪指令任务表dto
     * @return 裁剪指令任务表列表
     */
    @Override
    public PageInfo<InstructFromAllViewDto> queryInstructFromAllPage(InstructFromAllQueryDto queryInstructFromAllDto) {
        if (queryInstructFromAllDto.getIndex() != null && queryInstructFromAllDto.getSize() != null) {
            PageHelper.startPage(queryInstructFromAllDto.getIndex(), queryInstructFromAllDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询裁剪指令任务表列表信息
        List<InstructFromAll> infoList = dao.selectList(buildQueryWrapper(queryInstructFromAllDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<InstructFromAll> srcPageInfo = new PageInfo<>(infoList);

        return InstructFromAllMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询裁剪指令任务表条件信息
     *
     * @param queryInstructFromAllDto 查询裁剪指令任务表dto
     * @return 查询裁剪指令任务表条件
     */
    private QueryWrapper<InstructFromAll> buildQueryWrapper(InstructFromAllQueryDto queryInstructFromAllDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryInstructFromAllDto);
    }
}
