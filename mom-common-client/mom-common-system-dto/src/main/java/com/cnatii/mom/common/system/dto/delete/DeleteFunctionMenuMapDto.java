package com.cnatii.mom.common.system.dto.delete;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 删除系统功能菜单映射DTO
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
public class DeleteFunctionMenuMapDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 功能路径
     */
    private String functionPath;

    /**
     * 菜单代码
     */
    private String menuCode;
}

