package com.cnatii.mom.common.enums.hanger;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * MQTT消息发送类型
 *
 * @author csy
 * @date 2023/11/30
 */
@Getter
public enum MqttPublishType implements EnumMessage {

    /**
     * 发送衣架号
     */
    PUB_CARRIER("发送衣架号", "1"),

    /**
     * 发送设备订阅成功
     */
    PUB_DEVICE_BAND("设备订阅成功", "2"),

    /**
     * 发送设备解绑成功
     */
    PUB_DEVICE_NOBAND("设备解绑成功", "3"),

    /**
     * 发送通知pad登录
     */
    PUB_LOGIN("通知pad登录", "99"),

    /**
     * 发送通知pad登出
     */
    PUB_LOGOUT("通知pad登出", "100"),

    ;

    /**
     * 代码
     */
    private final String code;

    /**
     * 名称
     */
    private final String name;

    /**
     * 构造方法
     *
     * @param name 名称
     * @param code 代码
     */
    MqttPublishType(String name, String code) {
        this.code = code;
        this.name = name;
    }

    /**
     * 通过code返回Name
     *
     * @param code 代码
     * @return {@link String}
     */
    public static String getNameByCode(Integer code) {
        MqttPublishType[] values = values();

        for (MqttPublishType data : values) {
            if (data.getCode().equals(code)) {
                return data.getName();
            }
        }
        return null;
    }

    /**
     * 获取值
     *
     * @return {@link String}
     */
    @Override
    public String getValue() {
        return String.valueOf(this.code);
    }

    /**
     * 获取名称
     *
     * @return {@link String}
     */
    @Override
    public String buildCode() {
        return String.valueOf(this.code);
    }

    /**
     * 获取名称
     *
     * @return {@link String}
     */
    @Override
    public String buildName() {
        return this.name;
    }
}
