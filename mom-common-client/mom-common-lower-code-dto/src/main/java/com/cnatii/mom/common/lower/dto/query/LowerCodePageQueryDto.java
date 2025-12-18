package com.cnatii.mom.common.lower.dto.query;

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
public class LowerCodePageQueryDto implements Serializable {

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
     * 页面表主键
     */
    private String id;

    /**
     * 主页面主键
     */
    private String parentId;

    /**
     * 页面表主键列表
     */
    private List<String> idList;

    /**
     * 页面名称
     */
    private String name;
    /**
     * 精准匹配
     */
    private String eqName;

    /**
     * 模块主键
     */
    private String modelId;
    /**
     * 精准匹配
     */
    private String eqModelId;

    /**
     * 仅展示数据
     */
    private Byte onlyData;

    /**
     * 缩写名称
     */
    private String shortName;
    /**
     * 精准匹配
     */
    private String eqShortName;

    /**
     * 页面类型
     */
    private String pageType;
    /**
     * 精准匹配
     */
    private String eqPageType;

    /**
     * 页面配置
     */
    private String tableConfig;
    /**
     * 精准匹配
     */
    private String eqTableConfig;

    /**
     * 接口主键
     */
    private String interfaceId;
    /**
     * 精准匹配
     */
    private String eqInterfaceId;

    /**
     * 通用接口接口类型
     */
    private String commonInterfaceType;
    /**
     * 精准匹配
     */
    private String eqCommonInterfaceType;

    /**
     * 组件主键
     */
    private String componentId;
    /**
     * 精准匹配
     */
    private String eqComponentId;

    /**
     * 创建人
     */
    private String creator;
    /**
     * 精准匹配
     */
    private String eqCreator;

    /**
     * 修改人
     */
    private String updater;
    /**
     * 精准匹配
     */
    private String eqUpdater;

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

    /**
     * parent_id是否为空查询
     */
    private Boolean parentIdNullFlag;

}
