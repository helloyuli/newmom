package com.cnatii.mom.common.product.dto.view;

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
 * 模板管理主表DTO
 * </p>
 *
 * @author WangY
 * @since 2024-08-27
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelTemplateViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 申请单号
     */
    private String applyNo;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式代码
     */
    private String modelCode;

    /**
     * 品类主键
     */
    private String styleClassifyId;

    /**
     * 品类名称
     */
    private String styleClassifyName;

    /**
     * 季度代码
     */
    private String quarterCode;

    /**
     * 季度名称
     */
    private String quarterName;

    /**
     * 阶段代码
     */
    private String stageCode;

    /**
     * 阶段名称
     */
    private String stageName;

    /**
     * 申请类型(0-大货申请,1-研发申请,2-补充申请,3-产前申请,4-销样申请)
     */
    private Integer applyType;

    /**
     * 申请类型中文
     * */
    private String applyTypeName;

    /**
     * 数据类型(0-待设计,1-待制版,2-待领用,3-已完成,4-已回收)
     */
    private Integer dataStatus;

    /**
     * 数据类型(0-待设计,1-待制版,2-待领用,3-已完成,4-已回收)
     */
    private Integer queryDataStatus;

    /**
     * 申请日期
     */
    private LocalDate applyDate;

    /**
     * 计划完成日期
     */
    private LocalDate planFinishDate;

    /**
     * 实际完成日期
     */
    private LocalDate realFinishDate;

    /**
     * 设计日期
     */
    private LocalDate designDate;

    /**
     * 制版日期
     */
    private LocalDate patternMakeDate;

    /**
     * 领用日期
     */
    private LocalDate receiveDate;

    /**
     * 工艺师主键
     */
    private String craftsmanId;

    /**
     * 工艺师主键
     */
    private List<String> craftsmanIdList;

    /**
     * 工艺师名称
     */
    private String craftsmanName;

    /**
     * 设计师主键
     */
    private String designerId;

    /**
     * 设计师主键列表
     * */
    private List<String> designerIdList;

    /**
     * 设计师名称
     */
    private String designerName;

    /**
     * 制版师主键
     */
    private String patternMakerId;

    /**
     * 制版师主键列表
     * */
    private List<String> patternMarkerIdList;

    /**
     * 制版师名称
     */
    private String patternMakerName;

    /**
     * 通知人主键
     */
    private String noticeId;

    /**
     * 通知人主键列表
     * */
    private List<String> noticeIdList;

    /**
     * 通知人名称
     */
    private String noticeName;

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
     * 详情列表
     * */
    private List<ModelTemplateDetailViewDto> detailList;

    /**
     * 领用列表
     * */
    private List<ModelTemplateLendViewDto> lendList;

    /**
     * 款号和品名搜索
     */
    private String searchCriteria;

    /**
     * 数据类型名称
     */
    private String dataStatusName;

    /**
     * 前端按钮
     */
    private String btnsStatus;

    /**
     * 平车模板部位名称
     * */
    private String modelPartNameStr;

    /**
     * 平车模板备注
     */
    private String modelPartMemo;

    /**
     * 自动机模板部位名称
     */
    private String machineModelPartNameStr;

    /**
     * 自动机模板备注
     */
    private String machineMemo;

    /**
     * 花样机模板部位名称
     */
    private String patternModelPartNameStr;

    /**
     * 花样机模板备注
     */
    private String patternMemo;

    /**
     * 其他模板部位名称
     */
    private String otherModelPartNameStr;

    /**
     * 其他模板备注
     */
    private String otherMemo;

    /**
     * 总数量
     * */
    private Long sumNumber;

    /**
     * 剩余数量
     * */
    private Long remainNumber;

    /**
     * 已借出数量
     * */
    private Long borrowNumber;

    /**
     * 已归还数量
     * */
    private Long returnNumber;

    /**
     * 板材用量(张)
     */
    private Long boardQuantity;

    /**
     * 板材用量(吨)
     * */
    private BigDecimal boardTonQuantity;

    /**
     * 任务数量
     * */
    private Integer jobCount;

    /**
     * 任务排序
     * */
    private Integer jobSort;

    /**
     * 总申请数量
     * */
    private Long sumApplyNumber;

    /**
     * 完成时间类型
     * */
    private String finishDateType;

    /**
     * 表格背景颜色
     */
    private  String rowColorType;

    /**
     *前端需要的季度code字段
     */
    private String quarterDictionaryDetailCode;

    /**
     * 前端需要的季度名称字段
     */
    private String quarterDictionaryDetailName;

    /**
     * 阶段-字典表详情-name
     */
    private String stageDictionaryDetailName;

    /**
     * 查看感叹号标识
     */
    private Integer viewMark;

    /**
     * 流程类型
     */
    private String processType;

    /**
     * 审核提交标识(0-未提交 1-已提交)
     */
    private Integer auditSubmitFlag;

    /**
     * 审核状态(0-待审核 1-审核中 2-审核通过 3-审核驳回)
     */
    private Integer auditStatus;
    /**
     * 审核状态名称
     */
    private String auditStatusName;

    /**
     * 审核流程配置节点ID
     */
    private String auditProcessNode;

    /**
     * 当前审核人ID
     */
    private String auditPerson;

    /**
     * 当前审核人名称
     */
    private String auditPersonName;

    /**
     * 审核时间
     */
    private LocalDateTime auditTime;

    /**
     * 审核意见
     */
    private String auditMemo;

    /**
     * 确认人ID(提交审核的人)
     */
    private String confirmPerson;

    /**
     * 确认人名称
     */
    private String confirmPersonName;

    /**
     * 确认时间
     */
    private LocalDateTime confirmTime;

    /**
     * 设计人与制版人组合字段
     * */
    private String designPatternMakerId;


    /**
     * 品牌主键
     * */
    private String brandId;

    /**
     * 品牌名称
     * */
    private String brandName;

    /**
     * 领用人
     */
    private  String lendPersonName;

    /**
     * 领用时间
     */
    private  LocalDateTime lendDate;

}
