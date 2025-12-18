package com.cnatii.mom.common.account.dto.query;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 权限详情显示列表DTO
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
public class RoleDetailColumnQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID=1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 权限详情显示列主键
     */
    private String id;

    /**
     * 权限详情显示列主键列表
     */
    private List<String> idList;

    /**
     * 权限主键
     */
    private String roleId;
    /**
    * 精准匹配
    */
    private String  eqRoleId;

    /**
     * 权限主键列表
     * */
    private List<String> roleIdList;

    /**
     * 菜单显示列主键
     */
    private String menuColumnId;
    /**
    * 精准匹配
    */
    private String  eqMenuColumnId;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
