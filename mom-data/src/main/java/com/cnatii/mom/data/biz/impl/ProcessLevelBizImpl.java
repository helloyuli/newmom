package com.cnatii.mom.data.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.data.dto.add.DataProcessLevelAddDto;
import com.cnatii.mom.common.data.dto.modify.DataProcessLevelModifyDto;
import com.cnatii.mom.common.data.dto.query.DataProcessLevelQueryDto;
import com.cnatii.mom.common.data.dto.view.DataProcessLevelViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.data.biz.ProcessLevelBiz;
import com.cnatii.mom.data.dao.ProcessLevelDao;
import com.cnatii.mom.data.entity.ProcessLevel;
import com.cnatii.mom.data.mapper.ProcessLevelMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 工序等级 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Service
public class ProcessLevelBizImpl extends ServiceImpl<ProcessLevelDao, ProcessLevel> implements ProcessLevelBiz {

    private final ProcessLevelDao dao;

    @Autowired(required = false)
    public ProcessLevelBizImpl(ProcessLevelDao dao) {
        this.dao = dao;
    }


    /**
     * 新增工序等级信息
     *
     * @param addProcessLevelDto 新增工序等级信息
     * @return 新增工序等级信息
     */
    @Override
    public Boolean add(DataProcessLevelAddDto addProcessLevelDto) {
        ProcessLevel info = ProcessLevelMapper.INSTANCE.addDto2Entity(addProcessLevelDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setName(StringUtils.defaultString(info.getName()));
        info.setSource(StringUtils.defaultString(info.getSource()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));
        
        


        return dao.insert(info) > 0;
    }


    /**
     * 批量新增工序等级信息
     *
     * @param addProcessLevelDtoList 批量新增工序等级信息
     * @return 批量新增工序等级信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<DataProcessLevelAddDto> addProcessLevelDtoList) {
        List<ProcessLevel> infoList = ProcessLevelMapper.INSTANCE.addDtoList2Entity(addProcessLevelDtoList);

        int size = infoList.size();
        int count = 0;
        for (ProcessLevel info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setName(StringUtils.defaultString(info.getName()));
            info.setSource(StringUtils.defaultString(info.getSource()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));
            


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新工序等级信息
     *
     * @param modifyProcessLevelDto 更新工序等级信息
     * @return 更新工序等级信息
     */
    @Override
    public Boolean update(DataProcessLevelModifyDto modifyProcessLevelDto) {
        ProcessLevel info = ProcessLevelMapper.INSTANCE.modifyDto2Entity(modifyProcessLevelDto);

        UpdateWrapper<ProcessLevel> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ProcessLevel::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除工序等级信息
     *
     * @param id 工序等级Id
     * @return 删除工序等级信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ProcessLevel> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ProcessLevel::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询工序等级 信息
     *
     * @param queryProcessLevelDto 查询工序等级dto
     * @return 工序等级 信息
     */
    @Override
    public ProcessLevel queryByModel(DataProcessLevelQueryDto queryProcessLevelDto) {
        QueryWrapper<ProcessLevel> queryWrapper = buildQueryWrapper(queryProcessLevelDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据工序等级ID查询工序等级信息
     *
     * @param id 工序等级ID
     * @return 根据工序等级ID查询工序等级信息
     */
    @Override
    public ProcessLevel queryById(String id) {
        QueryWrapper<ProcessLevel> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ProcessLevel::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询工序等级列表（不分页）
     *
     * @param queryProcessLevelDto 查询工序等级dto
     * @return 工序等级列表
     */
    @Override
    public List<ProcessLevel> queryList(DataProcessLevelQueryDto queryProcessLevelDto) {

        // 1、查询工序等级列表信息
        return dao.selectList(buildQueryWrapper(queryProcessLevelDto));
    }


    /**
     * 分页查询工序等级列表
     *
     * @param queryProcessLevelDto 查询工序等级dto
     * @return 工序等级列表
     */
    @Override
    public PageInfo<DataProcessLevelViewDto> queryProcessLevelPage(DataProcessLevelQueryDto queryProcessLevelDto) {
        if (queryProcessLevelDto.getIndex() != null && queryProcessLevelDto.getSize() != null) {
            PageHelper.startPage(queryProcessLevelDto.getIndex(), queryProcessLevelDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询工序等级列表信息
        List<ProcessLevel> infoList = dao.selectList(buildQueryWrapper(queryProcessLevelDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ProcessLevel> srcPageInfo = new PageInfo<>(infoList);

        return ProcessLevelMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询工序等级条件信息
     *
     * @param queryProcessLevelDto 查询工序等级dto
     * @return 查询工序等级条件
     */
    private QueryWrapper<ProcessLevel> buildQueryWrapper(DataProcessLevelQueryDto queryProcessLevelDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryProcessLevelDto);
    }
}
