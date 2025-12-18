package com.cnatii.mom.common.crop.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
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
 * 裁片验片退供应商DTO
 * </p>
 *
 * @author hcy
 * @since 2025-08-11
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DispatchReturnSupplierQueryDto extends CommonQueryDto implements Serializable {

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
     * 菲票包码ID
     */
    private String instructFormPrintId;
    /**
     * 菲票包码ID
     */
    private List<String> instructFormPrintIdList;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 款号
     */
    @QueryWrapperConfig(field = "model_code", queryWrapperEnum = QueryWrapperEnum.LIKE)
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
     * 颜色
     */
    private String color;


    /**
     * 布种
     */
    private String partCode;


    /**
     * 品名
     */
    private String styleClassifyName;


    /**
     * 款式部位主键
     */
    private String modelPartId;


    /**
     * 款式部位编码
     */
    private String modelPartCode;


    /**
     * 款式部位名称
     */
    private String modelPartName;


    /**
     * 供应商ID
     */
    private String customerId;


    /**
     * 供应商名称
     */
    private String customerName;


    /**
     * 床次
     */
    private Integer bedNumber;

    /**
     * 件数
     */
    private Integer number;

    /**
     * 顺序号
     */
    private Integer nextId;

    /**
     * 编码
     */
    private String code;

    /**
     * 退供发出状态(0-发出|1-回收)
     */
    private Boolean fallbackStatus;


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
