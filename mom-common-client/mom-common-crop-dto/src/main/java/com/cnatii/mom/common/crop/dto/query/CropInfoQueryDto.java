package com.cnatii.mom.common.crop.dto.query;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * @ClassName CropInfoPostVo
 * @Description
 * @Author fyname
 * @Date 2023-10-13 16:58
 * @Version 1.0
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CropInfoQueryDto {

    /**
     * 裁剪单号
     */
    private String cropCode;

    /**
     * 裁次
     */
    private Integer cropTimes;
}
