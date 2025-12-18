package com.cnatii.mom.account.vo.output;


import com.cnatii.mom.common.account.dto.view.AccountMenuViewDto;
import io.swagger.v3.oas.annotations.media.Schema;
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
 * 菜单表VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-11
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@Accessors(chain = true)
@Schema(description = "菜单表VO")
public class MenuGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "菜单主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "上级菜单主键")
    private String parentId;

    @Schema(description = "菜单名称")
    private String title;

    @Schema(description = "菜单层级代码")
    private String wholeCode;

    @Schema(description = "菜单图标路径")
    private String icon;

    @Schema(description = "是否为隐藏菜单")
    private Boolean hidden;

    @Schema(description = "页面主键")
    private String pageId;

    @Schema(description = "菜单类型，数据从页面表获取")
    private String target;

    @Schema(description = "组件类型")
    private String component;

    @Schema(description = "移动端配置外部链接")
    private String configUrl;

    @Schema(description = "排序")
    private Integer sort;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "客户端ID")
    private String clientId;

    @Schema(description = "客户端名称")
    private String clientName;

    @Schema(description = "前端使用的菜单主键")
    private String targetId;

    @Schema(description = "是否为子菜单")
    private Boolean sonPageFlag;

    @Schema(description = "功能是否上线")
    private Boolean openFlag;

    @Schema(description = "是否为子菜单中文名")
    private String sonPageFlagName;

    @Schema(description = "功能是否上线中文名称")
    private String openFlagName;

    @Schema(description = "前端用的功能是否上线标志")
    private Boolean open;

    @Schema(description = "最小权限功能上线状态(0-未上线,1-已上线)")
    private Integer minRoleUploadFlag;

    /**
     * 菜单类型(10-功能,11-报表，20-配置)
     */
    private String menuType;
    /**
     * 菜单类型(10-功能,11-报表，20-配置)
     */
    private String menuTypeName;

    @Schema(description = "子节点列表对象")
    private List<AccountMenuViewDto> children;

    @Schema(description = "子页面列表对象")
    private List<AccountMenuViewDto> sonPageList;

    @Schema(description = "菜单按钮列表")
    private List<MenuButtonGetVo> menuButtonList;

    @Schema(description = "菜单显示列列表")
    private List<MenuColumnGetVo> menuColumnList;

    @Schema(description = "权限按钮列表，有的才显示")
    private List<MenuButtonGetVo> roleButtonList;

    @Schema(description = "权限显示列列表")
    private List<MenuColumnGetVo> roleColumnList;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "编码规则(0：仅手动生成编码 1:单据自动编号)")
    private Integer codingRule;

    @Schema(description = "备注")
    private String remark;


}
