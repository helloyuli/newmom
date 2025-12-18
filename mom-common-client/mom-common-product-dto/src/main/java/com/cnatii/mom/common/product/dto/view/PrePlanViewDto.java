package com.cnatii.mom.common.product.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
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
public class PrePlanViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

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
     * 封样数量
     */
    private Integer sealedSampleNum;

    /**
     * 封样完成数量
     */
    private Integer sealedSampleCompletedNum;

    /**
     * 产前样数量
     */
    private Integer preProductSampleNum;

    /**
     * 产前样完成数量
     */
    private Integer preProductSampleCompletedNum;

    /**
     * 当前进度
     */
    private String currentProgress;

    /**
     * 当前责任人
     */
    private String currentResponsiblePerson;

    /**
     * 检验结果
     */
    private String inspectionResults;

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
     *  产前计划-尺码DTO
     */
    private List<PrePlanSizeViewDto> prePlanSizePutVos;

    /**
     *  产前计划-bomDTO
     */
    private List<PrePlanBomViewDto> prePlanBomPutVos;

    /**
     * 产前计划-印绣花信息DTO
     */
    private List<PrePlanPrintInfoViewDto> prePlanPrintInfoPutVos;

    /**
     * 产前计划-计划配置DTO
     */
    private List<PrePlanConfViewDto> prePlanConfPutVos;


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
     * 印绣花信息
     * */
    private String printInfo;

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

    /**
     * 下发状态中文
     * */
    private String dispatchStatusName;

    /**
     * 按钮类型
     * */
    private Integer btnsStatus;
}
