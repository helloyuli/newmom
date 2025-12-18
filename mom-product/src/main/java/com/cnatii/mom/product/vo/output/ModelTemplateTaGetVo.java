package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 模板管理主表VO
 * </p>
 *
 * @author WangY
 * @since 2024-08-27
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "模板管理主表VO")
public class ModelTemplateTaGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "申请单号")
    private String applyNo;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式代码")
    private String modelCode;

    @Schema(description = "品类主键")
    private String styleClassifyId;

    @Schema(description = "品类名称")
    private String styleClassifyName;

    @Schema(description = "季度代码")
    private String quarterCode;

    @Schema(description = "季度名称")
    private String quarterName;

    @Schema(description = "申请类型(0-大货申请,1-研发申请,2-补充申请,3-产前申请,4-销样申请)")
    private Integer applyType;

    @Schema(description = "数据类型(0-待设计,1-待制版,2-待领用,3-已完成,4-已回收)")
    private Integer dataStatus;

    @Schema(description = "数据类型(0-待设计,1-待制版,2-待领用,3-已完成,4-已回收)")
    private Integer queryDataStatus;

    @Schema(description = "申请日期")
    private LocalDate applyDate;

    @Schema(description = "计划完成日期")
    private LocalDate planFinishDate;

    @Schema(description = "实际完成日期")
    private LocalDate realFinishDate;

    @Schema(description = "设计日期")
    private LocalDate designDate;

    @Schema(description = "制版日期")
    private LocalDate patternMakeDate;

    @Schema(description = "领用日期")
    private LocalDate receiveDate;

    @Schema(description = "工艺师主键")
    private String craftsmanId;

    @Schema(description = "工艺师主键list")
    private List<String> craftsmanIdList;

    @Schema(description = "工艺师名称")
    private String craftsmanName;

    @Schema(description = "设计师主键")
    private String designerId;

    @Schema(description = "设计师名称")
    private String designerName;

    @Schema(description = "制版师主键")
    private String patternMakerId;

    @Schema(description = "制版师名称")
    private String patternMakerName;

    @Schema(description = "通知人主键")
    private String noticeId;

    @Schema(description = "通知人名称")
    private String noticeName;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "申请类型名称")
    private String applyTypeName;

    @Schema(description = "数据类型名称")
    private String dataStatusName;

    @Schema(description = "前端按钮")
    private String btnsStatus;

    @Schema(description = "设计师主键列表")
    private List<String> designerIdList;

    @Schema(description = "制版师主键列表")
    private List<String> patternMarkerIdList;

    @Schema(description = "通知人主键列表")
    private List<String> noticeIdList;

    @Schema(description = "详情列表")
    private List<ModelTemplateDetailGetVo> detailList;

    @Schema(description = "领用列表")
    private List<ModelTemplateLendGetVo> lendList;

    @Schema(description = "表格背景颜色")
    private String rowColorType;

    @Schema(description = "平车模板部位名称")
    private String modelPartNameStr;

    @Schema(description = "平车模板备注")
    private String modelPartMemo;

    @Schema(description = "自动机模板部位名称")
    private String machineModelPartNameStr;

    @Schema(description = "自动机模板备注")
    private String machineMemo;

    @Schema(description = "花样机模板部位名称")
    private String patternModelPartNameStr;

    @Schema(description = "花样机模板备注")
    private String patternMemo;

    @Schema(description = "其他模板部位名称")
    private String otherModelPartNameStr;

    @Schema(description = "其他模板备注")
    private String otherMemo;

    @Schema(description = "完成时间类型")
    private String finishDateType;

    @Schema(description = "前端需要的季度code字段")
    private String quarterDictionaryDetailCode;

    @Schema(description = "前端需要的季度名称字段")
    private String quarterDictionaryDetailName;

    @Schema(description = "阶段-字典表详情-name")
    private String stageDictionaryDetailName;

    @Schema(description = "任务数量")
    private Integer jobCount;

    @Schema(description = "总申请数量")
    private Long sumApplyNumber;

    @Schema(description = "查看感叹号标识")
    private Integer viewMark;

    @Schema(description = "品牌主键")
    private String brandId;

    @Schema(description = "品牌名称")
    private String brandName;

    @Schema(description = "总数量")
    private Long sumNumber;

    @Schema(description = "剩余数量")
    private Long remainNumber;

    @Schema(description = "已借出数量")
    private Long borrowNumber;

    @Schema(description = "已归还数量")
    private Long returnNumber;

    @Schema(description = "板材用量(张)")
    private Long boardQuantity;

    @Schema(description = "板材用量(吨)")
    private BigDecimal boardTonQuantity;

    @Schema(description = "领用人")
    private String lendPersonName;

    @Schema(description = "领用时间")
    private LocalDateTime lendDate;

    @Schema(description = "领用/归还数量合计")
    private Long lendCount;

    @Schema(description = "流程类型")
    private String processType;

    @Schema(description = "审核提交标识(0-未提交 1-已提交)")
    private Integer auditSubmitFlag;

    @Schema(description = "审核状态(0-待审核 1-审核中 2-审核通过 3-审核驳回)")
    private Integer auditStatus;

    @Schema(description = "审核状态(0-待审核 1-审核中 2-审核通过 3-审核驳回)")
    private String auditStatusName;

    @Schema(description = "审核流程配置节点ID")
    private String auditProcessNode;

    @Schema(description = "当前审核人ID")
    private String auditPerson;

    @Schema(description = "当前审核人名称")
    private String auditPersonName;

    @Schema(description = "当前审核时间")
    private LocalDateTime auditTime;

    @Schema(description = "审核意见")
    private String auditMemo;

    @Schema(description = "确认人ID")
    private String confirmPerson;

    @Schema(description = "确认人名称")
    private String confirmPersonName;

    @Schema(description = "确认时间")
    private LocalDateTime confirmTime;
}
