package com.cnatii.mom.crop.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * @ClassName Header
 * @Description
 * @Author fyname
 * @Date 2023-09-25 15:09
 * @Version 1.0
 */

@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "表头字段")
public class CropHeader {
    private String title;
    private String dataIndex;
    private Boolean readonly;
}
