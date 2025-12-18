package com.cnatii.mom.common.account.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.io.Serial;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 角色调整记录表DTO
 * </p>
 *
 * @author WangY
 * @since 2024-03-11
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class RoleLogQueryDto extends CommonQueryDto implements Serializable {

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
    private String eqRoleId;

    /**
     * 操作类型
     */
    private Integer operatorType;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 操作时间起止
     */
    @QueryWrapperConfig(ignore = true)
    private List<LocalDateTime> operateTimeList;

}
