package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baomidou.mybatisplus.extension.toolkit.SqlHelper;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.product.dto.add.InstructFormCropInfoAddDto;
import com.cnatii.mom.common.product.dto.modify.InstructFormCropInfoModifyDto;
import com.cnatii.mom.common.product.dto.query.InstructFormCropInfoQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructFormCropInfoViewDto;
import com.cnatii.mom.product.biz.InstructFormCropInfoBiz;
import com.cnatii.mom.product.dao.InstructFormCropInfoDao;
import com.cnatii.mom.product.entity.InstructFormCropInfo;
import com.cnatii.mom.product.mapper.InstructFormCropInfoMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 工作指令单裁剪信息设置表 服务实现类
 * </p>
 *
 * @author fyname
 * @since 2023-09-26
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class InstructFormCropInfoBizImpl extends ServiceImpl<InstructFormCropInfoDao, InstructFormCropInfo> implements InstructFormCropInfoBiz {

    private final InstructFormCropInfoDao dao;

    @Autowired(required = false)
    public InstructFormCropInfoBizImpl(InstructFormCropInfoDao dao) {
        this.dao = dao;
    }


    /**
     * 新增工作指令单裁剪信息设置表信息
     *
     * @param addInstructFormCropInfoDto 新增工作指令单裁剪信息设置表信息
     * @return 新增工作指令单裁剪信息设置表信息
     */
    @Override
    public String add(InstructFormCropInfoAddDto addInstructFormCropInfoDto) {
        InstructFormCropInfo info = InstructFormCropInfoMapper.INSTANCE.addDto2Entity(addInstructFormCropInfoDto);

        info.setId(StringUtils.defaultString(info.getId()));

        info.setInstructSettingSortId(StringUtils.defaultString(info.getInstructSettingSortId()));
        info.setInstructFormId(StringUtils.defaultString(info.getInstructFormId()));
        info.setColour(StringUtils.defaultString(info.getColour()));
        info.setMeasures(StringUtils.defaultString(info.getMeasures()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));

        boolean b = dao.insert(info) > 0;
        if (b){
            return info.getId();
        }

        return null;
    }


    /**
     * 批量新增工作指令单裁剪信息设置表信息
     *
     * @param addInstructFormCropInfoDtoList 批量新增工作指令单裁剪信息设置表信息
     * @return 批量新增工作指令单裁剪信息设置表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Map<Integer,List<InstructFormCropInfo>> batchAdd(List<InstructFormCropInfoAddDto> addInstructFormCropInfoDtoList) {
        List<InstructFormCropInfo> infoList = InstructFormCropInfoMapper.INSTANCE.addDtoList2Entity(addInstructFormCropInfoDtoList);

        int size = infoList.size();
        int count = 0;
        for (InstructFormCropInfo info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));

            info.setInstructSettingSortId(StringUtils.defaultString(info.getInstructSettingSortId()));
            info.setInstructFormId(StringUtils.defaultString(info.getInstructFormId()));
            info.setColour(StringUtils.defaultString(info.getColour()));
            info.setMeasures(StringUtils.defaultString(info.getMeasures()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));


            count += dao.insert(info);
        }
        Map<Integer,List<InstructFormCropInfo>> map = new HashMap<>();
        map.put(count,infoList);
        return map;
    }


    /**
     * 更新工作指令单裁剪信息设置表信息
     *
     * @param modifyInstructFormCropInfoDto 更新工作指令单裁剪信息设置表信息
     * @return 更新工作指令单裁剪信息设置表信息
     */
    @Override
    public Boolean update(InstructFormCropInfoModifyDto modifyInstructFormCropInfoDto) {
        InstructFormCropInfo info = InstructFormCropInfoMapper.INSTANCE.modifyDto2Entity(modifyInstructFormCropInfoDto);


        UpdateWrapper<InstructFormCropInfo> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(InstructFormCropInfo::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }

    @Override
    public Boolean updateStatus(InstructFormCropInfoModifyDto modifyInstructFormCropInfoDto) {
        InstructFormCropInfo info = InstructFormCropInfoMapper.INSTANCE.modifyDto2Entity(modifyInstructFormCropInfoDto);


        LambdaUpdateWrapper<InstructFormCropInfo> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(InstructFormCropInfo::getInstructFormId, info.getInstructFormId());
        return dao.update(info, updateWrapper) > 0;
    }

    @Override
    public Boolean batchUpdate(List<InstructFormCropInfoAddDto> addInstructFormCropInfoDtoList) {
        List<InstructFormCropInfo> infoList = InstructFormCropInfoMapper.INSTANCE.addDtoList2Entity(addInstructFormCropInfoDtoList);

        int size = infoList.size();
        int count = 0;
        for (InstructFormCropInfo info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            
            info.setInstructFormId(StringUtils.defaultString(info.getInstructFormId()));
            info.setColour(StringUtils.defaultString(info.getColour()));
            info.setMeasures(StringUtils.defaultString(info.getMeasures()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));

            count += dao.updateById(info);
        }
        return size == count;
    }


    /**
     * 删除工作指令单裁剪信息设置表信息
     *
     * @param id 工作指令单裁剪信息设置表Id
     * @return 删除工作指令单裁剪信息设置表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<InstructFormCropInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InstructFormCropInfo::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询工作指令单裁剪信息设置表 信息
     *
     * @param queryInstructFormCropInfoDto 查询工作指令单裁剪信息设置表dto
     * @return 工作指令单裁剪信息设置表 信息
     */
    @Override
    public InstructFormCropInfo queryByModel(InstructFormCropInfoQueryDto queryInstructFormCropInfoDto) {
        QueryWrapper<InstructFormCropInfo> queryWrapper = buildQueryWrapper(queryInstructFormCropInfoDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据工作指令单裁剪信息设置表ID查询工作指令单裁剪信息设置表信息
     *
     * @param id 工作指令单裁剪信息设置表ID
     * @return 根据工作指令单裁剪信息设置表ID查询工作指令单裁剪信息设置表信息
     */
    @Override
    public InstructFormCropInfo queryById(String id) {
        QueryWrapper<InstructFormCropInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InstructFormCropInfo::getId, id);
        return dao.selectOne(queryWrapper);
    }

    @Override
    public boolean updateInstructFormCropInfoById(String instructFormId) {
        boolean flag = SqlHelper.retBool(dao.updateInstructFormCropInfoById(instructFormId));
        return flag;
    }

    @Override
    public List<InstructFormCropInfo> queryByInstructFormId(String instructFormId) {
        return dao.queryByInstructFormId(instructFormId);
    }


    /**
     * 查询工作指令单裁剪信息设置表列表（不分页）
     *
     * @param queryInstructFormCropInfoDto 查询工作指令单裁剪信息设置表dto
     * @return 工作指令单裁剪信息设置表列表
     */
    @Override
    public List<InstructFormCropInfo> queryList(InstructFormCropInfoQueryDto queryInstructFormCropInfoDto) {

        // 1、查询工作指令单裁剪信息设置表列表信息
        return dao.selectList(buildQueryWrapper(queryInstructFormCropInfoDto));
    }


    /**
     * 分页查询工作指令单裁剪信息设置表列表
     *
     * @param queryInstructFormCropInfoDto 查询工作指令单裁剪信息设置表dto
     * @return 工作指令单裁剪信息设置表列表
     */
    @Override
    public PageInfo<InstructFormCropInfoViewDto> queryInstructFormCropInfoPage(InstructFormCropInfoQueryDto queryInstructFormCropInfoDto) {
        if (queryInstructFormCropInfoDto.getIndex() != null && queryInstructFormCropInfoDto.getSize() != null) {
            PageHelper.startPage(queryInstructFormCropInfoDto.getIndex(), queryInstructFormCropInfoDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询工作指令单裁剪信息设置表列表信息
        List<InstructFormCropInfo> infoList = dao.selectList(buildQueryWrapper(queryInstructFormCropInfoDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<InstructFormCropInfo> srcPageInfo = new PageInfo<>(infoList);

        return InstructFormCropInfoMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 查询统计数量
     * @param queryDto
     * @return
     */
    @Override
    public long queryCount(InstructFormCropInfoQueryDto queryDto) {

        QueryWrapper<InstructFormCropInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InstructFormCropInfo::getInstructFormId, queryDto.getInstructFormId());
        return count(queryWrapper);
    }


    /**
     * 组装查询工作指令单裁剪信息设置表条件信息
     *
     * @param queryInstructFormCropInfoDto 查询工作指令单裁剪信息设置表dto
     * @return 查询工作指令单裁剪信息设置表条件
     */
    private QueryWrapper<InstructFormCropInfo> buildQueryWrapper(InstructFormCropInfoQueryDto queryInstructFormCropInfoDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryInstructFormCropInfoDto);
    }
}
