package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 款式部件列表
 *
 * @author WangY
 * @date 2023/10/14
 */
@Data
@Schema(description = "新增款式基础信息-部件列表")
public class ModelComponentListVo {

    @Schema(description = "部件主键")
    private String id;

    @Schema(description = "部件代码")
    private String code;

    @Schema(description = "部件名称")
    private String name;
}
