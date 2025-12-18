package com.cnatii.mom.common.product.dto.add;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 款式基础信息-部件表DTO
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
public class ModelComponentAddDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式基础信息主键
     */
    private String modelId;

    /**
     * 部件主键
     */
    private String componentId;
    /**
     * 部件名称
     */
    private String componentName;
    /**
     * 部件代码
     */
    private String componentCode;

    /**
     * 阶段(1:工序分析;2:工序编排;3:工价创建;)
     */
    private Byte stage;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改人名称
     */
    private String updateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;


    /**
     * 部件主键列表
     */
    private transient List<ModelComponentListDto> componentList;

    /**
     * 排序序号
     */
    private Integer sortNumber;

}
