package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.hanger.dto.add.StorageTaskAddDto;
import com.cnatii.mom.common.hanger.dto.modify.StorageTaskModifyDto;
import com.cnatii.mom.common.hanger.dto.query.StorageTaskQueryDto;
import com.cnatii.mom.common.hanger.dto.view.StorageTaskViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.hanger.biz.StorageTaskBiz;
import com.cnatii.mom.hanger.dao.StorageTaskDao;
import com.cnatii.mom.hanger.entity.StorageTask;
import com.cnatii.mom.hanger.mapper.StorageTaskMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 存储杆呼叫任务主表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-03-11
 */
@Service
public class StorageTaskBizImpl extends ServiceImpl<StorageTaskDao, StorageTask> implements StorageTaskBiz {

    private final StorageTaskDao dao;

    @Autowired(required = false)
    public StorageTaskBizImpl(StorageTaskDao dao) {
        this.dao = dao;
    }


    /**
     * 新增存储杆呼叫任务主表信息
     *
     * @param addStorageTaskDto 新增存储杆呼叫任务主表信息
     * @return 新增存储杆呼叫任务主表信息
     */
    @Override
    public String add(StorageTaskAddDto addStorageTaskDto) {
        StorageTask info = StorageTaskMapper.INSTANCE.addDto2Entity(addStorageTaskDto);
        if (addStorageTaskDto.getIsAutoFillSpecial() != null && addStorageTaskDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addStorageTaskDto.getIsAutoFill() != null && addStorageTaskDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setStorageTaskCode(info.getStorageTaskCode());
        info.setCountryName(StringUtils.defaultString(info.getCountryName()));
        info.setStyle(StringUtils.defaultString(info.getStyle()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setSingleFlowMeasures(StringUtils.defaultString(info.getSingleFlowMeasures()));
        info.setLineName(StringUtils.defaultString(info.getLineName()));
        info.setStationId(StringUtils.defaultString(info.getStationId()));
        info.setStationCode(StringUtils.defaultString(info.getStationCode()));
        info.setRuleStoreIds(StringUtils.defaultString(info.getRuleStoreIds()));
        info.setRuleDryerIds(StringUtils.defaultString(info.getRuleDryerIds()));
        info.setRulePackgIds(StringUtils.defaultString(info.getRulePackgIds()));
        info.setCheckUserId(StringUtils.defaultString(info.getCheckUserId()));
        info.setCheckUserName(StringUtils.defaultString(info.getCheckUserName()));

        if (dao.insert(info) > 0) {
            return info.getId();
        }
        return null;
    }


    /**
     * 批量新增存储杆呼叫任务主表信息
     *
     * @param addStorageTaskDtoList 批量新增存储杆呼叫任务主表信息
     * @return 批量新增存储杆呼叫任务主表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<StorageTaskAddDto> addStorageTaskDtoList) {
        List<StorageTask> infoList = StorageTaskMapper.INSTANCE.addDtoList2Entity(addStorageTaskDtoList);
        if (addStorageTaskDtoList.get(0).getIsAutoFill() != null && addStorageTaskDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        for (StorageTask info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setStorageTaskCode(info.getStorageTaskCode());
            info.setCountryName(StringUtils.defaultString(info.getCountryName()));
            info.setStyle(StringUtils.defaultString(info.getStyle()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setSingleFlowMeasures(StringUtils.defaultString(info.getSingleFlowMeasures()));
            info.setLineName(StringUtils.defaultString(info.getLineName()));
            info.setStationId(StringUtils.defaultString(info.getStationId()));
            info.setStationCode(StringUtils.defaultString(info.getStationCode()));
            info.setRuleStoreIds(StringUtils.defaultString(info.getRuleStoreIds()));
            info.setRuleDryerIds(StringUtils.defaultString(info.getRuleDryerIds()));
            info.setRulePackgIds(StringUtils.defaultString(info.getRulePackgIds()));
            info.setCheckUserId(StringUtils.defaultString(info.getCheckUserId()));
            info.setCheckUserName(StringUtils.defaultString(info.getCheckUserName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新存储杆呼叫任务主表信息
     *
     * @param modifyStorageTaskDto 更新存储杆呼叫任务主表信息
     * @return 更新存储杆呼叫任务主表信息
     */
    @Override
    public Boolean update(StorageTaskModifyDto modifyStorageTaskDto) {
        StorageTask info = StorageTaskMapper.INSTANCE.modifyDto2Entity(modifyStorageTaskDto);
        if (modifyStorageTaskDto.getIsAutoFillSpecial() != null && modifyStorageTaskDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyStorageTaskDto.getIsAutoFill() != null && modifyStorageTaskDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<StorageTask> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(StorageTask::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除存储杆呼叫任务主表信息
     *
     * @param id 存储杆呼叫任务主表Id
     * @return 删除存储杆呼叫任务主表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<StorageTask> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(StorageTask::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询存储杆呼叫任务主表 信息
     *
     * @param queryStorageTaskDto 查询存储杆呼叫任务主表dto
     * @return 存储杆呼叫任务主表 信息
     */
    @Override
    public StorageTask queryByModel(StorageTaskQueryDto queryStorageTaskDto) {
        QueryWrapper<StorageTask> queryWrapper = buildQueryWrapper(queryStorageTaskDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据存储杆呼叫任务主表ID查询存储杆呼叫任务主表信息
     *
     * @param id 存储杆呼叫任务主表ID
     * @return 根据存储杆呼叫任务主表ID查询存储杆呼叫任务主表信息
     */
    @Override
    public StorageTask queryById(String id) {
        QueryWrapper<StorageTask> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(StorageTask::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询存储杆呼叫任务主表列表（不分页）
     *
     * @param queryStorageTaskDto 查询存储杆呼叫任务主表dto
     * @return 存储杆呼叫任务主表列表
     */
    @Override
    public List<StorageTask> queryList(StorageTaskQueryDto queryStorageTaskDto) {

        // 1、查询存储杆呼叫任务主表列表信息
        return dao.selectList(buildQueryWrapper(queryStorageTaskDto));
    }


    /**
     * 分页查询存储杆呼叫任务主表列表
     *
     * @param queryStorageTaskDto 查询存储杆呼叫任务主表dto
     * @return 存储杆呼叫任务主表列表
     */
    @Override
    public PageInfo<StorageTaskViewDto> queryStorageTaskPage(StorageTaskQueryDto queryStorageTaskDto) {
        if (queryStorageTaskDto.getIndex() != null && queryStorageTaskDto.getSize() != null) {
            PageHelper.startPage(queryStorageTaskDto.getIndex(), queryStorageTaskDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询存储杆呼叫任务主表列表信息
        List<StorageTask> infoList = dao.selectList(buildQueryWrapper(queryStorageTaskDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<StorageTask> srcPageInfo = new PageInfo<>(infoList);

        return StorageTaskMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询存储杆呼叫任务主表条件信息
     *
     * @param queryStorageTaskDto 查询存储杆呼叫任务主表dto
     * @return 查询存储杆呼叫任务主表条件
     */
    private QueryWrapper<StorageTask> buildQueryWrapper(StorageTaskQueryDto queryStorageTaskDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryStorageTaskDto);
    }
}
