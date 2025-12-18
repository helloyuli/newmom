package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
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
 * 款式信息-派工DTO
 * </p>
 *
 * @author leon
 * @since 2023-10-13
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelDispatchQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID=1L;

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
     * 工序库主键
     */
    private String processLibId;
    /**
     * 精准匹配
     */
    private String  eqProcessLibId;

    /**
     * 派工人id,多个逗号隔开
     */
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
}
