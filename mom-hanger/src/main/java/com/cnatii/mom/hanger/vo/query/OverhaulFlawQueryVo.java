package com.cnatii.mom.hanger.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 检修疵点记录表VO
 * </p>
 *
 * @author csy
 * @since 2023-12-04
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "检修疵点记录表VO")
public class OverhaulFlawQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "检修疵点工序主键")
    private String id;

    @Schema(description = "检修疵点工序主键列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "产线ID")
    private String lineId;

    @Schema(description = "工序对应人机排位站位ID")
    private String stationId;

    @Schema(description = "工序对应人机排位站位编码")
    private String stationCode;

    @Schema(description = "工序对应人机排位站位名称")
    private String stationName;

    @Schema(description = "检修ID")
    private String overhaulId;

    @Schema(description = "检修工序ID")
    private String processLibId;

    @Schema(description = "检修工序名称")
    private String processLibName;

    @Schema(description = "检修工序编码")
    private String processLibCode;

    @Schema(description = "工序顺序号")
    private Integer sortNum;

    @Schema(description = "检修疵点ID")
    private String flawId;

    @Schema(description = "检修疵点名称")
    private String flawName;

    @Schema(description = "检修疵点编码")
    private String flawCode;

    @Schema(description = "检修是否完成(0:否|1:是)")
    private Boolean finishStatus;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

}
