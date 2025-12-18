package com.cnatii.mom.data.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.cnatii.mom.common.mybatis.typeHandler.BooleanToTinyintHandler;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 款式分类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
@TableName(autoResultMap = true)
public class StyleClassify extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 面辅料分类主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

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
    @TableField(typeHandler = BooleanToTinyintHandler.class)
    private Boolean lastNode;

    /**
     * 来源
     */
    private String source;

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
     * 备注
     */
    private String memo;

    /**
     * 删除标识
     */
    @TableLogic
    @TableField("del_flag")
    private Boolean delFlag;

}
