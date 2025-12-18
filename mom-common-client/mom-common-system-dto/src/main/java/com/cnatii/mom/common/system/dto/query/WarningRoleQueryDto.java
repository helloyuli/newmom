package com.cnatii.mom.common.system.dto.query;

import lombok.*;
import lombok.experimental.Accessors;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.io.Serial;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 消息预警规则表DTO
 * </p>
 *
 * @author WangY
 * @since 2024-08-05
 */
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class WarningRoleQueryDto extends CommonQueryDto implements Serializable {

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
     * 主键
     */
    private String id;

    /**
     * 主键列表
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;


    /**
     * 规则代码
     */
    private String roleCode;


    /**
     * 规则名称
     */
    private String roleName;


    /**
     * 规则内容
     */
    private String roleItem;


    /**
     * 通知岗位
     */
    private String noticePost;


    /**
     * 指定用户
     */
    private String noticeUser;


    /**
     * 是否通知目标班组长(0-否,1-是)
     */
    private Integer noticeTeamLeaderFlag;

    /**
     * 规则开关(0-关闭,1-开启)
     */
    private Integer openFlag;

    /**
     * 创建人
     */
    private String creator;


    /**
     * 创建人名称
     */
    private String createName;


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

}
