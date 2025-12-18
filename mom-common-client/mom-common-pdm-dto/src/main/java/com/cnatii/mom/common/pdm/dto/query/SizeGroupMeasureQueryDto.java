package com.cnatii.mom.common.pdm.dto.query;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 款式尺寸库-关联尺码DTO
 * </p>
 *
 * @author hcy
 * @since 2024-07-04
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class SizeGroupMeasureQueryDto extends CommonQueryDto implements Serializable {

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
     * 款式尺码Id
     */
    private String id;

    /**
     * 款式尺码Id列表
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;


    /**
     * 款式尺寸库主键
     */
    private String sizeGroupId;


    /**
     * 尺码类型-字典表详情-name
     */
    private String sizeDetailName;


    /**
     * 尺码类型-字典表详情-code
     */
    private String sizeDetailCode;


    /**
     * 基础数据-尺码id
     */
    private String dataSizeId;


    /**
     * 基础数据-尺码name
     */
    private String dataSizeName;


    /**
     * 排序
     */
    private Integer sort;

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
