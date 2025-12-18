package com.cnatii.mom.hanger.mqtt.service;

import org.eclipse.paho.client.mqttv3.IMqttMessageListener;

/**
 * <p>
 * mqtt 服务类
 * </p>
 *
 * @author csy
 * @since 2023-10-23
 */
public interface MqttService {
    /**
     * 消息发布
     *
     * @param topic   订阅主题
     * @param message 发送消息内容
     */
    Boolean publishMessage(String topic, String message);

    /**
     * 订阅主题
     *
     * @param topic    订阅主题
     * @param listener 监听
     */
    Boolean subscribeToTopic(String topic, IMqttMessageListener listener);
}
