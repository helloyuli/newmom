package com.cnatii.mom.product.vo.query;

import com.cnatii.mom.common.enums.product.UpdateStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

/**
 * @ClassName CropPlanInfoDto
 * @Description
 * @Author fyname
 * @Date 2023-11-12 15:40
 * @Version 1.0
 */

@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CropPlanInfoDto {

    /**
     * 添加，修改
     */
    private UpdateStatus updateStatus;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 工作指令单主键
     */
    private String instructFormId;


    /**
     * 创建人名称
     */
    private String createName;


    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private LocalDateTime createTime;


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
}
