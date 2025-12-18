package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

/**
 * <p>
 * 报工记录表
 * </p>
 *
 * @author liyang
 * @since 2023-10-18
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ReportRecord extends TenantEntity {
    /**
     * 审核状态
     */
    private Byte auditStatus;
    /**
     * 审核数量
     */
    private Integer auditCount;
    /**
     * 审核时间
     */
    private LocalDateTime auditTime;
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
     * 套装标识单个
     */
    private String suit;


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
     * 工序库主键
     */
    private String processLibId;

    /**
     * 产线主键
     */
    private String productLineId;

    /**
     * 生产部门id
     */
    private String productDeptId;

    /**
     * 用户主键
     */
    private String userId;

    /**
     * 员工工号
     */
    private String workNo;

    /**
     * 用户名称
     */
    private String userName;

    /**
     * 包类型:1小包次,2裁片部件包
     */
    private Byte bagType;

    /**
     * 尺码
     */
    private String measures;

    /**
     * 尺码排序
     */
    private String measuresSort;


    /**
     * 报工数量
     */
    private Integer reportCount;

    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;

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
     * 工段name
     */
    private String workshopName;

    /**
     * 部门id
     */
    private String deptId;

    /**
     * 裁剪单号
     */
    private String cropCode;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 报工日期
     */
    private String reportDate;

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
     * 件/份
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
     * 包的唯一性:由mom_crop.crop_instruct_form_print表article_no,measures,next_id字段组成
     */
    private String bagUnique;

    /**
     * 工序完成状态: 0未完成,1已完成
     */
    private Byte finished;

    /**
     * 工段code
     */
    private String workshopCode;

//
//    /**
//     * 同步标识(0-未同步 1-已同步)
//     */
//    private Boolean summaryStatus;

    /**
     * 报工类型: 1 裁剪车间验片, 2 印绣花验片, 3 配套线外
     */
    private Byte reportType;

    /**
     * 裁剪任务单ID
     */
    private String instructFormId;

    /**
     * 裁剪任务单主键
     */
    private String instructFormMarkerPropId;

    /**
     * 裁剪指令单主键
     */
    private String productInstructCropId;

    /**
     * 物料颜色
     */
    private String itemColour;

}
