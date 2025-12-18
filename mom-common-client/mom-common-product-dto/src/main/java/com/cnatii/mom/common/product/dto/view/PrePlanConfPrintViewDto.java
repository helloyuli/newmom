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
 * 产前任务-菲票表DTO
 * </p>
 *
 * @author lfh
 * @since 2024-10-17
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class PrePlanConfPrintViewDto implements Serializable {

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
     * 计划尺码主键
     */
    private String planSizeId;

    /**
     * 产前任务主键
     */
    private String jobId;

    /**
     * 流程编码
     */
    private String processCode;

    /**
     * 流程名称
     */
    private String processName;

    /**
     * 打印次数
     */
    private Integer printNum;

    /**
     * 数量
     */
    private Integer quantity;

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
     * 是否报工完成(0-否,1-是)
     * */
    private Integer finishFlag;

    /**
     * 尺码
     * */
    private String measure;

    /**
     * 颜色
     * */
    private String color;

    /**
     * 款号
     * */
    private String modelCode;

    /**
     * 品名
     * */
    private String styleClassifyName;

    /**
     * 季度
     * */
    private String quarterDictionaryDetailName;

    /**
     * 品牌
     * */
    private String brandName;

    /**
     * 二维码编码
     * */
    private String qrCode;

    /**
     * 任务单号
     */
    private String jobNo;

    /**
     * 计划完成时间
     */
    private LocalDate planFinishDate;

    /**
     * 完成数量
     * */
    private Integer finishCount;


    /**
     * 图片列表
     */
    private List<String> imageUrlList;
}
