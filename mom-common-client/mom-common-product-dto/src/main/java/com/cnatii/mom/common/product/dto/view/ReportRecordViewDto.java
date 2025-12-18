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
 * 报工记录表DTO
 * </p>
 *
 * @author liyang
 * @since 2023-10-18
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ReportRecordViewDto implements Serializable {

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
     * 工序库主键
     */
    private String processLibId;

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
     * 分包报工状态:0未报工,1已报工
     */
    private Byte status;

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
     * 工序名称
     */
    private String processName;

    /**
     * 审核状态: 0未审核,1审核成功
     */
    private Byte auditStatus;
    /**
     * 审核状态
     */
    private String auditStatusName;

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
     * 工序完成状态: 0未完成,1已完成
     */
    private Byte finished;

    /**
     * 工段code
     */
    private String workshopCode;

    /**
     * 报工类型: 1 裁剪车间验片, 2 印绣花验片, 3 配套线外
     */
    private Byte reportType;

    private String itemColour;

    private String printNextIdStr;

    private Integer auditCount;

    /**
     * 产线主键
     */
    private String productLineId;
    /**
     * 生产部门id
     */
    private String productDeptId;

    /**
     * 使用需要注意是否有赋值，无赋值使用productLineId
     */
    private String lineName;


    /**
     * 裁剪任务单id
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
     * 部门id
     */
    private String deptName;

    /**
     * 前端所需按钮判断的状态（0-可操作，1-已审核不可操作）
     * */
    private Integer btnsStatus;

}
