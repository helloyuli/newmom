package com.cnatii.mom.common.crop.dto.modify;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 裁剪床次报工记录表DTO
 * </p>
 *
 * @author liyang
 * @since 2023-10-30
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class InstructFormRelationModifyDto implements Serializable {

    private static final long serialVersionUID=1L;

    /**
     * 裁剪指令单主键
     */
    private String id;

    /**
     * 租户id
     */
    private String tenantId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 裁剪指令单主键
     */
    private String instructFormId;

    /**
     * 指令单号(床次)
     */
    private Integer bedNum;

    /**
     * 款式号
     */
    private String modelCode;

    /**
     * 裁剪单号
     */
    private String cropCode;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 布种
     */
    private String partCode;

    /**
     * 裁次
     */
    private Integer cropTimes;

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

}
