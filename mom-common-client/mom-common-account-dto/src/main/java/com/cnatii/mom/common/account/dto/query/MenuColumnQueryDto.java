package com.cnatii.mom.common.account.dto.query;

import lombok.*;
import lombok.experimental.Accessors;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.io.Serial;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 菜单显示列表DTO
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
public class MenuColumnQueryDto extends CommonQueryDto implements Serializable {

    @Serial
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
     * 菜单显示列表主键
     */
    private String id;

    /**
     * 菜单显示列表主键列表
     */
    private List<String> idList;

    /**
     * 不等于的菜单显示列主键列表
     * */
    private List<String> neIdList;

    /**
     * 租户号
     */
    private String tenantId;
    /**
    * 精准匹配
    */
    private String  eqTenantId;

    /**
     * 菜单表主键
     */
    private String menuId;
    /**
    * 精准匹配
    */
    private String  eqMenuId;

    /**
     * 显示列名称
     */
    private String columnName;
    /**
    * 精准匹配
    */
    private String  eqColumnName;

    /**
     * 显示列代码
     */
    private String columnCode;
    /**
    * 精准匹配
    */
    private String  eqColumnCode;
    /**
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;


    /**
     * 更新时间起
     */
    private LocalDateTime startUpdateTime;

    /**
     * 更新时间止
     */
    private LocalDateTime endUpdateTime;

}
