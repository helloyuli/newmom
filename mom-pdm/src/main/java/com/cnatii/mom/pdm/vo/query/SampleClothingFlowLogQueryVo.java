package com.cnatii.mom.pdm.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

/**
 * <p>
 * 样衣流向日志VO
 * </p>
 *
 * @author hcy
 * @since 2024-06-26
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "样衣流向日志VO")
public class SampleClothingFlowLogQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "样衣流转编码")
    private String logCode;

    @Schema(description = "库位主键")
    private String localId;

    @Schema(description = "库位代码")
    private String localCode;

    @Schema(description = "样衣编号")
    private String sampleNo;

    @Schema(description = "样衣编号-模糊")
    private String likeSampleNo;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式code")
    private String modelCode;

    @Schema(description = "款式code-模糊")
    private String likeModelCode;

    @Schema(description = "样衣流转状态1-入库|2-出库|3-借出|4-归还|5-装箱|6-报废|7-移库")
    private Integer status;

    @Schema(description = "仓库编码")
    private String warehouseCode;

    @Schema(description = "库区编码")
    private String areaCode;

    @Schema(description = "创建时间区间")
    private List<LocalDate> queryCreateTime;
}
