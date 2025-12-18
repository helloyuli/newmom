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
 * 核算明细表DTO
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
public class AccountingDetailQueryDto extends CommonQueryDto implements Serializable {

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
     * 业务分类
     */
    private String brandName;


    /**
     * 款式
     */
    private String styleClassifyName;

    /**
     * 季度-字典表详情-name
     */
    private String quarterDictionaryDetailName;
    /**
     * 季度-字典表详情-code
     */
    private String quarterDictionaryDetailCode;
    /**
     * 阶段-字典表详情-name
     */
    private String stageDictionaryDetailName;
    /**
     * 阶段-字典表详情-code
     */
    private String stageDictionaryDetailCode;
    /**
     * 单件加工费
     */
    private BigDecimal singleFee;


    /**
     * 订单总数量
     */
    private Long orderNum;

    /**
     * 系统订单总数量
     */
    private Long systemOrderNum;

    /**
     * 差异
     */
    private Long difference;

    /**
     * 裁剪平均工价
     */
    private BigDecimal averageCuttingLaborPrice;

    /**
     * 包装平均工价
     */
    private BigDecimal averagePackagingLaborPrice;

    /**
     * 车缝平均工价
     */
    private BigDecimal averageSewingLaborPrice;

    /**
     * 充绒平均工价
     */
    private BigDecimal averageDownFillingLaborPrice;

    /**
     * 大烫平均工价
     */
    private BigDecimal averageLargeIroningLaborPrice;

    /**
     * 模板机平均工价
     */
    private BigDecimal averageTemplateMachineLaborPrice;

    /**
     * 线外平均工价
     */
    private BigDecimal averageOffLineLaborPrice;

    /**
     * 车捆条平均工价
     */
    private BigDecimal averageSeamingBindingLaborPrice;

    /**
     * 验片平均工价
     */
    private BigDecimal averageInspectionLaborPrice;

    /**
     * 补片平均工价
     */
    private BigDecimal averagePatchworkLaborPrice;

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
