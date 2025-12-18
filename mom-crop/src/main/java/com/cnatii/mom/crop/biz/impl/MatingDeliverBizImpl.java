package com.cnatii.mom.crop.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.crop.dto.add.MatingDeliverAddDto;
import com.cnatii.mom.common.crop.dto.modify.MatingDeliverModifyDto;
import com.cnatii.mom.common.crop.dto.query.MatingDeliverQueryDto;
import com.cnatii.mom.common.crop.dto.view.MatingDeliverViewDto;
import com.cnatii.mom.crop.biz.MatingDeliverBiz;
import com.cnatii.mom.crop.dao.MatingDeliverDao;
import com.cnatii.mom.crop.entity.MatingDeliver;
import com.cnatii.mom.crop.mapper.MatingDeliverMapper;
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
 * 配套交接表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-07-18
 */
@Service
public class MatingDeliverBizImpl extends ServiceImpl<MatingDeliverDao, MatingDeliver> implements MatingDeliverBiz {

    private final MatingDeliverDao dao;

    @Autowired(required = false)
    public MatingDeliverBizImpl(MatingDeliverDao dao) {
        this.dao = dao;
    }


    /**
     * 新增配套交接表信息
     *
     * @param addMatingDeliverDto 新增配套交接表信息
     * @return 新增配套交接表信息
     */
    @Override
    public Boolean add(MatingDeliverAddDto addMatingDeliverDto) {
        MatingDeliver info = MatingDeliverMapper.INSTANCE.addDto2Entity(addMatingDeliverDto);
        if (addMatingDeliverDto.getIsAutoFillSpecial() != null && addMatingDeliverDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setMatingDeliverCode(StringUtils.defaultString(info.getMatingDeliverCode()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
        info.setBrandId(StringUtils.defaultString(info.getBrandId()));
        info.setBrandName(StringUtils.defaultString(info.getBrandName()));
        info.setQuarterDictionaryDetailCode(StringUtils.defaultString(info.getQuarterDictionaryDetailCode()));
        info.setQuarterDictionaryDetailName(StringUtils.defaultString(info.getQuarterDictionaryDetailName()));
        info.setStageDictionaryDetailCode(StringUtils.defaultString(info.getStageDictionaryDetailCode()));
        info.setStageDictionaryDetailName(StringUtils.defaultString(info.getStageDictionaryDetailName()));
        info.setWorkshopId(StringUtils.defaultString(info.getWorkshopId()));
        info.setWorkshopCode(StringUtils.defaultString(info.getWorkshopCode()));
        info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));
        info.setDeptId(StringUtils.defaultString(info.getDeptId()));
        info.setDeptCode(StringUtils.defaultString(info.getDeptCode()));
        info.setDeptName(StringUtils.defaultString(info.getDeptName()));
        info.setColourGroupId(StringUtils.defaultString(info.getColourGroupId()));
        info.setColourDetails(StringUtils.defaultString(info.getColourDetails()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setReceiveUserId(StringUtils.defaultString(info.getReceiveUserId()));
        info.setReceiveUserName(StringUtils.defaultString(info.getReceiveUserName()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增配套交接表信息
     *
     * @param addMatingDeliverDtoList 批量新增配套交接表信息
     * @return 批量新增配套交接表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<MatingDeliverAddDto> addMatingDeliverDtoList) {
        List<MatingDeliver> infoList = MatingDeliverMapper.INSTANCE.addDtoList2Entity(addMatingDeliverDtoList);
        if (addMatingDeliverDtoList.get(0).getIsAutoFillSpecial() != null && addMatingDeliverDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (MatingDeliver info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setMatingDeliverCode(StringUtils.defaultString(info.getMatingDeliverCode()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
            info.setBrandId(StringUtils.defaultString(info.getBrandId()));
            info.setBrandName(StringUtils.defaultString(info.getBrandName()));
            info.setQuarterDictionaryDetailCode(StringUtils.defaultString(info.getQuarterDictionaryDetailCode()));
            info.setQuarterDictionaryDetailName(StringUtils.defaultString(info.getQuarterDictionaryDetailName()));
            info.setStageDictionaryDetailCode(StringUtils.defaultString(info.getStageDictionaryDetailCode()));
            info.setStageDictionaryDetailName(StringUtils.defaultString(info.getStageDictionaryDetailName()));
            info.setWorkshopId(StringUtils.defaultString(info.getWorkshopId()));
            info.setWorkshopCode(StringUtils.defaultString(info.getWorkshopCode()));
            info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));
            info.setDeptId(StringUtils.defaultString(info.getDeptId()));
            info.setDeptCode(StringUtils.defaultString(info.getDeptCode()));
            info.setDeptName(StringUtils.defaultString(info.getDeptName()));
            info.setColourGroupId(StringUtils.defaultString(info.getColourGroupId()));
            info.setColourDetails(StringUtils.defaultString(info.getColourDetails()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setReceiveUserId(StringUtils.defaultString(info.getReceiveUserId()));
            info.setReceiveUserName(StringUtils.defaultString(info.getReceiveUserName()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新配套交接表信息
     *
     * @param modifyMatingDeliverDto 更新配套交接表信息
     * @return 更新配套交接表信息
     */
    @Override
    public Boolean update(MatingDeliverModifyDto modifyMatingDeliverDto) {
        MatingDeliver info = MatingDeliverMapper.INSTANCE.modifyDto2Entity(modifyMatingDeliverDto);
        if (modifyMatingDeliverDto.getIsAutoFillSpecial() != null && modifyMatingDeliverDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<MatingDeliver> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(MatingDeliver::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除配套交接表信息
     *
     * @param id 配套交接表Id
     * @return 删除配套交接表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<MatingDeliver> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MatingDeliver::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询配套交接表 信息
     *
     * @param queryMatingDeliverDto 查询配套交接表dto
     * @return 配套交接表 信息
     */
    @Override
    public MatingDeliver queryByModel(MatingDeliverQueryDto queryMatingDeliverDto) {
        QueryWrapper<MatingDeliver> queryWrapper = buildQueryWrapper(queryMatingDeliverDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据配套交接表ID查询配套交接表信息
     *
     * @param id 配套交接表ID
     * @return 根据配套交接表ID查询配套交接表信息
     */
    @Override
    public MatingDeliver queryById(String id) {
        QueryWrapper<MatingDeliver> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MatingDeliver::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询配套交接表列表（不分页）
     *
     * @param queryMatingDeliverDto 查询配套交接表dto
     * @return 配套交接表列表
     */
    @Override
    public List<MatingDeliver> queryList(MatingDeliverQueryDto queryMatingDeliverDto) {

        // 1、查询配套交接表列表信息
        return dao.selectList(buildQueryWrapper(queryMatingDeliverDto));
    }


    /**
     * 分页查询配套交接表列表
     *
     * @param queryMatingDeliverDto 查询配套交接表dto
     * @return 配套交接表列表
     */
    @Override
    public PageInfo<MatingDeliverViewDto> queryMatingDeliverPage(MatingDeliverQueryDto queryMatingDeliverDto) {
        if (queryMatingDeliverDto.getIndex() != null && queryMatingDeliverDto.getSize() != null) {
            PageHelper.startPage(queryMatingDeliverDto.getIndex(), queryMatingDeliverDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询配套交接表列表信息
        List<MatingDeliver> infoList = dao.selectList(buildQueryWrapper(queryMatingDeliverDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<MatingDeliver> srcPageInfo = new PageInfo<>(infoList);

        return MatingDeliverMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }



    @Override
    public int totalCount(MatingDeliverQueryDto queryDto) {
        QueryWrapper<MatingDeliver> queryWrapper = new QueryWrapper<>();

        if (StrUtil.isNotBlank(queryDto.getModelId())) {
            queryWrapper.eq("model_id", queryDto.getModelId());
        }
        if (StrUtil.isNotBlank(queryDto.getModelCode())) {
            queryWrapper.eq("model_code", queryDto.getModelCode());
        }
        // 创建时间条件
        if (queryDto.getStartCreateTime() != null) {
            queryWrapper.ge("create_time", queryDto.getStartCreateTime());
        }
        if (queryDto.getEndCreateTime() != null) {
            queryWrapper.le("create_time", queryDto.getEndCreateTime());
        }

        return dao.totalCount(queryWrapper);
    }


    /**
     * 组装查询配套交接表条件信息
     *
     * @param queryMatingDeliverDto 查询配套交接表dto
     * @return 查询配套交接表条件
     */
    private QueryWrapper<MatingDeliver> buildQueryWrapper(MatingDeliverQueryDto queryMatingDeliverDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryMatingDeliverDto);
    }
}