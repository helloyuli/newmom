package com.cnatii.mom.common.enums.result;

import lombok.Data;

import java.util.List;

/**
 * 枚举列表模型
 *
 * @author WangY
 * @date 2023 /09/06
 */
@Data
public class EnumListModel {
    /**
     * 排序字段
     */
    private String sortName;

    /**
     * 枚举列表
     */
    private List<EnumModel> modelList;
}
