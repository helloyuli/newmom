package com.cnatii.mom.common.entity.dto;

import lombok.Data;

/**
 * 公用排序dto
 *
 * @author WangY
 * @date 2023/10/25
 */
@Data
public class CommonSortDto {

    /**
     * 正序标志
     * */
    private Boolean ascFlag;

    /**
     * 排序字段
     * */
    private String sortStr;
}
