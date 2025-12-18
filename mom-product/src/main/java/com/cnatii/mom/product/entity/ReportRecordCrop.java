package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 配套线外报工记录表
 * </p>
 *
 * @author liyang
 * @since 2024-05-10
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ReportRecordCrop extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    /**
     * 审核状态 0-未提交 2-已审核  99-上传工资系统
     */
    private Integer auditStatus;
    /**
     * 审核数量
     */
    private Integer auditCount;
    /**
     * 审核时间
     */
    private LocalDateTime auditTime;

    /**
     * 同步时间
     */
    private LocalDateTime syncTime;

    /**
     * 审核人id
     */
    private String auditor;
    /**
     * 审核人名称
     */
    private String auditName;
    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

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
    private String instructFormId;

    /**
     * 裁剪任务单主键
     */
    private String instructFormMarkerPropId;

//    /**
//     * 裁剪指令单主键
//     */
//    private String productInstructCropId;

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
     * 工序完成状态: 0未完成,1已完成
     */
    private Byte finished;


    @TableLogic
    private Boolean delFlag;

    private String itemColour;

    /**
     * 裁剪指令单主键
     */
    private String productInstructCropId;
}
