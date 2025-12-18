package com.cnatii.mom.common.data.dto.view;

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
public class DataMaterialClassifyViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 面辅料分类主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 分类名称
     */
    private String name;

    /**
     * 分类代码
     */
    private String code;

    /**
     * 父级分类主键
     */
    private String parentId;

    /**
     * 父级分类名称
     */
    private String parentName;

    /**
     * 父级分类代码
     */
    private String parentCode;

    /**
     * 层级主键
     */
    private String wholeCode;

    /**
     * 是否为最后一个层级
     */
    private Boolean lastNode;

    /**
     * 来源
     */
    private String source;

    /**
     * 备注
     */
    private String memo;


    /**
     * 面辅料类型(面料-ZF01、辅料-ZF02)
     */
    private String materialType;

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
     * 是否可以操作,前端所需字段
     */
    private Boolean needOperation;

    /**
     * 来源名称
     */
    private String sourceName;


    /**
     * 子节点列表
     */
    private List<DataMaterialClassifyViewDto> children;

    /**
     * 按钮类型
     * */
    private Integer btnsStatus;
}
