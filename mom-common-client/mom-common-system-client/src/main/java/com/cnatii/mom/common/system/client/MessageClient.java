package com.cnatii.mom.common.system.client;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.system.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.system.client.fallback.MessageClientFallback;
import com.cnatii.mom.common.system.dto.add.EmailMessageParameter;
import com.cnatii.mom.common.system.dto.add.MessageAddDto;
import com.cnatii.mom.common.system.dto.query.MessageQueryDto;
import com.cnatii.mom.common.system.dto.view.MessageViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

import java.util.List;

/**
 * <p>
 * 消息通知表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-06-26
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.system.name}", path = "/remote/systemMessage", contextId = "MessageClient", fallback = MessageClientFallback.class)
public interface MessageClient {

    /**
     * 添加告警通知
     *
     * @param addDto 添加dto
     */
    @PostMapping("/warningNotice")
    void warningNotice(@RequestBody MessageAddDto addDto);


    /**
     * 新增消息
     *
     * @param addDto 添加dto
     */
    @PostMapping("/addMessage")
    void addMessage(@RequestBody MessageAddDto addDto);

    /**
     * 批量添加消息
     *
     * @param addDto 添加dto
     */
    @PostMapping("/batchAddMessage")
    void batchAddMessage(@RequestBody List<MessageAddDto> addDto);

    /**
     * 批量添加消息
     *
     * @param addDto 添加dto
     */
    @PostMapping("/batchAddMessage")
    void batchAddMessage(@RequestHeader(GlobalConstants.JOB_TENANT_ID) String jobTenantId, @RequestBody List<MessageAddDto> addDto);


    /**
     * 查询消息列表 dto
     *
     * @param queryDto 查询dto
     */
    @PostMapping("/queryList")
    List<MessageViewDto> queryList(@RequestBody MessageQueryDto queryDto);

    /**
     * 修改消息状态 dto
     *
     * @param messageViewDtoList 查询dto
     */
    @PostMapping("/deleteMessage")
    Boolean deleteMessage(@RequestBody List<MessageViewDto> messageViewDtoList);

    /**
     * 电子邮件确认
     *
     * @param emailMessageParameter 邮件信息列表
     * @author lifuhao
     * @date 2024/11/27 10:59:26
     */
    @PostMapping("/emailConfirm")
    void emailConfirm(@RequestBody EmailMessageParameter emailMessageParameter);


}
