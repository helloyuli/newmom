package com.cnatii.mom.common.system.dto.modify;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 功能菜单映射DTO
 * </p>
 *
 * @author WangY
 * @since 2024-12-26
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class SystemFunctionMenuMapModifyDto implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 是否跳过自动填充数据（更新人，更新时间等）
     */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;
    private Integer id;

    /**
     * 功能ID
     */
    private String functionId;

    /**
     * 功能代码
     */
    private String functionPath;

    /**
     * 菜单主键
     */
    private String menuCode;

    /**
     * 菜单名称
     */
    private String menuName;
    /**
     * 是否统计次数
     */
    private Boolean statisticsEnabled;

}
