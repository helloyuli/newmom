package com.cnatii.mom.common.enums.pdm;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 扫描码类型
 *
 * @author csy
 * @date 2023/09/13
 */
@Getter
public enum PdmModelDetailSizeType implements EnumMessage {

    /**
     * 常规
     */
    ROUTINE("常规", "routine",  "Stage_Qty"),
    /**
     * POP
     */
    POP("POP", "pop",  "POP_Qty"),
    /**
     * 陈列
     */
    DISPLAY("陈列", "display",  "Display"),
    /**
     * 模拟店
     */
    SIMULATE("模拟店", "simulate",  "Analog_Shop"),
    /**
     * 海外挑选
     */
    OVERSEAS("海外挑选", "overseas",  "Ove_selection"),
    /**
     * 领导试穿
     */
    LEADER("领导试穿", "leader",  "Leader_Qty"),
    /**
     * 试穿
     */
    FIT("试穿样", "fit",  "Try_Qty"),
    /**
     * 培训服
     */
    TRAINING("培训服", "training",  "Train_Qty"),
    /**
     * 走秀
     */
    CATWALK("走秀", "catwalk",  "WalkShow_Qty"),
    /**
     * 代言人
     */
    SPOKESMAN("代言人", "spokesman",  "SpokeS_Qty"),
    /**
     * 送审样
     */
    AUDIT("送审样", "audit",  "SubmitSample"),
    /**
     * 科技拍摄
     */
    SHOT("科技拍摄", "shot",  "TechnologyShootNum"),
    /**
     * 验证
     */
    VERIFY("验证", "verify",  "Testing_Qty"),
    /**
     * 水洗
     */
    WASHING("水洗", "washing", "washing"),
    /**
     * 技转
     */
    TECHNIQUE("技转", "technique",  "technique"),
    /**
     * 留底
     */
    STUB("留底", "stub",  "stub");

    private final String code;
    private final String name;
    private final String field;

    PdmModelDetailSizeType(String name, String code, String field) {
        this.code = code;
        this.name = name;
        this.field = field;
    }

    /**
     * 通过code返回Name
     *
     * @param code 代码
     * @return {@link String}
     */
    public static String getNameByCode(String code) {
        PdmModelDetailSizeType[] values = values();

        for (PdmModelDetailSizeType areaLevel : values) {
            if (areaLevel.getCode().equals(code)) {
                return areaLevel.getName();
            }
        }
        return null;
    }

    public static String getCodeByField(String field) {
        PdmModelDetailSizeType[] values = values();

        for (PdmModelDetailSizeType areaLevel : values) {
            if (areaLevel.getField().equals(field)) {
                return areaLevel.getCode();
            }
        }
        return null;
    }

    public static String getFieldByCode(String code) {
        PdmModelDetailSizeType[] values = values();

        for (PdmModelDetailSizeType areaLevel : values) {
            if (areaLevel.getCode().equals(code)) {
                return areaLevel.getField();
            }
        }
        return null;
    }

    public static String getCodeByName(String name) {
        PdmModelDetailSizeType[] values = values();

        for (PdmModelDetailSizeType pdmModelDetailSizeType : values) {
            if (pdmModelDetailSizeType.getName().equals(name)) {
                return pdmModelDetailSizeType.getCode();
            }
        }
        return null;
    }


    public static PdmModelDetailSizeType getEnumByName(String name) {
        PdmModelDetailSizeType[] values = values();

        for (PdmModelDetailSizeType pdmModelDetailSizeType : values) {
            if (pdmModelDetailSizeType.getName().equals(name)) {
                return pdmModelDetailSizeType;
            }
        }
        return null;
    }

    @Override
    public String getValue() {
        return String.valueOf(this.code);
    }

    @Override
    public String buildCode() {
        return String.valueOf(this.code);
    }

    @Override
    public String buildName() {
        return this.name;
    }
}
