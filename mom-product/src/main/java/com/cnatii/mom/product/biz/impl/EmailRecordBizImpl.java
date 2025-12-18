package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.EmailRecordAddDto;
import com.cnatii.mom.common.product.dto.modify.EmailRecordModifyDto;
import com.cnatii.mom.common.product.dto.query.EmailRecordQueryDto;
import com.cnatii.mom.common.product.dto.view.EmailRecordViewDto;
import com.cnatii.mom.product.biz.EmailRecordBiz;
import com.cnatii.mom.product.dao.EmailRecordDao;
import com.cnatii.mom.product.entity.EmailRecord;
import com.cnatii.mom.product.mapper.EmailRecordMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 采购订单邮件记录表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-05-10
 */
@Service
public class EmailRecordBizImpl extends ServiceImpl<EmailRecordDao, EmailRecord> implements EmailRecordBiz {

    private final EmailRecordDao dao;

    @Autowired(required = false)
    public EmailRecordBizImpl(EmailRecordDao dao) {
        this.dao = dao;
    }


    /**
     * 新增采购订单邮件记录表信息
     *
     * @param addEmailRecordDto 新增采购订单邮件记录表信息
     * @return 新增采购订单邮件记录表信息
     */
    @Override
    public Boolean add(EmailRecordAddDto addEmailRecordDto) {
        EmailRecord info = EmailRecordMapper.INSTANCE.addDto2Entity(addEmailRecordDto);
        if (addEmailRecordDto.getIsAutoFillSpecial() != null && addEmailRecordDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addEmailRecordDto.getIsAutoFill() != null && addEmailRecordDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setRecipientName(StringUtils.defaultString(info.getRecipientName()));
        info.setEmail(StringUtils.defaultString(info.getEmail()));
        info.setCcRecipientName(StringUtils.defaultString(info.getCcRecipientName()));
        info.setCcEmail(StringUtils.defaultString(info.getCcEmail()));
        info.setCustomer(StringUtils.defaultString(info.getCustomer()));
        info.setSender(StringUtils.defaultString(info.getSender()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增采购订单邮件记录表信息
     *
     * @param addEmailRecordDtoList 批量新增采购订单邮件记录表信息
     * @return 批量新增采购订单邮件记录表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<EmailRecordAddDto> addEmailRecordDtoList) {
        List<EmailRecord> infoList = EmailRecordMapper.INSTANCE.addDtoList2Entity(addEmailRecordDtoList);
        if (addEmailRecordDtoList.get(0).getIsAutoFill() != null && addEmailRecordDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        for (EmailRecord info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setRecipientName(StringUtils.defaultString(info.getRecipientName()));
            info.setEmail(StringUtils.defaultString(info.getEmail()));
            info.setCcRecipientName(StringUtils.defaultString(info.getCcRecipientName()));
            info.setCcEmail(StringUtils.defaultString(info.getCcEmail()));
            info.setCustomer(StringUtils.defaultString(info.getCustomer()));
            info.setSender(StringUtils.defaultString(info.getSender()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新采购订单邮件记录表信息
     *
     * @param modifyEmailRecordDto 更新采购订单邮件记录表信息
     * @return 更新采购订单邮件记录表信息
     */
    @Override
    public Boolean update(EmailRecordModifyDto modifyEmailRecordDto) {
        EmailRecord info = EmailRecordMapper.INSTANCE.modifyDto2Entity(modifyEmailRecordDto);
        if (modifyEmailRecordDto.getIsAutoFillSpecial() != null && modifyEmailRecordDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyEmailRecordDto.getIsAutoFill() != null && modifyEmailRecordDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<EmailRecord> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(EmailRecord::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除采购订单邮件记录表信息
     *
     * @param id 采购订单邮件记录表Id
     * @return 删除采购订单邮件记录表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<EmailRecord> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(EmailRecord::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询采购订单邮件记录表 信息
     *
     * @param queryEmailRecordDto 查询采购订单邮件记录表dto
     * @return 采购订单邮件记录表 信息
     */
    @Override
    public EmailRecord queryByModel(EmailRecordQueryDto queryEmailRecordDto) {
        QueryWrapper<EmailRecord> queryWrapper = buildQueryWrapper(queryEmailRecordDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据采购订单邮件记录表ID查询采购订单邮件记录表信息
     *
     * @param id 采购订单邮件记录表ID
     * @return 根据采购订单邮件记录表ID查询采购订单邮件记录表信息
     */
    @Override
    public EmailRecord queryById(String id) {
        QueryWrapper<EmailRecord> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(EmailRecord::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询采购订单邮件记录表列表（不分页）
     *
     * @param queryEmailRecordDto 查询采购订单邮件记录表dto
     * @return 采购订单邮件记录表列表
     */
    @Override
    public List<EmailRecord> queryList(EmailRecordQueryDto queryEmailRecordDto) {

        // 1、查询采购订单邮件记录表列表信息
        return dao.selectList(buildQueryWrapper(queryEmailRecordDto));
    }


    /**
     * 分页查询采购订单邮件记录表列表
     *
     * @param queryEmailRecordDto 查询采购订单邮件记录表dto
     * @return 采购订单邮件记录表列表
     */
    @Override
    public PageInfo<EmailRecordViewDto> queryEmailRecordPage(EmailRecordQueryDto queryEmailRecordDto) {
        if (queryEmailRecordDto.getIndex() != null && queryEmailRecordDto.getSize() != null) {
            PageHelper.startPage(queryEmailRecordDto.getIndex(), queryEmailRecordDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询采购订单邮件记录表列表信息
        List<EmailRecord> infoList = dao.selectList(buildQueryWrapper(queryEmailRecordDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<EmailRecord> srcPageInfo = new PageInfo<>(infoList);

        return EmailRecordMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询采购订单邮件记录表条件信息
     *
     * @param queryEmailRecordDto 查询采购订单邮件记录表dto
     * @return 查询采购订单邮件记录表条件
     */
    private QueryWrapper<EmailRecord> buildQueryWrapper(EmailRecordQueryDto queryEmailRecordDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryEmailRecordDto);
    }
}
