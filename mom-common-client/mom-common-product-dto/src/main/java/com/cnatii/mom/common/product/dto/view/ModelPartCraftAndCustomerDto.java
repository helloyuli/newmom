package com.cnatii.mom.common.product.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 款式基础信息-部位表DTO
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelPartCraftAndCustomerDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 工艺-字典表详情-code
     */
    private String craftDictionaryDetailCode;

    /**
     * 工艺-字典表详情-name
     */
    private String craftDictionaryDetailName;

    /**
     * 供应商(基础数据-客商-类型为印绣花供应商-主键)
     */
    private String customerId;

    /**
     * 供应商名称
     */
    private String customerName;
}
