package com.cnatii.mom.common.crop.dto.query;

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
 * 裁片收发DTO
 * </p>
 *
 * @author csy
 * @since 2023-10-31
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class CropDispatchQueryDto extends CommonQueryDto implements Serializable {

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
     * 精准匹配
     */
    private String eqTenantId;

    /**
     * 是否回收(0:未回收|1:已回收)
     */
    private Boolean receiveStatus;

    /**
     * 回收数量
     */
    private Integer receiveNumber;

    /**
     * 回收时间起
     */
//    private LocalDate startReceiveTime;
    private LocalDateTime startReceiveTime;

    /**
     * 回收时间止
     */
//    private LocalDate endReceiveTime;
    private LocalDateTime endReceiveTime;

    /**
     * 回收操作人
     */
    private String receiver;
    /**
     * 精准匹配
     */
    private String eqReceiver;

    /**
     * 是否外发(0:未外发|1:已外发)
     */
    private Boolean deliveryStatus;

    /**
     * 外发数量
     */
    private Integer deliveryNumber;

    /**
     * 外发时间起
     */
//    private LocalDate startDeliveryTime;
    private LocalDateTime startDeliveryTime;

    /**
     * 外发时间止
     */
//    private LocalDate endDeliveryTime;
    private LocalDateTime endDeliveryTime;
    /**
     * 外发操作人
     */
    private String deliveryer;
    /**
     * 精准匹配
     */
    private String eqDeliveryer;

    /**
     * 工艺CODE
     */
    private String craftDictionaryDetailCode;
    /**
     * 精准匹配
     */
    private String eqCraftDictionaryDetailCode;

    private List<String> craftDictionaryDetailCodeList;

    /**
     * 工艺代码列表
     */
    private List<String> craftCodeList;

    /**
     * 工艺名称
     */
    private String craftDictionaryDetailName;
    /**
     * 精准匹配
     */
    private String eqCraftDictionaryDetailName;

    /**
     * 供应商ID
     */
    private String customerId;
    /**
     * 精准匹配
     */
    private String eqCustomerId;

    /**
     * 供应商名称
     */
    private String customerName;
    /**
     * 精准匹配
     */
    private String eqCustomerName;

    /**
     * 款式部位主键
     */
    private String modelPartId;
    /**
     * 款式部位主键
     */
    private List<String> modelPartIdList;
    /**
     * 精准匹配
     */
    private String eqModelPartId;

    /**
     * 款式部位编码
     */
    private String modelPartCode;
    /**
     * 精准匹配
     */
    private String eqModelPartCode;

    /**
     * 款式部位名称
     */
    private String modelPartName;
    /**
     * 精准匹配
     */
    private String eqModelPartName;

    /**
     * 小包码ID
     */
    private String instructFormPrintId;
    private List<String> instructFormPrintIdList;
    /**
     * 精准匹配
     */
    private String eqInstructFormPrintId;

//    /**
//     * 大包码ID
//     */
//    private String instructFormPrintMaxId;
    /**
     * 精准匹配
     */
    private String eqInstructFormPrintMaxId;

    /**
     * 款式主键
     */
    private String modelId;
    /**
     * 精准匹配
     */
    private String eqModelId;

    /**
     * 款式主键列表
     */
    private List<String> modelIdList;

    /**
     * 款号
     */
    private String modelCode;
    /**
     * 精准匹配
     */
    private String eqModelCode;

    /**
     * 货号
     */
    @QueryWrapperConfig(field = "article_no", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String articleNo;
    /**
     * 精准匹配
     */
    private String eqArticleNo;

    /**
     * 货号集合
     */
    @QueryWrapperConfig(field = "article_no", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> articleNoList;

    /**
     * 尺码
     */
    private String measures;
    /**
     * 精准匹配
     */
    private String eqMeasures;

    /**
     * 颜色
     */
    private String color;
    /**
     * 精准匹配
     */
    private String eqColor;

    /**
     * 裁次
     */
    private Integer cropTimes;

    /**
     * 布种
     */
    private String partCode;
    /**
     * 精准匹配
     */
    private String eqPartCode;

    /**
     * 面料code
     */
    private String materialCode;
    /**
     * 精准匹配
     */
    private String eqMaterialCode;

    /**
     * 面料名称
     */
    private String materialName;
    /**
     * 精准匹配
     */
    private String eqMaterialName;

    /**
     * 品名
     */
    private String styleClassifyName;
    /**
     * 精准匹配
     */
    private String eqStyleClassifyName;

    /**
     * 床次
     */
    private Integer bedNumber;

    /**
     * 件数
     */
    private Integer number;

    /**
     * 顺序号
     */
    private Integer nextId;
    private List<Integer> nextIdList;

    /**
     * 包次
     */
    private String packageNumber;

    /**
     * 件/份
     */
    private String piecesCopy;
    /**
     * 精准匹配
     */
    private String eqPiecesCopy;

    /**
     * 包每次
     */
    private String pgNumber;
    /**
     * 精准匹配
     */
    private String eqPgNumber;

    /**
     * 床次顺序号
     */
    private Integer sort;

    /**
     * 编码
     */
    private String code;
    /**
     * 精准匹配
     */
    private String eqCode;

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
     * 删除标识
     */
    private Boolean delFlag;
    /**
     * 创建时间(排序用)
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
     * 工作指令单国家
     */
    private String country;

    /**
     * 是否外发(0:未外发|1:已外发)
     */
    @QueryWrapperConfig(ignore = true)
    private Integer deliveryStatusInt;

    /**
     * 是否回收(0:未回收|1:已回收)
     */
    @QueryWrapperConfig(ignore = true)
    private Integer receiveStatusInt;

    /**
     * 外发时间区间
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> deliveryTimeList;

    /**
     * 回收时间区间
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> receiveTimeList;


    /**
     * 排序状态
     */
    @QueryWrapperConfig(ignore = true)
    private Boolean sortStatus;

    /**
     * 查询字段
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> selectColumns;

    /**
     * 分组字段
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> groupByColumns;

    /**
     * 裁剪指令单主键
     */
    private String productInstructCropId;
    /**
     * 裁剪指令单主键
     */
    private List<String> productInstructCropIdList;


    /**
     * 裁剪任务单id
     */
    private String instructFormMarkerPropId;
}
