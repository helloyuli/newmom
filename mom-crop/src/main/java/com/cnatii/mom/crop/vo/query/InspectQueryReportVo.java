package com.cnatii.mom.crop.vo.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 裁剪检验VO
 * </p>
 *
 * @author liyang
 * @since 2023-10-28
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "裁剪检验VO")
public class InspectQueryReportVo extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "检验类型:1裁片检验,2印绣花检验")
    private Byte type;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;
    @Schema(description = "工段主code")
    private String workshopCode;
    @Schema(description = "尺码")
    private String measures;

    /**
     * 布种
     */
    private String partCode;

    /**
     * 裁片名称
     */
    private String modelPartName;

    @Schema(description = "顺序号")
    private String nextId;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

    @Schema(description = "创建时间区间")
    private List<LocalDate> createTimeList;


    @Schema(description = "更新时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startUpdateTime;

    @Schema(description = "更新时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endUpdateTime;

    @Schema(description = "更新时间区间")
    private List<LocalDate> updateTimeList;

    /**
     * 状态:0未换片,1已换片
     */
    private Byte status;
}
