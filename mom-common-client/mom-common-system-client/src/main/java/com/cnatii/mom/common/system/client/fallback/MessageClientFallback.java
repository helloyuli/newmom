package com.cnatii.mom.common.system.client.fallback;

import com.cnatii.mom.common.system.client.MessageClient;
import com.cnatii.mom.common.system.dto.add.EmailMessageParameter;
import com.cnatii.mom.common.system.dto.add.MessageAddDto;
import com.cnatii.mom.common.system.dto.query.MessageQueryDto;
import com.cnatii.mom.common.system.dto.view.MessageViewDto;
import org.springframework.stereotype.Component;

import java.util.List;


/**
 * <p>
 * 消息通知表
 * </p>
 *
 * @author WangY
 * @since 2024-06-26
 */
@Component
public class MessageClientFallback implements MessageClient {

    /**
     * 添加告警通知
     *
     * @param addDto 添加dto
     */
    @Override
    public void warningNotice(MessageAddDto addDto) {
        throw new RuntimeException();
    }

    /**
     * 新增消息
     *
     * @param addDto 添加dto
     */
    @Override
    public void addMessage(MessageAddDto addDto) {
        throw new RuntimeException();
    }

    /**
     * 批量添加消息
     *
     * @param addDto 添加dto
     */
    @Override
    public void batchAddMessage(List<MessageAddDto> addDto) {
        throw new RuntimeException();
    }

    @Override
    public void batchAddMessage(String jobTenantId, List<MessageAddDto> addDto) {
        throw new RuntimeException();
    }

    @Override
    public List<MessageViewDto> queryList(MessageQueryDto queryDto) {
        return List.of();
    }

    @Override
    public Boolean deleteMessage(List<MessageViewDto> messageViewDtoList) {
        throw new RuntimeException();
    }

    @Override
    public void emailConfirm(EmailMessageParameter emailMessageParameter) {
        throw new RuntimeException();
    }
}
