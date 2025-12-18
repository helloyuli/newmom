package com.cnatii.mom.system.remote;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cnatii.mom.common.enums.system.Channel;
import com.cnatii.mom.common.system.dto.add.EmailMessageParameter;
import com.cnatii.mom.common.system.dto.add.MessageAddDto;
import com.cnatii.mom.common.system.dto.query.MessageQueryDto;
import com.cnatii.mom.common.system.dto.view.MessageViewDto;
import com.cnatii.mom.system.biz.MessageBiz;
import com.cnatii.mom.system.biz.MessageConsumptionBiz;
import com.cnatii.mom.system.entity.Message;
import com.cnatii.mom.system.entity.MessageConsumption;
import com.cnatii.mom.system.service.MessageService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 消息预警远程调用方法
 *
 * @author WangY
 * @date 2024/06/27
 */
@RestController
@RequestMapping("/remote/systemMessage")
@Slf4j
public class MessageRemote {

    @Resource
    private MessageBiz messageBiz;

    @Resource
    private MessageConsumptionBiz messageConsumptionBiz;

    @Resource
    private MessageService service;

    /**
     * 新增警告通知
     *
     * @param addDto 添加dto
     */
    @PostMapping("/warningNotice")
    public void warningNotice(@RequestBody MessageAddDto addDto){
        addDto.getChannelList().add(Channel.STATION_MAIL.getCode());
        service.addMessage(addDto);
    }


    /**
     * 新增消息
     *
     * @param addDto 添加dto
     */
    @PostMapping("/addMessage")
    public void addMessage(@RequestBody MessageAddDto addDto){
        service.addMessage(addDto);
    }


    /**
     * 批量添加消息
     *
     * @param addDto 添加dto
     */
    @PostMapping("/batchAddMessage")
    void batchAddMessage(@RequestBody List<MessageAddDto> addDto){
        for (MessageAddDto messageAddDto : addDto) {
            service.addMessage(messageAddDto);
        }
    }


    /**
     * 查询消息列表 dto
     *
     * @param queryDto 查询dto
     */
    @PostMapping("/queryList")
    public List<MessageViewDto> queryList(@RequestBody MessageQueryDto queryDto){
        return service.queryList(queryDto);
    }

    /**
     * 删除消息状态 dto
     *
     * @param messageViewDtoList 查询dto
     */
    @PostMapping("/deleteMessage")
    public Boolean deleteMessage(@RequestBody List<MessageViewDto> messageViewDtoList){
        List<String> idList = messageViewDtoList.stream().map(MessageViewDto::getId).distinct().toList();
        UpdateWrapper<Message> wrapper = new UpdateWrapper<>();
        wrapper.in("id", idList);
        wrapper.set("del_flag", 1);
        messageBiz.update(wrapper);

        UpdateWrapper<MessageConsumption> messageConsumptionUpdateWrapper = new UpdateWrapper<>();
        messageConsumptionUpdateWrapper.in("message_id", idList);
        messageConsumptionUpdateWrapper.set("del_flag", 1);
        messageConsumptionBiz.update(messageConsumptionUpdateWrapper);

        return true;
    }

    /**
     * 电子邮件确认
     *
     * @param emailMessageParameter 邮件发送信息
     * @author lifuhao
     * @date 2024/11/27 10:59:26
     */
    @PostMapping("/emailConfirm")
    public void emailConfirm(@RequestBody EmailMessageParameter emailMessageParameter){
        service.emailConfirm(emailMessageParameter);
    }


}
