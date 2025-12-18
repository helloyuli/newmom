package com.cnatii.mom.common.account.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 权限详情按钮表DTO
 * </p>
 *
 * @author WangY
 * @since 2024-03-08
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class RoleDetailButtonQueryDto extends CommonQueryDto implements Serializable {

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
     * 权限详情按钮主键
     */
    private String id;

    /**
     * 权限详情按钮主键列表
     */
    private List<String> idList;


    /**
     * 权限主键
     */
    private String roleId;
    /**
     * 精准匹配
     */
    private String eqRoleId;

    /**
     * 权限主键列表
     */
    private List<String> roleIdList;

    /**
     * 菜单按钮主键
     */
    private String menuButtonId;
    /**
     * 精准匹配
     */
    private String eqMenuButtonId;

    /**
     * 菜单按钮主键列表
     */
    private List<String> menuButtonIdList;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
