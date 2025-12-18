package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * @ClassName RowSpan
 * @Description 合并表格显示
 * @Author fyname
 * @Date 2023-09-27 16:16
 * @Version 1.0
 */

@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "工作指令单裁剪信息设置表显示报表合并列")
public class RowSpanVo {
    //和合并，最近几个合并显示  0 表示不合并，大于1合并最近几个行数据
   private Integer rowSpan;
}
