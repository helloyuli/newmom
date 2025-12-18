package com.cnatii.mom.common.enums.util;

/**
 * 枚举消息
 *
 * @author WangY
 * @date 2023/09/06
 */
public interface EnumMessage {

    /**
     * 获取枚举值
     *
     * @return 枚举值
     */
    String getValue();

    /**
     * 获取枚举名称
     *
     * @return 枚举名称
     */
    String getName();

    /**
     * 获取枚举编码
     *
     * @return 枚举编码
     */
    String buildCode();

    /**
     * 获取枚举名称
     *
     * @return 枚举名称
     */
    String buildName();

}
