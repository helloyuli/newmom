package com.cnatii.mom.common.data.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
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
 * 面辅料分类DTO
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DataMaterialClassifyQueryDto implements Serializable {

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
     * 面辅料分类主键
     */
    private String id;

    /**
     * 不等于的面辅料分类主键
     */
    private String neId;

    /**
     * 面辅料分类主键列表
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;
    /**
     * 精准匹配
     */
    private String eqTenantId;

    /**
     * 分类名称
     */
    private String name;
    /**
     * 精准匹配
     */
    private String eqName;

    /**
     * 分类代码
     */
    private String code;

    /**
     * 分类代码集合
     */
    private List<String> codeList;


    /**
     * 精准匹配
     */
    private String eqCode;

    /**
     * 父级分类主键
     */
    private String parentId;


    /**
     * 父级分类主键集合
     */
    private List<String> parentIdList;

    /**
     * 精准匹配
     */
    private String eqParentId;

    /**
     * 层级主键
     */
    private String wholeCode;
    /**
     * 精准匹配
     */
    private String eqWholeCode;

    /**
     * 是否为最后一个层级
     */
    private Boolean lastNode;

    /**
     * 来源
     */
    private String source;
    /**
     * 精准匹配
     */
    private String eqSource;


    /**
     * 面辅料类型(面料-ZF01、辅料-ZF02)
     */
    private String materialType;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 根节点列表查询标志
     */
    @QueryWrapperConfig(ignore = true)
    private Integer rootSelectFlag;
}
