package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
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
 * 封样物料管理DTO
 * </p>
 *
 * @author lfh
 * @since 2025-10-14
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class PreSampleMaterialManagementQueryDto extends CommonQueryDto implements Serializable {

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
     * 产前任务主键
     */
    private String preJobId;

    /**
     * 产前任务主键列表
     */
    private List<String> preJobIdList;


    /**
     * 款式bomid
     */
    private String modelBomId;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 款式主键
     */
    private List<String> modelIdList;

    /**
     * 款号-模糊匹配
     */
    @QueryWrapperConfig(ignore = true)
    private String likeModelCode;

    /**
     * 货号
     */
    private String articleNo;


    /**
     * 部位代码
     */
    private String partCode;


    /**
     * 使用部位
     */
    private String usedPart;


    /**
     * 物料类型
     */
    private String materialType;


    /**
     * 物料编码(基础数据-物料code)
     */
    private String materialCode;

    /**
     * 物料编码-模糊匹配
     */
    private String likeMaterialCode;

    /**
     * 物料名称(基础数据-物料name)
     */
    private String materialName;


    /**
     * 物料颜色
     */
    private String materialColor;


    /**
     * 单件用量
     */
    private String oneAmountUsed;


    /**
     * 每色组用量
     */
    private String colorGroupUsed;


    /**
     * 指定缸号
     */
    private String specifyCylinderNumber;


    /**
     * 编辑日期(指定缸号编辑最新时间)
     */
    private LocalDateTime specifyCylinderNumberEditTime;

    /**
     * 预计来料时间
     */
    private LocalDate expectedDeliveryDate;

    /**
     * 编辑日期(预计来料时间编辑最新时间)
     */
    private LocalDateTime expectedDeliveryDateEditTime;

    /**
     * 到料时间
     */
    private LocalDate deliveryDate;

    /**
     * 编辑日期(到料时间编辑最新时间)
     */
    private LocalDateTime deliveryDateEditTime;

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

    /**
     * 用量
     */
    private BigDecimal amountUsed;

    /**
     * 发料时间
     */
    private LocalDate issueDeliveryDate;

    /**
     * 封样单件用量
     */
    private BigDecimal sealedSampleAmountUsed;

    /**
     * 封样单件用量单位
     */
    private String sealedUnit;

    /**
     * 印绣花检测
     */
    private String embroideryDetection;

    /**
     * 备注
     */
    private String memo;
}
