package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @ClassName DataSource
 * @Description
 * @Author fyname
 * @Date 2023-09-25 15:10
 * @Version 1.0
 */

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = true)
@Schema(description = "数据源")
public class DataSource {

    private Boolean editable;
    private String size;
    private List<Column> column;
    private Long total;
}