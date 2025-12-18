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
public class LowerCodePageButtonQueryDto implements Serializable {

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
     * 按钮主键
     */
    private String id;

    /**
     * 按钮主键列表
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
     * 按钮类型(1-页面按钮，2-行内按钮)
     */
    private Byte buttonType;

    /**
     * 调用方法类型
     */
    private String funType;
    /**
     * 精准匹配
     */
    private String eqFunType;

    /**
     * 按钮名称
     */
    private String title;
    /**
     * 精准匹配
     */
    private String eqTitle;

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
     * 精准匹配
     */
    private String eqInterfaceId;

    /**
     * 父按钮主键（当按钮类型为跳转表格时，存在子按钮）
     */
    private String parentButtonId;

    /**
     * 下载页面模板主键
     */
    private String templateId;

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
