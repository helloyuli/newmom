package com.cnatii.mom.common.product.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 款式-加工方案DTO
 * </p>
 *
 * @author hcy
 * @since 2023-10-19
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelWorkSchemeViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 款式加工方案主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式基础信息主键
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
     * 品类name
     */
    private String styleClassifyName;

    /**
     * 上下装-字典表详情-name
     */
    private String udClothingName;

    /**
     * 订单数量(件)
     */
    private Integer orderNum;

    /**
     * 上线时间
     */
    private LocalDate releaseTime;

    /**
     * 裁剪注意事项
     */
    private String corpNote;

    /**
     * 排序
     */
    private Integer sort;

    /**
     * 加工方案列表  状态(1-完善中,2-已完善待审核 3-已审核)
     * 裁片流转完善列表 状态(1-待完善,2-待审核, 3-审核通过(已审核),4-审核不通过(拒绝))
     */
    private Integer status;


    /**
     * 套装标识单个
     */
    private String suit;


    private String statusName;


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
     * 季度
     */
    private String quarterDictionaryDetailName;
    /**
     * 主身面料
     */
    private String mainFabricName;


    /**
     * 款式-加工方案-(裁片流向状态表+时间)
     */
    private transient Object workshopCourseAndTimeObject;

    /**
     * 加工方案-裁片流向负责人
     */
    private transient Object workshopPrincipalObject;

    /**
     * statuus=3,拒绝原因
     */
    private String rejectReason;

    /**
     * 阶段-字典表详情-name
     * */
    private String stageDictionaryDetailName;

    /**
     * 款号+阶段组合字段
     * */
    private String modelCodeStage;
}
