package com.cnatii.mom.common.system.dto.sync;

import com.cnatii.mom.common.system.dto.view.SystemFunctionMenuMapViewDto;
import com.cnatii.mom.common.system.dto.view.SystemFunctionViewDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 系统功能同步DTO
 * </p>
 *
 * @author zhuangwj
 * @date 2025/12/03
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class SystemFunctionSyncDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 系统功能列表
     */
    private List<SystemFunctionViewDto> systemFunctions;

    /**
     * 系统功能菜单映射列表
     */
    private List<SystemFunctionMenuMapViewDto> systemFunctionMenuMaps;

    /**
     * 菜单代码（用于查询和删除映射）
     */
    private String menuCode;
}

