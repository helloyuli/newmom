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
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 款式打样任务流程配置表DTO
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
public class ModelSamplingTaskProocessQueryDto extends CommonQueryDto implements Serializable {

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
     * 基础数据流程配置表Id
     */
    private String dataProcessConfigId;
    private List<String> dataProcessConfigIdList;

    /**
     * 不等于基础数据流程配置表Id
     */
    @QueryWrapperConfig(field = "data_process_config_id", queryWrapperEnum = QueryWrapperEnum.NE)
    private String neDataProcessConfigId;

    /**
     * 租户号
     */
    private String tenantId;


    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式主键
     */
    private List<String> modelIdList;

    /**
     * 款式编号
     */
    @QueryWrapperConfig(field = "model_code", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String modelCode;


    /**
     * 打样任务主键
     */
    private String sampleingTaskId;
    private List<String> sampleingTaskIdList;


    /**
     * 流程名称
     */
    private String processName;


    /**
     * 是否启用(0-否,1-是)
     */
    private Boolean openFlag;

    /**
     * 排序号
     */
    private Integer sortNum;

    /**
     * 大于排序号
     */
    @QueryWrapperConfig(field = "sort_num", queryWrapperEnum = QueryWrapperEnum.GT)
    private Integer gtSortNum;
    /**
     * 大于排序号
     */
    @QueryWrapperConfig(field = "sort_num", queryWrapperEnum = QueryWrapperEnum.LT)
    private Integer ltSortNum;

    /**
     * 默认责任人主键
     */
    private String defaultResponsibilityPersonId;


    /**
     * 不等于默认责任人主键
     */
    @QueryWrapperConfig(ignore = true)
    private Boolean isBankDefaultResponsibilityPersonId;

    /**
     * 模糊查询-默认责任人主键
     */
    @QueryWrapperConfig(field = "default_responsibility_person_id", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String likeDefaultResponsibilityPersonId;


    /**
     * 默认责任人名称
     */
    private String defaultResponsibilityPersonName;


    /**
     * 计划开始时间
     */
    private Integer planBeginTime;

    /**
     * 计划结束时间
     */
    private Integer planFinishTime;

    /**
     * 计划开始提醒(0-关,1-开)
     */
    private Boolean planBeginReminderTimeFlag;

    /**
     * 提前预警天数
     */
    private Integer advanceWarningDays;

    /**
     * 实际开始时间
     */
    private LocalDateTime actualStartTime;

    /**
     * 实际结束时间
     */
    private LocalDateTime actualFinishTime;

    /**
     * 流程配置任务(0-待开始,1-进行中,2-完成)
     */
    private Byte modelTaskFlag;

    /**
     * 流程配置任务(0-待开始,1-进行中,2-完成)
     */
    private List<Byte> modelTaskFlagList;

    /**
     * 流程配置任务(0-待开始,1-进行中,2-完成)
     */
    @QueryWrapperConfig(field = "model_task_flag", queryWrapperEnum = QueryWrapperEnum.NE)
    private Byte neModelTaskFlag;

    /**
     * 备注
     */
    private String memo;


    /**
     * 附件
     */
    private String uploadFile;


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

    /**
     * 流程编码
     */
    private String processCode;
    private List<String> processCodeList;

    /**
     * 打样任务状态(0-欠纸样,1-待裁剪,2-生产中,3-已完成,4-待上衣)
     */
    private Byte neSamplingStatus;

    /**
     * 节点为空的数据
     */
    private Boolean isNotBankCurrentProcessNode;

    /**
     * 季度-字典表详情-code
     */
    private String quarterDictionaryDetailCode;

    /**
     * 季度-字典表详情-codeList
     */
    private List<String> quarterDictionaryDetailCodeList;

    /**
     * 品牌
     */
    private String brandId;

    /**
     * 品牌列表
     */
    private List<String> brandIdList;

    /**
     * 阶段-字典表详情-code
     */
    private String stageDictionaryDetailCode;

    /**
     * 阶段-字典表详情-codeList
     */
    private List<String> stageDictionaryDetailCodeList;

    /**
     * 确认人名称
     */
    private String confirmUserName;

    /**
     * 品名
     */
    private String styleClassifyName;

    /**
     * 品名列表
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> styleClassifyNameList;


    /**
     * 开发订单状态(1-正常 2-暂停  3-中止 4-急单)
     */
    private Integer developOrderStatus;

    /**
     * 针梭织-字典表详情-code
     */
    private String knitWovenCode;

    /**
     * 基础数据业务板块-主键
     */
    private String businessPieceId;

    /**
     * 系列名称
     */
    @QueryWrapperConfig(ignore = true)
    private String seriesName;


    /**
     * 产品线
     */
    @QueryWrapperConfig(ignore = true)
    private String productLine;

    /**
     * 齐套状态(0-待齐套,1-已齐套)
     */
    @QueryWrapperConfig(ignore = true)
    private Boolean kittingStatus;

    /**
     * 模糊匹配货号
     */
    @QueryWrapperConfig(ignore = true)
    private String likeArticleNo;

    /**
     * 模糊匹配货号
     */
    @QueryWrapperConfig(ignore = true)
    private String articleNo;

    /**
     * 复版(0-否 1-是)
     */
    @QueryWrapperConfig(ignore = true)
    private Boolean repeatType;

    /**
     * 更新时间起
     */
    private LocalDateTime startUpdateTime;

    /**
     * 更新时间止
     */
    private LocalDateTime endUpdateTime;


    /**
     * 实际完成时间时间起
     */
    private LocalDateTime startActualFinishTime;

    /**
     * 实际完成时间时间止
     */
    private LocalDateTime endActualFinishTime;


    /**
     * 完成班组Id
     */
    private String completeTeamId;
}
