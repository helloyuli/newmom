package com.cnatii.mom.common.wms.dto.query;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * WMS松布管理明细DTO
 * </p>
 *
 * @author lfh
 * @since 2024-06-18
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class RelaxClothDetailQueryDto extends CommonQueryDto implements Serializable {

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
     * 松布管理明细id
     */
    private String id;

    /**
     * 松布管理明细id列表
     */
    private List<String> idList;

    /**
     * 租户ID
     */
    private String tenantId;
    /**
     * 精准匹配
     */
    private String eqTenantId;

    /**
     * 松布管理id
     */
    private String relaxClothId;
    /**
     * 精准匹配
     */
    private String eqRelaxClothId;
    /**
     * 松布管理id列表
     */
    private List<String> relaxClothIdList;

    /**
     * 卷号
     */
    private String volumeNumber;
    /**
     * 精准匹配
     */
    private String eqVolumeNumber;

    /**
     * 缸号
     */
    private String deliveryDyelot;
    /**
     * 精准匹配
     */
    private String eqDeliveryDyelot;

    /**
     * 码长
     */
    private BigDecimal codeLength;

    /**
     * 松布开始时间
     */
    private LocalDateTime relaxClothStartTime;

    /**
     * 松布结束时间
     */
    private LocalDateTime relaxClothEndTime;

    /**
     * 松布静置完成日期
     */
    private LocalDateTime relaxClothQuietTime;

    /**
     * 大于松布静置完成日期
     */
    private LocalDateTime gtRelaxClothQuietTime;

    /**
     * 小于松布静置完成日期
     */
    private LocalDateTime ltRelaxClothQuietTime;

    /**
     * 松布完成日期
     */
    private LocalDate relaxClothFinishTime;

    /**
     * 备注
     */
    private String remarks;
    /**
     * 精准匹配
     */
    private String eqRemarks;

    /**
     * 创建人
     */
    private String creator;
    /**
     * 精准匹配
     */
    private String eqCreator;

    /**
     * 创建人名称
     */
    private String createName;
    /**
     * 精准匹配
     */
    private String eqCreateName;

    /**
     * 修改人
     */
    private String updater;
    /**
     * 精准匹配
     */
    private String eqUpdater;

    /**
     * 修改人名称
     */
    private String updateName;
    /**
     * 精准匹配
     */
    private String eqUpdateName;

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

    /**
     * 发货单详情id
     */
    private String shippingOrderDetailsId;

}
