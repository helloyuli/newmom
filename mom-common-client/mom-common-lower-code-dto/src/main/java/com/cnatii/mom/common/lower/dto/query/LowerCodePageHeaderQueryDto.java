package com.cnatii.mom.common.lower.dto.query;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 页面列表DTO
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
public class LowerCodePageHeaderQueryDto implements Serializable {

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
     * 表头主键
     */
    private String id;

    /**
     * 表头主键列表
     */
    private List<String> idList;

    /**
     * 页面主键
     */
    private String pageId;
    /**
     * 精准匹配
     */
    private String eqPageId;

    /**
     * 父表头主键
     */
    private String parentId;
    /**
     * 精准匹配
     */
    private String eqParentId;

    /**
     * 类型
     */
    private String valueType;
    /**
     * 精准匹配
     */
    private String eqValueType;

    /**
     * 表头名称
     */
    private String title;
    /**
     * 精准匹配
     */
    private String eqTitle;

    /**
     * 表头代码
     */
    private String dataIndex;
    /**
     * 精准匹配
     */
    private String eqDataIndex;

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

}
