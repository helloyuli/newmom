package com.cnatii.mom.product.vo.output;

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
 * 报工记录表VO
 * </p>
 *
 * @author liyang
 * @since 2023-10-18
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "派工报工记录表VO")
public class DispatchBaoGongGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "款式id")
    private String modelId;

    @Schema(description = "款式code")
    private String modelCode;

    @Schema(description = "派工主键id")
    private String dispatchId;

    @Schema(description = "派工货号")
    private String articleNo;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "部门")
    private String deptName;
    @Schema(description = "部门id")
    private String deptId;


    @Schema(description = "工序信息列表")
    private transient List<ProcessInfo> processInfoList;

    @Data
    public static class ProcessInfo {

        @Schema(description = "派工主键id")
        private String dispatchId;

        @Schema(description = "工序id")
        private String processLibId;

        @Schema(description = "工序名称")
        private String processLibName;

        @Schema(description = "工序code")
        private String processLibCode;

        @Schema(description = "部件")
        private String component;

        @Schema(description = "部件名称")
        private String componentName;

        @Schema(description = "可报工数量")
        private Integer allowReportNumber;

        @Schema(description = "默认报工数量")
        private Integer currentNumber;

        @Schema(description = "报工数量")
        private Integer number;

        @Schema(description = "待审核数量")
        private Integer waitReviewNumber;

        @Schema(description = "工段id")
        private String workshopId;
        @Schema(description = "工段code")
        private String workshopCode;
        @Schema(description = "工段name")
        private String workshopName;

        @Schema(description = "顺序号")
        private Byte sorNum;
    }


}
