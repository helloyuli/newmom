package com.cnatii.mom.hanger.mqtt.config;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.persist.MemoryPersistence;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

/**
 * MQTT工厂类
 *
 * @author csy
 * @version 1.0.0
 * @date 2023/9/8 16:14
 */
@Slf4j
@Component
public class MqttFactory {
    @Autowired
    private MqttConfig config;

    private static MqttFactory factory;

    private static MqttClient client;

    /**
     * 初始化变量
     */
    @PostConstruct
    public void init() {
        factory = this;
        factory.config = this.config;
    }

    /**
     * 清空客户端实例
     * 当mqtt断开连接时,需清空clientId,再执行断线重连
     */
    public static void clear() {
        client = null;
    }

    /**
     * 获取客户端实例
     * 单例模式：存在即返回，不存在则初始化
     *
     * @return client
     * @throws MqttException 此处刻意抛出异常，否则无法执行断线重连
     */
    public static MqttClient getInstance() throws MqttException {
        if (client == null) {
            connect();
        }
        return client;
    }

    /**
     * 断线重连方法
     */
    public static void reconnect() {
        int count = 0;
        while (true) {
            clear();
            ++ count;

            try {
                log.info("----------------[MQTT]即将执行自动重连----------------");
                getInstance();
                log.info("----------------[MQTT]自动重连成功----------------");
                break;
            } catch (MqttException e) {
                log.error("----------------[MQTT]自动重连失败，当前为第 {} 次尝试----------------", count);
                try {
                    TimeUnit.SECONDS.sleep(5);
                } catch (InterruptedException ex) {
                    log.error("----------------[MQTT]自动重连，休眠失败！----------------", e);
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    /**
     * 客户端连接服务端
     *
     * @throws MqttException 此处刻意抛出异常，否则无法执行断线重连
     */
    private static void connect() throws MqttException {
        // 创建MQTT客户端对象
        client = new MqttClient(factory.config.getMqttBroker(), factory.config.getClientId(), new MemoryPersistence());

        // 连接设置
        MqttConnectOptions options = new MqttConnectOptions();

        // 是否清空session,设置false表示服务器会保留客户端的连接记录,客户端重连之后能获取到服务器在客户端断开连接期间推送的消息
        // 设置为true表示每次连接服务器都是以新的身份
        options.setCleanSession(factory.config.getCleanSession());

        // 设置连接用户名
        options.setUserName(factory.config.getUsername());

        // 设置连接密码
        options.setPassword(factory.config.getPassword().toCharArray());

        // 设置超时时间,单位为秒
        options.setConnectionTimeout(factory.config.getTimeout());

        // 设置心跳时间单位为秒,表示服务器每隔秒的时间向客户端发送心跳判断客户端是否在线
        options.setKeepAliveInterval(factory.config.getKeepAlive());

        // 设置遗嘱消息的话题,若客户端和服务器之间的连接意外断开,服务器将发布客户端的遗嘱信息
        options.setWill("willTopic", (factory.config.getClientId() + "与服务器断开连接").getBytes(),
                0, false);

        // 设置回调方法
        client.setCallback(new MqttCallBack());

        // 开启链接MQTT
        client.connect(options);

        // 消息等级,与主题数组一一对应
        int[] qos = DefSubTopicEnum.queryAllQos();

        // 设置默认订阅主题
        String[] topics = DefSubTopicEnum.queryAllTopic();

        // 默认订阅主题
        client.subscribe(topics, qos);
    }
}
