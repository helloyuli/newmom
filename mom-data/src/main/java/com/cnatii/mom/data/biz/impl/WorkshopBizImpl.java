package com.cnatii.mom.data.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.data.dto.add.DataWorkshopAddDto;
import com.cnatii.mom.common.data.dto.modify.DataWorkshopModifyDto;
import com.cnatii.mom.common.data.dto.query.DataWorkshopQueryDto;
import com.cnatii.mom.common.data.dto.view.DataWorkshopViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.data.biz.WorkshopBiz;
import com.cnatii.mom.data.dao.WorkshopDao;
import com.cnatii.mom.data.entity.Workshop;
import com.cnatii.mom.data.mapper.WorkshopMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 工段表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Service
public class WorkshopBizImpl extends ServiceImpl<WorkshopDao, Workshop> implements WorkshopBiz {

    private final WorkshopDao dao;

    @Autowired(required = false)
    public WorkshopBizImpl(WorkshopDao dao) {
        this.dao = dao;
    }


    /**
     * 新增工段表信息
     *
     * @param addWorkshopDto 新增工段表信息
     * @return 新增工段表信息
     */
    @Override
    public Boolean add(DataWorkshopAddDto addWorkshopDto) {
        Workshop info = WorkshopMapper.INSTANCE.addDto2Entity(addWorkshopDto);

        info.setId(StringUtils.defaultString(info.getId()));

        info.setCode(StringUtils.defaultString(info.getCode()));
        info.setName(StringUtils.defaultString(info.getName()));
        info.setSource(StringUtils.defaultString(info.getSource()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));
        info.setNameAbbreviation(StringUtils.defaultString(info.getMemo()));


        return dao.insert(info) > 0;
    }


    /**
     * 批量新增工段表信息
     *
     * @param addWorkshopDtoList 批量新增工段表信息
     * @return 批量新增工段表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<DataWorkshopAddDto> addWorkshopDtoList) {
        List<Workshop> infoList = WorkshopMapper.INSTANCE.addDtoList2Entity(addWorkshopDtoList);

        int size = infoList.size();
        int count = 0;
        for (Workshop info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));

            info.setCode(StringUtils.defaultString(info.getCode()));
            info.setName(StringUtils.defaultString(info.getName()));
            info.setSource(StringUtils.defaultString(info.getSource()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));
            info.setNameAbbreviation(StringUtils.defaultString(info.getMemo()));


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新工段表信息
     *
     * @param modifyWorkshopDto 更新工段表信息
     * @return 更新工段表信息
     */
    @Override
    public Boolean update(DataWorkshopModifyDto modifyWorkshopDto) {
        Workshop info = WorkshopMapper.INSTANCE.modifyDto2Entity(modifyWorkshopDto);


        UpdateWrapper<Workshop> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(Workshop::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除工段表信息
     *
     * @param id 工段表Id
     * @return 删除工段表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<Workshop> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Workshop::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询工段表 信息
     *
     * @param queryWorkshopDto 查询工段表dto
     * @return 工段表 信息
     */
    @Override
    public Workshop queryByModel(DataWorkshopQueryDto queryWorkshopDto) {
        QueryWrapper<Workshop> queryWrapper = buildQueryWrapper(queryWorkshopDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据工段表ID查询工段表信息
     *
     * @param id 工段表ID
     * @return 根据工段表ID查询工段表信息
     */
    @Override
    public Workshop queryById(String id) {
        QueryWrapper<Workshop> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Workshop::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询工段表列表（不分页）
     *
     * @param queryWorkshopDto 查询工段表dto
     * @return 工段表列表
     */
    @Override
    public List<Workshop> queryList(DataWorkshopQueryDto queryWorkshopDto) {

        // 1、查询工段表列表信息
        return dao.selectList(buildQueryWrapper(queryWorkshopDto));
    }


    /**
     * 分页查询工段表列表
     *
     * @param queryWorkshopDto 查询工段表dto
     * @return 工段表列表
     */
    @Override
    public PageInfo<DataWorkshopViewDto> queryWorkshopPage(DataWorkshopQueryDto queryWorkshopDto) {
        if (queryWorkshopDto.getIndex() != null && queryWorkshopDto.getSize() != null) {
            PageHelper.startPage(queryWorkshopDto.getIndex(), queryWorkshopDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询工段表列表信息
        List<Workshop> infoList = dao.selectList(buildQueryWrapper(queryWorkshopDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<Workshop> srcPageInfo = new PageInfo<>(infoList);

        return WorkshopMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询工段表条件信息
     *
     * @param queryWorkshopDto 查询工段表dto
     * @return 查询工段表条件
     */
    private QueryWrapper<Workshop> buildQueryWrapper(DataWorkshopQueryDto queryWorkshopDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryWorkshopDto);
    }
}
