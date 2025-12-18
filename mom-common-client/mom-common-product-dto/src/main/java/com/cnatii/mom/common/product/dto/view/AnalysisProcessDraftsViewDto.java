package com.cnatii.mom.common.product.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 工序分析草稿箱表DTO
 * </p>
 *
 * @author WangY
 * @since 2024-05-23
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class AnalysisProcessDraftsViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

    /**
     * 工序分析草稿箱主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 工序分析主键
     */
    private String analysisId;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 顺序号
     */
    private Integer sortNum;

    /**
     * 成本顺序号
     * */
    private Integer costSortNumber;

    /**
     * 工序代码
     */
    private String processCode;

    /**
     * 工序名称
     */
    private String processName;

    /**
     * 给前端使用去获取临时工序库的精准匹配工序名称的字段
     * */
    private String eqProcessName;

    /**
     * 工序主键
     * */
    private String processId;

    /**
     * 组件代码
     */
    private String componentCode;

    /**
     * 组件名称
     */
    private String componentName;

    /**
     * 工段代码
     */
    private String workshopCode;

    /**
     * 工段code
     * */
    private String workshopNo;

    /**
     * 工段名称
     */
    private String workshopName;

    /**
     * 针布代码
     */
    private String clothingTypeCode;

    /**
     * 针布名称
     */
    private String clothingTypeName;

    /**
     * 机种
     */
    private String machineType;

    /**
     * 机种名称
     */
    private String machineTypeName;

    /**
     * 分析时间
     */
    private Integer analysisTime;

    /**
     * 异常时间(秒)
     */
    private Integer abnormalTime;

    /**
     * 工序等级
     */
    private String processLevel;

    /**
     * 工序等级名称
     */
    private String processLevelName;

    /**
     * 难度系数
     */
    private BigDecimal difficultyLevel;

    /**
     * 标准时间
     */
    private Integer standTime;

    /**
     * 工价
     */
    private BigDecimal wages;

    /**
     * 排单时间
     */
    private Integer leadTime;

    /**
     * 错误类型(0-无错误,1-草稿箱内名称重复,2-临时工序库名称重复，3-工序禁用)
     */
    private Integer errorFlag;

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
     * 错误信息
     * */
    private String errorMessage;

    /**
     * 按钮类型
     * */
    private Integer btnsStatus;

    /**
     * 行颜色类型
     * */
    private Integer rowColorType;

    /**
     * 匹配多个工序代码状态(1-是,0-否)
     * */
    private Integer matchMoreCodeFlag;

    /**
     * 品类备注
     * */
    private String styleClassifyMemo;

    /**
     * 针梭织-字典表详情-code
     */
    private String knitWovenDictionaryDetailCode;


    /**
     * 编写代码组件代码
     */
    private String composeCodeComponentCode;

    /**
     * 编写代码服装类型代码
     */
    private String composeCodeClothingTypeCode;
}
