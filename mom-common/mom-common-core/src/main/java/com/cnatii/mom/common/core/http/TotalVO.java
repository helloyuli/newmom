package com.cnatii.mom.common.core.http;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 汇总
 *
 * @author ZhuangWeiJie
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class TotalVO {
    private String title;
    private String number;
}
