package com.cnatii.mom.common.product.dto.add;

import com.cnatii.mom.common.product.dto.view.ModelDispatchHangerViewDto;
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
 * 款式信息-车缝派工DTO
 * </p>
 *
 * @author LiYang
 * @since 2024-06-12
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelDispatchHangerAddDto implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 是否跳过自动填充数据（更新人，更新时间等）
     */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式基础信息主键
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 工序主键
     */
    private String processId;

    /**
     * 工序代码
     */
    private String processCode;

    /**
     * 工序名称
     */
    private String processName;

    /**
     * 派工人id,多个逗号隔开
     */
    private String userIds;

    /**
     * 派工人name,多个逗号隔开
     */
    private String userNames;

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

    private String lineId;
    /**
     * 产线名称
     */
    private String lineName;

    /**
     * 复制货号
     * */
    private String copyArticleNo;

    /**
     * 当前派工列表
     * */
    private transient List<ModelDispatchHangerViewDto> currentList;
}
