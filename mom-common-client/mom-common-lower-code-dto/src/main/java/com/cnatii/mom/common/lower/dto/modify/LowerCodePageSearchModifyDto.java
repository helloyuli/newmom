package com.cnatii.mom.common.lower.dto.modify;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 页面选项表DTO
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
public class LowerCodePageSearchModifyDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 选项主键
     */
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
    private String fieldProps;

    /**
     * 关联属性字符串
     */
    private String dependenciesStr;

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
