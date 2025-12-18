package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.EmailRecord;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.EmailRecordAddDto;
import com.cnatii.mom.common.product.dto.modify.EmailRecordModifyDto;
import com.cnatii.mom.common.product.dto.query.EmailRecordQueryDto;
import com.cnatii.mom.common.product.dto.view.EmailRecordViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 采购订单邮件记录表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-05-10
 */
public interface EmailRecordBiz extends IService<EmailRecord> {

    /**
     * 新增采购订单邮件记录表信息
     *
     * @param addEmailRecordDto 新增采购订单邮件记录表信息
     * @return 新增采购订单邮件记录表信息
     */
    Boolean add(EmailRecordAddDto addEmailRecordDto);


    /**
     * 批量新增采购订单邮件记录表信息
     *
     * @param addEmailRecordDtoList 批量新增采购订单邮件记录表信息
     * @return 批量新增采购订单邮件记录表信息
     */
    Boolean batchAdd(List<EmailRecordAddDto> addEmailRecordDtoList);


    /**
     * 更新采购订单邮件记录表信息
     *
     * @param modifyEmailRecordDto 更新采购订单邮件记录表信息
     * @return 更新采购订单邮件记录表信息
     */
    Boolean update(EmailRecordModifyDto modifyEmailRecordDto);


    /**
     * 删除采购订单邮件记录表信息
     *
     * @param id 采购订单邮件记录表Id
     * @return 删除采购订单邮件记录表信息
     */
    Boolean delete(String id);


    /**
     * 根据采购订单邮件记录表ID查询采购订单邮件记录表信息
     *
     * @param id 采购订单邮件记录表ID
     * @return 根据采购订单邮件记录表ID查询采购订单邮件记录表信息
     */
    EmailRecord queryById(String id);


    /**
     * 根据条件查询采购订单邮件记录表 信息
     *
     * @param queryEmailRecordDto 查询采购订单邮件记录表dto
     * @return 采购订单邮件记录表 信息
     */
    EmailRecord queryByModel(EmailRecordQueryDto queryEmailRecordDto);


    /**
     * 查询采购订单邮件记录表列表（不分页）
     *
     * @param queryEmailRecordDto 查询采购订单邮件记录表dto
     * @return 采购订单邮件记录表列表
     */
    List<EmailRecord> queryList(EmailRecordQueryDto queryEmailRecordDto);


    /**
     * 分页查询采购订单邮件记录表列表
     *
     * @param queryEmailRecordDto 查询采购订单邮件记录表dto
     * @return 采购订单邮件记录表列表
     */
    PageInfo<EmailRecordViewDto> queryEmailRecordPage(EmailRecordQueryDto queryEmailRecordDto);

}
