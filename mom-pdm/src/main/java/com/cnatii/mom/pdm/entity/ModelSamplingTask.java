package com.cnatii.mom.pdm.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 款式打样任务表
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ModelSamplingTask extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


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
     * 删除标识
     */
    @TableLogic
    @TableField("del_flag")
    private Boolean delFlag;

    /**
     * 是否追单(0:否 1:是)
     */
    private Boolean chaseOrder;

    /**
     * 面料状态(0:待齐套 1:已齐套)
     */
    private Integer fabricStatus;

    /**
     * 辅料状态(0:待齐套 1:已齐套)
     */
    private Integer accessoriesStatus;

    /**
     * 排产状态
     */
    private Boolean schedulingStatus;

    /**
     * 是否急单(1-是,0-否)
     */
    private Boolean urgentSign;


    /**
     * 确认状态(0-待确定   1-已确定)
     */
    private Boolean confirmStatus;


    /**
     * 订单交期
     */
    private LocalDate deliveryTime;

    /**
     * 开发订单状态(1-正常 2-暂停  3-中止 4-急单)
     */
    private Integer developOrderStatus;

    /**
     * 任务确认状态(1-待确定   2-已确定)
     */
    private Integer taskStatus;

    /**
     * 复版(0-否 1-是)
     */
    private Boolean repeatType;

    /**
     * 复版类型备注
     */
    private String repeatTypeMemo;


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
     * 品牌
     */
    private String brandId;

    /**
     * 阶段-字典表详情-code
     */
    private String stageDictionaryDetailCode;

    /**
     * 品名
     */
    private String styleClassifyName;

    /**
     * 备注
     */
    private String remark;

    /**
     * 产品线
     */
    private String productLine;


    /**
     * 颜色组主键
     */
    private String colorGroupId;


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
