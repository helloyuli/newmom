package com.cnatii.mom.data.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 数据字典详情表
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
public class DictionaryDetail extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 数据字典详情表主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 数据字典主键
     */
    private String dictionaryCode;

    /**
     * 编码
     */
    private String dictCode;

    /**
     * 名称
     */
    private String dictName;

    /**
     * 排序
     */
    @TableField(updateStrategy = FieldStrategy.IGNORED, insertStrategy = FieldStrategy.IGNORED)
    private Integer dictSort;

    /**
     * 默认标志
     */
    private Boolean defaultFlag;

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
