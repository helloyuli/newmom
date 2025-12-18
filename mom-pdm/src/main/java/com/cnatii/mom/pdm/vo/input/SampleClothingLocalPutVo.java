package com.cnatii.mom.pdm.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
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
 * 样衣库位表VO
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
@Schema(description = "更新样衣库位表VO")
public class SampleClothingLocalPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "主键集合")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "装箱条码")
    private String packingCode;

    @Schema(description = "库位主键")
    private String localId;

    @Schema(description = "库位代码")
    private String localCode;

    @Schema(description = "样衣编号")
    private String sampleNo;

    @Schema(description = "款式id")
    private String modelId;

    private String modelCode;

    @Schema(description = "样衣状态:1-入库|2-出库|3-借出|4-归还|5-装箱|6-报废|7-移库")
    private Integer status;

    @Schema(description = "出库备注")
    private String memo;

    @Schema(description = "归还时间")
    private LocalDate returnTime;

    @Schema(description = "借出人id")
    private String loanPersonId;

    @Schema(description = "借出人姓名")
    private String loanPersonName;
}
