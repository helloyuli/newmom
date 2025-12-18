package com.cnatii.mom.third.thirdparty.mdm.model;

import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.text.CharSequenceUtil;

import java.util.Date;
import java.util.Optional;

/**
 * MDM推送数据基础格式
 */
public interface IMdmPushData {
    /**
     * 主编码
     *
     * @return
     */
    String getCode();

    /**
     * UUID
     *
     * @return
     */
    String getUuid();

    /**
     * 解析MDM时间
     *
     * @param date
     * @return
     */
    static Long parseMdmDate(String date) {
        return Optional.ofNullable(date)
                .filter(CharSequenceUtil::isNotBlank)
                .map(i -> DateUtil.parse(i, DatePattern.NORM_DATE_PATTERN))
                .map(Date::getTime)
                .orElse(null);
    }

    static Long parseMdmDatetime(String date) {
        return Optional.ofNullable(date)
                .filter(CharSequenceUtil::isNotBlank)
                .map(i -> DateUtil.parse(i, DatePattern.NORM_DATETIME_PATTERN))
                .map(Date::getTime)
                .orElse(null);
    }
}
