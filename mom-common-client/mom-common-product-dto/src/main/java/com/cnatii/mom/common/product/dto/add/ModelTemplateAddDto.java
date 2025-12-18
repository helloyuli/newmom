package com.cnatii.mom.common.product.dto.add;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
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
public class ModelTemplateAddDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    /**
     * 是否跳过自动填充数据（更新人，更新时间等）
     */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

    /**
     * 主键
     * */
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
     * 数据类型(0-待设计,1-待制版,2-待领用,3-已完成,4-已回收)
     */
    private Integer dataStatus;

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
     * 工艺师主键list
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
     * 设计师名称
     */
    private String designerName;

    /**
     * 制版师主键
     */
    private String patternMakerId;

    /**
     * 制版师名称
     */
    private String patternMakerName;

    /**
     * 通知人主键
     */
    private String noticeId;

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
     * 领用人主键列表
     * */
    private List<String> lendUserIdList;


    /**
     * 详情列表
     * */
    private List<ModelTemplateDetailAddDto> detailList;

    /**
     * 模板主键
     * */
    private String templateId;

    /**
     * 借出类型
     * */
    private Integer lendType;

    /**
     * 设计师主键列表
     * */
    private List<String> designerIdList;

    /**
     * 通知人主键列表
     * */
    private List<String> noticeIdList;

    /**
     * 制版师主键列表
     * */
    private List<String> patternMarkerIdList;

    /**
     * 款号品名组合字段
     */
    private String searchCriteria;

    /**
     * 流水号
     */
    private  Integer serialNumber;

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
}
