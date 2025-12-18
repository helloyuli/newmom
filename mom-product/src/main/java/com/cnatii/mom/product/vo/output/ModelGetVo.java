package com.cnatii.mom.product.vo.output;

import com.fasterxml.jackson.databind.node.ObjectNode;
import io.swagger.v3.oas.annotations.media.Schema;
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
 * 款式基础信息VO
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "款式基础信息VO")
@AllArgsConstructor
@NoArgsConstructor
public class ModelGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "款式色域集合")
    List<ModelColourGroupGetVo> modelColourGroupList;

    @Schema(description = "款式色域集合-放在列表给页面编辑用")
    List<ModelColourGroupGetVo> modelColourList;

    @Schema(description = "款式尺码集合")
    List<ModelSizeGetVo> modelSizeList;

    @Schema(description = "应用授权主键")
    private String id;

    @Schema(description = "款式主键id(多加一个)")
    private String modelId;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "来源类型：ESCM、MES")
    private String sourceType;

    @Schema(description = "来源类型中文")
    private String sourceTypeName;

    @Schema(description = "品类主键")
    private String styleClassifyId;

    @Schema(description = "品类-name")
    private String styleClassifyName;

    @Schema(description = "基础数据品牌-主键")
    private String brandId;

    @Schema(description = "基础数据品牌-name")
    private String brandName;

    @Schema(description = "季度-字典表详情-code")
    private String quarterDictionaryDetailCode;

    @Schema(description = "季度-name")
    private String quarterDictionaryDetailName;

    @Schema(description = "阶段-字典表详情-code")
    private String stageDictionaryDetailCode;

    @Schema(description = "阶段-字典表详情-name")
    private String stageDictionaryDetailName;

    @Schema(description = "性别-字典表详情-code")
    private String sexDictionaryDetailCode;

    @Schema(description = "性别-字典表详情-name")
    private String sexDictionaryDetailName;

    @Schema(description = "上下装-字典表详情-code")
    private String udClothingDictionaryDetailCode;

    @Schema(description = "上下装-字典表详情-name")
    private String udClothingDictionaryDetailName;

    @Schema(description = "针梭织-字典表详情-code")
    private String knitWovenDictionaryDetailCode;

    @Schema(description = "针梭织-字典表详情-name")
    private String knitWovenDictionaryDetailName;

    @Schema(description = "开发工厂-字典表详情-code")
    private String developDictionaryDetailCode;

    @Schema(description = "开发工厂-字典表详情-name")
    private String developDictionaryDetailName;

    @Schema(description = "基础数据业务板块-主键")
    private String businessPieceId;

    @Schema(description = "基础数据业务板块-name")
    private String businessPieceName;

    @Schema(description = "基础数据系列-主键")
    private String seriesId;

    @Schema(description = "基础数据系列-name")
    private String seriesName;

    @Schema(description = "基础数据主题-主键")
    private String topicId;

    @Schema(description = "基础数据主题-name")
    private String topicName;

    @Schema(description = "主身面料id(物料档案中获取)")
    private String mainFabricId;

    @Schema(description = "主身面料编码")
    private String mainFabricCode;

    @Schema(description = "主身面料name")
    private String mainFabricName;

    @Schema(description = "故事包")
    private String storyPack;

    @Schema(description = "跨界")
    private String crossBoundary;

    @Schema(description = "上市时间 2023-09-23")
    private String listDate;

    @Schema(description = "设计师")
    private String designer;

    @Schema(description = "通用损耗")
    private BigDecimal commonLoss;

    @Schema(description = "面料类型-字典表详情code")
    private String fabricTypeDictionaryDetailCode;

    @Schema(description = "面料类型-字典表详情code")
    private String fabricTypeDictionaryDetailName;

    @Schema(description = "款式图片集合")
    private List<String> imgUrlList;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "订单id")
    private String orderId;

    @Schema(description = "订单数量")
    private Integer orderNum;

    @Schema(description = "动态尺码表格")
    private transient Object trendsTable;

    @Schema(description = "款式下所有订单数量")
    private Long orderSumQuality;

    @Schema(description = "款式色域id")
    private String colourGroupId;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "颜色")
    private String colourDetails;

    @Schema(description = "派工状态")
    private Byte dispatchStatus;

    @Schema(description = "派工状态")
    private String dispatchStatusName;

    @Schema(description = "宽放")
    private BigDecimal timeAllowance;

    @Schema(description = "订单系数")
    private BigDecimal orderCoefficient;

    @Schema(description = "秒标准工价")
    private BigDecimal secondStandPrice;

    @Schema(description = "是否急单(1-是,0-否)")
    private Boolean urgentFlag;

    private String urgentFlagName;

    @Schema(description = "是否套装(1-是,0-否)")
    private Boolean suitFlag;

    private String suitFlagName;

    @Schema(description = "主身面料")
    private String mainFabric;

    @Schema(description = "跟单员id")
    private String merchandiser;

    @Schema(description = "跟单员工名称")
    private String merchandiserName;

    @Schema(description = "版师id")
    private String patternMaker;

    @Schema(description = "版师名称")
    private String patternMakerName;

    @Schema(description = "客户名称")
    private String customer;

    @Schema(description = "客户款号")
    private String customerModelCode;

    @Schema(description = "交期")
    private LocalDate deliveryDate;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "款式状态(0-待确认,1-已确认)")
    private Boolean modelStatus;
    private String modelStatusName;

    @Schema(description = "确认人")
    private String confirmStaff;

    @Schema(description = "确认人名称")
    private String confirmStaffName;

    @Schema(description = "确认时间")
    private LocalDateTime confirmDate;

    @Schema(description = "商品意见")
    private String commodityMemo;

    @Schema(description = "质管意见")
    private String qualityManagementMemo;

    @Schema(description = "技转意见")
    private String technologyTransferMemo;

    @Schema(description = "是否展示编辑按钮1：展示;0:不展示")
    private Integer btnsStatus;

    @Schema(description = "印绣花责任人")
    private List<String> craftsmanIdList;

    @Schema(description = "印绣花负责人名称")
    private List<String> craftsmanNameList;

    @Schema(description = "同步状态(0-否,1-是)")
    private Integer syncFlag;

    @Schema(description = "复版次数")
    private Integer reproduceTimes;

    @Schema(description = "打样任务id")
    private String samplingTaskId;

    @Schema(description = "面料状态(0:待齐套 1:已齐套)")
    private Integer fabricStatus;

    @Schema(description = "辅料状态(0:待齐套 1:已齐套)")
    private Integer accessoriesStatus;

    @Schema(description = "特殊工艺")
    private String specialProcess;

    @Schema(description = "是否淘汰 0:否 1:是")
    private Boolean eliminateStatus;

    @Schema(description = "是否淘汰 0:否 1:是")
    private String eliminateStatusName;

    private ObjectNode patternMakerName_cellConfig;

    @Schema(description = "问题分类")
    private String questionClassification;

    @Schema(description = "是否预下单款 0:否 1:是")
    private Boolean preOrderPayment;

    @Schema(description = "是否预下单款 0:否 1:是")
    private String preOrderPaymentName;

    @Schema(description = "是否光身 0:否 1:是")
    private Boolean naked;

    @Schema(description = "是否光身 0:否 1:是")
    private String nakedName;

    @Schema(description = "款号+阶段组合字段")
    private String modelCodeStage;

    @Schema(description = "是否锁定(0:否 1:是)")
    private Boolean lockeFlag;

    @Schema(description = "工艺路线同步状态")
    private Boolean processRouteSyncStatus;

    @Schema(description = "工艺单审核状态(0:待审核|1:已审核)")
    private Boolean processOrderReviewStatus;

    @Schema(description = "工艺路线同步状态名称")
    private String processRouteSyncStatusName;

    @Schema(description = "车缝单价")
    private BigDecimal sewingUnitPrice;

    @Schema(description = "产品线")
    private String productLine;

    @Schema(description = "工艺路线同步返回消息")
    private String processRouteSyncReturnMessage;

    @Schema(description = "关联大货款式主键")
    private String relationModelId;

    @Schema(description = "是否关联大货款式(0否|1是)")
    private Boolean relationModelFlag;

}
