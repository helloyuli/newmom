package com.cnatii.mom.crop.vo.output;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * @ClassName DispatchListSummaryVo
 * @Description
 * @Author zhuangwj
 * @Date 2023-09-25 15:09
 * @Version 1.0
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@Accessors(chain = true)
public class DispatchListSummaryVo {

    /**
     * 裁片外发数量
     */
    private int numberSum;
    /**
     * 外发数量
     */

    private int deliveryNumberSum;
    /**
     * 收货数量
     */
    private int receiveNumberSum;
}
