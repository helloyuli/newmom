package com.cnatii.mom.common.enums.hanger;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 站位类型
 *
 * @author liyang
 * @date 2023/11/30
 */
@Getter
public enum StationType implements EnumMessage {

    /**
     * 普通站
     */
    NORMAL("普通站", "1"),
    /**
     * 上裁站
     */
    SHANG_CAI("上裁站", "2"),
    /**
     * QC站
     */
    QC("QC站", "3"),
    /**
     * 桥接站
     */
    QIAO_JIE("桥接站", "8"),
    /**
     * 变轨站
     */
    BIAN_GUI("变轨站", "11"),
    /**
     * 维修站
     */
    WEI_XIU("维修站", "12"),
    /**
     * 终检站
     */
    PEI_DUI("终检站", "24"),
    /**
     * 仓位
     */
    POSITION("仓位", "22"),
    /**
     * 仓位通道
     */
    POSITION_PASGWAY("仓库通道", "23"),
    /**
     * 仓位分配点
     */
    POSITION_SHORE("仓位分配点", "25"),
    /**
     * 下线点
     */
    ON_LINE("下线点", "26"),
    /**
     * 打包站
     */
    PACKAGE("打包站", "27"),
    /**
     * 回收站
     */
    RECYCLE_BIN("回收站", "28"),
    /**
     * 烘干站
     */
    DRY_BIN("烘干站", "29"),
    /**
     * 异常站
     */
    ERRO_BIN("异常站", "30"),
    /**
     * 除尘站
     */
    CHU_CHEN("除尘站", "31"),
    /**
     * 中查站
     */
    MC("中查站", "32"),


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
    StationType(String name, String code) {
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
        StationType[] values = values();

        for (StationType data : values) {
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
