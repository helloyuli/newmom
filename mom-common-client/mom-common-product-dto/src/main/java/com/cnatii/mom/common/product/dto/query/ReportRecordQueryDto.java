package com.cnatii.mom.common.product.dto.query;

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
 * 报工记录表DTO
 * </p>
 *
 * @author liyang
 * @since 2023-10-18
 */
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ReportRecordQueryDto extends CommonQueryDto implements Serializable {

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
     * 主键
     */
    private String id;

    /**
     * 主键列表
     */
    private List<String> idList;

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
    @QueryWrapperConfig(field = "model_code", queryWrapperEnum = QueryWrapperEnum.LIKE)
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
     * 品类主键
     */
    private String styleClassifyId;

    /**
     * 品类-name
     */
    private String styleClassifyName;

    /**
     * 款式基础信息颜色主键
     */
    private String modelColourGroupId;
    /**
     * 精准匹配
     */
    private String eqModelColourGroupId;

    /**
     * 色域信息
     */
    private String colourDetails;

    /**
     * 工序库主键
     */
    private String processLibId;
    /**
     * 精准匹配
     */
    private String eqProcessLibId;

    /**
     * 产线主键
     */
    private String productLineId;

    /**
     * 用户主键
     */
    private String userId;
    /**
     * 精准匹配
     */
    private String eqUserId;

    /**
     * 用户主键列表
     */
    private List<String> userIdList;

    /**
     * 员工工号
     */
    private String workNo;

    /**
     * 用户名称
     */
    @QueryWrapperConfig(field = "user_name", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String userName;


    /**
     * 尺码
     */
    private String measures;

    private List<String> measuresList;
    /**
     * 精准匹配
     */
    private String eqMeasures;

    /**
     * 尺码排序
     */
    private String measuresSort;

    /**
     * 创建时间
     */
    private String createTime;
    /**
     * 创建时间起
     */
    private String startCreateTime;

    /**
     * 创建时间止
     */
    private String endCreateTime;

    @QueryWrapperConfig(ignore = true)
    private String createTimeStr;

    private String workshopId;

    private List<String> workshopIdList;

    private String reportDate;

    private String startReportDate;

    private String endReportDate;

    /**
     * 报工日期列表
     */
    private List<String> reportDateList;

    /**
     * 创建时间起止期
     */
    private LocalDateTime startCreateDate;

    private LocalDateTime endCreateDate;

    /**
     * 工序编码
     */
    @QueryWrapperConfig(ignore = true)
    private String processLibCode;
    @QueryWrapperConfig(ignore = true)
    private String eqProcessLibCode;
    /**
     * 工序名
     */
    @QueryWrapperConfig(ignore = true)
    private String processLibName;
    private List<String> processLibIdList;

    /**
     * 部门id
     */
    private String deptId;

    /**
     * 审核状态: 0未审核,1审核成功
     */
    private Byte auditStatus;

    /**
     * 床次
     */
    private Integer bedNumber;

    /**
     * 款式部位名称
     */

    @QueryWrapperConfig(field = "model_part_name", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String modelPartName;

    @QueryWrapperConfig(ignore = true)
    private String partCode;


    /**
     * 包次id
     */
    private String printId;

    /**
     * 包次id列表
     */
    private List<String> printIdList;

    /**
     * 顺序号
     */
    private Integer printNextId;
    private List<Integer> printNextIdList;

    /**
     * 包次
     */
    private String printPackageNumber;


    /**
     * 包的唯一性:由mom_crop.crop_instruct_form_print表article_no,measures,next_id字段组成
     */
    private String bagUnique;

    private List<String> bagUniqueList;

//    /**
//     * 工序编码
//     */
//    @Schema(description = "工序编码")
//    private String processLibCode;
//
//    /**
//     * 工序名
//     */
//    @Schema(description = "工序名")
//    private String processLibName;
    /**
     * 报工类型:1 裁剪车间验片,2 印绣花验片,3 配套线外,4 编号报工,5 分包报工, 6车缝线外
     */
    private Byte reportType;

    /**
     * 报工类型列表
     */
    private List<Byte> reportTypeList;

    /**
     * 顺序号
     */
    @QueryWrapperConfig(field = "print_next_id", queryWrapperEnum =  QueryWrapperEnum.EQ)
    private Integer nextId;

    @QueryWrapperConfig(ignore = true)
    private List<Integer> nextIdList;


    /**
     * 工作指令单国家
     */
    @QueryWrapperConfig(ignore = true)
    private String country;


    private List<String> instructFormIdList;

    /**
     * 任务id/派工id
     */
    private String instructFormId;

    /**
     * 裁剪任务单主键
     */
    private String instructFormMarkerPropId;
    /**
     * 裁剪任务单主键
     */
    private List<String> instructFormMarkerPropIdList;

    /**
     * 裁剪指令单主键
     */
    private String productInstructCropId;
    /**
     * 裁剪指令单主键
     */
    private List<String> productInstructCropIdList;

    /**
     * 挂片状态 0-未挂片  1-以挂片
     */
    private Integer couponStatus;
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
     * 菲票主键
     */
    @QueryWrapperConfig(ignore = true)
    private String instructFormPrintId;

    /**
     * 编码
     */
    private String printCode;

    /**
     * 套装标识单个
     */
    private String suit;

    /**
     * 不想加太多字段，这里的dispatchId = instructFormId
     */
    @QueryWrapperConfig(ignore = true)
    private String dispatchId;

    /**
     * 布种
     */
    private String printPartCode;
}
