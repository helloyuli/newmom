package com.cnatii.mom.product.service;


import java.util.List;

/**
 * 消息推送服务
 *
 */
public interface MessagePushServce {

    void pushMessage(String content, List<String> roleList, String topic, List<String> userIdList, List<Integer> channelList);

}
