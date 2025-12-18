package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;


/**
 * 类名称：产前任务状态枚举类
 * <p>
 * 描述：产前任务状态枚举类
 * 创建人: lifuhao
 * 创建时间: 2024/10/16 10:42:44
 * @author zfkkyjy
 */
@Getter
public enum PreJobStatus implements EnumMessage {

    /**
     * 待开始
     */
    TO_BEGIN("待开始", 0),
    /**
     * 进行中
     */
    IN_PROGRESS("进行中", 1),
    /**
     * 已完成
     */
    COMPLETED("已完成", 2),
    READY("准备中", 3),
    ;
    private final String name;
    private final Integer code;

    /**
     * 构造方法
     *
     * @param name 名称
     * @param code 代码
     */
    PreJobStatus(String name, Integer code) {
        this.name = name;
        this.code = code;
    }


    /**
     * 通过code返回Name
     *
     * @param code 代码
     * @return {@link String}
     */
    public static String getNameByCode(Integer code) {
        PreJobStatus[] values = values();

        for (PreJobStatus data : values) {
            if (data.getCode().equals(code)) {
                return data.getName();
            }
        }
        return null;
    }


    /**
     * 获取价值
     *
     * @return {@link String }
     */
    @Override
    public String getValue() {
        return String.valueOf(this.code);
    }

    /**
     * 构建代码
     *
     * @return {@link String }
     */
    @Override
    public String buildCode() {
        return String.valueOf(this.code);
    }

    /**
     * 构建名称
     *
     * @return {@link String }
     */
    @Override
    public String buildName() {
        return this.name;
    }


}
