package com.cnatii.mom.hanger.mqtt.config;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;


/**
 * MQTT配置
 *
 * @author csy
 * @version 1.0.0
 * @date 2023/9/8 16:14
 */
@Data
@Configuration
public class MqttConfig {
    /**
     * MQTT代理服务器的连接URI
     */
    @Value("${mqtt.broker}")
    private String mqttBroker;

    /**
     * MQTT客户端ID,应保证在同一MQTT服务器上唯一
     */
    @Value("${mqtt.clientId}")
    private String mqttClientId;

    /**
     * MQTT代理服务器的用户名
     */
    @Value("${mqtt.username}")
    private String username;

    /**
     * MQTT代理服务器的密码
     */
    @Value("${mqtt.password}")
    private String password;

    /**
     * MQTT链接是否启用清理会话。
     * <p>
     * true:表示客户端与服务器断开连接后，会话信息将被清除，
     * false 表示信息将会保留，以便客户端重新连接
     */
    @Value("${mqtt.cleanSession}")
    private Boolean cleanSession;

    /**
     * MQTT设置的心跳时间,即每隔多久时间（秒）客户端需要向服务端发送一个PINGREQ报文
     */
    @Value("${mqtt.keepAlive}")
    private Integer keepAlive;

    /**
     * MQTT连接超时设置，指的是客户端连接到服务器时，等待CONNACK报文回应的最大时间间隔。
     */
    @Value("${mqtt.timeout}")
    private Integer timeout;

    /**
     * 初始化的客户端id
     */
    private String newClientId;

    /**
     * 获取新的客户端ID
     *
     * @return
     */
    public String getClientId() {
        newClientId = mqttClientId + System.currentTimeMillis();
        return newClientId;
    }
}

