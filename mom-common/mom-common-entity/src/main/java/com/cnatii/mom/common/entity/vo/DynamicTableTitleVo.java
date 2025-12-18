package com.cnatii.mom.common.entity.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DynamicTableTitleVo implements Serializable {
    private static final long serialVersionUID = 1L;
    /**
     * 动态表格配置
     */
    private TableConfigDTO tableConfig;
}
