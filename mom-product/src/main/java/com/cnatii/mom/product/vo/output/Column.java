package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @ClassName Column
 * @Description
 * @Author fyname
 * @Date 2023-09-25 15:09
 * @Version 1.0
 */

@Data
@Builder
@Accessors(chain = true)
@Schema(description = "尺码信息")
public class Column {
    private String measures;
    private Long count;
    private Long totalCount;
    private Long allowCount;
}
