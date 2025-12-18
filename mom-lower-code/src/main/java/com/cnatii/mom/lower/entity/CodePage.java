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
 * 页面表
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
public class CodePage implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 页面表主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 主页面主键
     */
    private String parentId;

    /**
     * 页面名称
     */
    private String name;

    /**
     * 模块主键
     */
    private String modelId;

    /**
     * 仅展示数据
     */
    private Byte onlyData;

    /**
     * 缩写名称
     */
    private String shortName;

    /**
     * 页面类型
     */
    private String pageType;

    /**
     * 页面配置
     */
    private String tableConfig;

    /**
     * 接口主键
     */
    private String interfaceId;

    /**
     * 通用接口接口类型
     */
    private String commonInterfaceType;

    /**
     * 组件主键
     */
    private String componentId;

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
