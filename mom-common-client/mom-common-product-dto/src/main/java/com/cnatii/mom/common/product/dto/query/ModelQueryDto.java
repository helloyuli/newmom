package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 款式基础信息DTO
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelQueryDto extends CommonQueryDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    /**
     * @Description: 款号或品名搜索条件
     * @Author: sxm
     * @Date: 2024/8/7 13:22
     */
    @QueryWrapperConfig(ignore = true)
    private String searchCriteria;
    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;

    /**
     * 款式id
     */
    @QueryWrapperConfig(ignore = true)
    private String modelId;

    /**
     * 款式id
     */
    @QueryWrapperConfig(field = "id", queryWrapperEnum = QueryWrapperEnum.NE)
    private String neModelId;

    /**
     * 主键
     */
    @QueryWrapperConfig(field = "id", queryWrapperEnum = QueryWrapperEnum.EQ)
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
     * 款号
     */
    private String modelCode;

    /**
     * 款式code-模糊
     */
    @QueryWrapperConfig(field = "model_code", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String likeModelCode;

    /**
     * 款号列表
     */
    private List<String> modelCodeList;


    /**
     * 款号列表
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> likeLeftModelCodeList;

    /**
     * 款号
     */
    private String eqModelCode;

    /**
     * 来源类型：ESCM、MES
     */
    private String sourceType;

    /**
     * 品类主键
     */
    private String styleClassifyId;
    /**
     * 精准匹配
     */
    private String eqStyleClassifyId;

    /**
     * 品名
     */
    private String eqStyleClassifyName;

    /**
     * 品名(模糊搜索)
     */
    @QueryWrapperConfig(field = "style_classify_name", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String styleClassifyName;

    /**
     * 品名集合
     */
    @QueryWrapperConfig(field = "style_classify_name", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> styleClassifyNameList;

    /**
     * 基础数据品牌-主键
     */
    private String brandId;
    /**
     * 基础数据品牌-主键
     */
    private String eqBrandName;
    /**
     * 基础数据品牌集合
     */
    @QueryWrapperConfig(field = "brand_name", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> brandNameList;
    /**
     * 精准匹配
     */
    private String eqBrandId;

    /**
     * 基础数据品牌list
     */
    private List<String> brandIdList;


    /**
     * 季度-字典表详情-code
     */
    private String quarterDictionaryDetailCode;

    /**
     * 季度-字典表详情-name
     */
    private String quarterDictionaryDetailName;
    /**
     * 精准匹配
     */
    private String eqQuarterDictionaryDetailCode;

    /**
     * 季度-字典表详情list
     */
    private List<String> quarterDictionaryDetailCodeList;

    @QueryWrapperConfig(field = "quarter_dictionary_detail_name", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> quarterDictionaryDetailNameList;


    /**
     * 阶段-字典表详情-code
     */
    private String stageDictionaryDetailCode;
    /**
     * 阶段-字典表详情-name
     */
    private String stageDictionaryDetailName;
    /**
     * 精准匹配
     */
    private String eqStageDictionaryDetailCode;

    /**
     * 阶段-字典表详情-code集合
     */
    private List<String> stageDictionaryDetailCodeList;

    /**
     * 不等于阶段-字典表详情-code集合
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> notStageDictionaryDetailCodeList;

    /**
     * 阶段-字典表详情-name
     */
    @QueryWrapperConfig(field = "stage_dictionary_detail_name", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> stageDictionaryDetailNameList;

    /**
     * 性别-字典表详情-code
     */
    private String sexDictionaryDetailCode;
    /**
     * 精准匹配
     */
    private String eqSexDictionaryDetailCode;


    /**
     * 上下装-字典表详情-code
     */
    private String udClothingDictionaryDetailCode;
    private List<String> udClothingDictionaryDetailCodeList;
    /**
     * 精准匹配
     */
    private String eqUdClothingDictionaryDetailCode;


    /**
     * 针梭织-字典表详情-code
     */
    private String knitWovenDictionaryDetailCode;
    /**
     * 精准匹配
     */
    private String eqKnitWovenDictionaryDetailCode;

    /**
     * 基础数据业务板块-主键
     */
    private String businessPieceId;
    /**
     * 精准匹配
     */
    private String eqBusinessPieceId;

    /**
     * 基础数据业务板块-name
     */
    private String businessPieceName;

    /**
     * 基础数据业务板块-name
     */
    private String likeBusinessPieceName;


    /**
     * 基础数据系列-主键
     */
    private String seriesId;
    /**
     * 精准匹配
     */
    private String eqSeriesId;

    /**
     * 基础数据主题-主键
     */
    private String topicId;
    private String eqTopicId;

    /**
     * 主身面料
     */
    private String mainFabricId;
    private String mainFabricName;


    /**
     * 故事包
     */
    private String storyPack;
    /**
     * 精准匹配
     */
    private String eqStoryPack;

    /**
     * 跨界
     */
    private String crossBoundary;
    /**
     * 精准匹配
     */
    private String eqCrossBoundary;

    /**
     * 上市时间
     */
    private LocalDateTime listTime;

    /**
     * 设计师
     */
    private String designer;
    /**
     * 精准匹配
     */
    private String eqDesigner;

    /**
     * 创建人
     */
    private String creator;
    /**
     * 精准匹配
     */
    private String eqCreator;

    /**
     * 创建人名称
     */
    private String createName;
    /**
     * 精准匹配
     */
    private String eqCreateName;

    /**
     * 修改人
     */
    private String updater;
    /**
     * 精准匹配
     */
    private String eqUpdater;

    /**
     * 修改人名称
     */
    private String updateName;
    /**
     * 精准匹配
     */
    private String eqUpdateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;


    /**
     * 宽放
     */
    private BigDecimal timeAllowance;

    /**
     * 订单系数
     */
    private BigDecimal orderCoefficient;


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
     * 创建时间（起止）--> 要么都填 2025-08-20
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> selectCreateTime;


    /**
     * 上市时间起
     */
    private LocalDate startListTime;
    /**
     * 上市时间止
     */
    private LocalDate endListTime;



    /**
     * 货号
     */
    @QueryWrapperConfig(ignore = true)
    private String articleNo;

    /**
     * 派工状态
     */
    @QueryWrapperConfig(ignore = true)
    private Byte dispatchStatus;

    /**
     * 工段id
     */
    @QueryWrapperConfig(ignore = true)
    private String workshopId;


    /**
     * 注:款式工序-->款式选择用到的
     * 款式选择类型-->  true-只查询当前的款式  false或者不填 查询 其他款式选择
     */
    @QueryWrapperConfig(ignore = true)
    private Boolean selectType;

    /**
     * 上市时间（起止）--> 要么都填
     */
    @QueryWrapperConfig(ignore = true)
    private List<LocalDate> selectListTime;

    /**
     * 客户名称
     */
    private String customer;

    /**
     * 款式状态(0-待确认,1-已确认)
     */
    private Boolean modelStatus;

    /**
     * 版师名称
     */
    private String patternMakerName;

    /**
     * 跟单员
     */
    private String merchandiserName;

    /**
     * 交期
     */
    private String deliveryDate;

    /**
     * 交期
     */
    private LocalDate startDeliveryDate;

    /**
     * 交期
     */
    private LocalDate endDeliveryDate;


    /**
     * 版师id
     */
    private List<String> patternMakerList;

    /**
     * 跟单员id
     */
    private String merchandiser;

    /**
     * 跟单员id集合
     */
    private List<String> merchandiserList;

    /**
     * 同步状态(0-否,1-是)
     */
    private Integer syncFlag;

    /**
     * 是否复版(0-否,1-是)
     */
    @QueryWrapperConfig(ignore = true)
    private Integer reproduceFlag;

    /**
     * 是否急单(1-是,0-否)
     */
    private Boolean urgentFlag;

    /**
     * 是否淘汰 0:否 1:是
     */
    private Boolean eliminateStatus;

    /**
     * 是否复版 0:否 1:是
     */
    @QueryWrapperConfig(ignore = true)
    private Boolean replicaStatus;

    /**
     * 是否复版
     */
    @QueryWrapperConfig(ignore = true)
    private Boolean isReproduceTimes;

    /**
     * 是否预下单款 0:否 1:是
     */
    private Boolean preOrderPayment;

    /**
     * 是否锁定 0:否 1:是
     */
    private Boolean lockeFlag;

    /**
     * 是否光身(0：否 1：是)
     */
    private Boolean naked;


    /**
     * 裁片设置完成(1-已设置  0-待设置)
     */
    private Boolean separatePackStatus;

    /**
     * 工艺路线同步状态（(0=未同步,1=已同步)）
     */
    private Boolean processRouteSyncStatus;

    /**
     * 工艺单审核状态(0:待审核|1:已审核)
     */
    private Boolean processOrderReviewStatus;

    @QueryWrapperConfig(field = "pattern_maker_name", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String likePatternMakerName;

    /**
     * 关联大货款式主键
     */
    private String relationModelId;

    /**
     * 关联大货款式主键列表
     */
    private List<String> relationModelIdList;

    /**
     * 是否关联大货款式(0否|1是)
     */
    private Boolean relationModelFlag;

    /**
     * 大货款号
     */
    @QueryWrapperConfig(ignore = true)
    private String bulkModelCode;

}
