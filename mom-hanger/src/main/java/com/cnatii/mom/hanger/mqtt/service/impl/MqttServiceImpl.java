package com.cnatii.mom.hanger.mqtt.service.impl;

import com.cnatii.mom.hanger.mqtt.config.MqttFactory;
import com.cnatii.mom.hanger.mqtt.service.MqttService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.eclipse.paho.client.mqttv3.*;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;

/**
 * MQTT消息服务
 *
 * @author csy
 * @version 1.0.0
 * @date 2023/9/8 16:15
 */
@Slf4j
@Service
public class MqttServiceImpl implements MqttService {

    /**
     * 发布消息到指定的MQTT主题。
     *
     * @param topic   MQTT主题
     * @param message 要发布的消息,可以为 null。
     */
    public Boolean publishMessage(String topic, String message) {
        log.info("发送MQTT消息MqttServiceImpl#publishMessage#topic:{},message:{}", topic, message);

        try {
            // 实例化客户端
            MqttClient client = MqttFactory.getInstance();

            // 创建一个MQTT消息对象,并将消息内容的字节数组传入
            MqttMessage mqttMessage = new MqttMessage(message.getBytes());

            // 指明编码方式,否则会出现订阅端中文乱码的情况
            mqttMessage.setPayload(message.getBytes(StandardCharsets.UTF_8));

            // 主题的目的地，用于发布/订阅信息
            MqttTopic mqttTopic = client.getTopic(topic);

            // 提供一种机制来跟踪消息的传递进度,用于在以非阻塞方式（在后台运行）执行发布是跟踪消息的传递进度
            // 将指定消息发布到主题，但不等待消息传递完成，返回的token可用于跟踪消息的传递状态
            // 一旦此方法干净地返回，消息就已被客户端接受发布，当连接可用，将在后台完成消息传递。
            MqttDeliveryToken token = mqttTopic.publish(mqttMessage);
            token.waitForCompletion();
        } catch (MqttException ex) {
            log.info("发送MQTT消息MqttServiceImpl#publishMessage异常:{}", ex.getMessage());
            return Boolean.FALSE;
        }

        return Boolean.TRUE;
    }

    /**
     * 该方法用于订阅指定的主题,并将消息监听器设置为监听器。
     *
     * @param topic    需要订阅的主题
     * @param listener 消息的监听器,当收到消息时,会调用该监听器的onMessage方法
     * @throws MqttException 如果订阅失败,会抛出该异常
     */
    public Boolean subscribeToTopic(String topic, IMqttMessageListener listener) {
        log.info("订阅MQTT消息MqttServiceImpl#subscribeToTopic:{}", topic);

        try {
            // 获取客户端实例
            MqttClient client = MqttFactory.getInstance();

            client.subscribe(topic, listener);
        } catch (MqttException ex) {
            log.info("订阅MQTT消息MqttServiceImpl#subscribeToTopic异常:{}", ex.getMessage());
            return Boolean.FALSE;
        }

        return Boolean.TRUE;
    }
}
