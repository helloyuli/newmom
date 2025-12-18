package com.cnatii.mom.common.account.dto.modify;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 菜单表DTO
 * </p>
 *
 * @author WangY
 * @since 2023-09-11
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class AccountMenuModifyDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 菜单主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 上级菜单主键
     */
    private String parentId;

    /**
     * 菜单名称
     */
    private String title;

    /**
     * 菜单层级代码
     */
    private String wholeCode;

    /**
     * 菜单图标路径
     */
    private String icon;

    /**
     * 是否为隐藏菜单
     */
    private Boolean hidden;

    /**
     * 页面主键
     */
    private String pageId;

    /**
     * 排序
     */
    private Integer sort;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识(1-已删除,0-未删除)
     */
    private Boolean delFlag;


    /**
     * 客户端ID
     * */
    private String clientId;

    /**
     * 菜单使用的组件
     * */
    private String component;

    /**
     * 前端使用的菜单主键
     * */
    private String targetId;

    /**
     * 是否为子菜单
     * */
    private Boolean sonPageFlag;

    /**
     * 功能是否上线
     * */
    private Boolean openFlag;

    /**
     * 之前的父节点
     * */
    private String beforeParentId;

    /**
     * 修改后的父节点
     * */
    private String afterParentId;

    /**
     * 移动端跳转外链
     * */
    private String configUrl;

    /**
     * 最小权限功能上线状态(0-未上线,1-已上线)
     * */
    private Integer minRoleUploadFlag;


    /**
     * 编码规则(0：仅手动生成编码 1:单据自动编号)
     */
    private Integer codingRule;

    /**
     * 菜单类型(10-功能,11-报表，20-配置)
     * */
    private Integer menuType;

    /**
     * 备注
     */
    private String remark;
}
