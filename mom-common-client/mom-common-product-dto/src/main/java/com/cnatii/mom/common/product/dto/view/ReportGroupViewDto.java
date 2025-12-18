package com.cnatii.mom.common.product.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 报工汇总表DTO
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
public class ReportGroupViewDto implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * @Description: 顺序号
     * @Author: sxm
     * @Date: 2024/7/18 10:18
     */
    private Integer printNextId;
    /**
     * @Description: 审核状态
     * @Author: sxm
     * @Date: 2024/7/18 10:18
     */
    private Byte auditStatus;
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
     * 产线主键
     */
    private String productLineId;

    /**
     * 挂片数量
     */
    private Integer hangCount;

    /**
     * 累计产量
     */
    private Integer sumCount;

    /**
     * 报工数量
     */
    private Integer reportCount;

    /**
     * 审核产量
     */
    private Integer auditCount;

    /**
     * 状态:0待组长审核,1待课长审核,2审核通过,3已上传
     */
    private Byte status;

    /**
     * 报工日期
     */
    private String reportDate;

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

    private String statusName;

    /**
     * 工序名称
     */
    private String processName;

    /**
     * 差异
     */
    private int difference;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 账单日期
     */
    private LocalDate billDate;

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
     * 工段Code
     */
    private String workshopCode;
    /**
     * 工段name
     */
    private String workshopName;

    private String auditor;
    private String auditName;
    private LocalDateTime auditTime;

    private Byte btnsStatus;

    private String lineName;

    private Byte reportType;

}
