package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.ModelMessageRecordAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelMessageRecordModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelMessageRecordQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelMessageRecordViewDto;
import com.cnatii.mom.pdm.biz.ModelMessageRecordBiz;
import com.cnatii.mom.pdm.dao.ModelMessageRecordDao;
import com.cnatii.mom.pdm.entity.ModelMessageRecord;
import com.cnatii.mom.pdm.mapper.ModelMessageRecordMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 款式消息记录表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Service
public class ModelMessageRecordBizImpl extends ServiceImpl<ModelMessageRecordDao, ModelMessageRecord> implements ModelMessageRecordBiz {

    private final ModelMessageRecordDao dao;

    @Autowired(required = false)
    public ModelMessageRecordBizImpl(ModelMessageRecordDao dao) {
        this.dao = dao;
    }


    /**
     * 新增款式消息记录表信息
     *
     * @param addModelMessageRecordDto 新增款式消息记录表信息
     * @return 新增款式消息记录表信息
     */
    @Override
    public ModelMessageRecord add(ModelMessageRecordAddDto addModelMessageRecordDto) {
        ModelMessageRecord info = ModelMessageRecordMapper.INSTANCE.addDto2Entity(addModelMessageRecordDto);
        if (addModelMessageRecordDto.getIsAutoFillSpecial() != null && addModelMessageRecordDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addModelMessageRecordDto.getIsAutoFill() != null && addModelMessageRecordDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setPid(StringUtils.defaultString(info.getPid()));
        info.setSenderId(StringUtils.defaultString(info.getSenderId()));
        info.setSender(StringUtils.defaultString(info.getSender()));
        info.setRecipientId(StringUtils.defaultString(info.getRecipientId()));
        info.setRecipient(StringUtils.defaultString(info.getRecipient()));
        info.setContent(StringUtils.defaultString(info.getContent()));

        if (dao.insert(info) > 0) {
            return info;
        }
        return null;
    }


    /**
     * 批量新增款式消息记录表信息
     *
     * @param addModelMessageRecordDtoList 批量新增款式消息记录表信息
     * @return 批量新增款式消息记录表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelMessageRecordAddDto> addModelMessageRecordDtoList) {
        List<ModelMessageRecord> infoList = ModelMessageRecordMapper.INSTANCE.addDtoList2Entity(addModelMessageRecordDtoList);
        if (addModelMessageRecordDtoList.get(0).getIsAutoFill() != null && addModelMessageRecordDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addModelMessageRecordDtoList.get(0).getIsAutoFillSpecial() != null && addModelMessageRecordDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (ModelMessageRecord info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setPid(StringUtils.defaultString(info.getPid()));
            info.setSenderId(StringUtils.defaultString(info.getSenderId()));
            info.setSender(StringUtils.defaultString(info.getSender()));
            info.setRecipientId(StringUtils.defaultString(info.getRecipientId()));
            info.setRecipient(StringUtils.defaultString(info.getRecipient()));
            info.setContent(StringUtils.defaultString(info.getContent()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新款式消息记录表信息
     *
     * @param modifyModelMessageRecordDto 更新款式消息记录表信息
     * @return 更新款式消息记录表信息
     */
    @Override
    public Boolean update(ModelMessageRecordModifyDto modifyModelMessageRecordDto) {
        ModelMessageRecord info = ModelMessageRecordMapper.INSTANCE.modifyDto2Entity(modifyModelMessageRecordDto);
        if (modifyModelMessageRecordDto.getIsAutoFillSpecial() != null && modifyModelMessageRecordDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyModelMessageRecordDto.getIsAutoFill() != null && modifyModelMessageRecordDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ModelMessageRecord> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelMessageRecord::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除款式消息记录表信息
     *
     * @param id 款式消息记录表Id
     * @return 删除款式消息记录表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelMessageRecord> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelMessageRecord::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询款式消息记录表 信息
     *
     * @param queryModelMessageRecordDto 查询款式消息记录表dto
     * @return 款式消息记录表 信息
     */
    @Override
    public ModelMessageRecord queryByModel(ModelMessageRecordQueryDto queryModelMessageRecordDto) {
        QueryWrapper<ModelMessageRecord> queryWrapper = buildQueryWrapper(queryModelMessageRecordDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据款式消息记录表ID查询款式消息记录表信息
     *
     * @param id 款式消息记录表ID
     * @return 根据款式消息记录表ID查询款式消息记录表信息
     */
    @Override
    public ModelMessageRecord queryById(String id) {
        QueryWrapper<ModelMessageRecord> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelMessageRecord::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询款式消息记录表列表（不分页）
     *
     * @param queryModelMessageRecordDto 查询款式消息记录表dto
     * @return 款式消息记录表列表
     */
    @Override
    public List<ModelMessageRecord> queryList(ModelMessageRecordQueryDto queryModelMessageRecordDto) {

        // 1、查询款式消息记录表列表信息
        return dao.selectList(buildQueryWrapper(queryModelMessageRecordDto));
    }


    /**
     * 分页查询款式消息记录表列表
     *
     * @param queryModelMessageRecordDto 查询款式消息记录表dto
     * @return 款式消息记录表列表
     */
    @Override
    public PageInfo<ModelMessageRecordViewDto> queryModelMessageRecordPage(ModelMessageRecordQueryDto queryModelMessageRecordDto) {
        if (queryModelMessageRecordDto.getIndex() != null && queryModelMessageRecordDto.getSize() != null) {
            PageHelper.startPage(queryModelMessageRecordDto.getIndex(), queryModelMessageRecordDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款式消息记录表列表信息
        List<ModelMessageRecord> infoList = dao.selectList(buildQueryWrapper(queryModelMessageRecordDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelMessageRecord> srcPageInfo = new PageInfo<>(infoList);

        return ModelMessageRecordMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询款式消息记录表条件信息
     *
     * @param queryModelMessageRecordDto 查询款式消息记录表dto
     * @return 查询款式消息记录表条件
     */
    private QueryWrapper<ModelMessageRecord> buildQueryWrapper(ModelMessageRecordQueryDto queryModelMessageRecordDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryModelMessageRecordDto);
    }
}
