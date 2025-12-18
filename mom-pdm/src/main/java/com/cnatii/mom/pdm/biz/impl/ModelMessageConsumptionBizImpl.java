package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.ModelMessageConsumptionAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelMessageConsumptionModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelMessageConsumptionQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelMessageConsumptionViewDto;
import com.cnatii.mom.pdm.biz.ModelMessageConsumptionBiz;
import com.cnatii.mom.pdm.dao.ModelMessageConsumptionDao;
import com.cnatii.mom.pdm.entity.ModelMessageConsumption;
import com.cnatii.mom.pdm.mapper.ModelMessageConsumptionMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 款式消息消费表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-07-08
 */
@Service
public class ModelMessageConsumptionBizImpl extends ServiceImpl<ModelMessageConsumptionDao, ModelMessageConsumption> implements ModelMessageConsumptionBiz {

    private final ModelMessageConsumptionDao dao;

    @Autowired(required = false)
    public ModelMessageConsumptionBizImpl(ModelMessageConsumptionDao dao) {
        this.dao = dao;
    }


    /**
     * 新增款式消息消费表信息
     *
     * @param addModelMessageConsumptionDto 新增款式消息消费表信息
     * @return 新增款式消息消费表信息
     */
    @Override
    public Boolean add(ModelMessageConsumptionAddDto addModelMessageConsumptionDto) {
        ModelMessageConsumption info = ModelMessageConsumptionMapper.INSTANCE.addDto2Entity(addModelMessageConsumptionDto);
        if (addModelMessageConsumptionDto.getIsAutoFillSpecial() != null && addModelMessageConsumptionDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addModelMessageConsumptionDto.getIsAutoFill() != null && addModelMessageConsumptionDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setMessagePidId(StringUtils.defaultString(info.getMessagePidId()));
        info.setConsumerId(StringUtils.defaultString(info.getConsumerId()));
        info.setConsumerName(StringUtils.defaultString(info.getConsumerName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增款式消息消费表信息
     *
     * @param addModelMessageConsumptionDtoList 批量新增款式消息消费表信息
     * @return 批量新增款式消息消费表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelMessageConsumptionAddDto> addModelMessageConsumptionDtoList) {
        List<ModelMessageConsumption> infoList = ModelMessageConsumptionMapper.INSTANCE.addDtoList2Entity(addModelMessageConsumptionDtoList);
        if (addModelMessageConsumptionDtoList.get(0).getIsAutoFill() != null && addModelMessageConsumptionDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addModelMessageConsumptionDtoList.get(0).getIsAutoFillSpecial() != null && addModelMessageConsumptionDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (ModelMessageConsumption info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setMessagePidId(StringUtils.defaultString(info.getMessagePidId()));
            info.setConsumerId(StringUtils.defaultString(info.getConsumerId()));
            info.setConsumerName(StringUtils.defaultString(info.getConsumerName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新款式消息消费表信息
     *
     * @param modifyModelMessageConsumptionDto 更新款式消息消费表信息
     * @return 更新款式消息消费表信息
     */
    @Override
    public Boolean update(ModelMessageConsumptionModifyDto modifyModelMessageConsumptionDto) {
        ModelMessageConsumption info = ModelMessageConsumptionMapper.INSTANCE.modifyDto2Entity(modifyModelMessageConsumptionDto);
        if (modifyModelMessageConsumptionDto.getIsAutoFillSpecial() != null && modifyModelMessageConsumptionDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyModelMessageConsumptionDto.getIsAutoFill() != null && modifyModelMessageConsumptionDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ModelMessageConsumption> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelMessageConsumption::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除款式消息消费表信息
     *
     * @param id 款式消息消费表Id
     * @return 删除款式消息消费表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelMessageConsumption> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelMessageConsumption::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询款式消息消费表 信息
     *
     * @param queryModelMessageConsumptionDto 查询款式消息消费表dto
     * @return 款式消息消费表 信息
     */
    @Override
    public ModelMessageConsumption queryByModel(ModelMessageConsumptionQueryDto queryModelMessageConsumptionDto) {
        QueryWrapper<ModelMessageConsumption> queryWrapper = buildQueryWrapper(queryModelMessageConsumptionDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据款式消息消费表ID查询款式消息消费表信息
     *
     * @param id 款式消息消费表ID
     * @return 根据款式消息消费表ID查询款式消息消费表信息
     */
    @Override
    public ModelMessageConsumption queryById(String id) {
        QueryWrapper<ModelMessageConsumption> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelMessageConsumption::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询款式消息消费表列表（不分页）
     *
     * @param queryModelMessageConsumptionDto 查询款式消息消费表dto
     * @return 款式消息消费表列表
     */
    @Override
    public List<ModelMessageConsumption> queryList(ModelMessageConsumptionQueryDto queryModelMessageConsumptionDto) {

        // 1、查询款式消息消费表列表信息
        return dao.selectList(buildQueryWrapper(queryModelMessageConsumptionDto));
    }


    /**
     * 分页查询款式消息消费表列表
     *
     * @param queryModelMessageConsumptionDto 查询款式消息消费表dto
     * @return 款式消息消费表列表
     */
    @Override
    public PageInfo<ModelMessageConsumptionViewDto> queryModelMessageConsumptionPage(ModelMessageConsumptionQueryDto queryModelMessageConsumptionDto) {
        if (queryModelMessageConsumptionDto.getIndex() != null && queryModelMessageConsumptionDto.getSize() != null) {
            PageHelper.startPage(queryModelMessageConsumptionDto.getIndex(), queryModelMessageConsumptionDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款式消息消费表列表信息
        List<ModelMessageConsumption> infoList = dao.selectList(buildQueryWrapper(queryModelMessageConsumptionDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelMessageConsumption> srcPageInfo = new PageInfo<>(infoList);

        return ModelMessageConsumptionMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 查询我消息列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelMessageConsumptionViewDto }>
     */
    @Override
    public List<ModelMessageConsumptionViewDto> queryMyMessageList(ModelMessageConsumptionQueryDto queryDto) {
        return dao.queryMyMessageList(buildQueryMyMessageWrapper(queryDto));
    }


    /**
     * 生成查询我消息包装器
     *
     * @param queryModelMessageConsumptionDto 查询模型消息消耗dto
     * @return {@link QueryWrapper }<{@link ModelMessageConsumption }>
     */
    private QueryWrapper<ModelMessageConsumption> buildQueryMyMessageWrapper(ModelMessageConsumptionQueryDto queryModelMessageConsumptionDto) {
        QueryWrapper<ModelMessageConsumption> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("a.del_flag", BooleanEnum.NO.getCode());

        if (StrUtil.isNotBlank(queryModelMessageConsumptionDto.getConsumerId())) {
            queryWrapper.eq("a.consumer_id", queryModelMessageConsumptionDto.getConsumerId());
        }
        return queryWrapper;
    }


    /**
     * 组装查询款式消息消费表条件信息
     *
     * @param queryModelMessageConsumptionDto 查询款式消息消费表dto
     * @return 查询款式消息消费表条件
     */
    private QueryWrapper<ModelMessageConsumption> buildQueryWrapper(ModelMessageConsumptionQueryDto queryModelMessageConsumptionDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryModelMessageConsumptionDto);
    }
}
