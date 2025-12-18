package com.cnatii.mom.hanger.mqtt.config;

import lombok.extern.slf4j.Slf4j;
import org.eclipse.paho.client.mqttv3.IMqttAsyncClient;
import org.eclipse.paho.client.mqttv3.IMqttDeliveryToken;
import org.eclipse.paho.client.mqttv3.MqttCallback;
import org.eclipse.paho.client.mqttv3.MqttMessage;
import org.springframework.context.annotation.Configuration;

/**
 * Mqtt 回调
 *
 * @author csy
 * @version 1.0
 * @since 2023/4/27 22:11
 **/
@Slf4j
@Configuration
public class MqttCallBack implements MqttCallback {

    /**
     * 与服务器断开的回调
     */
    @Override
    public void connectionLost(Throwable throwable) {
        log.info("[MQTT]断开了与服务端的连接。考虑是否服务端掉线/回调参数解析报错/无默认sub");

        // 执行自动重连
        MqttFactory.reconnect();
    }

    /**
     * 消息到达的回调
     *
     * @param topic       话题
     * @param mqttMessage 消息内容
     */
    @Override
    public void messageArrived(String topic, MqttMessage mqttMessage) throws Exception {
        String msg = new String(mqttMessage.getPayload());

        log.info("[MQTT]已获取返回数据，当前数据为：{}", msg);
    }

    /**
     * 消息发布成功的回调
     *
     * @param token token
     */
    @Override
    public void deliveryComplete(IMqttDeliveryToken token) {
        IMqttAsyncClient client = token.getClient();

        log.info("[MQTT]{}：消息发布成功！", client.getClientId());
    }
}