package com.cnatii.mom.common.system.dto.add;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 功能菜单映射新增DTO（复用SystemFunctionMenuMapPostVo）
 * </p>
 *
 * @author WangY
 * @since 2024-12-26
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SystemFunctionMenuMapPostDto implements Serializable {

    private static final long serialVersionUID = 1L;

    private String functionPath;

    private String menuId;

    /**
     * 是否统计次数
     */
    private Boolean statisticsEnabled;

}
