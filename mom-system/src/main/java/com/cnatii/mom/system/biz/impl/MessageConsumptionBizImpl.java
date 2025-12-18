package com.cnatii.mom.system.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.system.dto.add.MessageConsumptionAddDto;
import com.cnatii.mom.common.system.dto.modify.MessageConsumptionModifyDto;
import com.cnatii.mom.common.system.dto.query.MessageConsumptionQueryDto;
import com.cnatii.mom.common.system.dto.view.MessageConsumptionViewDto;
import com.cnatii.mom.system.biz.MessageConsumptionBiz;
import com.cnatii.mom.system.dao.MessageConsumptionDao;
import com.cnatii.mom.system.entity.MessageConsumption;
import com.cnatii.mom.system.mapper.MessageConsumptionMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import cn.hutool.core.collection.CollUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 消息消费表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-07-03
 */
@Service
public class MessageConsumptionBizImpl extends ServiceImpl<MessageConsumptionDao, MessageConsumption> implements MessageConsumptionBiz {

    private final MessageConsumptionDao dao;

    @Autowired(required = false)
    public MessageConsumptionBizImpl(MessageConsumptionDao dao) {
        this.dao = dao;
    }


    /**
     * 新增消息消费表信息
     *
     * @param addMessageConsumptionDto 新增消息消费表信息
     * @return 新增消息消费表信息
     */
    @Override
    public Boolean add(MessageConsumptionAddDto addMessageConsumptionDto) {
        MessageConsumption info = MessageConsumptionMapper.INSTANCE.addDto2Entity(addMessageConsumptionDto);
        if (addMessageConsumptionDto.getIsAutoFillSpecial() != null && addMessageConsumptionDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addMessageConsumptionDto.getIsAutoFill() != null && addMessageConsumptionDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setMessageId(StringUtils.defaultString(info.getMessageId()));
        info.setConsumerId(StringUtils.defaultString(info.getConsumerId()));
        info.setConsumerName(StringUtils.defaultString(info.getConsumerName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增消息消费表信息
     *
     * @param addMessageConsumptionDtoList 批量新增消息消费表信息
     * @return 批量新增消息消费表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<MessageConsumptionAddDto> addMessageConsumptionDtoList) {
        List<MessageConsumption> infoList = MessageConsumptionMapper.INSTANCE.addDtoList2Entity(addMessageConsumptionDtoList);
        if (addMessageConsumptionDtoList.get(0).getIsAutoFill() != null && addMessageConsumptionDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addMessageConsumptionDtoList.get(0).getIsAutoFillSpecial() != null && addMessageConsumptionDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (MessageConsumption info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setMessageId(StringUtils.defaultString(info.getMessageId()));
            info.setConsumerId(StringUtils.defaultString(info.getConsumerId()));
            info.setConsumerName(StringUtils.defaultString(info.getConsumerName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新消息消费表信息
     *
     * @param modifyMessageConsumptionDto 更新消息消费表信息
     * @return 更新消息消费表信息
     */
    @Override
    public Boolean update(MessageConsumptionModifyDto modifyMessageConsumptionDto) {
        MessageConsumption info = MessageConsumptionMapper.INSTANCE.modifyDto2Entity(modifyMessageConsumptionDto);
        if (modifyMessageConsumptionDto.getIsAutoFillSpecial() != null && modifyMessageConsumptionDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyMessageConsumptionDto.getIsAutoFill() != null && modifyMessageConsumptionDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<MessageConsumption> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(MessageConsumption::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除消息消费表信息
     *
     * @param id 消息消费表Id
     * @return 删除消息消费表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<MessageConsumption> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MessageConsumption::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询消息消费表 信息
     *
     * @param queryMessageConsumptionDto 查询消息消费表dto
     * @return 消息消费表 信息
     */
    @Override
    public MessageConsumption queryByModel(MessageConsumptionQueryDto queryMessageConsumptionDto) {
        QueryWrapper<MessageConsumption> queryWrapper = buildQueryWrapper(queryMessageConsumptionDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据消息消费表ID查询消息消费表信息
     *
     * @param id 消息消费表ID
     * @return 根据消息消费表ID查询消息消费表信息
     */
    @Override
    public MessageConsumption queryById(String id) {
        QueryWrapper<MessageConsumption> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MessageConsumption::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询消息消费表列表（不分页）
     *
     * @param queryMessageConsumptionDto 查询消息消费表dto
     * @return 消息消费表列表
     */
    @Override
    public List<MessageConsumption> queryList(MessageConsumptionQueryDto queryMessageConsumptionDto) {

        // 1、查询消息消费表列表信息
        return dao.selectList(buildQueryWrapper(queryMessageConsumptionDto));
    }


    /**
     * 分页查询消息消费表列表
     *
     * @param queryMessageConsumptionDto 查询消息消费表dto
     * @return 消息消费表列表
     */
    @Override
    public PageInfo<MessageConsumptionViewDto> queryMessageConsumptionPage(MessageConsumptionQueryDto queryMessageConsumptionDto) {
        if (queryMessageConsumptionDto.getIndex() != null && queryMessageConsumptionDto.getSize() != null) {
            PageHelper.startPage(queryMessageConsumptionDto.getIndex(), queryMessageConsumptionDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询消息消费表列表信息
        List<MessageConsumption> infoList = dao.selectList(buildQueryWrapper(queryMessageConsumptionDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<MessageConsumption> srcPageInfo = new PageInfo<>(infoList);

        return MessageConsumptionMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 查询我消息列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link MessageConsumptionViewDto }>
     */
    @Override
    public List<MessageConsumptionViewDto> queryMyMessageList(MessageConsumptionQueryDto queryDto) {
        return dao.queryMyMessageList(buildQueryMyMessageWrapper(queryDto));
    }

    /**
     * 分页查询我消息列表
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link MessageConsumptionViewDto }>
     */
    @Override
    public PageInfo<MessageConsumptionViewDto> queryMyMessagePage(MessageConsumptionQueryDto queryDto) {
        if (queryDto.getIndex() != null && queryDto.getSize() != null) {
            PageHelper.startPage(queryDto.getIndex(), queryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询消息消费表列表信息
        List<MessageConsumptionViewDto> infoList = dao.queryMyMessageList(buildQueryMyMessageWrapper(queryDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        return new PageInfo<>(infoList);
    }

    /**
     * 生成查询我消息包装器
     *
     * @param queryDto 查询dto
     * @return {@link QueryWrapper }<{@link MessageConsumption }>
     */
    private QueryWrapper<MessageConsumption> buildQueryMyMessageWrapper(MessageConsumptionQueryDto queryDto) {
        QueryWrapper<MessageConsumption> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("a.del_flag", BooleanEnum.NO.getCode());

        if (StrUtil.isNotBlank(queryDto.getConsumerId())) {
            queryWrapper.eq("a.consumer_id", queryDto.getConsumerId());
        }
        if (CollUtil.isNotEmpty(queryDto.getIdList())) {
            queryWrapper.in("a.id", queryDto.getIdList());
        }
        if (StrUtil.isNotBlank(queryDto.getId())) {
            queryWrapper.eq("a.id", queryDto.getId());
        }
        if (StrUtil.isNotBlank(queryDto.getLikeTopic())) {
            queryWrapper.like("b.topic", queryDto.getLikeTopic());
        }
        if (queryDto.getMsgType() != null) {
            queryWrapper.eq("b.msg_type", queryDto.getMsgType());
        }
        if (queryDto.getStatus() != null) {
            queryWrapper.eq("a.status", queryDto.getStatus());
        }
        if (StrUtil.isNotBlank(queryDto.getMessageId())) {
            queryWrapper.eq("a.message_id", queryDto.getMessageId());
        }

        // 创建时间条件
        if (queryDto.getStartCreateTime() != null) {
            queryWrapper.ge("a.create_time", queryDto.getStartCreateTime());
        }
        if (queryDto.getEndCreateTime() != null) {
            queryWrapper.le("a.create_time", queryDto.getEndCreateTime());
        }

        if (StrUtil.isBlank(queryDto.getSortColumn())) {
            queryWrapper.orderByDesc("create_time");
        } else {
            List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryDto.getSortColumn());
            if (CollUtil.isNotEmpty(commonSortDtoList)) {
                for (CommonSortDto sortDto : commonSortDtoList) {
                    queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                }
            }
        }
        return queryWrapper;
    }

    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<MessageConsumption> buildQueryWrapper(MessageConsumptionQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }
}
