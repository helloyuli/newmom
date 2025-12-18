package com.cnatii.mom.common.product.dto.add;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 采购订单明细表 发送邮件 批量导出文件地址add dto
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
public class PurchaseOrderDetailFileAddDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 导出文件地址
     */
    private String url;

    /**
     * 导出文件名称
     */
    private String fileName;
}
