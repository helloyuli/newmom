package com.cnatii.mom.common.product.dto.query;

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
 * 配套线外报工记录表DTO
 * </p>
 *
 * @author liyang
 * @since 2024-05-10
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ReportRecordCropQueryDto extends CommonQueryDto implements Serializable {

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
     * 款式主键
     */
    private String modelId;
    /**
     * 款式主键
     */
    private List<String> modelIdList;
    /**
     * 精准匹配
     */
    private String eqModelId;

    /**
     * 款号
     */
    @QueryWrapperConfig(field = "model_code",queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String modelCode;
    /**
     * 精准匹配
     */
    private String eqModelCode;

    /**
     * 品类主键
     */
    private String styleClassifyId;
    /**
     * 精准匹配
     */
    private String eqStyleClassifyId;

    /**
     * 品类-name
     */
    private String styleClassifyName;
    /**
     * 精准匹配
     */
    private String eqStyleClassifyName;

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
     * 精准匹配
     */
    private String eqColourDetails;

    /**
     * 货号
     */
    @QueryWrapperConfig(field = "article_no",queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String articleNo;
    /**
     * 精准匹配
     */
    private String eqArticleNo;

    /**
     * 货号列表
     */
    private List<String> articleNoList;

    /**
     * 工序库主键
     */
    private String processLibId;
    @QueryWrapperConfig(field = "process_lib_id",queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> processLibIdList;
    /**
     * 精准匹配
     */
    private String eqProcessLibId;

    /**
     * 工序编码
     */
    @QueryWrapperConfig(field = "process_lib_code",queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String processLibCode;
    /**
     * 精准匹配
     */
    private String eqProcessLibCode;

    /**
     * 工序名
     */
    @QueryWrapperConfig(ignore = true)
    private String processLibName;

    /**
     * 工序名-模糊
     */
    @QueryWrapperConfig(ignore = true)
    private String likeProcessLibName;

    /**
     * 工段id
     */
    private String workshopId;
    /**
     * 精准匹配
     */
    private String eqWorkshopId;

    /**
     * 工段id集合
     */
    private List<String> workshopIdList;

    /**
     * 工段code
     */
    private String workshopCode;
    /**
     * 工段code
     */
    private List<String> workshopCodeList;
    /**
     * 精准匹配
     */
    private String eqWorkshopCode;

    /**
     * 工段name
     */
    private String workshopName;
    /**
     * 精准匹配
     */
    private String eqWorkshopName;

    /**
     * 报工类型:1 裁剪车间验片,2 印绣花验片,3 配套线外,4 编号报工,5 分包报工, 6车缝线外
     */
    private Byte reportType;

    /**
     * 吊挂产线主键
     */
    private String productLineId;
    /**
     * 精准匹配
     */
    private String eqProductLineId;

    /**
     * 用户主键
     */
    private String userId;
    /**
     * 精准匹配
     */
    private String eqUserId;

    /**
     * 部门id
     */
    private String deptId;
    /**
     * 精准匹配
     */
    private String eqDeptId;

    /**
     * 部门id列表
     */
    private List<String> deptIdList;

    /**
     * 工号模糊查询
     */
    private String likeWorkNo;

    /**
     * 员工工号
     */
    private String workNo;
    /**
     * 精准匹配
     */
    private String eqWorkNo;

    /**
     * 用户名称
     */
    private String userName;

    /**
     * 精准匹配
     */
    private String eqUserName;
    /**
     * 用户名称
     */
    @QueryWrapperConfig(field = "user_name", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String likeUserName;

    /**
     * 床次
     */
    private Integer bedNumber;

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
     * 包次id
     */
    private String printId;
    /**
     * 精准匹配
     */
    private String eqPrintId;

//
//    /**
//     * 裁剪指令单主键
//     */
//    private String productInstructCropId;

    /**
     * 裁剪任务单主键
     */
    private String instructFormMarkerPropId;

    private String instructFormId;
    /**
     * 精准匹配
     */
    private String eqInstructFormId;

    /**
     * 裁次
     */
    private Integer printCropTimes;

    /**
     * 布种
     */
    private String printPartCode;
    /**
     * 精准匹配
     */
    private String eqPrintPartCode;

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
     * 精准匹配
     */
    private String eqPrintPackageNumber;

    /**
     * 件数
     */
    private Integer printNumber;

    /**
     * 件/ 份
     */
    private String printPiecesCopy;
    /**
     * 精准匹配
     */
    private String eqPrintPiecesCopy;

    /**
     * 包每次
     */
    private String printPgNumber;
    /**
     * 精准匹配
     */
    private String eqPrintPgNumber;

    /**
     * 流转方向
     */
    private String printFlowDirection;
    /**
     * 精准匹配
     */
    private String eqPrintFlowDirection;

    /**
     * 床次顺序号
     */
    private Integer printSort;

    /**
     * 编码
     */
    private String printCode;
    /**
     * 精准匹配
     */
    private String eqPrintCode;

    /**
     * 包的唯一性:由mom_crop. crop_instruct_form_print表instruct_form_id,bed_number,next_id,model_part_id字段组成
     */
    private String bagUnique;
    /**
     * 精准匹配
     */
    private String eqBagUnique;

    /**
     * 包类型:1小包次,2裁片部件包
     */
    private Byte bagType;

    /**
     * 尺码
     */
    private String measures;
    /**
     * 精准匹配
     */
    private String eqMeasures;

    /**
     * 报工数量
     */
    private Integer reportCount;

    /**
     * 报工日期
     */
    private String reportDate;

    /**
     * 报工日期区间
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> reportDateList;

    /**
     * 精准匹配
     */
    private String eqReportDate;

    /**
     * 裁剪单号
     */
    private String cropCode;
    /**
     * 精准匹配
     */
    private String eqCropCode;

    /**
     * 审核状态 0-未提交 2-已审核  99-上传工资系统
     */
    private Integer auditStatus;

    /**
     * 审核状态 0-未提交 2-已审核  99-上传工资系统
     */
    private List<Integer> auditStatusList;

    /**
     * 审核状态 0-未提交 2-已审核  99-上传工资系统
     */
    private Integer neAuditStatus;

    /**
     * 工序完成状态: 0未完成,1已完成
     */
    private Byte finished;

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
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    private List<String> printIdList;

    private String itemColour;

    private String startReportDate;

    private String endReportDate;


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
     * 审核查询类型 1-待审核 2-已审核
     */
    @QueryWrapperConfig(ignore = true)
    private Integer auditQueryType;
}
