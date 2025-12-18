package com.cnatii.mom.pdm.vo.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 班组管理表VO
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "样衣产能汇总VO")
public class SampleCapacityQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "班组主键")
    private String workTeamId;

    @Schema(description = "季度")
    private String quarterDictionaryDetailCode;

    @Schema(description = "季度列表")
    private List<String> quarterDictionaryDetailCodeList;

    @Schema(description = "阶段")
    private String stageDictionaryDetailCode;

    @Schema(description = "阶段列表")
    private List<String> stageDictionaryDetailCodeList;

    @Schema(description = "品牌")
    private String brandId;

    @Schema(description = "品牌列表")
    private List<String> brandIdList;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "品名列表")
    private List<String> styleClassifyNameList;

    @Schema(description = "日期查询范围")
    private List<String> dayDateList;

    @Schema(description = "打样任务生产状态")
    private String productionStatus;

    @Schema(description = "色组颜色")
    private String colorName;

    @Schema(description = "用户名称")
    private String employeeName;

    @Schema(description = "流程节点Name")
    private String processName;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "默认责任人主键")
    private String employeeId;

    @Schema(description = "问题分类代码列表")
    private List<String> problemReasonCodeList;

}
