package com.cnatii.mom.common.data.dto.modify;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 款式分类DTO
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
public class DataStyleClassifyModifyDto implements Serializable {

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
     * 小单定位
     */
    private Integer styleOrientation;

    /**
     * 人均日产量
     */
    private Integer dailyProduction;

    /**
     * 款式大类-字典表详情-code
     */
    private String styleCategoryCode;

    /**
     * 款式大类-字典表详情-name
     */
    private String styleCategoryName;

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
     * 删除标识
     */
    private Boolean delFlag;

}
