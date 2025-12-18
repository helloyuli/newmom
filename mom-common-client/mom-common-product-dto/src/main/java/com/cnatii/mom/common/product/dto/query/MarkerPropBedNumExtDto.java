package com.cnatii.mom.common.product.dto.query;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * @ClassName MarkerPropBedNumExtDto
 * @Description 指令单查询
 * @Author fyname
 * @Date 2023-09-25 17:05
 * @Version 1.0
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class MarkerPropBedNumExtDto {

    private String styleId;

    private String articleNo;

    private String batchId;
}
