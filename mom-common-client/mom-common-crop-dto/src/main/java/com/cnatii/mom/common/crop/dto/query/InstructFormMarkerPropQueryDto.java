package com.cnatii.mom.common.crop.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 裁剪任务主表(布种)DTO
 * </p>
 *
 * @author hcy
 * @since 2025-06-21
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class InstructFormMarkerPropQueryDto extends CommonQueryDto implements Serializable {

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
     * 款式code
     */
    private String modelCode;

    /**
     * 款式code(模糊匹配)
     */
    private String likeModelCode;


    /**
     * 品牌主键
     */
    private String brandId;
    private List<String> brandIdList;


    /**
     * 品牌名称
     */
    private String brandName;


    /**
     * 季度code
     */
    private String quarterDictionaryDetailCode;
    private List<String> quarterDictionaryDetailCodeList;


    /**
     * 季度name
     */
    private String quarterDictionaryDetailName;


    /**
     * 阶段code
     */
    private String stageDictionaryDetailCode;
    /**
     * 阶段code
     */
    private List<String> stageDictionaryDetailCodeList;


    /**
     * 阶段name
     */
    private String stageDictionaryDetailName;


    /**
     * 品类主键
     */
    private String styleClassifyId;


    /**
     * 品类-name
     */
    @QueryWrapperConfig(field = "style_classify_name", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String styleClassifyName;


    /**
     * 生产单主键
     */
    private String productionOrderId;


    /**
     * 生产单单号
     */
    private String productionOrderCode;
    /**
     * 模糊匹配
     */
    private String likeProductionOrderCode;


    /**
     * 裁剪指令单id
     */
    private String productInstructCropId;

    /**
     * 裁剪指令单id
     */
    private List<String> productInstructCropIdList;


    /**
     * 裁剪指令单号
     */
    @QueryWrapperConfig(field = "product_instruct_crop_code", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String productInstructCropCode;

    /**
     * 裁剪指令单号(模糊)
     */
    private String likeProductInstructCropCode;

    /**
     * 裁剪指令单类型(1-销售订单 2-补裁 3-培训样)
     */
    private Integer instructCropType;

    /**
     * 裁剪指令单类型(1-销售订单 2-补裁 3-培训样)
     */
    private List<Integer> instructCropTypeList;


    /**
     * 唛架主表id
     */
    private String productMarkerPropId;

    /**
     * 唛架主表id
     */
    private List<String> productMarkerPropIdList;


    /**
     * 裁剪任务单号
     */
    private String cropMarkerPropTaskCode;

    /**
     * 裁剪任务单号
     */
    private String likeCropMarkerPropTaskCode;


    /**
     * 流水(任务id)id
     */
    private Integer flowingId;

    /**
     * 货号
     */
    private String articleNo;
    /**
     * 货号(模糊)
     */
    private String likeArticleNo;


    /**
     * 色域信息
     */
    private String colourDetails;


    /**
     * 布种
     */
    private String partCode;


    /**
     * 部件代码备注
     */
    private String partCodeMemo;

    /**
     * 材料编码
     */
    @QueryWrapperConfig(field = "material_code", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String materialCode;

    /**
     * 材料名称
     */
    @QueryWrapperConfig(field = "material_name", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String materialName;


    /**
     * bom物料颜色
     */
    @QueryWrapperConfig(field = "item_colour", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String itemColour;


    /**
     * 国家主键
     * */
    private String countryId;
    private List<String> countryIdList;

    /**
     * 国家代码
     * */
    private String countryCode;

    /**
     * 国家名称
     * */
    private String countryName;

    /**
     * 订单批次
     */
    private String orderBatch;
    private List<String> orderBatchList;

    /**
     * 订单批次中文
     */
    private String orderBatchName;



    /**
     * 拉布状态 1 待拉布, 2 已拉布  3-部分拉布
     */
    private Byte spreaderStatus;
    private List<Byte> spreaderStatusList;
    private Byte neSpreaderStatus;

    /**
     * 裁剪状态 0 待裁剪，1 已裁剪 2-部分裁剪
     */
    private Byte cropStatus;
    private List<Byte> cropStatusList;

    /**
     * 菲票打印状态(1-未打印 2-部分打印 3-全部打印)
     */
    private Integer ticketPrintStatus;
    /**
     * 菲票打印状态(1-未打印 2-部分打印 3-全部打印)
     */
    private List<Integer> ticketPrintStatusList;

    /**
     * 部门编码
     */
    private String workshopId;


    /**
     * 部门名称
     */
    private String workshopName;


    /**
     * 分配状态(0-待分配|1-已分配)
     */
    private Boolean allocatedStatus;
    /**
     * 分配状态(0-待分配|1-已分配)
     */
    private List<Integer> allocatedStatusList;

    /**
     * 拉布机编码(拼接)
     */
    @QueryWrapperConfig(field = "spreader_code_join", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String spreaderCodeJoin;



    /**
     * 拉布机名称(拼接)
     */
    private String spreaderNameJoin;


    /**
     * 拉布实际开始时间(方式时间区间查询)
     */
    private LocalDateTime spreaderRealityStartTime;
    private LocalDateTime startSpreaderRealityStartTime;
    private LocalDateTime endSpreaderRealityStartTime;

    /**
     * 拉布实际开始时间区间查询
     */
    private List<String> spreaderRealityStartTimeList;

    /**
     * 拉布实际结束时间
     */
    private LocalDateTime spreaderRealityEndTime;
    private LocalDateTime startSpreaderRealityEndTime;
    private LocalDateTime endSpreaderRealityEndTime;
    /**
     * 拉布实际结束时间区间查询
     */
    private List<String> spreaderRealityEndTimeList;
    /**
     * 裁剪实际开始时间
     */
    private LocalDateTime cropRealityStartTime;

    /**
     * 裁剪实际结束时间
     */
    private LocalDateTime cropRealityEndTime;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;


    /**
     * 套装款号
     */
    private String suitModelCode;

    /**
     * 套装标识单个
     */
    private String suit;


    /**
     * 部门主键
     */
    private String deptId;

    /**
     * 部门名字
     */
    private String deptName;

    /**
     * 是否分配班组(1是0否)
     */
    private Boolean isClassMete;

    /**
     * 布种查询字段
     */
    private String selectPartCode;
    /**
     * 布种查询字段
     */
    private String likeSelectPartCode;
}
