package com.cnatii.mom.common.data.dto.query;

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
 * 款式分类DTO
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DataStyleClassifyQueryDto implements Serializable {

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
     * 面辅料分类主键
     */
    private String id;

    /**
     * 面辅料分类主键列表
     */
    private List<String> idList;
    /**
     * 不等于
     * */
    private String neId;

    /**
     * 分类名称
     */
    private String name;

    /**
     * 名称列表
     * */
    private List<String> nameList;

    /**
     * 分类代码
     */
    private String code;
    /**
     * 精准匹配
     */
    private String eqCode;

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
    private Boolean lastNode;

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
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
