package com.cnatii.mom.common.data.dto.add;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * ESCM查询面辅料信息
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DataSyncEScmMaterialDto implements Serializable {
    /**
     * 品牌
     */
    private String brand;
    /**
     * 季度
     */
    private String Season;
    /**
     * 阶段
     */
    private String Stage;
}
