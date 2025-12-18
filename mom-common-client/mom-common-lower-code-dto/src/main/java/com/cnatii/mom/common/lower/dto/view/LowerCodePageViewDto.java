package com.cnatii.mom.common.lower.dto.view;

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
 * 页面表DTO
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class LowerCodePageViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 页面表主键
     */
    private String id;

    /**
     * 主页面主键
     */
    private String parentId;

    /**
     * 页面名称
     */
    private String name;

    /**
     * 模块主键
     */
    private String modelId;

    /**
     * 仅展示数据
     */
    private Byte onlyData;

    /**
     * 模块归属
     */
    private String modelFrom;

    /**
     * 缩写名称
     */
    private String shortName;

    /**
     * 页面类型
     */
    private String pageType;

    /**
     * 页面配置
     */
    private String tableConfig;

    /**
     * 接口主键
     */
    private String interfaceId;

    /**
     * 通用接口接口类型
     */
    private String commonInterfaceType;

    /**
     * 接口地址
     */
    private String configUrl;

    /**
     * 组件主键
     */
    private String componentId;

    /**
     * 组件名称
     */
    private String component;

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
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 子菜单列表
     */
    private List<LowerCodePageViewDto> sonPageList;

    /**
     * 页面按钮列表
     */
    private List<LowerCodePageButtonViewDto> buttonList;
}
