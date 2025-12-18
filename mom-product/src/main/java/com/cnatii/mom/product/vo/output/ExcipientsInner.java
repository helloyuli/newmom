package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * @ClassName ExcipientsInner
 * @Description
 * @Author fyname
 * @Date 2023-09-24 15:37
 * @Version 1.0
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = true)
@Builder
@Schema(description = "工作指令单辅料报表数据")
public class ExcipientsInner {

    //序号
    private String text;

}
