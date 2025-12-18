package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.util.List;

/**
 * @ClassName ExcipientsVO
 * @Description 工作指令单辅料报表
 * @Author fyname
 * @Date 2023-09-24 15:28
 * @Version 1.0
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = true)
@Schema(description = "工作指令单辅料报表")
public class ExcipientsVO {

    private String text;

    private Integer rowspan;

}
