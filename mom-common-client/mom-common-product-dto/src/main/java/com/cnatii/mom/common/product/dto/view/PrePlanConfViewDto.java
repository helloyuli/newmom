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
 * 产前计划-计划配置DTO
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
public class PrePlanConfViewDto implements Serializable {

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
     * 产前计划主键
     */
    private String planId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 是否启用(0-否,1-是)
     */
    private Boolean activeFlag;

    /**
     * 流程编码
     */
    private String processCode;

    /**
     * 流程名称
     */
    private String processName;

    /**
     * 责任人
     */
    private String responsiblePerson;

    /**
     * 责任人名称
     */
    private String responsiblePersonName;

    /**
     * 计划完成时间
     */
    private LocalDate planFinishDate;

    /**
     * 确认人
     */
    private String confirmPerson;

    /**
     * 确认人名称
     */
    private String confirmPersonName;

    /**
     * 实际完成时间
     */
    private LocalDate realFinishDate;

    /**
     * 状态(0-未完成,1-已完成)
     */
    private Byte status;

    /**
     * 状态中文名称 (0-未完成,1-已完成)
     */
    private String statusName;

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
     * 附件地址
     */
    private List<String> fileUrl;

    /**
     * 确认按钮(0-启用,1-禁用)
     */
    private Integer btnsStatus;

    /**
     * 品牌-name
     */
    private String brandName;

    /**
     * 季度-字典表详情-name
     */
    private String quarterDictionaryDetailName;

    /**
     * 品类-name
     */
    private String styleClassifyName;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 计划单号
     */
    private String planNo;

    /**
     * 计划类型(1-产前会前, 2-产前会)
     * */
    private Integer processType;
    /**
     * 附件集合
     */
    private List<String> imgUrlList;


    /**
     * 排序
     * */
    private Integer sort;
}
