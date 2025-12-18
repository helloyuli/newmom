package com.cnatii.mom.common.system.dto.query;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * <p>
 * 应用版本更新表DTO
 * </p>
 *
 * @author hcy
 * @since 2023-10-25
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class AppVersionReplaceQueryDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;

    /**
     * 客户端类型
     */
    private String client;

    /**
     * 客户端Id
     */
    private String clientId;
    /**
     * 是否强制更新  1-是  0-否
     */
    private Boolean updateSwitch;

}
