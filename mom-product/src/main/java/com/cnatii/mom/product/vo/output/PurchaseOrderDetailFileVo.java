package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 采购订单明细表 发送邮件 批量导出文件地址VO
 * </p>
 *
 * @author lfh
 * @since 2024-05-15
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PurchaseOrderDetailFileVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "导出文件地址")
    private String url;

    @Schema(description = "导出文件名称")
    private String fileName;

    @Schema(description = "领导邮箱自动回写")
    private String ccemailList;


}
