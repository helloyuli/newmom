package com.cnatii.mom.common.crop.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 裁剪指令单包次打印记录DTO
 * </p>
 *
 * @author fyname
 * @since 2023-11-15
 */
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class InstructFormPrintQueryDto extends CommonQueryDto implements Serializable {

    @Serial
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
     * 打印包次主键
     */
    private String id;

    /**
     * 打印包次主键列表
     */
    private List<String> idList;

    @QueryWrapperConfig(field = "id", queryWrapperEnum = QueryWrapperEnum.NOTIN)
    private List<String> neIdList;

    /**
     * 打印包次主键列表（冗余）
     */
    @QueryWrapperConfig(field = "id", queryWrapperEnum = QueryWrapperEnum.NOTIN)
    private List<String> notIdList;

    /**
     * 租户id
     */
    private String tenantId;


    /**
     * 裁剪任务单主键
     */
    private String instructFormId;
    /**
     * 裁剪任务单主键
     */
    private List<String> instructFormIdList;

    /**
     * 裁剪任务单分配id
     */
    private String cropInstructFormAllocationId;

    /**
     * 裁剪任务单分配id集合
     */
    private List<String> cropInstructFormAllocationIdList;


    /**
     * 裁剪单号
     */
    private String cropCode;


    /**
     * 裁剪裁次主键
     */
    private String cropPlanTimesId;
    /**
     * 裁剪裁次主键列表
     */
    private List<String> cropPlanTimesIdList;

    /**
     * 床次
     */
    private Integer bedNumber;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 货号（模糊查询）
     */
    private String likeArticleNo;
    /**
     * 精准匹配
     */
    private String eqArticleNo;

    /**
     * 货号列表
     */
    private List<String> articleNoList;

    /**
     * 尺码
     */
    private String measures;

    /**
     * 尺码排序
     */
    private String measuresSort;

    /**
     * 尺码排序(数字排序)
     */
    private Integer measuresSortInt;

    /**
     * 尺码排序 模糊匹配
     */
    private String likeMeasuresSort;

    /**
     * 颜色
     */
    private String color;
    /**
     * 物料颜色
     */
    private String itemColour;


    /**
     * 款式部位主键列表
     */
    private List<String> modelPartIdList;

    /**
     * 款式部位主键
     */
    private String modelPartId;


    /**
     * 款式部位编码
     */
    private String modelPartCode;


    /**
     * 款式部位名称
     */
    private String modelPartName;
    private List<String> modelPartNameList;
    /**
     * 精准匹配
     */
    private String eqModelPartName;

    /**
     * 款式主键
     */
    private String modelId;
    /**
     * 款式主键
     */
    private List<String> modelIdList;


    /**
     * 款号
     */
    @QueryWrapperConfig(ignore = true)
    private String modelCode;


    /**
     * 裁次
     */
    private Integer cropTimes;

    /**
     * 布种
     */
    private String partCode;


    /**
     * 顺序号
     */
    private Integer nextId;
    private List<Integer> nextIdList;

    /**
     * 查询非空菲票
     */
    @QueryWrapperConfig(ignore = true)
    private Boolean isNotNextId;

    /**
     * 包次
     */
    private String packageNumber;

    /**
     * 件数
     */
    private Integer number;

    /**
     * 打印次数
     */
    private Integer printNumber;

    /**
     * 件/份
     */
    private String piecesCopy;


    /**
     * 包每次
     */
    private String pgNumber;


    /**
     * 流转方向
     */
    private String flowDirection;

    private String likeFlowDirection;


    /**
     * 床次顺序号
     */
    private Integer sort;

    /**
     * 编码
     */
    private String code;


    /**
     * 分包报工状态:0未报工,1已报工
     */
    private Byte status;

    /**
     * 分包报工时间
     */
    private LocalDateTime fbReportTime;

    /**
     * 0 小包, 1大包 2-卷包
     */
    private Integer printType;

    private Integer nePrintType;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;


    /**
     * 菲票父id 默认0
     */
    private String parentId;

    /**
     * 菲票父id
     */
    private List<String> parentIdList;
    /**
     * 菲票国家code拼接
     */
    private String countryCodeJoint;

    /**
     * 国家id拼接
     */
    private String countryIdJoint;

    /**
     * 扫描类型 1-裁片入库  2-裁片外发
     */
    @QueryWrapperConfig(ignore = true)
    private Integer sacnType;

    /**
     * 工艺CODE
     */
    private String craftDictionaryDetailCode;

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
     * 流水id拼接(多任务id合并菲票的时候，会出现 1/2/3 之类的拼接)
     */
    @QueryWrapperConfig(ignore = true)
    private String flowingIdJoint;

    /**
     * 菲票页面进来的替代id = cropInstructFormAllocationId
     */
    @QueryWrapperConfig(ignore = true)
    private String cloneId;

    /**
     * 季度code
     */
    @QueryWrapperConfig(ignore = true)
    private String quarterDictionaryDetailCode;

    /**
     * 阶段code
     */
    @QueryWrapperConfig(ignore = true)
    private String stageDictionaryDetailCode;

    /**
     * 裁剪任务单主表id
     */
    private String cropInstructFormMarkerPropId;
    /**
     * 裁剪任务单主表id
     */
    private List<String> cropInstructFormMarkerPropIdList;


    /**
     * 裁剪任务单床次主表id
     */
    private String cropInstructFormBedId;
    private List<String> cropInstructFormBedIdList;

    /**
     * 包含流向信息裁片(0-不包含 1-包含)
     */
    @QueryWrapperConfig(ignore = true)
    private Boolean flowDirectionStatus;

    /**
     * 套装款号
     */
    private String suitModelCode;

    /**
     * 套装标识单个
     */
    private String suit;

    /**
     * 布种查询字段
     */
    @QueryWrapperConfig(ignore = true)
    private String selectPartCode;


    /**
     * 裁剪指令单主键
     */
    private String productInstructCropId;

    /**
     * 打印款号
     */
    private String printArticleNo;



    /**
     * 包次查询状态
     */
    @QueryWrapperConfig(ignore = true)
    private Boolean packageNumberQueryStatus;

}
