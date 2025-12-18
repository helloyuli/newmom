package com.cnatii.mom.common.hanger.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 吊挂完工流水表信息DTO
 * </p>
 *
 * @author liyang
 * @since 2023-12-02
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DoneLogViewDto implements Serializable {

    private static final long serialVersionUID=1L;

    /**
     * 吊挂完工流水表信息主键
     */
    private String id;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * hanger_carrier主键
     */
    private String carrierId;

    /**
     * 衣架编号
     */
    private String carrierCode;

    /**
     * 当前产线id
     */
    private String currentLineId;

    /**
     * 产线类型
     */
    private Byte lineType;

    /**
     * 当前产线编码
     */
    private String currentLineCode;

    /**
     * 当前站位
     */
    private String currentStationId;

    /**
     * 当前站位编码
     */
    private String currentStationCode;

    /**
     * 上一站
     */
    private String prevStationId;

    /**
     * 下一站
     */
    private String nextStationId;

    /**
     * 人机排位主表主键
     */
    private String rankId;

    /**
     * 人机排位站位表主键
     */
    private String rankStationId;

    /**
     * 部门班组主键
     */
    private String deptId;

    /**
     * 部门班组名称
     */
    private String deptName;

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
     * 标准工时
     */
    private Integer processStandTime;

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
     * 工序顺序号
     */
    private Integer sortNum;

    /**
     * 部件主键
     */
    private String componentId;

    /**
     * 部件代码
     */
    private String componentCode;

    /**
     * 部件名称
     */
    private String componentName;

    /**
     * 上一道工序主键
     */
    private String beforeProcessId;

    /**
     * 下一道工序主键
     */
    private String nextProcessId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式代码
     */
    private String modelCode;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 颜色
     */
    private String color;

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

    /**
     * 小包码ID
     */
    private String minPackageId;

    /**
     * 大包码ID
     */
    private String maxPackageId;

    /**
     * 尺码
     */
    private String measures;

    /**
     * 裁次
     */
    private Integer cropTimes;

    /**
     * 布种
     */
    private String partCode;

    /**
     * 面料code
     */
    private String materialCode;

    /**
     * 面料名称
     */
    private String materialName;

    /**
     * 品类主键
     */
    private String styleClassifyId;

    /**
     * 品类名称
     */
    private String styleClassifyName;

    /**
     * 床次
     */
    private Integer bedNumber;

    /**
     * 顺序号
     */
    private Integer nextId;

    /**
     * 包次
     */
    private String packageNumber;

    /**
     * 件/份
     */
    private String piecesCopy;

    /**
     * 包每次
     */
    private String pgNumber;

    /**
     * 总件数
     */
    private Integer number;

    /**
     * 床次顺序号
     */
    private Integer sort;

    /**
     * 编码
     */
    private String code;

    /**
     * 完成数量
     */
    private Integer doneCount;

    /**
     * 完成日期
     */
    private String doneDate;

    /**
     * 备注
     */
    private String remarks;

    /**
     * 吊挂品牌(默认:INA)(字典code)
     */
    private String hangerBrandCode;

    /**
     * 吊挂品牌(默认:INA)(字典name)
     */
    private String hangerBrandName;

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
     * 单件流ID
     */
    private String singleFlowId;

    /**
     * 单件流code
     */
    private String singleFlowCode;

}
