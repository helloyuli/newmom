package com.cnatii.mom.common.pdm.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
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
public class ModelSamplingTaskQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID = 1L;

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
     * 款式主键
     */
    private String modelId;
    /**
     * 款式主键列表
     */
    private List<String> modelIdList;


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
     * 打样任务状态(0-欠纸样,1-待裁剪,2-生产中,3-已完成,4-待上衣)
     */
    private Byte neSamplingStatus;
    private List<Byte> samplingStatusList;

    /**
     * 齐套状态(0-待齐套,1-已齐套)
     */
    private Boolean kittingStatus;

    /**
     * 是否急单(1-是,0-否)
     */
    private Boolean urgentSign;

    /**
     * 当前流程节点
     */
    @QueryWrapperConfig(field = "current_process_node", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String currentProcessNode;

    /**
     * 节点为空的数据
     */
    @QueryWrapperConfig(ignore = true)
    private Boolean isNotBankCurrentProcessNode;

    /**
     * 默认责任人主键（这边需要冗余一个当前节点的负责人id,因为后面会大量用到查询对应登录用户报工、我的代办之类的）
     */
    private String defaultResponsibilityPersonId;
    /**
     * 默认责任人主键模糊查询
     */
    @QueryWrapperConfig(field = "default_responsibility_person_id", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String likeDefaultResponsibilityPersonId;

    /**
     * 流程配置默认责任人主键模糊查询
     */
    @QueryWrapperConfig(ignore = true)
    private String proocessLikeDefaultResponsibilityPersonId;

    /**
     * 报工完成(0-未完成,1-已完成)
     */
    private Boolean reportCompleteStatus;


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
     * 创建时间
     */
    private LocalDateTime createTime;
    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;



    /**
     * 是否追单(0:否 1:是)
     */
    private Boolean chaseOrder;

    /**
     * 流程配置完成标识
     */
    @QueryWrapperConfig(ignore = true)
    private Byte modelTaskFlag;


    /**
     * 流程配置完成标识
     */
    @QueryWrapperConfig(ignore = true)
    private List<Byte> modelTaskFlagList;


    /**
     * 完成状态(0:未完成 1:已完成)
     */
    private Boolean completeStatus;

    /**
     * 季度-字典表详情-code
     */
    private String quarterDictionaryDetailCode;

    private List<String> quarterDictionaryDetailCodeList;

    /**
     * 阶段-字典表详情-code
     */
    private String stageDictionaryDetailCode;

    private List<String> stageDictionaryDetailCodeList;

    /**
     * 品牌
     */
    private String brandId;

    private List<String> brandIdList;

    /**
     * 品名
     */
    @QueryWrapperConfig(field = "style_classify_name", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String styleClassifyName;

    /**
     * 品名列表
     */
    private List<String> styleClassifyNameList;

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
     * 基础数据流程配置表Id
     */
    private String dataProcessConfigId;
    private List<String> dataProcessConfigIdList;

    /**
     * 流程配置任务(0-待开始,1-进行中,2-完成)
     */
    private Byte neModelTaskFlag;
    /**
     * 打板状态(0-待分配 1-已分配  2-已完成)
     */
    private Integer processStatus;

    /**
     * 缝制阶段标识(0-待排产，1-待生产，2-生产中，3-已完成)
     */
    private String sewingStageFlag;
    /**
     * 缝制工ID
     */
    private String sewingUserId;

    /**
     * 工序名
     */
    private String processCode;

    /**
     * 基础数据业务板块-主键
     */
    @QueryWrapperConfig(ignore = true)
    private String businessPieceId;

    /**
     * 针梭织-字典表详情-code
     */
    @QueryWrapperConfig(ignore = true)
    private String knitWovenDictionaryDetailCode;

    /**
     * 部门ID
     */
    @QueryWrapperConfig(ignore = true)
    private String deptId;

    /**
     * 系列名称
     */
    @QueryWrapperConfig(ignore = true)
    private String seriesName;

    /**
     * 款式代码
     */
    @QueryWrapperConfig(ignore = true)
    private String likeModelCode;

    /**
     * 产品线
     */
    private String productLine;

    /**
     * 模糊匹配货号
     */
//    @QueryWrapperConfig(ignore = true)
    private String likeArticleNo;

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
     * 产前任务id
     */
    private List<String> preJobIdList;

    /**
     * 复版次数
     */
    private Integer reproduceTimes;

    /**
     * 任务确认完成状态时间
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> taskFlagConfirmDateList;


    /**
     * 报工查询时间
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> seamingReportDateList;
}
