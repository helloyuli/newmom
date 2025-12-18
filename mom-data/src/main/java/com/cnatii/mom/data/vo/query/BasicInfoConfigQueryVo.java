package com.cnatii.mom.data.vo.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * <p>
 * 基础信息配置VO
 * </p>
 *
 * @author zhuangwj
 * @since 2023-09-07
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "基础信息配置")
@AllArgsConstructor
@NoArgsConstructor
public class BasicInfoConfigQueryVo {
    /**
     * 父级id
     */
    private String parentId;
    /**
     * 父级Code
     */
    private String parentCode;
}
