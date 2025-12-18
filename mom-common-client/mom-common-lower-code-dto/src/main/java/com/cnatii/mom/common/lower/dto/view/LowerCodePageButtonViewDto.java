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
 * 页面按钮表DTO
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
public class LowerCodePageButtonViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 按钮主键
     */
    private String id;

    /**
     * 页面主键
     */
    private String pageId;

    /**
     * 按钮类型(1-页面按钮，2-行内按钮)
     */
    private Integer buttonType;

    /**
     * 调用方法类型
     */
    private String funType;

    /**
     * 按钮名称
     */
    private String title;

    /**
     * 跳转类型(1-普通API调用,2-跳转具体页面)
     */
    private Integer targetType;

    /**
     * 目标页面主键
     */
    private String targetPageId;

    /**
     * 按钮调用API
     */
    private String interfaceId;

    /**
     * 调用的API
     */
    private String url;

    /**
     * 父按钮主键（当按钮类型为跳转表格时，存在子按钮）
     */
    private String parentButtonId;

    /**
     * 下载页面模板主键
     */
    private String templateId;

    /**
     * 按钮的额外配置
     */
    private transient Object modalConfig;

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
