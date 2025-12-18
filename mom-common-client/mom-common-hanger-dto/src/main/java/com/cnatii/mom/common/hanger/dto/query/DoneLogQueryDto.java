package com.cnatii.mom.common.hanger.dto.query;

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
public class DoneLogQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID=1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 吊挂完工流水表信息主键
     */
    private String id;

    /**
     * 吊挂完工流水表信息主键列表
     */
    private List<String> idList;

    /**
     * 租户ID
     */
    private String tenantId;
    /**
    * 精准匹配
    */
    private String  eqTenantId;

    /**
     * hanger_carrier主键
     */
    private String carrierId;
    /**
    * 精准匹配
    */
    private String  eqCarrierId;

    /**
     * 衣架编号
     */
    private String carrierCode;
    /**
    * 精准匹配
    */
    private String  eqCarrierCode;

    /**
     * 当前产线id
     */
    private String currentLineId;
    /**
    * 精准匹配
    */
    private String  eqCurrentLineId;

    /**
     * 产线类型
     */
    private Byte lineType;

    /**
     * 当前产线编码
     */
    private String currentLineCode;
    /**
    * 精准匹配
    */
    private String  eqCurrentLineCode;

    /**
     * 当前站位
     */
    private String currentStationId;
    /**
    * 精准匹配
    */
    private String  eqCurrentStationId;

    /**
     * 当前站位编码
     */
    private String currentStationCode;
    /**
    * 精准匹配
    */
    private String  eqCurrentStationCode;

    /**
     * 上一站
     */
    private String prevStationId;
    /**
    * 精准匹配
    */
    private String  eqPrevStationId;

    /**
     * 下一站
     */
    private String nextStationId;
    /**
    * 精准匹配
    */
    private String  eqNextStationId;

    /**
     * 人机排位主表主键
     */
    private String rankId;
    /**
    * 精准匹配
    */
    private String  eqRankId;

    /**
     * 人机排位站位表主键
     */
    private String rankStationId;
    /**
    * 精准匹配
    */
    private String  eqRankStationId;

    /**
     * 部门班组主键
     */
    private String deptId;
    /**
    * 精准匹配
    */
    private String  eqDeptId;

    /**
     * 部门班组名称
     */
    private String deptName;
    /**
    * 精准匹配
    */
    private String  eqDeptName;

    /**
     * 用户主键
     */
    private String userId;
    /**
    * 精准匹配
    */
    private String  eqUserId;

    /**
     * 员工工号
     */
    private String workNo;
    /**
    * 精准匹配
    */
    private String  eqWorkNo;

    /**
     * 用户名称
     */
    private String userName;
    /**
    * 精准匹配
    */
    private String  eqUserName;

    /**
     * 工序库主键
     */
    private String processLibId;
    /**
    * 精准匹配
    */
    private String  eqProcessLibId;

    /**
     * 工序库主键 列表
     */
    private List<String> processLibIdList;

    /**
     * 工序编码
     */
    private String processLibCode;
    /**
    * 精准匹配
    */
    private String  eqProcessLibCode;
    /**
     * 工序编码
     */
    private List<String> processLibCodeList;

    /**
     * 工序名
     */
    private String processLibName;

    /**
     * 工序名
     */
    private List<String> processLibNameList;

    /**
    * 精准匹配
    */
    private String  eqProcessLibName;

    /**
     * 标准工时
     */
    private Integer processStandTime;

    /**
     * 工段id
     */
    private String workshopId;
    /**
    * 精准匹配
    */
    private String  eqWorkshopId;

    /**
     * 工段code
     */
    private String workshopCode;
    /**
    * 精准匹配
    */
    private String  eqWorkshopCode;

    /**
     * 工段name
     */
    private String workshopName;
    /**
    * 精准匹配
    */
    private String  eqWorkshopName;

    /**
     * 工序顺序号
     */
    private Integer sortNum;

    private List<Integer> sortNumList;

    /**
     * 部件主键
     */
    private String componentId;
    /**
    * 精准匹配
    */
    private String  eqComponentId;

    /**
     * 部件代码
     */
    private String componentCode;
    /**
    * 精准匹配
    */
    private String  eqComponentCode;

    /**
     * 部件名称
     */
    private String componentName;
    /**
    * 精准匹配
    */
    private String  eqComponentName;

    /**
     * 上一道工序主键
     */
    private String beforeProcessId;
    /**
    * 精准匹配
    */
    private String  eqBeforeProcessId;

    /**
     * 下一道工序主键
     */
    private String nextProcessId;
    /**
    * 精准匹配
    */
    private String  eqNextProcessId;

    /**
     * 款式主键
     */
    private String modelId;
    /**
    * 精准匹配
    */
    private String  eqModelId;

    /**
     * 款式代码
     */
    private String modelCode;
    /**
    * 精准匹配
    */
    private String  eqModelCode;

    /**
     * 货号
     */
    private String articleNo;
    /**
    * 精准匹配
    */
    private String  eqArticleNo;

    /**
     * 颜色
     */
    private String color;
    /**
    * 精准匹配
    */
    private String  eqColor;

    /**
     * 款式部位主键
     */
    private String modelPartId;
    /**
    * 精准匹配
    */
    private String  eqModelPartId;

    /**
     * 款式部位编码
     */
    private String modelPartCode;
    /**
    * 精准匹配
    */
    private String  eqModelPartCode;

    /**
     * 款式部位名称
     */
    private String modelPartName;
    /**
    * 精准匹配
    */
    private String  eqModelPartName;

    /**
     * 小包码ID
     */
    private String minPackageId;
    /**
    * 精准匹配
    */
    private String  eqMinPackageId;

    /**
     * 大包码ID
     */
    private String maxPackageId;
    /**
    * 精准匹配
    */
    private String  eqMaxPackageId;

    /**
     * 尺码
     */
    private String measures;
    /**
    * 精准匹配
    */
    private String  eqMeasures;

    /**
     * 裁次
     */
    private Integer cropTimes;

    /**
     * 布种
     */
    private String partCode;
    /**
    * 精准匹配
    */
    private String  eqPartCode;

    /**
     * 面料code
     */
    private String materialCode;
    /**
    * 精准匹配
    */
    private String  eqMaterialCode;

    /**
     * 面料名称
     */
    private String materialName;
    /**
    * 精准匹配
    */
    private String  eqMaterialName;

    /**
     * 品类主键
     */
    private String styleClassifyId;
    /**
    * 精准匹配
    */
    private String  eqStyleClassifyId;

    /**
     * 品类名称
     */
    private String styleClassifyName;
    /**
    * 精准匹配
    */
    private String  eqStyleClassifyName;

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
    * 精准匹配
    */
    private String  eqPiecesCopy;

    /**
     * 包每次
     */
    private String pgNumber;
    /**
    * 精准匹配
    */
    private String  eqPgNumber;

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
    * 精准匹配
    */
    private String  eqCode;

    /**
     * 完成数量
     */
    private Integer doneCount;

    /**
     * 完成日期
     */
    private String doneDate;
    /**
    * 精准匹配
    */
    private String  eqDoneDate;

    /**
     * 备注
     */
    private String remarks;
    /**
    * 精准匹配
    */
    private String  eqRemarks;

    /**
     * 吊挂品牌(默认:INA)(字典code)
     */
    private String hangerBrandCode;
    /**
    * 精准匹配
    */
    private String  eqHangerBrandCode;

    /**
     * 吊挂品牌(默认:INA)(字典name)
     */
    private String hangerBrandName;
    /**
    * 精准匹配
    */
    private String  eqHangerBrandName;

    /**
     * 创建人
     */
    private String creator;
    /**
    * 精准匹配
    */
    private String  eqCreator;

    /**
     * 创建人名称
     */
    private String createName;
    /**
    * 精准匹配
    */
    private String  eqCreateName;

    /**
     * 修改人
     */
    private String updater;
    /**
    * 精准匹配
    */
    private String  eqUpdater;

    /**
     * 修改人名称
     */
    private String updateName;
    /**
    * 精准匹配
    */
    private String  eqUpdateName;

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

    /**
     * 单件流ID
     */
    private String singleFlowId;

    /**
     * 单件流code
     */
    private String singleFlowCode;

    /**
     * 查询字段
     */
    private List<String> selectColumns;

    /**
     * 分组字段
     */
    private List<String> groupByColumns;

}
