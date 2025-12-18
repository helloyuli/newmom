package com.cnatii.mom.common.product.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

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
public class ReportRecordCropViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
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
     * 款号
     */
    private String modelCode;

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
     * 色域信息
     */
    private String colourDetails;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 工序库主键
     */
    private String processLibId;

    /**
     * 工序编码
     */
    private String processLibCode;

    /**
     * 工序名
     */
    private String processLibName;

    /**
     * 工段id
     */
    private String workshopId;

    /**
     * 工段code
     */
    private String workshopCode;

    /**
     * 工段name
     */
    private String workshopName;

    /**
     * 报工类型:1 裁剪车间验片,2 印绣花验片,3 配套线外,4 编号报工,5 分包报工, 6车缝线外
     */
    private Byte reportType;

    /**
     * 吊挂产线主键
     */
    private String productLineId;

    /**
     * 用户主键
     */
    private String userId;

    /**
     * 部门id
     */
    private String deptId;

    /**
     * 员工工号
     */
    private String workNo;

    /**
     * 用户名称
     */
    private String userName;

    /**
     * 床次
     */
    private Integer bedNumber;

    /**
     * 款式部位编码
     */
    private String modelPartCode;

    /**
     * 款式部位名称
     */
    private String modelPartName;

    /**
     * 包次id
     */
    private String printId;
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
     * 裁次
     */
    private Integer printCropTimes;

    /**
     * 布种
     */
    private String printPartCode;

    /**
     * 顺序号
     */
    private Integer printNextId;

    /**
     * 包次
     */
    private String printPackageNumber;

    /**
     * 件数
     */
    private Integer printNumber;

    /**
     * 件/ 份
     */
    private String printPiecesCopy;

    /**
     * 包每次
     */
    private String printPgNumber;

    /**
     * 流转方向
     */
    private String printFlowDirection;

    /**
     * 床次顺序号
     */
    private Integer printSort;

    /**
     * 编码
     */
    private String printCode;

    /**
     * 包的唯一性:由mom_crop. crop_instruct_form_print表instruct_form_id,bed_number,next_id,model_part_id字段组成
     */
    private String bagUnique;

    /**
     * 包类型:1小包次,2裁片部件包
     */
    private Byte bagType;

    /**
     * 尺码
     */
    private String measures;

    /**
     * 报工数量
     */
    private Integer reportCount;

    /**
     * 报工日期
     */
    private String reportDate;

    /**
     * 裁剪单号
     */
    private String cropCode;

    /**
     * 审核状态 0-未提交 2-已审核  99-上传工资系统
     */
    private Integer auditStatus;
    /**
     * 审核数量
     */
    private Integer auditCount;

    /**
     * 审核名称
     */
    private String auditStatusName;

    /**
     * 同步时间
     */
    private LocalDateTime syncTime;


    /**
     * 工序完成状态: 0未完成,1已完成
     */
    private Byte finished;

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

    private String itemColour;

    private String lineName;

    /**
     * 审核时间
     */
    private LocalDateTime auditTime;


    /**
     * 裁剪指令单主键
     */
    private String productInstructCropId;

    /**
     * 前端所需按钮判断的状态（0-可操作，1-已审核不可操作）
     * */
    private Integer btnsStatus;

}
