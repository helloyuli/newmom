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
 * 物料领料明细DTO
 * </p>
 *
 * @author hcy
 * @since 2024-07-01
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class MaterialPickingDetailQueryDto extends CommonQueryDto implements Serializable {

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
     * 领料单详情明细主键
     */
    private String id;

    /**
     * 领料单详情明细主键列表
     */
    private List<String> idList;

    /**
     * 租户id
     */
    private String tenantId;


    /**
     * 物料单明细主键
     */
    private String pdmMaterialId;
    private List<String> pdmMaterialIdList;


    /**
     * 物料编码
     */
    private String materialCode;


    /**
     * 物料名称
     */
    private String materialName;


    /**
     * 领料人
     */
    private String picker;


    /**
     * 领料人名称
     */
    private String pickerName;


    /**
     * 库存数量
     */
    private Integer inventoryNumber;

    /**
     * 出库数量
     */
    private Integer outboundNumber;

    /**
     * 剩余数量
     */
    private Integer surplusNumber;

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
