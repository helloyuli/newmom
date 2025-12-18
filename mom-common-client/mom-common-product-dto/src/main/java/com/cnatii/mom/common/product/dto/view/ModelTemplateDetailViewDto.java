package com.cnatii.mom.common.product.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 模板管理明细表DTO
 * </p>
 *
 * @author WangY
 * @since 2024-08-27
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelTemplateDetailViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式模板主键
     */
    private String templateId;

    /**
     * 领用类型
     */
    private String receiveType;

    /**
     * 部位代码
     */
    private String partCode;

    /**
     * 部位名称
     */
    private String partName;

    /**
     * 设备代码
     */
    private String deviceCode;

    /**
     * 设备名称
     */
    private String deviceName;

    /**
     * 部位代码
     */
    private String partId;

    /**
     * 部位代码列表
     * */
    private List<String> partCodeList;

    /**
     * 部位名称列表
     * */
    private List<String> partNameList;

    /**
     * 尺码
     */
    private String measure;

    /**
     * 申请数量
     */
    private Long applyNumber;

    /**
     * 完成数量
     */
    private Long finishNumber;

    /**
     * 库存数量
     */
    private Long stockNumber;

    /**
     * 待归还数量
     * */
    private Long returnNumber;

    /**
     * 领用数量
     * */
    private Long lendNumber;

    /**
     * 废弃数量
     */
    private Long discardNumber;

    /**
     * 板材用量(张)
     */
    private Long boardQuantity;

    /**
     * 板材重量 两位小数(克)
     */
    private java.math.BigDecimal boardWeight;

    /**
     * 备注
     */
    private String memo;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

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
     * 款式代码
     */
    private String modelCode;

    /**
     * 品类名称
     */
    private String styleClassifyName;

    /**
     * 季度名称
     */
    private String quarterName;

    /**
     * 申请类型中文
     * */
    private String applyTypeName;


    /**
     * 计划完成日期
     */
    private LocalDate planFinishDate;

    /**
     * 实际完成日期
     */
    private LocalDate realFinishDate;

    /**
     * 领用类型中文
     * */
    private String receiveTypeName;

    /**
     * 领用类型对应的数量汇总
     * */
    private Integer countSummary;

    /**
     * 板材用量(吨)
     * */
    private BigDecimal boardTonQuantity;


    /**
     * 出借日期
     */
    private LocalDateTime lendDate;


    /**
     * 出借/归还人名称
     */
    private String lendPersonName;

    /**
     * 合并表格
     */
    private transient Object rowSelection_cellConfig;

    /**
     * 前端按钮
     */
    private String btnsStatus;

    /**
     * 尺码list
     */
    private List<String> measureList;

    /**
     * 申请类型(0-大货申请,1-研发申请,2-补充申请)
     */
    private Integer applyType;

}
