package com.cnatii.mom.common.lower.dto.query;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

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
public class LowerCodePageSearchQueryDto implements Serializable {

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
     * 选项主键
     */
    private String id;

    /**
     * 选项主键列表
     */
    private List<String> idList;

    /**
     * 页面主键
     */
    private String pageId;
    /**
     * 精准匹配
     */
    private String eqPageId;

    /**
     * 选项代码
     */
    private String dataIndex;
    /**
     * 精准匹配
     */
    private String eqDataIndex;

    /**
     * 选项名称
     */
    private String title;
    /**
     * 精准匹配
     */
    private String eqTitle;

    /**
     * 格数(可以理解为宽度，总共24格)
     */
    private Integer col;

    /**
     * 选项类型
     */
    private String valueType;
    /**
     * 精准匹配
     */
    private String eqValueType;

    /**
     * 初始值
     */
    private String initValue;
    /**
     * 精准匹配
     */
    private String eqInitValue;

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
     * 精准匹配
     */
    private String eqCreator;

    /**
     * 修改人
     */
    private String updater;
    /**
     * 精准匹配
     */
    private String eqUpdater;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
