package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 款式信息-车缝派工DTO
 * </p>
 *
 * @author LiYang
 * @since 2024-06-12
 */
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelDispatchHangerQueryDto extends CommonQueryDto implements Serializable {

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
     * 主键
     */
    private String id;

    /**
     * 主键列表
     */
    private List<String> idList;

    /**
     * 款式基础信息主键
     */
    private String modelId;
    /**
     * 精准匹配
     */
    private String  eqModelId;

    /**
     * 款号
     */
    private String modelCode;
    /**
     * 精准匹配
     */
    private String  eqModelCode;

    /**
     * 货号
     */
    private String articleNo;
    /**
     * 精准匹配
     */
    private String eqArticleNo;

    /**
     * 货号模糊查询
     */
    private String articleNoLike;

    /**
     * 工序主键
     */
    private String processId;
    /**
     * 精准匹配
     */
    private String  eqProcessId;

    /**
     * 工序代码
     */
    private String processCode;
    /**
     * 精准匹配
     */
    private String  eqProcessCode;

    /**
     * 工序名称
     */
    private String processName;

    /**
     * 派工人id,多个逗号隔开
     */
    @QueryWrapperConfig(field = "user_ids", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String userIds;

    /**
     * 派工人name,多个逗号隔开
     */
    private String userNames;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    private String lineId;

}
