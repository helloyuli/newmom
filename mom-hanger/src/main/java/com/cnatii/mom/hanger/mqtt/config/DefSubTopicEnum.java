package com.cnatii.mom.hanger.mqtt.config;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

/**
 * 默认订阅的话题 -- 枚举类
 * 备注：此类不可为空，若无默认订阅话题，MQTT在连接上后，会立即断开。
 *
 * @author csy
 * @version 1.0
 * @date 2023/7/27 10:14
 **/
@Getter
@AllArgsConstructor
public enum DefSubTopicEnum {

    // 设备输出订阅默认配置
    TEST("hanger", 0);

    private final String topic;

    private final int qos;


    /**
     * 获取所有话题名
     *
     * @return topicArr
     */
    public static String[] queryAllTopic() {
        List<String> topicList = new ArrayList<>();
        for (DefSubTopicEnum item : DefSubTopicEnum.values()) {
            topicList.add(item.getTopic());
        }

        String[] topicArr = new String[topicList.size()];
        topicArr = topicList.toArray(topicArr);

        return topicArr;
    }


    /**
     * 获取所有qos
     *
     * @return qosArr
     */
    public static int[] queryAllQos() {
        List<Integer> qosList = new ArrayList<>();
        for (DefSubTopicEnum item : DefSubTopicEnum.values()) {
            qosList.add(item.getQos());
        }

        int[] qosArr = new int[qosList.size()];
        qosArr = qosList.stream().mapToInt(Integer::intValue).toArray();

        return qosArr;
    }
}