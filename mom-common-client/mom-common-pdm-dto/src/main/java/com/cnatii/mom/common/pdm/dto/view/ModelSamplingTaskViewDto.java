package com.cnatii.mom.common.pdm.dto.view;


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
 * 款式打样任务表DTO
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelSamplingTaskViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 业务逻辑样衣主键ID
     */
    private String sampleingTaskId;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式代码
     */
    private String modelCode;

    /**
     * 打样任务单号
     */
    private String samplingTaskNo;

    /**
     * 打样任务状态(0-欠纸样,1-待裁剪,2-生产中,3-已完成,4-待上衣)
     */
    private Byte samplingStatus;

    /**
     * 齐套状态(0-待齐套,1-已齐套)
     */
    private Boolean kittingStatus;

    /**
     * 是否急单(1-是,0-否)
     */
    private Boolean urgentSign;

    /**
     * 齐套完成时间
     */
    private LocalDateTime kittingTime;


    /**
     * 当前流程节点
     */
    private String currentProcessNode;

    /**
     * 默认责任人主键（这边需要冗余一个当前节点的负责人id,因为后面会大量用到查询对应登录用户报工、我的代办之类的）
     */
    private String defaultResponsibilityPersonId;


    /**
     * 报工完成(0-未完成,1-已完成)
     */
    private Boolean reportCompleteStatus;

    /**
     * 报工完成日期
     */
    private LocalDate reportCompleteDate;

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
     * 是否追单(0:否 1:是)
     */
    private Boolean chaseOrder;

    /**
     * 特殊需求转换id(我得代办，已完成用到)
     */
    private String processId;

    /**
     * 色组
     */
    private String colorName;

    /**
     * 色组数量
     */
    private Integer colorNameQuantity;

    /**
     * 面料状态(0:待齐套 1:已齐套)
     */
    private Integer fabricStatus;

    /**
     * 辅料状态(0:待齐套 1:已齐套)
     */
    private Integer accessoriesStatus;

    /**
     * 款式色组id
     */
    private String colorGroupId;

    /**
     * 备注
     */
    private String remark;

    /**
     * 订单交期
     */
    private LocalDate deliveryTime;

    /**
     * 开发订单状态(1-正常 2-暂停  3-中止 4-急单)
     */
    private Integer developOrderStatus;

    /**
     * 订单状态名称
     */
    private String developOrderStatusName;

    /**
     * 任务确认状态(1-待确定   2-已确定)
     */
    private Integer taskStatus;

    /**
     * 任务确认状态(1-待确定   2-已确定)
     */
    private String taskStatusName;

    /**
     * 复版(0-否 1-是)
     */
    private Boolean repeatType;

    /**
     * 阶段次数
     */
    private Integer frequency;


    /**
     * 查询冗余字段，不然多表联查有问题
     * 季度-字典表详情-code
     */
    private String quarterDictionaryDetailCode;

    /**
     * 季度-字典表详情-name
     */
    private String quarterDictionaryDetailName;

    /**
     * 品牌
     */
    private String brandId;

    /**
     * 品牌名称
     */
    private String brandName;

    /**
     * 阶段-字典表详情-code
     */
    private String stageDictionaryDetailCode;

    /**
     * 阶段-字典表详情-name
     */
    private String stageDictionaryDetailName;

    /**
     * 品名
     */
    private String styleClassifyName;

    /**
     * 款式图片集合
     */
    private List<String> imgUrlList;

    /**
     * 缝制任务分配人员(用‘,’拼接的集合)
     */
    private String personNameList;

    /**
     * 订单细码样衣任务总数
     */
    private Integer totalNum;


    /**
     * 产品线
     */
    private String productLine;

    /**
     * 是否套装(1-是,0-否)
     */
    private Boolean suitFlag;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 产前任务id
     */
    private String preJobId;

    /**
     * 复版次数
     */
    private Integer reproduceTimes;
}
