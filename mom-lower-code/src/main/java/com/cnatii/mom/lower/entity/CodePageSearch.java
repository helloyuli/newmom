package com.cnatii.mom.lower.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 页面选项表
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class CodePageSearch implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 选项主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 页面主键
     */
    private String pageId;

    /**
     * 选项代码
     */
    private String dataIndex;

    /**
     * 选项名称
     */
    private String title;

    /**
     * 格数(可以理解为宽度，总共24格)
     */
    private Integer col;

    /**
     * 选项类型
     */
    private String valueType;

    /**
     * 初始值
     */
    private String initValue;

    /**
     * 选项数据来源(1-接口调用,2-枚举加载)
     */
    private Integer linkType;

    /**
     * 接口主键
     */
    private String interfaceId;

    /**
     * 接口参数
     */
    private String params;

    /**
     * 属性提示信息
     */
    private String placeholder;

    /**
     * 枚举code
     */
    private String enumCode;

    /**
     * 是否必传(1-是, 0-否)
     */
    private Boolean required;

    /**
     * 提示信息
     */
    private String requiredMsg;

    /**
     * 选项属性集合
     */
    private String fieldPropsStr;

    /**
     * 关联属性字符串
     */
    private String dependenciesStr;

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
