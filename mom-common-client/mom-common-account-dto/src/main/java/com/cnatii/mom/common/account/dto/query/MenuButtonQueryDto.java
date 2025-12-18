package com.cnatii.mom.common.account.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 菜单按钮表DTO
 * </p>
 *
 * @author WangY
 * @since 2024-03-07
 */
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class MenuButtonQueryDto extends CommonQueryDto implements Serializable {

    @Serial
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
     * 菜单按钮表主键列表
     */
    private List<String> idList;

    /**
     * 不等于的菜单按钮主键
     */
    private List<String> neIdList;

    /**
     * 菜单表主键
     */
    @QueryWrapperConfig(ignore = true)
    private String menuId;

    /**
     * 前端使用的菜单主键（用于跨租户关联Menu表）
     */
    private String targetId;

    /**
     * 客户端ID（用于跨租户关联Menu表）
     */
    private String clientId;


    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;


    /**
     * 开始更新时间
     */
    private LocalDateTime startUpdateTime;


    /**
     * 结束更新时间
     */
    private LocalDateTime endUpdateTime;
}
