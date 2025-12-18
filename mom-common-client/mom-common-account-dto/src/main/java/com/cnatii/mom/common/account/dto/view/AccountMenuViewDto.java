package com.cnatii.mom.common.account.dto.view;

import com.cnatii.mom.common.lower.dto.view.LowerCodePageButtonViewDto;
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
public class AccountMenuViewDto implements Serializable {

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
     * 菜单类型，数据从页面表获取
     */
    private String target;

    /**
     * 组件类型
     */
    private String component;

    /**
     * 移动端配置外部链接
     */
    private String configUrl;

    /**
     * 排序
     */
    private Integer sort;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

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
     * 子节点
     */
    private List<AccountMenuViewDto> children;

    /**
     * 子页面列表对象
     */
    private List<AccountMenuViewDto> sonPageList;

    /**
     * 菜单按钮列表
     * */
    private List<MenuButtonViewDto> menuButtonList;

    /**
     * 菜单显示列列表
     * */
    private List<MenuColumnViewDto> menuColumnList;

    /**
     * 所有显示列显示标志
     * */
    private Boolean allColumnFlag;

    /**
     * 权限按钮列表（有的才显示）
     * */
    private List<MenuButtonViewDto> roleButtonList;

    /**
     * 所有按钮开启标志
     * */
    private Boolean allButtonFlag ;

    /**
     * 权限显示列列表
     * */
    private List<MenuColumnViewDto> roleColumnList;

    /**
     * 页面按钮列表
     */
    private List<LowerCodePageButtonViewDto> buttonList;

    /**
     * 客户端ID
     * */
    private String clientId;

    /**
     * 客户端名称
     * */
    private String clientName;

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
     * 是否为子菜单中文名
     * */
    private String sonPageFlagName;

    /**
     * 功能是否上线中文名称
     * */
    private String openFlagName;

    /**
     * 前端用的功能是否上线标志
     * */
    private Boolean open;

    /**
     * 最小权限功能上线状态(0-未上线,1-已上线)
     * */
    private Integer minRoleUploadFlag;

    /**
     * 创建人名称
     * */
    private String createName;

    /**
     * 修改人名称
     * */
    private String updateName;


    /**
     * 编码规则(0：仅手动生成编码 1:单据自动编号)
     */
    private Integer codingRule;

    /**
     * 菜单类型(10-功能,11-报表，20-配置)
     * */
    private Integer menuType;

    /**
     * 菜单类型(10-功能,11-报表，20-配置)
     * */
    private String menuTypeName;

    /**
     * 备注
     */
    private String remark;

}
