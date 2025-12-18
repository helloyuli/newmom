package com.cnatii.mom.common.account.dto.gmom;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * DTO
 * </p>
 *
 * @author zhuangwj
 * @since 2024-12-16
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class AccountFunctionViewDto implements Serializable {

    private static final long serialVersionUID=1L;
    private String id;

    /**
     * 功能代码
     */
    private String functionPath;

    /**
     * 功能名称
     */
    private String functionName;

    /**
     * 功能类型
     */
    private Integer functionType;

    /**
     * 模块类型
     */
    private String moduleType;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改人名称
     */
    private String updateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

}
