package com.cnatii.mom.common.data.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 跳码配置基础码表DTO
 * </p>
 *
 * @author hucj
 * @since 2025-08-05
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DataJumpYardSizeQueryDto extends CommonQueryDto implements Serializable {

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
     * 部件主键
     */
    private String id;

    /**
     * 租户ID
     */
    private String tenantId;


    /**
     * 跳码配置主表ID
     */
    private String jumpYardId;


    /**
     * 度量方法
     */
    private String measurementMethhod;


    /**
     * 部位代码
     */
    private String partCode;


    /**
     * 部位代码说明
     */
    private String partCodeMemo;


    /**
     * 排序号
     */
    private Integer sortNum;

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
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
