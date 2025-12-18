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
import com.cnatii.mom.common.report.dto.add.MatingStatisticPartOperateAddDto;
import com.cnatii.mom.common.report.dto.modify.MatingStatisticPartOperateModifyDto;
import com.cnatii.mom.common.report.dto.query.MatingStatisticPartOperateQueryDto;
import com.cnatii.mom.common.report.dto.view.MatingStatisticPartOperateViewDto;
import com.cnatii.mom.common.system.dto.query.SystemAppWhiteQueryDto;
import com.cnatii.mom.report.biz.MatingStatisticPartOperateBiz;
import com.cnatii.mom.report.dao.MatingStatisticPartOperateDao;
import com.cnatii.mom.report.entity.MatingStatisticPartOperate;
import com.cnatii.mom.report.mapper.MatingStatisticPartOperateMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 报工记录配套裁片参与表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-03-21
 */
@Service
public class MatingStatisticPartOperateBizImpl extends ServiceImpl<MatingStatisticPartOperateDao, MatingStatisticPartOperate> implements MatingStatisticPartOperateBiz {

    private final MatingStatisticPartOperateDao dao;

    @Autowired(required = false)
    public MatingStatisticPartOperateBizImpl(MatingStatisticPartOperateDao dao) {
        this.dao = dao;
    }


    /**
     * 新增报工记录配套裁片参与表信息
     *
     * @param addMatingStatisticPartOperateDto 新增报工记录配套裁片参与表信息
     * @return 新增报工记录配套裁片参与表信息
     */
    @Override
    public Boolean add(MatingStatisticPartOperateAddDto addMatingStatisticPartOperateDto) {
        MatingStatisticPartOperate info = MatingStatisticPartOperateMapper.INSTANCE.addDto2Entity(addMatingStatisticPartOperateDto);
        if (addMatingStatisticPartOperateDto.getIsAutoFillSpecial() != null && addMatingStatisticPartOperateDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addMatingStatisticPartOperateDto.getIsAutoFill() != null && addMatingStatisticPartOperateDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelPartId(StringUtils.defaultString(info.getModelPartId()));
        info.setModelPartName(StringUtils.defaultString(info.getModelPartName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增报工记录配套裁片参与表信息
     *
     * @param addMatingStatisticPartOperateDtoList 批量新增报工记录配套裁片参与表信息
     * @return 批量新增报工记录配套裁片参与表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<MatingStatisticPartOperateAddDto> addMatingStatisticPartOperateDtoList) {
        List<MatingStatisticPartOperate> infoList = MatingStatisticPartOperateMapper.INSTANCE.addDtoList2Entity(addMatingStatisticPartOperateDtoList);
        if (addMatingStatisticPartOperateDtoList.get(0).getIsAutoFill() != null && addMatingStatisticPartOperateDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addMatingStatisticPartOperateDtoList.get(0).getIsAutoFillSpecial() != null && addMatingStatisticPartOperateDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (MatingStatisticPartOperate info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelPartId(StringUtils.defaultString(info.getModelPartId()));
            info.setModelPartName(StringUtils.defaultString(info.getModelPartName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新报工记录配套裁片参与表信息
     *
     * @param modifyMatingStatisticPartOperateDto 更新报工记录配套裁片参与表信息
     * @return 更新报工记录配套裁片参与表信息
     */
    @Override
    public Boolean update(MatingStatisticPartOperateModifyDto modifyMatingStatisticPartOperateDto) {
        MatingStatisticPartOperate info = MatingStatisticPartOperateMapper.INSTANCE.modifyDto2Entity(modifyMatingStatisticPartOperateDto);
        if (modifyMatingStatisticPartOperateDto.getIsAutoFillSpecial() != null && modifyMatingStatisticPartOperateDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyMatingStatisticPartOperateDto.getIsAutoFill() != null && modifyMatingStatisticPartOperateDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<MatingStatisticPartOperate> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(MatingStatisticPartOperate::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除报工记录配套裁片参与表信息
     *
     * @param id 报工记录配套裁片参与表Id
     * @return 删除报工记录配套裁片参与表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<MatingStatisticPartOperate> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MatingStatisticPartOperate::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询报工记录配套裁片参与表 信息
     *
     * @param queryMatingStatisticPartOperateDto 查询报工记录配套裁片参与表dto
     * @return 报工记录配套裁片参与表 信息
     */
    @Override
    public MatingStatisticPartOperate queryByModel(MatingStatisticPartOperateQueryDto queryMatingStatisticPartOperateDto) {
        QueryWrapper<MatingStatisticPartOperate> queryWrapper = buildQueryWrapper(queryMatingStatisticPartOperateDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据报工记录配套裁片参与表ID查询报工记录配套裁片参与表信息
     *
     * @param id 报工记录配套裁片参与表ID
     * @return 根据报工记录配套裁片参与表ID查询报工记录配套裁片参与表信息
     */
    @Override
    public MatingStatisticPartOperate queryById(String id) {
        QueryWrapper<MatingStatisticPartOperate> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MatingStatisticPartOperate::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询报工记录配套裁片参与表列表（不分页）
     *
     * @param queryMatingStatisticPartOperateDto 查询报工记录配套裁片参与表dto
     * @return 报工记录配套裁片参与表列表
     */
    @Override
    public List<MatingStatisticPartOperate> queryList(MatingStatisticPartOperateQueryDto queryMatingStatisticPartOperateDto) {

        // 1、查询报工记录配套裁片参与表列表信息
        return dao.selectList(buildQueryWrapper(queryMatingStatisticPartOperateDto));
    }


    /**
     * 分页查询报工记录配套裁片参与表列表
     *
     * @param queryMatingStatisticPartOperateDto 查询报工记录配套裁片参与表dto
     * @return 报工记录配套裁片参与表列表
     */
    @Override
    public PageInfo<MatingStatisticPartOperateViewDto> queryMatingStatisticPartOperatePage(MatingStatisticPartOperateQueryDto queryMatingStatisticPartOperateDto) {
        if (queryMatingStatisticPartOperateDto.getIndex() != null && queryMatingStatisticPartOperateDto.getSize() != null) {
            PageHelper.startPage(queryMatingStatisticPartOperateDto.getIndex(), queryMatingStatisticPartOperateDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询报工记录配套裁片参与表列表信息
        List<MatingStatisticPartOperate> infoList = dao.selectList(buildQueryWrapper(queryMatingStatisticPartOperateDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<MatingStatisticPartOperate> srcPageInfo = new PageInfo<>(infoList);

        return MatingStatisticPartOperateMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<MatingStatisticPartOperate> buildQueryWrapper(MatingStatisticPartOperateQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
