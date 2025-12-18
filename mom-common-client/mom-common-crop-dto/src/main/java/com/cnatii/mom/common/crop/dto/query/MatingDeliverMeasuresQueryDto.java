package com.cnatii.mom.common.crop.dto.query;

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
 * 配套交接尺码配套数表DTO
 * </p>
 *
 * @author hcy
 * @since 2025-07-18
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class MatingDeliverMeasuresQueryDto extends CommonQueryDto implements Serializable {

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
     * 租户号
     */
    private String tenantId;


    /**
     * 交接表主键
     */
    private String matingDeliverId;
    /**
     * 交接表主键
     */
    private List<String> matingDeliverIdList;


    /**
     * 交接单号
     */
    private String matingDeliverCode;


    /**
     * 款式主键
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
     * 尺码
     */
    private String measures;


    /**
     * 尺码配套数
     */
    private Integer matingNum;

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
