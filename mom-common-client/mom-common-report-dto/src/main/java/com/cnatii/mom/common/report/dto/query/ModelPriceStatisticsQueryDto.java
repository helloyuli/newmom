package com.cnatii.mom.common.report.dto.query;

import lombok.*;
import lombok.experimental.Accessors;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.io.Serial;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 货号工价统计表DTO
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelPriceStatisticsQueryDto extends CommonQueryDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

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
     * 月份
     */
    private String month;


    /**
     * 款号
     */
    private String modelCode;

    /**
     * 款号列表
     * */
    private List<String> modelCodeList;

    /**
     * 货号
     */
    private String articleNo;


    /**
     * 颜色
     */
    private String colorDetail;


    /**
     * 订单总数量
     */
    private Long sumOrderNum;

    /**
     * 入库数量
     */
    private Integer quantityReceived;

    /**
     * 裁床单价
     */
    private BigDecimal cuttingBedUnitPrice;

    /**
     * 补片单价
     */
    private BigDecimal patchworkUnitPrice;

    /**
     * 验片单价
     */
    private BigDecimal unitPriceOfInspectedPieces;

    /**
     * 车缝单价
     */
    private BigDecimal sewingUnitPrice;

    /**
     * 充绒单价
     */
    private BigDecimal downFillingUnitPrice;

    /**
     * 模板机单价
     */
    private BigDecimal templateMachineUnitPrice;

    /**
     * 配套线外组单价
     */
    private BigDecimal accessoryLineExternalTeamUnitPrice;

    /**
     * 大烫单价
     */
    private BigDecimal largeIroningUnitPrice;

    /**
     * 包装单价
     */
    private BigDecimal packagingUnitPrice;

    /**
     * 烫画单价
     */
    private BigDecimal heatTransferUnitPrice;

    /**
     * 贴膜冲孔激光切工价
     */
    private BigDecimal laminationLaborPrice;

    /**
     * 无缝/热压工价
     */
    private BigDecimal heatPressLaborPrice;

    /**
     * 车捆条单价
     */
    private BigDecimal seamingBindingUnitPrice;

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
