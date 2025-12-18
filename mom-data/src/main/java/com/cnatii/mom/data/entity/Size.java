package com.cnatii.mom.data.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 尺码表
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
public class Size extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 尺码主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 尺码名称
     */
    private String name;

    /**
     * 尺码类型
     */
    private String sizeType;

    /**
     * 尺码类型的枚举主键
     */
    private String sizeTypeDictId;

    /**
     * 排序
     */
    private Integer sort;




    /**
     * 来源
     */
    private String source;

    /**
     * 备注
     */
    private String memo;


    /**
     * 特殊码标志(0-否,1-是)
     */
    private Integer specialFlag;

    /**
     * 基码标志(0-否,1-是)
     * */
    private Integer basicSizeFlag;

    /**
     * 删除标识
     */
    @TableLogic
    @TableField("del_flag")
    private Boolean delFlag;

}
