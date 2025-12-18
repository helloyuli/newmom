package com.cnatii.mom.common.entity.vo;


import lombok.Builder;
import lombok.Data;

/**
 * 公共下拉框类
 *
 * @author WangY
 * @date 2023/10/25
 */
@Data
@Builder
public class ListItemVo {

    /**
     * key
     */
    private String key;
    /**
     * name
     */
    private String name;
    /**
     * value
     */
    private String value;
}
