package com.cnatii.mom.common.product.dto.modify;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 产前计划DTO
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class PrePlanModifyDto implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 是否跳过自动填充数据（更新人，更新时间等）
     */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 计划单号
     */
    private String planNo;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 品类主键
     */
    private String styleClassifyId;

    /**
     * 品类-name
     */
    private String styleClassifyName;

    /**
     * 基础数据品牌-主键
     */
    private String brandId;

    /**
     * 品牌-name
     */
    private String brandName;

    /**
     * 季度-字典表详情-name
     */
    private String quarterDictionaryDetailName;

    /**
     * 季度-字典表详情-code
     */
    private String quarterDictionaryDetailCode;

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
     * 尺码信息
     */
    private List<PrePlanSizeModifyDto> prePlanSizePutVos;

    /**
     * bom信息
     */
    private List<PrePlanBomModifyDto> prePlanBomPutVos;

    /**
     * 印绣花信息
     */
    private List<PrePlanPrintInfoModifyDto> prePlanPrintInfoPutVos;

    /**
     * 计划配置
     */
    private List<PrePlanConfModifyDto> prePlanConfPutVos;

    /**
     * 备注
     * */
    private String memo;

    /**
     * 对接人
     * */
    private String contactPerson;

    /**
     * 对接人名称
     * */
    private String contactPersonName;

    /**
     * 封样预计完成时间
     * */
    private LocalDate sealedSampleFinishDate;

    /**
     * 产前样预计完成时间
     * */
    private LocalDate preProductSampleFinishDate;

    /**
     * 下发状态(0-未下发,1-已下发)
     * */
    private Integer dispatchStatus;
}
