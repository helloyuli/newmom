package com.cnatii.mom.common.lower.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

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
public class LowerCodePageHeaderViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 表头主键
     */
    private String id;

    /**
     * 页面主键
     */
    private String pageId;

    /**
     * 父表头主键
     */
    private String parentId;

    /**
     * 类型
     */
    private String valueType;

    /**
     * 表头名称
     */
    private String title;

    /**
     * 表头代码
     */
    private String dataIndex;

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


}
