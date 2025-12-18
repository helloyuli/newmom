package com.cnatii.mom.common.product.dto.add;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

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
public class ModelAddDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 款式基础信息主键
     */
    private String id;

    /**
     * 款式基础信息主键列表
     * */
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
     * 来源类型：ESCM、MES
     */
    private String sourceType;

    /**
     * 品类主键
     */
    private String styleClassifyId;
    private String styleClassifyName;

    /**
     * 基础数据品牌-主键
     */
    private String brandId;
    private String brandName;

    /**
     * 季度-字典表详情-code
     */
    private String quarterDictionaryDetailCode;

    /**
     * 季度-字典表详情-name
     */
    private String quarterDictionaryDetailName;

    /**
     * 阶段-字典表详情-code
     */
    private String stageDictionaryDetailCode;

    /**
     * 阶段-字典表详情-code
     */
    private String stageDictionaryDetailName;

    /**
     * 性别-字典表详情-code
     */
    private String sexDictionaryDetailCode;

    /**
     * 性别-字典表详情-mame
     */
    private String sexDictionaryDetailName;

    /**
     * 上下装-字典表详情-code
     */
    private String udClothingDictionaryDetailCode;

    /**
     * 上下装-字典表详情-name
     */
    private String udClothingDictionaryDetailName;

    /**
     * 针梭织-字典表详情-code
     */
    private String knitWovenDictionaryDetailCode;

    /**
     * 针梭织-字典表详情-name
     */
    private String knitWovenDictionaryDetailName;

    /**
     * 开发工厂-字典表详情-code
     */
    private String developDictionaryDetailCode;

    /**
     * 开发工厂-字典表详情-name
     */
    private String developDictionaryDetailName;


    /**
     * 基础数据业务板块-主键
     */
     private String businessPieceId;
     private String businessPieceName;

    /**
     * 基础数据系列-主键
     */
    private String seriesId;
    private String seriesName;

    /**
     * 基础数据主题-主键
     */
    private String topicId;
    private String topicName;

    /**
     * 主身面料id(物料档案中获取)
     */
    private String mainFabricId;
    private String mainFabricName;

    /**
     * 故事包
     */
    private String storyPack;

    /**
     * 跨界
     */
    private String crossBoundary;

    /**
     * 上市时间 2023-09-21
     */
    private String listDate;

    /**
     * 上市时间
     */
    private LocalDateTime listTime;

    /**
     * 设计师
     */
    private String designer;

    /**
     * 通用损耗
     */
    private BigDecimal commonLoss;

    /**
     * 面料类型-字典表详情code
     */
    private String fabricTypeDictionaryDetailCode;

    /**
     * 面料类型-字典表详情name
     */
    private String fabricTypeDictionaryDetailName;


    /**
     * 款式图片集合
     */
    private List<String> imgUrlList;



    /**
     * 款式色域信息集合
     */
    private List<ModelColourGroupAddDto> modelColourList;

    /**
     * 款式尺码信息列表
     */
    transient List<ModelSizeAddDto> modelSizeList;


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
     * 是否急单(1-是,0-否)
     */
    private Boolean urgentFlag;
    /**
     * 是否套装(1-是,0-否)
     */
    private Boolean suitFlag;
    /**
     *主身面料
     */
    private String mainFabric;
    /**
     *跟单员id
     */
    private String merchandiser;
    /**
     *跟单员工名称
     */
    private String merchandiserName;
    /**
     *版师id
     */
    private String patternMaker;
    /**
     *版师名称
     */
    private String patternMakerName;
    /**
     *客户名称
     */
    private String customer;
    /**
     *客户款号
     */
    private String customerModelCode;
    /**
     *交期
     */
    private LocalDate deliveryDate;
    /**
     *备注
     */
    private String memo;

    /**
     *款式状态(0-待确认,1-已确认)
     */
    private Boolean modelStatus;

    /**
     *商品意见
     */
    private String commodityMemo;
    /**
     *质管意见
     */
    private String qualityManagementMemo;
    /**
     *技转意见
     */
    private String technologyTransferMemo;

    /**
     * 同步状态(0-否,1-是)
     * */
    private Integer syncFlag;

    /**
     * 复版次数
     * */
    private Integer reproduceTimes;

    /**
     * 操作来源(1-生成样衣任务 2-生成封样任务,3-复版任务,4-其他)
     */
    private String requestSource;

    /**
     * 特殊工艺
     * */
    private String specialProcess;


    /**
     *是否淘汰 0:否 1:是
     */
    private Boolean eliminateStatus;

    /**
     *问题分类
     */
    private String questionClassification;

    /**
     * 是否预下单款 0:否 1:是
     */
    private Boolean preOrderPayment;

    /**
     * 是否为光身
     */
    private Boolean naked;

    /**
     * 是否锁定(0:否 1:是)
     */
    private Boolean lockeFlag;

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

    /**
     * 车缝单价
     */
    private BigDecimal sewingUnitPrice;

    /**
     * 产品线
     */
    private String productLine;

    /**
     * 关联大货款式主键
     */
    private String relationModelId;

    /**
     * 是否关联大货款式(0否|1是)
     */
    private Boolean relationModelFlag;

}
