package com.cnatii.mom.account.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 菜单表VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-11
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新菜单表VO")
public class MenuPutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "菜单主键", required = true)
    @NotBlank(message = "菜单主键不能为空")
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

    @Schema(description = "排序")
    private Integer sort;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "修改人")
    private String updater;


    @Schema(description = "客户端ID")
    private String clientId;

    @Schema(description = "菜单使用的组件")
    private String component;

    @Schema(description = "前端使用的菜单主键")
    private String targetId;

    @Schema(description = "是否为子菜单")
    private Boolean sonPageFlag;

    @Schema(description = "功能是否上线")
    private Boolean openFlag;

    @Schema(description = "移动端跳转外链")
    private String configUrl;

    @Schema(description = "最小权限功能上线状态(0-未上线,1-已上线)")
    private Integer minRoleUploadFlag;

    @Schema(description = "编码规则(0：仅手动生成编码 1:单据自动编号)")
    private Integer codingRule;
    /**
     * 菜单类型(10-功能,11-报表，20-配置)
     * */
    private Integer menuType;

    @Schema(description = "备注")
    private String remark;
}
