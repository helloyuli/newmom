package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.NodeOperationRecordAddDto;
import com.cnatii.mom.common.pdm.dto.modify.NodeOperationRecordModifyDto;
import com.cnatii.mom.common.pdm.dto.query.NodeOperationRecordQueryDto;
import com.cnatii.mom.common.pdm.dto.view.NodeOperationRecordViewDto;
import com.cnatii.mom.pdm.biz.NodeOperationRecordBiz;
import com.cnatii.mom.pdm.dao.NodeOperationRecordDao;
import com.cnatii.mom.pdm.entity.NodeOperationRecord;
import com.cnatii.mom.pdm.mapper.NodeOperationRecordMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 打样任务-色组节点操作记录 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2025-02-11
 */
@Service
public class NodeOperationRecordBizImpl extends ServiceImpl<NodeOperationRecordDao, NodeOperationRecord> implements NodeOperationRecordBiz {

    private final NodeOperationRecordDao dao;

    @Autowired(required = false)
    public NodeOperationRecordBizImpl(NodeOperationRecordDao dao) {
        this.dao = dao;
    }


    /**
     * 新增打样任务-色组节点操作记录信息
     *
     * @param addNodeOperationRecordDto 新增打样任务-色组节点操作记录信息
     * @return 新增打样任务-色组节点操作记录信息
     */
    @Override
    public Boolean add(NodeOperationRecordAddDto addNodeOperationRecordDto) {
        NodeOperationRecord info = NodeOperationRecordMapper.INSTANCE.addDto2Entity(addNodeOperationRecordDto);
        if (addNodeOperationRecordDto.getIsAutoFillSpecial() != null && addNodeOperationRecordDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addNodeOperationRecordDto.getIsAutoFill() != null && addNodeOperationRecordDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setSampleingTaskId(StringUtils.defaultString(info.getSampleingTaskId()));
        info.setColorGroupId(StringUtils.defaultString(info.getColorGroupId()));
        info.setColourArticleNo(StringUtils.defaultString(info.getColourArticleNo()));
        info.setColorGroupName(StringUtils.defaultString(info.getColorGroupName()));
        info.setTaskProocessId(StringUtils.defaultString(info.getTaskProocessId()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增打样任务-色组节点操作记录信息
     *
     * @param addNodeOperationRecordDtoList 批量新增打样任务-色组节点操作记录信息
     * @return 批量新增打样任务-色组节点操作记录信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<NodeOperationRecordAddDto> addNodeOperationRecordDtoList) {
        List<NodeOperationRecord> infoList = NodeOperationRecordMapper.INSTANCE.addDtoList2Entity(addNodeOperationRecordDtoList);
        if (addNodeOperationRecordDtoList.get(0).getIsAutoFill() != null && addNodeOperationRecordDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addNodeOperationRecordDtoList.get(0).getIsAutoFillSpecial() != null && addNodeOperationRecordDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (NodeOperationRecord info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setSampleingTaskId(StringUtils.defaultString(info.getSampleingTaskId()));
            info.setColorGroupId(StringUtils.defaultString(info.getColorGroupId()));
            info.setColourArticleNo(StringUtils.defaultString(info.getColourArticleNo()));
            info.setColorGroupName(StringUtils.defaultString(info.getColorGroupName()));
            info.setTaskProocessId(StringUtils.defaultString(info.getTaskProocessId()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新打样任务-色组节点操作记录信息
     *
     * @param modifyNodeOperationRecordDto 更新打样任务-色组节点操作记录信息
     * @return 更新打样任务-色组节点操作记录信息
     */
    @Override
    public Boolean update(NodeOperationRecordModifyDto modifyNodeOperationRecordDto) {
        NodeOperationRecord info = NodeOperationRecordMapper.INSTANCE.modifyDto2Entity(modifyNodeOperationRecordDto);
        if (modifyNodeOperationRecordDto.getIsAutoFillSpecial() != null && modifyNodeOperationRecordDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyNodeOperationRecordDto.getIsAutoFill() != null && modifyNodeOperationRecordDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<NodeOperationRecord> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(NodeOperationRecord::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除打样任务-色组节点操作记录信息
     *
     * @param id 打样任务-色组节点操作记录Id
     * @return 删除打样任务-色组节点操作记录信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<NodeOperationRecord> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(NodeOperationRecord::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询打样任务-色组节点操作记录 信息
     *
     * @param queryNodeOperationRecordDto 查询打样任务-色组节点操作记录dto
     * @return 打样任务-色组节点操作记录 信息
     */
    @Override
    public NodeOperationRecord queryByModel(NodeOperationRecordQueryDto queryNodeOperationRecordDto) {
        QueryWrapper<NodeOperationRecord> queryWrapper = buildQueryWrapper(queryNodeOperationRecordDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据打样任务-色组节点操作记录ID查询打样任务-色组节点操作记录信息
     *
     * @param id 打样任务-色组节点操作记录ID
     * @return 根据打样任务-色组节点操作记录ID查询打样任务-色组节点操作记录信息
     */
    @Override
    public NodeOperationRecord queryById(String id) {
        QueryWrapper<NodeOperationRecord> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(NodeOperationRecord::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询打样任务-色组节点操作记录列表（不分页）
     *
     * @param queryNodeOperationRecordDto 查询打样任务-色组节点操作记录dto
     * @return 打样任务-色组节点操作记录列表
     */
    @Override
    public List<NodeOperationRecord> queryList(NodeOperationRecordQueryDto queryNodeOperationRecordDto) {

        // 1、查询打样任务-色组节点操作记录列表信息
        return dao.selectList(buildQueryWrapper(queryNodeOperationRecordDto));
    }


    /**
     * 分页查询打样任务-色组节点操作记录列表
     *
     * @param queryNodeOperationRecordDto 查询打样任务-色组节点操作记录dto
     * @return 打样任务-色组节点操作记录列表
     */
    @Override
    public PageInfo<NodeOperationRecordViewDto> queryNodeOperationRecordPage(NodeOperationRecordQueryDto queryNodeOperationRecordDto) {
        if (queryNodeOperationRecordDto.getIndex() != null && queryNodeOperationRecordDto.getSize() != null) {
            PageHelper.startPage(queryNodeOperationRecordDto.getIndex(), queryNodeOperationRecordDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询打样任务-色组节点操作记录列表信息
        List<NodeOperationRecord> infoList = dao.selectList(buildQueryWrapper(queryNodeOperationRecordDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<NodeOperationRecord> srcPageInfo = new PageInfo<>(infoList);

        return NodeOperationRecordMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询打样任务-色组节点操作记录条件信息
     *
     * @param queryNodeOperationRecordDto 查询打样任务-色组节点操作记录dto
     * @return 查询打样任务-色组节点操作记录条件
     */
    private QueryWrapper<NodeOperationRecord> buildQueryWrapper(NodeOperationRecordQueryDto queryNodeOperationRecordDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryNodeOperationRecordDto);
    }
}
