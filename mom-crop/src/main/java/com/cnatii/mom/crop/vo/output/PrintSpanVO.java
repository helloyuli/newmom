package com.cnatii.mom.crop.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * @ClassName ExcipientsVO
 * @Description 工作指令单辅料报表
 * @Author fyname
 * @Date 2023-09-24 15:28
 * @Version 1.0
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@Accessors(chain = true)
@Schema(description = "非票打印")
public class PrintSpanVO {
    private Integer rowSpan;

}
