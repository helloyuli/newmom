package com.cnatii.mom.common.enums.hanger;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

/**
 * @Description: 检修四大瑕疵类型
 * @Author: sxm
 * @Date: 2024/4/7 16:24
 */
@Getter
@AllArgsConstructor
public enum FlawType {
    /**
     * 脱线
     */
    OFF_LINE("1731912576795226114", "脱线"),

    /**
     * 漏标
     */
    SPILL_TAG("1731912518926413825", "漏标"),

    /**
     * 车住
     */
    CHE_ZHU("1731912466619248641", "车住"),

    /**
     * 爆口
     */
    SEAM_BROKEN("1731912397635530754", "爆口");

    /**
     * 瑕疵id
     */
    private final String id;

    /**
     * 瑕疵名称
     */
    private final String name;

    /**
     * 获取瑕疵id列表
     *
     * @return 瑕疵id列表
     */
    public static List<String> getFlawIdList() {
        List<String> flawIdList = new ArrayList<>();
        for (FlawType flawType : FlawType.values()) {
            flawIdList.add(flawType.getId());
        }
        return flawIdList;
    }

}
