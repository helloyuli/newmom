package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.add.EmailRecordAddDto;
import com.cnatii.mom.common.product.dto.query.EmailRecordQueryDto;
import com.cnatii.mom.common.product.dto.view.EmailRecordViewDto;
import com.cnatii.mom.product.entity.EmailRecord;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;

import java.util.List;

/**
 * <p>
 * 采购订单邮件记录表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-05-10
 */
public interface EmailRecordService {

    /**
     * 导出采购订单邮件记录
     * @param response
     */
    void export(EmailRecordQueryDto queryVo2Dto, HttpServletResponse response);

    /**
     * 最近联系人查询
     *
     * @param queryEmailRecordDto
     * @return
     */
    PageInfo<EmailRecordViewDto> queryRecentContacts(EmailRecordQueryDto queryEmailRecordDto);

    /**
     * 采购订单邮件记录表 不分页
     * @param queryEmailRecordDto
     * @return
     */
    List<EmailRecord> queryList(EmailRecordQueryDto queryEmailRecordDto);


    /**
     * 发送电子邮件确认
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/05/16 18:50:55
     */
    Boolean sendingEmailConfirm(EmailRecordAddDto addDto);
}
