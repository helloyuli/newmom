package com.cnatii.mom.common.product.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 款式工序法分析表DTO
 * </p>
 *
 * @author WangY
 * @since 2023-12-05
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelAnalysisViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

    /**
     * 款式工序分析主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 阶段
     */
    private Integer stage;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 冻结状态(0未冻结|1已冻结)
     */
    private Boolean freezeStatus;

    /**
     * 冻结状态名称
     */
    private String freezeStatusName;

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
     * 阶段名称
     */
    private String stageName;

    /**
     * 状态名称
     */
    private String statusName;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 品类
     * */
    private String styleClassify;

    /**
     * 品类主键
     */
    private String styleClassifyName;

    /**
     * 上下装-字典表详情-name
     */
    private String udClothingDictionaryDetailName;

    /**
     * 基础数据品牌
     */
    private String brandName;

    /**
     * 季度-字典表详情-name
     */
    private String quarterDictionaryDetailName;

    /**
     * 面料类型-字典表详情name
     */
    private String fabricTypeDictionaryDetailName;

    /**
     * 图片
     * */
    private List<String> image;

    /**
     * 款式阶段
     * */
    private String stageDictionaryDetailName;

    /**
     * 款式性别
     * */
    private String sexDictionaryDetailName;

    /**
     * 针梭织主键
     * */
    private String knitWovenDictionaryDetailCode;

    /**
     * 款式针梭织
     * */
    private String knitWovenDictionaryDetailName;

    /**
     * 款式业务板块
     * */
    private String businessPieceName;

    /**
     * 款式系列
     * */
    private String seriesName;

    /**
     * 款式主题名称
     */
    private String topicName;

    /**
     * 故事包
     */
    private String storyPack;

    /**
     * 上市时间
     */
    private LocalDateTime listTime;

    /**
     * 颜色列表
     * */
    private List<ModelColourGroupViewDto> colorList;

    /**
     * 货号
     * */
    private String articleNo;

    /**
     * 颜色
     * */
    private String colourDetails;

    /**
     * 货号和款式工序分析主键组合的参数
     * */
    private String param;

    /**
     * 前端所需按钮判断的状态
     * */
    private Integer btnsStatus;

    /**
     * 宽放
     * */
    private BigDecimal timeAllowance;

    /**
     * 订单系数
     * */
    private BigDecimal orderCoefficient;

    /**
     * 秒标准工价
     * */
    private BigDecimal secondStandPrice;

    /**
     * 货号状态表主键
     * */
    private String articleStatusId;

    /**
     * 图片列表
     * */
    private List<String> imageList;

    /**
     * 工价总额
     */
    private BigDecimal sumWages;

    /**
     * 是否存在人机的状态
     * */
    private Integer existRankFlag;

    /**
     * 存在人机状态名称
     */
    private String existRankFlagName;

    /**
     * 是否存在派工的状态(0-否,1-是,2-部分同步)
     */
    private Integer existDispatchFlag;

    /**
     * 存在派工状态名称
     * */
    private String existDispatchFlagName;

    /**
     * 配套派工状态名称(未同步，部分同步，已同步)
     * */
    private String matchingDispatchStatusName;

    /**
     * 货号状态表更新人
     * */
    private String articleUpdateName;

    /**
     * 货号状态表更新时间
     * */
    private String articleUpdateTime;

    /**
     * 货号分析表状态
     */
    private Integer articleStatus;

    /**
     * 货号分析表审核状态
     * */
    private Integer articleAuditStatus;

    /**
     * 货号分析表审核状态名称
     * */
    private String articleAuditStatusName;

    /**
     * 是否同步状态
     */
    private Integer syncFlag;

    /**
     * 是否同步状态-中文
     * */
    private String syncFlagName;

    /**
     * 确认人
     * */
    private String confirmPerson;

    /**
     * 确认人名称
     * */
    private String confirmPersonName;

    /**
     * 确认完成时间
     * */
    private LocalDateTime confirmTime;

    /**
     * 提交状态
     * */
    private Integer auditSubmitFlag;

    /**
     * 数据行颜色
     * */
    private Integer rowColorType;

    /**
     * 预估工价
     * */
    private BigDecimal estimateWages;


    /**
     * 套装标识
     */
    private String suit;

    /**
     * 工段列
     */
    private String workshopName;

    /**
     * 工段id
     */
    private String workshop;

    /**
     * 是否拆分按照货号推送工价(默认0:否 1:是)
     */
    private Boolean splitArticleNoStatus;

    /**
     * 是否拆分按照货号推送工价(默认0:否 1:是)
     */
    private String splitArticleNoStatusName;

    /**
     * 生产订单数量
     */
    private Integer orderQuantity;

    /**
     * 货号审核列表
     */
    private List<ModelAnalysisOperateAuditViewDto> auditList;

    /**
     * 生产货号
     */
    private String produceArticleNo;

    /**
     * 版本号
     */
    private Integer versionNumber;
}
