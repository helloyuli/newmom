package com.cnatii.mom.common.product.dto.modify;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 报工汇总表VO
 * </p>
 *
 * @author liyang
 * @since 2023-10-18
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ReportGroupBatchModifyDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * @Description: 列表
     */
    private List<ReportGroupModifyDto> list;
    /**
     * @Description: 状态:0待审核,1审核通过
     */
    private Byte status;


}
