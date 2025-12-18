package com.cnatii.mom.system.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.system.dto.add.MessageAddDto;
import com.cnatii.mom.common.system.dto.modify.MessageModifyDto;
import com.cnatii.mom.common.system.dto.query.MessageQueryDto;
import com.cnatii.mom.common.system.dto.view.MessageViewDto;
import com.cnatii.mom.system.biz.MessageBiz;
import com.cnatii.mom.system.dao.MessageDao;
import com.cnatii.mom.system.entity.Message;
import com.cnatii.mom.system.mapper.MessageMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 消息通知表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-06-26
 */
@Service
public class MessageBizImpl extends ServiceImpl<MessageDao, Message> implements MessageBiz {

    private final MessageDao dao;

    @Autowired(required = false)
    public MessageBizImpl(MessageDao dao) {
        this.dao = dao;
    }


    /**
     * 新增消息通知表信息
     *
     * @param addMessageDto 新增消息通知表信息
     * @return 新增消息通知表信息
     */
    @Override
    public Message add(MessageAddDto addMessageDto) {
        Message info = MessageMapper.INSTANCE.addDto2Entity(addMessageDto);
        if (addMessageDto.getIsAutoFillSpecial() != null && addMessageDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addMessageDto.getIsAutoFill() != null && addMessageDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setTopic(StringUtils.defaultString(info.getTopic()));
        info.setSelectParams(StringUtils.defaultString(info.getSelectParams()));
        info.setContent(StringUtils.defaultString(info.getContent()));
        if (StringUtils.isNotBlank(info.getContent()) && info.getContent().length() > 500) {
            info.setContent(info.getContent().substring(0, 500));
        }

        if (dao.insert(info) > 0) {
            return info;
        }
        return null;
    }


    /**
     * 批量新增消息通知表信息
     *
     * @param addMessageDtoList 批量新增消息通知表信息
     * @return 批量新增消息通知表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<MessageAddDto> addMessageDtoList) {
        List<Message> infoList = MessageMapper.INSTANCE.addDtoList2Entity(addMessageDtoList);
        if (addMessageDtoList.get(0).getIsAutoFill() != null && addMessageDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addMessageDtoList.get(0).getIsAutoFillSpecial() != null && addMessageDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (Message info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setTopic(StringUtils.defaultString(info.getTopic()));
            info.setSelectParams(StringUtils.defaultString(info.getSelectParams()));
            info.setContent(StringUtils.defaultString(info.getContent()));
            if (StringUtils.isNotBlank(info.getContent()) && info.getContent().length() > 500) {
                info.setContent(info.getContent().substring(0, 500));
            }

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新消息通知表信息
     *
     * @param modifyMessageDto 更新消息通知表信息
     * @return 更新消息通知表信息
     */
    @Override
    public Boolean update(MessageModifyDto modifyMessageDto) {
        Message info = MessageMapper.INSTANCE.modifyDto2Entity(modifyMessageDto);
        if (modifyMessageDto.getIsAutoFillSpecial() != null && modifyMessageDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyMessageDto.getIsAutoFill() != null && modifyMessageDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<Message> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(Message::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除消息通知表信息
     *
     * @param id 消息通知表Id
     * @return 删除消息通知表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<Message> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Message::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询消息通知表 信息
     *
     * @param queryMessageDto 查询消息通知表dto
     * @return 消息通知表 信息
     */
    @Override
    public Message queryByModel(MessageQueryDto queryMessageDto) {
        QueryWrapper<Message> queryWrapper = buildQueryWrapper(queryMessageDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据消息通知表ID查询消息通知表信息
     *
     * @param id 消息通知表ID
     * @return 根据消息通知表ID查询消息通知表信息
     */
    @Override
    public Message queryById(String id) {
        QueryWrapper<Message> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Message::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询消息通知表列表（不分页）
     *
     * @param queryMessageDto 查询消息通知表dto
     * @return 消息通知表列表
     */
    @Override
    public List<Message> queryList(MessageQueryDto queryMessageDto) {

        // 1、查询消息通知表列表信息
        return dao.selectList(buildQueryWrapper(queryMessageDto));
    }


    /**
     * 分页查询消息通知表列表
     *
     * @param queryMessageDto 查询消息通知表dto
     * @return 消息通知表列表
     */
    @Override
    public PageInfo<MessageViewDto> queryMessagePage(MessageQueryDto queryMessageDto) {
        if (queryMessageDto.getIndex() != null && queryMessageDto.getSize() != null) {
            PageHelper.startPage(queryMessageDto.getIndex(), queryMessageDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询消息通知表列表信息
        List<Message> infoList = dao.selectList(buildQueryWrapper(queryMessageDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<Message> srcPageInfo = new PageInfo<>(infoList);

        return MessageMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<Message> buildQueryWrapper(MessageQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
